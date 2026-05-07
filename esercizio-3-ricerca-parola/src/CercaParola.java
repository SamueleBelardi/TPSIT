import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Vector;

public class CercaParola {
	
	public static boolean cercaParola(Vector<String> v, String parola, int inizio, int fine) {
		boolean ce = false;
		for (int i = inizio; i<=fine; i++) {
			if (v.get(i).equals(parola)) {
				ce = true;
			}
		}
		return ce;
	}

	public static void main(String[] args) {
		Vector<String> parole = new Vector<String>();
		try {
		    InputStream is = CercaConThread.class.getResourceAsStream("parole.txt");
	        InputStreamReader isr = new InputStreamReader(is);
	        BufferedReader br = new BufferedReader(isr);
	        String linea;
	        while( (linea=br.readLine()) != null){
	            parole.add(linea);
	        }
	        br.close();
	        isr.close();
	        is.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		System.out.println(cercaParola(parole, "uno", 0, parole.size()-1));
	}

}