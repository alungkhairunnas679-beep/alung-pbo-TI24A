import java.io.*;

public class FileHandlingExample {
    public static void main(String[] args) {

        String filename = "data.txt";

        // 1. Membuat file dan menulis teks ke dalamnya
        try {
            FileWriter writer = new FileWriter(filename);
            writer.write("Hello! Ini adalah teks yang ditulis ke dalam file data.txt.\n");
            writer.write("Tugas: File Handling dan Exception Handling.\n");
            writer.close();
            System.out.println("File berhasil dibuat dan ditulis.");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menulis ke file: " + e.getMessage());
        }

        // 2. Membaca isi file data.txt
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            String line;
            System.out.println("\nIsi file data.txt:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();
        } 
        
        // 3. Menangani Exception
        catch (FileNotFoundException e) {
            System.out.println("Error: File tidak ditemukan.");
        } catch (IOException e) {
            System.out.println("Error: Terjadi kesalahan saat membaca file.");
        }
    }
}
