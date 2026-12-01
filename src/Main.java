public class Main {
    public static void main(String[] args) {
        Personi[] personat = {
                new Anetari("Arben", 21, LlojiAnetaresimit.STUDENT),
                new Anetari("Valon", 30, LlojiAnetaresimit.MUJOR),
                new Anetari("Sara", 26, LlojiAnetaresimit.VJETOR),
                new Trajneri("Bekim", 38, "Kondicion & Forcë")
        };

        double teArdhuratTotale = 0.0;

        for (Personi p : personat) {
            System.out.println(p);
            if (p instanceof Anetari a) {
                teArdhuratTotale += a.getTarifa();
            }
        }

        System.out.println("Të ardhurat totale nga anëtarët: " + teArdhuratTotale + " €");
    }
}