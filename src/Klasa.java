import java.util.ArrayList;

public class Klasa {
    private ArrayList<Uczen> uczniowie;
    private Nauczyciel wychowawca;

    public Klasa(Nauczyciel wychowawca) {
        uczniowie = new ArrayList<Uczen>();
        this.wychowawca = wychowawca;
    }

    public Nauczyciel getWychowawca() {
        return wychowawca;
    }

    public void setWychowawca(Nauczyciel wychowawca) {
        this.wychowawca = wychowawca;
    }

    public void dodajUcznia(Uczen uczen) {
        uczniowie.add(uczen);
    }

    public void usunUcznia(int numer) {
        System.out.println("Podaj numer ucznia do usunięcia: [0-" + (uczniowie.size()-1) + "]");
        for (int i = 0; i < uczniowie.size(); i++) {
            if (uczniowie.get(i).getNumerUcznia() == numer) {
                uczniowie.remove(i);
            }
        }
        System.out.println("Usunięto ucznia o numerze" + numer);

    }

    @Override
    public String toString() {
        return "Wychowawca: " + wychowawca + "\nUczniowie:\n" + uczniowie;
    }
}
