
public class Produkt {
    private String nazwa;
    private String kategoria;
    private double kcalNa100g;
    private double bialkoNa100g;
    private double tluszczeNa100g;
    private double weglowodanyNa100g;
    private double blonnikNa100g;
    private double solNa100g;
    private int indeksGlikemiczny;
    private double witaminaA;      // µg / 100g
    private double betaKaroten;    // µg / 100g
    private double luteina;        // mg / 100g
    private double cenaZa100g;

    public Produkt(String nazwa, String kategoria, double kcal, double bialko, double tluszcze,
                   double wegle, double blonnik, double sol, int ig, double witA,
                   double betaKaroten, double luteina, double cena) {
        this.nazwa = nazwa;
        this.kategoria = kategoria;
        this.kcalNa100g = kcal;
        this.bialkoNa100g = bialko;
        this.tluszczeNa100g = tluszcze;
        this.weglowodanyNa100g = wegle;
        this.blonnikNa100g = blonnik;
        this.solNa100g = sol;
        this.indeksGlikemiczny = ig;
        this.witaminaA = witA;
        this.betaKaroten = betaKaroten;
        this.luteina = luteina;
        this.cenaZa100g = cena;
    }

    public String getNazwa() { return nazwa; }
    public String getKategoria() { return kategoria; }
    public double getKcalNa100g() { return kcalNa100g; }
    public double getBialkoNa100g() { return bialkoNa100g; }
    public double getTluszczeNa100g() { return tluszczeNa100g; }
    public double getWeglowodanyNa100g() { return weglowodanyNa100g; }
    public double getBlonnikNa100g() { return blonnikNa100g; }
    public double getSolNa100g() { return solNa100g; }
    public int getIndeksGlikemiczny() { return indeksGlikemiczny; }
    public double getWitaminaA() { return witaminaA; }
    public double getBetaKaroten() { return betaKaroten; }
    public double getLuteina() { return luteina; }
    public double getCenaZa100g() { return cenaZa100g; }

    @Override
    public String toString() {
        return String.format("%s [%.0f kcal | B:%.1fg | %.2f zł/100g]", nazwa, kcalNa100g, bialkoNa100g, cenaZa100g);
    }
}