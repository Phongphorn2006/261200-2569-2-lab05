public class SteelGorget extends Accessory implements Gorget{
    private double bonusDamage;
    private double bonusDefense;
    public SteelGorget(String name,double bonusDamage,double bonusDefense){
        super(name);
        this.bonusDamage = bonusDamage;
        this.bonusDefense = bonusDefense;
    }

    public double getBonusDamage() {
        return bonusDamage;
    }

    public double getBonusDefense() {
        return bonusDefense;
    }

    @Override
    public void levelUP(){
        ++super.level;
        bonusDamage = bonusDamage * ( 1.5 * level);
        bonusDefense = bonusDefense * ( 1.5 * level);
        IO.println("Steel Gorget level up! Damage: " + bonusDamage + " Defense: " + bonusDefense);
    }
}
