public class Nauczyciel extends Osoba {
    private String przedmiot;

    public Nauczyciel(String imie, String nazwisko, String przedmiot) {
        super(imie, nazwisko);
        this.przedmiot = przedmiot;
    }

    public Nauczyciel(String przedmiot) {
        this.przedmiot = przedmiot;
    }

    public String getPrzedmiot() {
        return przedmiot;
    }

    public void setPrzedmiot(String przedmiot) {
        this.przedmiot = przedmiot;
    }

    @Override
    public String toString() {
        return "Uczen{" +
                "imie='" + getImie() + '\'' +
                ", nazwisko='" + getNazwisko() + '\'' +
                ", przedmiot=" + przedmiot +
                '}';
    }
}
