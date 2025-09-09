//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Uczen uczen1 = new Uczen("Kacper", "Szymczak");
        Uczen uczen2 = new Uczen("Jakub", "Bubel");
        Uczen uczen3 = new Uczen("Maja", "Kowalska");

        System.out.println(uczen1 +"\n"+uczen2 +"\n"+uczen3);
    }
}