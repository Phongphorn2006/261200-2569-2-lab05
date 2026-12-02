public abstract class Accessory implements RPGAccessory{
    protected String name;
    protected int level = 1;


    public Accessory(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public void levelUP(){
        ++level;
    }
}
