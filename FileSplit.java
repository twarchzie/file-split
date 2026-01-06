import java.io.*;
import java.util.*;

public class FileSplit {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Queue<String> queue = new LinkedList<>();

        try {
            // Input nama file
            System.out.print("Masukkan nama file teks (contoh: mingyu.txt): ");
            String fileName = input.nextLine();

            // membaca file
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = reader.readLine()) != null) {
                queue.add(line);
            }
            reader.close();

            // cek apakah file kosong
            if (queue.isEmpty()) {
                System.out.println("File kosong, tidak ada data untuk dibagi.");
                input.close();
                return;
            }

            // input jumlah bagian file
            System.out.print("Masukkan jumlah bagian file: ");
            int jumlahBagian = input.nextInt();

            // jumlah bagian tidak boleh <= 0
            if (jumlahBagian <= 0) {
                System.out.println("Jumlah bagian harus lebih dari 0");
                input.close();
                return;
            }

            int totalBaris = queue.size();
            int barisPerBagian = (int) Math.ceil((double) totalBaris / jumlahBagian);

            // proses pemotongan file
            for (int i = 1; i <= jumlahBagian; i++) {
                BufferedWriter writer = new BufferedWriter(new FileWriter("part" + i + ".txt"));

                for (int j = 0; j < barisPerBagian && !queue.isEmpty(); j++) {
                    writer.write(queue.poll());
                    writer.newLine();
                }

                writer.close();
                System.out.println("File part" + i + ".txt berhasil dibuat");
            }

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }

        input.close();
    }
}
