public class Uczen extends Osoba {
    private static int liczbaObjektow = 0;
    private int numerUcznia;

    public Uczen(String imie, String nazwisko) {
        super(imie, nazwisko);
        liczbaObjektow++;
        numerUcznia = liczbaObjektow;
    }

    @Override
    public String toString() {
        return "Uczen{" +
                "imie='" + getImie() + '\'' +
                ", nazwisko='" + getNazwisko() + '\'' +
                ", numerUcznia=" + numerUcznia +
                '}';
    }
}
