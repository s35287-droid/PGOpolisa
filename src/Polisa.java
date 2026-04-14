import java.util.Objects;

public class Polisa {
    private String numerPolisy;
    private String klient;
    private double skladkaBazowa;
    private int poziomRyzyka;
    private double wartoscPojazdu;
    private boolean czyMaAlarm;
    private boolean czyBezszkodowyKlient;

    private static int liczbaUtworzonychPolis = 0;
    private static final double OPLATA_ADMINISTRACYJNA = 50.0;

    public Polisa(String numerPolisy, String klient, double skladkaBazowa, int poziomRyzyka, double wartoscPojazdu, boolean czyMaAlarm, boolean czyBezszkodowyKlient) {
        this.numerPolisy = numerPolisy;
        this.klient = klient;
        this.skladkaBazowa = skladkaBazowa;
        this.poziomRyzyka = poziomRyzyka;
        this.wartoscPojazdu = wartoscPojazdu;
        this.czyMaAlarm = czyMaAlarm;
        this.czyBezszkodowyKlient = czyBezszkodowyKlient;
        liczbaUtworzonychPolis++;
    }

    public double obliczSkladkeKoncowa() {
        double skladka = this.skladkaBazowa + OPLATA_ADMINISTRACYJNA;

        skladka += this.poziomRyzyka * 120.0;

        if (this.wartoscPojazdu > 50000.0) {
            skladka += 200.0;
        }

        if (this.czyMaAlarm) {
            skladka *= 0.95;
        }

        if (this.czyBezszkodowyKlient) {
            skladka *= 0.90;
        }

        if (skladka < this.skladkaBazowa) {
            skladka = this.skladkaBazowa;
        }

        return Math.round(skladka * 100.0) / 100.0;
    }

    public double obliczSkladkeOdnowieniowa() {
        double biezacaSkladka = obliczSkladkeKoncowa();
        double nowaSkladka = biezacaSkladka;

        if (this.poziomRyzyka >= 5) {
            nowaSkladka *= 1.20;
        } else if (this.poziomRyzyka == 4) {
            nowaSkladka *= 1.10;
        }

        if (this.wartoscPojazdu > 60000.0) {
            nowaSkladka += 150.0;
        }

        if (this.czyBezszkodowyKlient) {
            nowaSkladka *= 0.92;
        }

        if (this.czyMaAlarm) {
            nowaSkladka *= 0.95;
        }

        double minLimit = biezacaSkladka * 0.90;
        double maxLimit = biezacaSkladka * 1.25;

        if (nowaSkladka < minLimit) {
            nowaSkladka = minLimit;
        } else if (nowaSkladka > maxLimit) {
            nowaSkladka = maxLimit;
        }

        return Math.round(nowaSkladka * 100.0) / 100.0;
    }

    public String pobierzPodsumowanieRyzyka() {
        return "Polisa " + this.numerPolisy + " | Klient: " + this.klient + " | Ryzyko: poziom " + this.poziomRyzyka;
    }

    public static int pobierzLiczbeUtworzonychPolis() {
        return liczbaUtworzonychPolis;
    }

    public String getNumerPolisy() {
        return numerPolisy;
    }

    public int getPoziomRyzyka() {
        return poziomRyzyka;
    }

    @Override
    public String toString() {
        return "Polisa{" +
                "numerPolisy='" + numerPolisy + '\'' +
                ", klient='" + klient + '\'' +
                ", skladkaBazowa=" + skladkaBazowa +
                ", poziomRyzyka=" + poziomRyzyka +
                ", wartoscPojazdu=" + wartoscPojazdu +
                ", czyMaAlarm=" + czyMaAlarm +
                ", czyBezszkodowyKlient=" + czyBezszkodowyKlient +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Polisa polisa = (Polisa) o;
        return Objects.equals(numerPolisy, polisa.numerPolisy);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numerPolisy);
    }
}
