import java.util.ArrayList;

public class BiuroUbezpieczen {
    private String nazwa;
    private ArrayList<Polisa> polisy;
    public BiuroUbezpieczen(String nazwa) {
        this.nazwa = nazwa;
        this.polisy = new ArrayList<>();
    }

    public void dodajPolise(Polisa polisa) {
        this.polisy.add(polisa);
    }
    public void wypiszRaport() {
        System.out.println("Raport Polisy dla: " + this.nazwa + " ===");
        for (Polisa p : this.polisy) {
            System.out.println("- " + p.toString() + ", składka: " + p.obliczSkladkeKoncowa() + " PLN");
        }
    }
    public double policzLacznaSkladke() {
        double suma = 0.0;
        for (Polisa p : this.polisy) {
            suma += p.obliczSkladkeKoncowa();
        }
        return Math.round(suma * 100.0) / 100.0;
    }
    public double policzLacznaPrognozeOdnowien() {
        double suma = 0.0;
        for (Polisa p : this.polisy) {

            suma += p.obliczSkladkeOdnowieniowa();
        }
        return Math.round(suma * 100.0) / 100.0;
    }
    public int policzPolisyWysokiegoRyzyka() {
        int licznik = 0;
        for (Polisa p : this.polisy) {
            if (p.getPoziomRyzyka() >= 4) {
                licznik++;
            }
        }
        return licznik;
    }

    public Polisa znajdzPoNumerze(String numerPolisy) {
        for (Polisa p : this.polisy) {
            if (p.getNumerPolisy().equals(numerPolisy)) {
                return p;
            }
        }
        return null;
    }

    public void wypiszTanszeNiz(double prog) {
        System.out.println("Polisy tańsze niż " + prog + " PLN:");
        for (Polisa p : this.polisy) {
            if (p.obliczSkladkeKoncowa() < prog) {
                System.out.println(p);
            }
        }
    }
}
