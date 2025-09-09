public class Uczen extends Osoba {
    private static int liczbaObjektow = 0;
    private int numerUcznia;

    public Uczen(String imie, String nazwisko) {
        super(imie, nazwisko);
        liczbaObjektow++;
        numerUcznia = liczbaObjektow;
    }

    public int getNumerUcznia() {
        return numerUcznia;
    }

    public void setNumerUcznia(int numerUcznia) {
        this.numerUcznia = numerUcznia;
    }

    @Override
    public String toString() {
        return  "\nimie=" + getImie() + '\n' +
                "nazwisko=" + getNazwisko() + '\n' +
                "numerUcznia=" + numerUcznia + "\n"
                ;
    }
}
