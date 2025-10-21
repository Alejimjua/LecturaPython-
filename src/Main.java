import java.io.BufferedReader;
import java.io.InputStreamReader;


public class Main {
    public static void main(String[] args) {
        try {
        ProcessBuilder processBuilder = new ProcessBuilder("python","C:\\Users\\AlexisJimenez-Piedra\\Downloads\\proceso_python.py");
        Process process = processBuilder.start();

        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));

        String linea;
        while ((linea = reader.readLine()) != null) {
            System.out.println(linea);



    }

    int exitCode = process.waitFor();
        System.out.println("El proceso de Python terminó con el código de salida: " + exitCode);

        
    }catch (Exception e) {
        e.printStackTrace();
    }
}

}
