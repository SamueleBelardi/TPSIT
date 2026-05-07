import java.io.InputStream;
import java.io.InputStreamReader;

public class RIcercaSenzaThread {
    
    public static void main(String[] args) {
        String stringa = caricaStringa();
        String daCercare = "ag";
        int posizione = 0;
        for (int i = 0; i < stringa.length()-daCercare.length()+1; i++) {
            String parte = stringa.substring(i, i + daCercare.length());
            if(parte.equals(daCercare)) {
                posizione = i;
            }
        }
        System.out.println("posizione: " + posizione);

        int ultimaPosizione = stringa.lastIndexOf("ag");
        System.out.println(ultimaPosizione);
        System.out.println(posizione);
    }

    private static final String caricaStringa() {
        int caratteriLetti = 0;
        char[] buffer = new char[1000];
        StringBuilder sb = new StringBuilder();
        String sequenza = "";
        try {
            InputStream is = RIcercaSenzaThread.class.getResourceAsStream("sequenza.txt");
            InputStreamReader isr = new InputStreamReader(is);
            while ((caratteriLetti=isr.read(buffer))!=-1) {
                String tmp = new String(buffer, 0, caratteriLetti);
                sb.append(tmp);
                sequenza = sb.toString();
            }
            isr.close();
            is.close();
        } catch (Exception e) {
            System.err.println("Errore");
        }
        return sequenza;
    }
}
