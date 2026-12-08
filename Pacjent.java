
public class Pacjent {
    private int poziom;
    private String nazwa;
    private String opis;
    private double maxBudzet;
    private double celKcal;
    private double celBialko;
    private double celTluszcze;
    private double celWeglowodany;
    private double maxWitaminaA;   // -1 oznacza brak limitu
    private double maxBetaKaroten; // -1 oznacza brak limitu
    private double minLuteina;     // -1 oznacza brak limitu

    public Pacjent(int poziom, String nazwa, String opis, double maxBudzet,
                   double celKcal, double celBialko, double celTluszcze, double celWeglowodany,
                   double maxWitaminaA, double maxBetaKaroten, double minLuteina) {
        this.poziom = poziom;
        this.nazwa = nazwa;
        this.opis = opis;
        this.maxBudzet = maxBudzet;
        this.celKcal = celKcal;
        this.celBialko = celBialko;
        this.celTluszcze = celTluszcze;
        this.celWeglowodany = celWeglowodany;
        this.maxWitaminaA = maxWitaminaA;
        this.maxBetaKaroten = maxBetaKaroten;
        this.minLuteina = minLuteina;
    }

    public int getPoziom() { return poziom; }
    public String getNazwa() { return nazwa; }
    public String getOpis() { return opis; }
    public double getMaxBudzet() { return maxBudzet; }
    public double getCelKcal() { return celKcal; }
    public double getCelBialko() { return celBialko; }
    public double getCelTluszcze() { return celTluszcze; }
    public double getCelWeglowodany() { return celWeglowodany; }
    public double getMaxWitaminaA() { return maxWitaminaA; }
    public double getMaxBetaKaroten() { return maxBetaKaroten; }
    public double getMinLuteina() { return minLuteina; }

    @Override
    public String toString() {
        return "Poziom " + poziom + ": " + nazwa + " (Budżet: " + maxBudzet + " zł)";
    }
}