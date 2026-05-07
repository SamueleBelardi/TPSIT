import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

// Questa classe è come un "piccolo assistente" (Thread) 
// specializzato nel cercare il numero minimo in un pezzetto di lista
public class RicercaMinimoConThread extends Thread {
    
    ArrayList<Integer> numeri; // La lista di numeri da controllare
    int inizio;                // Il punto da dove l'assistente deve iniziare a guardare
    int fine;                  // Il punto dove l'assistente deve fermarsi
    int minimo;                // Qui l'assistente scriverà il numero più piccolo che ha trovato

    // Quando creiamo l'assistente, gli diamo le istruzioni:
    // "Ecco i numeri, comincia da qui e finisci lì"
    public RicercaMinimoConThread (ArrayList<Integer> numeri ,int inizio, int fine) {
        this.numeri = numeri;
        this.inizio = inizio;
        this.fine = fine;
    }

    // Un metodo per chiedere all'assistente: "Allora, qual è il minimo che hai trovato?"
    public int risposta() {
        return minimo;
    }

    // Questo è il lavoro vero e proprio che l'assistente svolge quando viene "attivato"
    @Override
    public void run() {
        // Prende il primo numero del suo pezzetto e lo considera il minimo provvisorio
        minimo = numeri.get(inizio);
        
        // Controlla tutti i numeri nel pezzetto che gli è stato assegnato
        for(int i = inizio; i <= fine; i++) {
            // Se trova un numero più piccolo di quello che ha in mente, lo sostituisce
            minimo = (numeri.get(i) < minimo) ? numeri.get(i) : minimo; 
        }
        // Una volta finito il giro, l'assistente si ferma e tiene pronta la risposta
    }

    public static void main(String[] args) {
        // Creiamo il solito contenitore per i numeri
        ArrayList<Integer> numeri = new ArrayList<>();

        // --- PARTE 1: Lettura del file ---
        try {
            // Andiamo a prendere il file con i numeri, proprio come nei file precedenti
            InputStream is = CercaConThread.class.getResourceAsStream("elencoNumeri.txt");
            InputStreamReader isr = new InputStreamReader(is);
            BufferedReader br = new BufferedReader(isr);

            String linea;
            while ((linea = br.readLine()) != null) {
                int n = Integer.parseInt(linea);
                numeri.add(n);
            }
            br.close();
            isr.close();
            is.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        // --- PARTE 2: Lavoro di squadra ---

        // Creiamo un assistente ("prova1") e gli diamo l'intera lista da controllare
        RicercaMinimoConThread primaMeta = new RicercaMinimoConThread(numeri, 0, numeri.size() / 2);
        RicercaMinimoConThread secondaMeta = new RicercaMinimoConThread(numeri, numeri.size() / 2 + 1, numeri.size() - 1);

        // Diciamo all'assistente di mettersi al lavoro
        primaMeta.run();
        secondaMeta.run();

        try {
            primaMeta.join();
            secondaMeta.join();
        } catch (InterruptedException e) {
            System.out.println("esecuzione interrotta");
        }

        // --- PARTE 3: Risultato finale ---

        // Chiediamo all'assistente il risultato finale e lo stampiamo a schermo
        if(primaMeta.risposta() > secondaMeta.risposta()) {
            System.out.println(secondaMeta.risposta());
        } else {
            System.out.println(primaMeta);
        }
    }
}