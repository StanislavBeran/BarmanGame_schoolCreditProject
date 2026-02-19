public class Alkohol {
    String druh;
    String nazev;
    float procentaAlkoholu;

    public Alkohol(String druh, String nazev, float procentaAlkoholu) {
        this.druh = druh;
        this.nazev = nazev;
        this.procentaAlkoholu = procentaAlkoholu;
    }
    public String getDruh() {
        return druh;
    }

    public String getNazev() {
        return nazev;
    }

    public float getProcentaAlkoholu() {
        return procentaAlkoholu;
    }
}
