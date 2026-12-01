public class Spellcaster extends Character implements Wizard{
    public Spellcaster(String name) {
        super(name);
    }

    public void castFireballTo(Character a) {
        double mnCost = 25;
        double mulPower = 1.5;
        if (super.mn >= mnCost){
            super.mn -= mnCost;
            a.hp -= super.attack() * mulPower;
        }else {
            IO.println("need more mana to attack " + a.getName());}
    }

    public void heal() {
        double mnCost = 10;
        double hpRegen = 5;
        if (super.mn >= mnCost){
            super.mn -= mnCost;
            super.hp += hpRegen;
        }else {
            IO.println("need more mana to heal your self");
        }
    }
}
