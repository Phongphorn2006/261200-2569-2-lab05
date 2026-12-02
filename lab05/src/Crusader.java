public class Crusader extends Character implements Knight{
    private boolean isGuarding = false;
    public Crusader(String name) {
        super(name);
    }
    public void slashTo(Character a) {
        double mnCost = 25;
        double mulPower = 1.5;
        if (consumeMana(mnCost)){
            a.getAttacked(this.attack() * mulPower);
        }else {
            IO.println("need more mana to attack " + a.getName());}
    }

    public void guard() {
        isGuarding = true;
        IO.println("guard! (reduced damage by 50%)");
    }

    @Override
    public void getAttacked(double damage) {
        double finalDamge = damage;
        if (isGuarding){
            finalDamge = damage * 0.5;
            isGuarding = false;
            IO.println("blocked attack!");
        }
        super.getAttacked(finalDamge);
    }
}
