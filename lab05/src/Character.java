import java.util.ArrayList;
import java.util.List;

public abstract class Character implements RPGCharacter{
    //instance variable
    protected List<Accessory> accessories = new ArrayList<>();
    private int maxAccessrories = 3;

    protected String name;
    protected int level = 1;
    protected double mn = 50;
    protected double hp = 100;
    protected double runSpeed = 20;
    protected double damage = 5;
    protected double defense = 2;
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
        mn = mn + 2 * level;
        hp = hp + 10 * level;
    }

    public double getCurrentHP() {
        return hp;
    }

    public double getCurrentMN() {
        return mn;
    }

    public double getDamage() {
        double totalDamage = damage;
        if (sword != null){
            totalDamage += sword.getDamage();
        }
        return totalDamage;
    }

    public double getDefense() {
        double totalDefense = defense;
        if (shield != null) {
            totalDefense += shield.getDefense(); // ดึงค่าล่าสุดจาก shield เสมอ
        }
        return totalDefense;
    }

    public double getRunSpeed() {
        double currentSpeed = runSpeed;
        if (sword != null) {
            currentSpeed -= sword.runSpeedDecrease(runSpeed);
        }
        if (shield != null) {
            currentSpeed -= shield.runSpeedDecrease(runSpeed);
        }
        return Math.max(0, currentSpeed);
    }

    public double getMaxRunSpeed() {
        double rawMaxSpeed = runSpeed * (1 + 0.05 * level);
        if (sword != null) {
            rawMaxSpeed -= sword.runSpeedDecrease(runSpeed);
        }
        if (shield != null) {
            rawMaxSpeed -= shield.runSpeedDecrease(runSpeed);
        }
        return Math.max(0, rawMaxSpeed);
    }

    public double attack() {
        return getDamage();
    }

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
    }
    public void equipWeapon(Shield shield){
        this.shield = shield;
    }

    public void unequipWeapon(Sword sword){
        if ( this.sword != null){
            this.sword = null;
        }else IO.println("The sword is not equipped. ");
    }

    public void unequipWeapon(Shield shield){
        if ( this.shield != null){
            this.shield = null;
        }else IO.println("The sword is not equipped. ");
    }

    public void equipAccessory(Accessory acc) {
        if (accessories.size() < maxAccessrories){
            accessories.add(acc);
            IO.println("equip " + acc.getName());
        }else {
            IO.println("Accessory slots are full! (Max " + maxAccessrories + ")");
        }
    }

    public void unequipAccessory(Accessory acc) {
        if (accessories.contains(acc)) {
            accessories.remove(acc);
            IO.println(getName() + " unequipped " + acc.getName());
        } else {
            IO.println("Accessory not found.");
        }
    }

    public void charStatus(){
        IO.println("name :" + getName() + "| level :" + getLevel() + "| hp :" + getCurrentHP() + "| mn :" + getCurrentMN());
        IO.println("run speed :" + getRunSpeed() + "| max run speed :" + getMaxRunSpeed());
        IO.println("damage :" + getDamage() + "| defense :" + getDefense());

        String swordInfo = (sword != null) ? sword.getName() + " (lev :" + sword.getLevel() + ")" : "null";
        String shieldInfo = (shield != null) ? shield.getName() + " (lev :" + shield.getLevel() + ")" : "null";
        IO.println("have sword :" + swordInfo + " | shield :" + shieldInfo);
    }
}
