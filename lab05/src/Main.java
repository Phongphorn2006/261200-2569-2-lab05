public class Main {
    void main(){
        Character harry = new Spellcaster("Harry Potter");
        Spellcaster dumbledore = new Spellcaster("Albus Dumbledore");
        Crusader draco = new Crusader("Draco Malfoy");

        EldenRing deathlyHallows = new EldenRing("Deathly Hallows", 10 ,20);
        SteelGorget blackGorget = new SteelGorget("Black Gorget Of Esan",5,20);

        Sword excalibur = new Sword("Excalibur", 20.0);
        Shield aegis = new Shield("Aegis", 10.0);
        Sword meedEto = new Sword("meedEto for cut your hair", 100);

        draco.equipWeapon(excalibur);
        draco.equipAccessory(blackGorget);
        draco.equipAccessory(blackGorget);
        draco.equipAccessory(blackGorget);

        dumbledore.equipWeapon(aegis);
        dumbledore.equipAccessory(deathlyHallows);

        dumbledore.charStatus();
        IO.println("------------------------------------");
        draco.charStatus();
        IO.println("------------------------------------");

        IO.println(" Draco use Slash & Dumbledore use heal");
        draco.slashTo(dumbledore);
        IO.println("Dumbledore HP: " + dumbledore.getCurrentHP());
        dumbledore.heal();
        IO.println("heal() Dumbledore HP: " + dumbledore.getCurrentHP());
        IO.println("------------------------------------");

        draco.levelUP();
        draco.unequipWeapon(excalibur);
        draco.equipWeapon(meedEto);
        draco.charStatus();

        IO.println("------------------------------------");

        IO.println("Draco use Slash Dumbledore!");
        draco.slashTo(dumbledore);
        IO.println("------------------------------------");

        //เอา blackGorget ออกอันหนึ่ง
        draco.unequipAccessory(blackGorget);
        draco.charStatus();
        IO.println("------------------------------------");
        blackGorget.levelUP();
        draco.charStatus();

    }
}
