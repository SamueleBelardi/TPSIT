import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class RicercaConThread extends Thread {

    public ArrayList<String> paroleFiltrate = new ArrayList<>();
    public int inizio;
    public int fine;
    private String risultato;

    public RicercaConThread(ArrayList<String> paroleFiltrate, int inizio, int fine) {
        this.paroleFiltrate = paroleFiltrate;
        this.inizio = inizio;
        this.fine = fine;
    }

    public String getRisposta() {
        String risposta = String.join(", ", risultato);
        return risposta;
    }

    public void run(String[] elenco) {
        ArrayList<String> trovate = new ArrayList<>();
        for (int i = 0; i < elenco.length; i++) {
            if (elenco[i].startsWith("p") || elenco[i].startsWith("P")) {
                trovate.add(elenco[i]);
            }
        }
    }

    public static void main(String[] args) {
        String[] parole = null;

        try {
            InputStream is = RicercaSenzaThread.class.getResourceAsStream("parole.txt");
            if (is == null) {
                System.out.println("File non trovato!");
                return;
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            StringBuilder sb = new StringBuilder();
            String linea;

            while ((linea = br.readLine()) != null) {
                sb.append(linea);
            }

            parole = sb.toString().split("\\s+");
            br.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        RicercaConThread t1 = new RIcercaConThread();
    }

}
