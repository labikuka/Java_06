public class Anetari extends Personi {
    private static int numeruesiID = 1000;
    private final int id;
    private final LlojiAnetaresimit llojiAnetaresimit;

    public Anetari(String emri, int mosha, LlojiAnetaresimit llojiAnetaresimit) {
        super(emri, mosha);
        this.id = ++numeruesiID;
        this.llojiAnetaresimit = llojiAnetaresimit;
    }

    public double getTarifa() {
        return llojiAnetaresimit.getCmimi();
    }

    @Override
    public String toString() {
        return "Anëtari [ID=" + id + ", " + emri + ", mosha=" + mosha + ", paketa=" + llojiAnetaresimit + " (" + getTarifa() + " €)]";
    }
}