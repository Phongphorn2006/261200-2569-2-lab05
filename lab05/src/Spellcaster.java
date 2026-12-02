public class Spellcaster extends Character implements Wizard{
    public Spellcaster(String name) {
        super(name);
    }
    public void castFireballTo(Character a) {
        double mnCost = 25;
        double mulPower = 1.5;
        if (consumeMana(mnCost)){
            a.getAttacked(this.attack() * mulPower);
        }else {
            IO.println("need "+ mnCost +" mana to attack " + a.getName());}
    }
    public void heal() {
        double mnCost = 10;
        double hpRegen = 5;
        if (super.hp <= 0) {
            IO.println(getName() + " is dead and cannot heal!");
            return;
        }
        if (consumeMana(mnCost)){
            super.hp += hpRegen;
        }else {
            IO.println("need more mana to heal your self");
        }
    }
}
