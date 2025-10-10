package shfylqlby;
import java.util.*;

public class tebaklagu {
    static Scanner input = new Scanner(System.in);

    public static void sambutan() {
        System.out.println("KELOMPOK 9");
        System.out.println("=== Selamat Datang di Game Tebak Judul Lagu ===");
        System.out.println("Tebak judul lagu berdasarkan potongan lirik!");
        System.out.println("Ketik jawabanmu dengan benar untuk mendapatkan skor.\n");
    }

    public static int hitungSkor(boolean benar) {
        return benar ? 10 : 0;
    }

    public static String[][] acakLagu(String[][] lagu) {
        List<String[]> list = Arrays.asList(lagu);
        Collections.shuffle(list);
        return list.toArray(new String[0][]);
    }

    public static int mainGame() {
        String[][] lagu = {
                {"Diantara kau dan a", "Mejikuhibiniu"},
                {"Cinta ini membunuhku... dengan lembut", "Cinta Ini Membunuhku"},
                {"Kau begitu sempurna... di mataku kau begitu indah", "Sempurna"},
                {"Aku bukanlah superman...", "Superman"},
                {"Ku menangis membayangkan...", "Separuh Aku"}
        };

        lagu = acakLagu(lagu);
        int skor = 0;

        for (int i = 0; i < lagu.length; i++) {
            System.out.println("Lirik: " + lagu[i][0]);
            System.out.print("Judul Lagu: ");
            String jawab = input.nextLine();

            if (jawab.equalsIgnoreCase(lagu[i][1])) {
                System.out.println("Benar!");
                skor += hitungSkor(true);
            } else {
                System.out.println("Salah! Jawaban yang benar: " + lagu[i][1]);
                skor += hitungSkor(false);
            }

            System.out.println("Skor sementara: " + skor);
            System.out.println("---------------------");

            if (i < lagu.length - 1) {
                System.out.print("Lanjut ke lagu berikutnya? (y/n): ");
                char pilih = input.nextLine().charAt(0);
                if (pilih == 'n' || pilih == 'N') break;
            }
        }

        System.out.println("Game selesai! Skor kamu: " + skor + "\n");
        return skor;
    }

    public static void tampilLeaderboard(String[] pemain, int[] skor) {
        System.out.println("=== Leaderboard ===");
        for (int i = 0; i < skor.length - 1; i++) {
            for (int j = i + 1; j < skor.length; j++) {
                if (skor[j] > skor[i]) {
                    int tempSkor = skor[i];
                    skor[i] = skor[j];
                    skor[j] = tempSkor;

                    String tempNama = pemain[i];
                    pemain[i] = pemain[j];
                    pemain[j] = tempNama;
                }
            }
        }

        for (int i = 0; i < pemain.length; i++) {
            System.out.println((i + 1) + ". " + pemain[i] + " - " + skor[i] + " poin");
        }
    }

    public static void main(String[] args) {
        sambutan();

        System.out.print("Berapa pemain yang akan bermain? ");
        int jumlahPemain = input.nextInt();
        input.nextLine();

        String[] namaPemain = new String[jumlahPemain];
        int[] skorPemain = new int[jumlahPemain];

        for (int i = 0; i < jumlahPemain; i++) {
            System.out.print("Masukkan nama pemain " + (i + 1) + ": ");
            namaPemain[i] = input.nextLine();
            System.out.println("\nGiliran " + namaPemain[i]);
            skorPemain[i] = mainGame();
        }

        tampilLeaderboard(namaPemain, skorPemain);
        System.out.println("\nTerima kasih sudah bermain!");
        System.out.print("\n KELOMPOK 9");
    }
}