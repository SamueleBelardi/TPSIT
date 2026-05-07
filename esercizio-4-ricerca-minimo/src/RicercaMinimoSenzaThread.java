import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class RicercaMinimoSenzaThread {

    // Questa funzione serve a trovare il numero più piccolo in un pezzetto della lista
    public static int minimo(ArrayList<Integer> numeri, int inizio, int fine) {
        // Immaginiamo che il primo numero sia il più piccolo
        int min = numeri.get(inizio);
        
        // Controlliamo tutti i numeri della lista uno dopo l'altro
        for(int i = inizio; i <= fine; i++) {
            // Se troviamo un numero ancora più piccolo di quello che ricordavamo...
            // ...aggiorniamo la nostra memoria con il nuovo vincitore
            min = (numeri.get(i) < min) ? numeri.get(i) : min; 
        }
        
        // Alla fine restituiamo il numero più piccolo trovato in assoluto
        return min;
    }

    public static void main(String[] args) {
        // Creiamo un contenitore vuoto per i numeri che leggeremo dal file
        ArrayList<Integer> numeri = new ArrayList<>();
        
        try {
            // Prepariamo gli strumenti per andare a leggere il file "elencoNumeri.txt"
            InputStream is = CercaConThread.class.getResourceAsStream("elencoNumeri.txt");
            InputStreamReader isr = new InputStreamReader(is);
            BufferedReader br = new BufferedReader(isr);
            
            String linea;
            // Leggiamo il file riga per riga finché non finisce
            while ((linea = br.readLine()) != null) {
                // Trasformiamo il testo scritto in un numero vero e proprio
                int n = Integer.parseInt(linea);
                // Aggiungiamo il numero al nostro contenitore
                numeri.add(n);
            }
            
            // Chiudiamo tutti gli strumenti di lettura (come rimettere a posto i libri)
            br.close();
            isr.close();
            is.close();
            
        } catch (IOException e) {
            // Se qualcosa va storto (es. il file non esiste), il programma ci avvisa
            e.printStackTrace();
        }

        // Mostriamo a schermo tutta la lista di numeri che abbiamo caricato
        System.out.println(numeri);
        
        // Chiediamo alla funzione di prima di trovarci il minimo e lo stampiamo
        System.out.println(minimo(numeri, 0, numeri.size()-1));
    }
}