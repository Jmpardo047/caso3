import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Config {

    private int ni;
    private int base;
    private int nc;
    private int ns;
    private int tam1;
    private int tam2;   

    public Config(String ruta) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(ruta));
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split("=");
                String clave = partes[0].trim();
                int valor = Integer.parseInt(partes[1].trim());
                switch (clave) {
                    case "ni":   ni   = valor; break;
                    case "base": base = valor; break;
                    case "nc":   nc   = valor; break;
                    case "ns":   ns   = valor; break;
                    case "tam1": tam1 = valor; break;
                    case "tam2": tam2 = valor; break;
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error leyendo configuracion: " + e.getMessage());
        }
    }

    public int getNi() {
        return ni;
    }

    public int getBase() {
        return base;
    }

    public int getNc() {
        return nc;
    }

    public int getNs() {
        return ns;
    }

    public int getTam1() {
        return tam1;
    }

    public int getTam2() {
        return tam2;
    }
    
}
