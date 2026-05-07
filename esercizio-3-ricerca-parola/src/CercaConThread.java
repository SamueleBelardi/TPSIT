import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Vector;

public class CercaConThread extends Thread {

    private Vector<String> v;
    private int inizio, fine;
    private String parolaCercata; // La parola va passata nel costruttore
    private boolean presente = false;

    // CORREZIONE 1: Il costruttore non deve avere "void" e deve avere lo stesso nome della classe
    public CercaConThread(Vector<String> v, int inizio, int fine, String parolaCercata) {
        this.v = v;
        this.inizio = inizio;
        this.fine = fine;
        this.parolaCercata = parolaCercata;
    }

    @Override
    public void run() {
        for (int i = inizio; i <= fine; i++) {
            if (v.get(i).equals(parolaCercata)) {
                presente = true;
                break; 
            }
        }
    }

    public boolean risposta() {
        return presente;
    }

    public static void main(String[] args) {
        Vector<String> parole = new Vector<>();
        
        // Lettura file
        try (InputStream is = CercaConThread.class.getResourceAsStream("parole.txt")) {
            if (is == null) {
                System.out.println("File non trovato!");
                return;
            }
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            String linea;
            while ((linea = br.readLine()) != null) {
                parole.add(linea);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // CORREZIONE 3: Creazione e avvio del thread
        if (!parole.isEmpty()) {
            CercaConThread t1 = new CercaConThread(parole, 0, parole.size() - 1, "mela");
            t1.start(); // Avvia il thread
            
            try {
                t1.join(); // Aspetta che il thread finisca prima di chiedere la risposta
                System.out.println("Parola trovata: " + t1.risposta());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
