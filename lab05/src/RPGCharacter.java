public interface RPGCharacter {
    String getName();
    int getLevel();
    void levelUP();
    double getCurrentHP();
    double getCurrentMN();
    double getDamage();
    double getDefense();
    double getRunSpeed();
    double getMaxRunSpeed();
    double attack();
    void getAttacked(double damage);
    void equipAccessory(Accessory acc);
    void unequipAccessory(Accessory acc);
}

