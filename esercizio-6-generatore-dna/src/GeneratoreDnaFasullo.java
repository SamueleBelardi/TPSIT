import java.io.FileWriter;

public class GeneratoreDnaFasullo {
    public static void main(String[] args) throws Exception {
        try {
            String lettere = "tagc";
            int numeroCasuale;
            FileWriter writer = new FileWriter("/Users/samuelebelardi/Desktop/thread/esercizio-6-generatore-dna/src/sequenza.txt");
            for (int i = 0; i <= 10000; i++) {
                numeroCasuale = (int)(Math.random() * lettere.length());
                writer.write(lettere.substring(numeroCasuale, numeroCasuale+1));
            }
            writer.close();

        } catch (Exception e) {
            System.err.println("errore");
        }
    }
}