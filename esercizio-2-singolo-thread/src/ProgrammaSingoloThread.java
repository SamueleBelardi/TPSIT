public class ProgrammaSingoloThread {
    public static void main(String[] args) {
        long n1 = 983L;
        long n2 = 982_451_653L;

        // inizializziamo i thread
        ThreadDivisori cercatore1 = new ThreadDivisori(2L, n1 - 1, n1);
        ThreadDivisori cercatore2 = new ThreadDivisori(2L, n2 - 1, n2);
        cercatore1.start();
        cercatore2.start();

        // blocchi tryCatch per far eseguire i thread in modo corretto
        try {
            cercatore1.join();
        } catch (InterruptedException e) {
            System.out.println("esecuzione interrotta");
        }

        try {
            cercatore2.join();
        } catch (InterruptedException e) {
            System.out.println("esecuzione interrotta");
        }

        // controllo se n1 e un divisore
        if (cercatore1.isDivisorFound()) {
            System.out.println("Il numero non è primo");
        } else {
            System.out.println("Il numero è primo");
        }

        // controllo se n2 e un divisore
        if (cercatore2.isDivisorFound()) {
            System.out.println("Il numero non è primo");
        } else {
            System.out.println("Il numero è primo");
        }
    }
}