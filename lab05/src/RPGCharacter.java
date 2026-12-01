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

    void equipWeapon(Sword sword);
    void equipWeapon(Shield shield);
    void unequipWeapon(Sword sword);
    void unequipWeapon(Shield shield);

}

