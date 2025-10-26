public class Main {
    public static void main(String[] args) {
        String planet = "S";
        double osnovnaCijena = 0.00;
        char vijernost = 'S';
        double vijernostPopust = 0.00;
        int dob = 2;
        double dobPopust = 0.00;

        switch (planet) {
            case "M":
                System.out.println("Odabrali ste Mars kao željenu destinaciju - osnovna cijena = 50.000€");
                osnovnaCijena = 50000.00;
                planet = "Mars";
                break;
            case "J":
                System.out.println("Odabrali ste Jupiter kao željenu destinaciju - osnovna cijena = 80.000€");
                osnovnaCijena = 80000.00;
                planet = "Jupiter";
                break;
            case "S":
                System.out.println("Odabrali ste Saturn kao željenu destinaciju - osnovna cijena = 120.000€");
                osnovnaCijena = 120000.00;
                planet = "Saturn";
                break;
            default:
                System.out.println("Neispravan odabir destinacije, osnovna cijena će biti 0 € ");
                osnovnaCijena = 0.0;
                planet = "Nepoznat";
        }
        if (vijernost == 'G') {
            System.out.println("Na vaš zlatni status imate 15% popusta");
            vijernostPopust = 15.00;
        } else if (vijernost == 'S') {
            System.out.println("Na vaš srebrni status imate 10% popusta");
            vijernostPopust = 10.00;
        } else if (vijernost == 'N') {
            System.out.println("Nažalost ne ostvarujete popust na temelju vijernosti");
            vijernostPopust = 0.00;
        } else {
            System.out.println("Neispravan odabir vijernosti - zaračunani popust iznosi 0 %");
            vijernostPopust = 0.00;
        }
        if (dob >= 0 && dob < 16) {
            System.out.println("Ostvarili ste popus za djecu dd 5.000€");
            dobPopust = 5000.00;
        } else if (dob > 60) {
            System.out.println("Ostvarili ste popust od 2.000€");
            dobPopust = 2000.00;
        }
        else if (dob >= 16 && dob <= 60) {
            System.out.println("Niste ostvarili popust za dob");
            dobPopust = 0.00;
        }
        else {
            System.out.println("Neispravan odabir vijernosti - zaračunani popust iznosi 0 €");
            dobPopust = 0.00;
        }
        System.out.println("..........RAČUN..........");
        System.out.println("osnovna cijena za planet: " + planet + " = " + osnovnaCijena);
        System.out.println("Ukupni popust: " + (osnovnaCijena * vijernostPopust / 100 + dobPopust));
        System.out.println("Konačna cijena: " + (osnovnaCijena - (osnovnaCijena * vijernostPopust / 100 + dobPopust)));
    }
}