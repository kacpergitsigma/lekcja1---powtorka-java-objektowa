public class Uczen extends Osoba {
    private int liczbaObjektow = 0;
    private int numerUcznia;

    public Uczen(String imie, String nazwisko) {
        super(imie, nazwisko);
        liczbaObjektow++;
        numerUcznia = liczbaObjektow;
    }
}
