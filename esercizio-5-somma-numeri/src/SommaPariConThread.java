import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class SommaPariConThread extends Thread {
    ArrayList<Integer> numeri;
    int inizio;
    int fine;
    int somma;

    public SommaPariConThread(ArrayList<Integer> numeri, int inizio, int fine) {
        this.numeri = numeri;
        this.inizio = inizio;
        this.fine = fine;
    }

    public int risposta() {
        return somma;
    }

    @Override
    public void run() {
        for (int i = inizio; i <= fine; i++) {
            if (numeri.get(i) % 2 == 0) {
                somma += numeri.get(i);
            }
        }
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

        SommaPariConThread prova = new SommaPariConThread(numeri, 0, numeri.size()-1);

        prova.start();

        try {
            prova.join();
        } catch (InterruptedException e) {
            System.out.println("esecuzione interrotta");
        }

        System.out.println(prova.risposta());

        SommaPariConThread primaMeta = new SommaPariConThread(numeri, 0, numeri.size() / 2);
        SommaPariConThread secondaMeta = new SommaPariConThread(numeri, numeri.size() / 2 + 1, numeri.size() - 1);

        // Diciamo all'assistente di mettersi al lavoro
        primaMeta.run();
        secondaMeta.run();

        try {
            primaMeta.join();
            secondaMeta.join();
        } catch (InterruptedException e) {
            System.out.println("esecuzione interrotta");
        }

        System.out.println(primaMeta.risposta() + secondaMeta.risposta());
    }
}
