import java.util.ArrayList;
import java.util.List;

public abstract class Character implements RPGCharacter {
    //instance variable
    protected List<Accessory> accessories = new ArrayList<>();
    private final int maxAccessrories = 3;

    protected double baseDamage = 5;
    protected double baseDefense = 2;
    protected double baseRunSpeed = 20;

    protected double totalDamage = baseDamage;
    protected double totalDefense = baseDefense;
    protected double currentRunSpeed = baseRunSpeed;

    protected String name;
    protected int level = 1;
    protected double mn = 50;
    protected double hp = 100;

    protected Sword sword = null;
    protected Shield shield = null;

    public Character(String name){
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public int getLevel() {
        return level;
    }
    public void levelUP() {
        level++;
        recalculateStats();
        mn = mn + 2 * level;
        hp = hp + 10 * level;
    }
    protected void recalculateStats() {
        // รีเซ็ตกลับไปเริ่มที่ Base Stats เสมอ (กันค่าบวกทบซ้ำซ้อน)
        double dmg = baseDamage;
        double def = baseDefense;
        double spd = baseRunSpeed;

        // คำนวณจากอาวุธ/โล่
        if (sword != null) {
            dmg += sword.getDamage();
            spd -= sword.runSpeedDecrease(baseRunSpeed);
        }
        if (shield != null) {
            def += shield.getDefense();
            spd -= shield.runSpeedDecrease(baseRunSpeed);
        }
        // คำนวณจาก Accessories ทั้งหมดในที่เดียว
        for (Accessory acc : accessories) {
            if (acc instanceof SteelGorget gorget) {
                dmg += gorget.getBonusDamage();
                def += gorget.getBonusDefense();
            }else if (acc instanceof EldenRing ring) {
                if (this instanceof Spellcaster) {
                    dmg += ring.getBonusDamage();
                }
            }
            // ถ้ามีรองเท้าหรือชิ้นอื่น ก็เพิ่ม else if ต่อตรงนี้ได้เลย
        }
        // อัปเดตค่าสุทธิ
        this.totalDamage = dmg;
        this.totalDefense = def;
        this.currentRunSpeed = Math.max(0, spd);
    }

    public double getCurrentHP() {
        return hp;
    }
    public double getCurrentMN() {
        return mn;
    }
    public double getDamage() {
        return totalDamage;
    }
    public double getDefense() {
        return totalDefense;
    }
    public double getRunSpeed() {
        return currentRunSpeed;
    }
    public double getMaxRunSpeed() {
        double rawMaxSpeed = baseRunSpeed * (1 + 0.05 * level);
        if (sword != null) {
            rawMaxSpeed -= sword.runSpeedDecrease(baseRunSpeed);
        }
        if (shield != null) {
            rawMaxSpeed -= shield.runSpeedDecrease(baseRunSpeed);
        }
        return Math.max(0, rawMaxSpeed);
    }
    public double attack() {
        return getDamage();
    }

    //รับการโจมตีจากตัวละคร ผ่านการรับ return double ของ method
    public void getAttacked(double damage) {
        double getDamaged = Math.max(damage - getDefense(),0);
        hp -= getDamaged;
        if (getCurrentHP() <= 0){
            hp = 0;
            IO.println(getName() + " is dead!!");
        }
    }

    //method overloading
    public void equipWeapon(Sword sword){
        this.sword = sword;
        recalculateStats();
    }
    public void equipWeapon(Shield shield){
        this.shield = shield;
        recalculateStats();
    }
    public void unequipWeapon(Sword sword){
        if ( this.sword != null){
            this.sword = null;
            recalculateStats();
        }else IO.println("The sword is not equipped. ");
    }
    public void unequipWeapon(Shield shield){
        if ( this.shield != null){
            this.shield = null;
            recalculateStats();
        }else IO.println("The sword is not equipped. ");
    }

    public void equipAccessory(Accessory acc) {
        if (accessories.size() < maxAccessrories){
            accessories.add(acc);
            if (acc instanceof EldenRing ring) {
                this.mn += ring.getBonusMN();
            }
            recalculateStats();
            IO.println("equip " + acc.getName());
        }else {
            IO.println("Accessory slots are full! (Max " + maxAccessrories + ")");
        }
    }
    public void unequipAccessory(Accessory acc) {
        if (accessories.contains(acc)) {
            accessories.remove(acc);
            if (acc instanceof EldenRing ring) {
                this.mn -= ring.getBonusMN();
            }
            recalculateStats();
            IO.println(getName() + " unequipped " + acc.getName());
        } else {
            IO.println("Accessory not found.");
        }
    }

    public void charStatus(){
        recalculateStats();

        IO.println("name :" + getName() + "| level :" + getLevel() + "| hp :" + getCurrentHP() + "| mn :" + getCurrentMN());
        IO.println("run speed :" + getRunSpeed() + "| max run speed :" + getMaxRunSpeed());
        IO.println("baseDamage :" + getDamage() + "| baseDefense :" + getDefense());

        String swordInfo = (sword != null) ? sword.getName() + " (lev :" + sword.getLevel() + ")" : "null";
        String shieldInfo = (shield != null) ? shield.getName() + " (lev : " + shield.getLevel() + ")" : "null";


        IO.println("have sword :" + swordInfo + " | shield :" + shieldInfo);
        printAccessoryNames();
    }

    protected boolean consumeMana(double cost) {
        if (this.mn >= cost) {
            this.mn -= cost;
            return true;
        }
        return false;
    }

    private void printAccessoryNames(){
        IO.print("Accessories: " );
        for (Accessory accessory : accessories) {
            IO.print(accessory.name + "(lev : " + accessory.getLevel() + ") ," );
        }
        IO.println();
    }
}
