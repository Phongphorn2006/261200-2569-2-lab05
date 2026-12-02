public class Crusader extends Character implements Knight{
    private boolean isGuarding = false;

    public Crusader(String name) {
        super(name);
    }

    public void slashTo(Character a) {
        double mnCost = 25;
        double mulPower = 1.5;
        if (super.mn >= mnCost){
            super.mn -= mnCost;
            a.hp -= super.attack() * mulPower;
        }else {
            IO.println("need more mana to attack " + a.getName());}
    }

    public void gard() {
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
