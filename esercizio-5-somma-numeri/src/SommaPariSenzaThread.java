import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class SommaPariSenzaThread {

    public static int sommaPari(ArrayList<Integer> numeri, int inizio, int fine) {
        int somma = 0;
        for (int i = inizio; i <= fine; i++) {
            // Usa .get(i) invece di [i]
            if (numeri.get(i) % 2 == 0) {
                somma += numeri.get(i);
            }
        }
        return somma;
    }

    public static void main(String[] args) {
        ArrayList<Integer> numeri = new ArrayList<>();
        
        try {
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

        System.out.println(numeri);
        System.out.println(sommaPari(numeri, 0, numeri.size()-1));
    }
}
