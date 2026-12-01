public enum LlojiAnetaresimit {
    MUJOR(25.0),
    VJETOR(250.0),
    STUDENT(18.0);

    private final double cmimi;

    LlojiAnetaresimit(double cmimi) {
        this.cmimi = cmimi;
    }

    public double getCmimi() {
        return cmimi;
    }
}