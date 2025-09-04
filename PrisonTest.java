public class PrisonTest {
    public static void main(String[] args) {
        Prisoner bubba = new Prisoner();
        bubba.name = "bubba";
        bubba.height = 2.08;
        bubba.sentence = 4;

        Prisoner twitch = new Prisoner();
        twitch.name = "twitch";
        twitch.height = 1.73;
        twitch.sentence = 3;

        System.out.println("Prisoner 1: " +bubba.name + ", height: "+bubba.height +",sentence: "+bubba.sentence + "years");
        System.out.println("Prisoner 2: " +twitch.name + ", height: "+twitch.height +",sentence: "+twitch.sentence + "years");

        System.out.println("Apakah bubba == twitch? "+(bubba == twitch));

        twitch.name = "bubba";
        twitch.height = 2.08;
        twitch.sentence = 4;

        System.out.println("Apakah bubba == twitch setelah properti sama?" + (bubba == twitch));

        Prisoner bubba2 = new Prisoner();
        bubba2.name = "Bubba";
        bubba2.height = 2.08;
        bubba2.sentence = 4;

        Prisoner twitch2 = new Prisoner();
        twitch2.name = "Twitch";
        twitch2.height = 1.73;
        twitch2.sentence = 3;

        System.out.println("Latihan 2:");
        System.out.println("Apakah bubba2 == twitch2? " + (bubba2 == twitch2));

        bubba2 = twitch2;
        System.out.println ("Apakah bubba2 == twitch2 setelah bubba2 = twitch2? " + (bubba2 == twitch2));
        System.out.println("Nama bubba2 : " + bubba2.name);

        Camera remote1 = new Camera();
        Camera remote2 = new Camera();

        remote1.play();
        remote2.play();
        System.out.println();

        Camera remote3 = new Camera();
        Camera remote4 = remote3;

        remote3.play();
        remote4.stop();
        System.out.println();

        Camera remote5 = new Camera();
        Camera remote6 = remote5;

        remote5.play();
        remote6.menu();
        System.out.println();

        TV tv1 = new TV();
        tv1.menu();
        System.out.println();

        bubba.name = "Bubba";
        bubba.think();




    }
}
