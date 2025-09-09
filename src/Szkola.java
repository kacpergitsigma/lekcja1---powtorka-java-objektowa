import java.util.ArrayList;

public class Szkola {
    ArrayList<Klasa> klasy;

    public Szkola() {
        klasy = new  ArrayList<Klasa>();
    }

    public void dodajKlase(Klasa klasa) {
        klasy.add(klasa);
    }

    public void przeniesUcznia() {
        for (int i = 0; i < klasy.size(); i++) {
            System.out.println(klasy.get(i));


        }
    }
}
