public class Programma {

    public static boolean primo (long n) {
        boolean primo = false;
        for (int i = 2; i < n; i++) {
            if (n % i != 0) {
                primo = true;
            }
        }

        if (!primo) {
            return true;
        } else {
            return false;
        }
    }
}


