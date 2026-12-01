public class Personi {
    protected String emri;
    protected int mosha;

    public Personi(String emri, int mosha) {
        if (mosha < 14 || mosha > 100) {
            throw new IllegalArgumentException("Mosha duhet të jetë 14–100 vjeç.");
        }
        this.emri = emri;
        this.mosha = mosha;
    }

    @Override
    public String toString() {
        return emri + " (" + mosha + " vjeç)";
    }
}