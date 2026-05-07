import java.io.InputStream;
import java.io.InputStreamReader;

public class RicercaConThread extends Thread {

    private String sequenza;
    private int inizio;
    private int fine;
    private String daCercare;
    private int ultimaPosizione = -1;

    public RicercaConThread(String sequenza, int inizio, int fine, String daCercare) {
        this.sequenza = sequenza;
        this.inizio = inizio;
        this.fine = fine;
        this.daCercare = daCercare;
    }

    private static String caricaStringa() {
        int caratteriLetti;
        char[] buffer = new char[1000];
        StringBuilder sb = new StringBuilder();
        try {
            InputStream is = RicercaConThread.class.getResourceAsStream("sequenza.txt");
            InputStreamReader isr = new InputStreamReader(is);
            while ((caratteriLetti = isr.read(buffer)) != -1) {
                sb.append(buffer, 0, caratteriLetti);
            }
            isr.close();
            is.close();
        } catch (Exception e) {
            System.err.println("Errore nel caricamento file");
        }
        return sb.toString();
    }

    @Override
    public void run() {
        for (int i = inizio; i <= fine - daCercare.length(); i++) {
            if (sequenza.substring(i, i + daCercare.length()).equals(daCercare)) {
                ultimaPosizione = i;
            }
        }
    }

    public int getRisposta() {
        return ultimaPosizione;
    }

    public static void main(String[] args) {
        String testo = caricaStringa();
        RicercaConThread t1 = new RicercaConThread(testo, 0, testo.length() / 2, "agggggggggggggg");
        RicercaConThread t2 = new RicercaConThread(testo, testo.length() / 2 + 1, testo.length() - 1, "agggggggggggggg");
        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
            if (t1.getRisposta() != -1 && t2.getRisposta() != -1) {
                int risposta = (t2.getRisposta() > t1.getRisposta()) ? t2.getRisposta() : t1.getRisposta();
                System.out.println("Ultima posizione trovata: " + risposta);
            } else {
                System.out.println("Sequenza non presente");
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
