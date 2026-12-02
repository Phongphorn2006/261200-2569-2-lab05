public class EldenRing extends Accessory implements Ring{
    private double bonusMN;
    private double bonusDamage;

    public EldenRing(String name, double bonusMN, double bonusSpellPower) {
        super(name);
        this.bonusMN = bonusMN;
        this.bonusDamage = bonusSpellPower;
    }



    public double getBonusMN() {
        return bonusMN;
    }

    public double getBonusDamage() {
        return bonusDamage;
    }

    @Override
    public void levelUP(){
        ++super.level;
        bonusMN = bonusMN * ( 1.2 * level);
        bonusDamage = bonusDamage * ( 1.5 * level);
        IO.println("Steel Elden Ring level up! MN: " + bonusMN + " SpellPower: " + bonusDamage);
    }
}
