public class PozycjaTalerza {
    private final Produkt produkt;
    private final double gramatura;

    public PozycjaTalerza(Produkt produkt, double gramatura) {
        this.produkt = produkt;
        this.gramatura = gramatura;
    }

    public double getKcal() { return (produkt.getKcalNa100g() * gramatura) / 100.0; }
    public double getBialko() { return (produkt.getBialkoNa100g() * gramatura) / 100.0; }
    public double getTluszcze() { return (produkt.getTluszczeNa100g() * gramatura) / 100.0; }
    public double getWeglowodany() { return (produkt.getWeglowodanyNa100g() * gramatura) / 100.0; }
    public double getWitaminaA() { return (produkt.getWitaminaA() * gramatura) / 100.0; }
    public double getBetaKaroten() { return (produkt.getBetaKaroten() * gramatura) / 100.0; }
    public double getLuteina() { return (produkt.getLuteina() * gramatura) / 100.0; }
    public double getKoszt() { return (produkt.getCenaZa100g() * gramatura) / 100.0; }

    @Override
    public String toString() {
        return String.format("%s - %.0fg (%.0f kcal | %.2f zł)", produkt.getNazwa(), gramatura, getKcal(), getKoszt());
    }
}