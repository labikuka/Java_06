public class Trajneri extends Personi {
    private final String specializimi;

    public Trajneri(String emri, int mosha, String specializimi) {
        super(emri, mosha);
        this.specializimi = specializimi;
    }

    @Override
    public String toString() {
        return "Trajneri [" + emri + ", mosha=" + mosha + ", specializimi=" + specializimi + "]";
    }
}