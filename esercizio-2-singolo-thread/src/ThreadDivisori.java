public class ThreadDivisori extends Thread {

    private long inizio;
    private long fine;
    private long numero;
    private boolean trovatoDivisori;

    public ThreadDivisori(long inizio, long fine, long numero) {
        super();
        this.inizio = inizio;
        this.fine = fine;
        this.numero = numero;
    }

    public void run() {
        trovatoDivisori = false; 
        for (long i = inizio; i <= fine; i++) {
            if (numero % i == 0) {
                trovatoDivisori = true;
                break; 
            }
        }
    }

    public boolean isDivisorFound() {
        return trovatoDivisori;
    }
}