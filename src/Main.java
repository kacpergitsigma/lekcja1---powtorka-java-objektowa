//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Uczen uczen1 = new Uczen("Kacper", "Szymczak");
        Uczen uczen2 = new Uczen("Jakub", "Bubel");
        Uczen uczen3 = new Uczen("Adam", "Kowalski");

        //System.out.println(uczen1 +"\n"+uczen2 +"\n"+uczen3);

        Klasa ptPt = new Klasa(new Nauczyciel("Monika", "Szajbus", "Historia"));
        ptPt.dodajUcznia(uczen1);
        ptPt.dodajUcznia(uczen2);
        ptPt.dodajUcznia(uczen3);
        //System.out.println(ptPt);
        ptPt.usunUcznia(1);
        System.out.println(ptPt);

    }
}