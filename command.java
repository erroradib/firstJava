import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

class command {
    public static void main(String[] args) {
        try {

            ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "curl parrot.live");
            Process process = pb.start();

            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            process.waitFor();
        } catch (IOException | InterruptedException e) {

            System.err.println("Error running command: " + e.getMessage());
        }
    }
}
