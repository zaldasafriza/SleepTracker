import java.util.Scanner;

/**
 * Kelas SleepData digunakan untuk menyimpan data pengguna berupa
 * nama, waktu tidur, dan waktu bangun.
 * <p>
 * Atribut dalam kelas ini bersifat private untuk menjaga enkapsulasi,
 * dan dapat diakses menggunakan method getter.
 * </p>
 *
 * @author Zalda
 * @version 1.0
 */
class SleepData {
    /** Nama pengguna */
    private String name;

    /** Waktu tidur dalam format desimal (contoh: 22.5 = 22:30) */
    private double sleepTime;

    /** Waktu bangun dalam format desimal (contoh: 6.5 = 06:30) */
    private double wakeTime;

    /**
     * Konstruktor untuk menginisialisasi data tidur pengguna.
     *
     * @param name      Nama pengguna
     * @param sleepTime Waktu tidur (dalam jam desimal)
     * @param wakeTime  Waktu bangun (dalam jam desimal)
     */
    public SleepData(String name, double sleepTime, double wakeTime) {
        this.name = name;
        this.sleepTime = sleepTime;
        this.wakeTime = wakeTime;
    }

    /**
     * Mengambil nama pengguna.
     *
     * @return Nama pengguna
     */
    public String getName() {
        return name;
    }

    /**
     * Mengambil waktu tidur pengguna.
     *
     * @return Waktu tidur dalam format jam desimal
     */
    public double getSleepTime() {
        return sleepTime;
    }

    /**
     * Mengambil waktu bangun pengguna.
     *
     * @return Waktu bangun dalam format jam desimal
     */
    public double getWakeTime() {
        return wakeTime;
    }
}

/**
 * Kelas SleepCalculator berfungsi untuk menghitung durasi tidur
 * dan mengevaluasi kualitas tidur berdasarkan lama waktu tidur.
 * <p>
 * Kelas ini tidak menyimpan data, tetapi berperan sebagai kalkulator logika.
 * </p>
 *
 * @author Zalda
 * @version 1.0
 */
class SleepCalculator {

    /**
     * Menghitung durasi tidur berdasarkan waktu tidur dan waktu bangun.
     * <p>
     * Jika waktu bangun lebih kecil dari waktu tidur, maka diasumsikan
     * pengguna tidur melewati tengah malam.
     * </p>
     *
     * @param sleepTime Waktu tidur (dalam jam desimal)
     * @param wakeTime  Waktu bangun (dalam jam desimal)
     * @return Durasi tidur dalam satuan jam
     */
    public double calculateDuration(double sleepTime, double wakeTime) {
        if (wakeTime < sleepTime) {
            return getADouble(sleepTime, wakeTime);
        } else {
            return wakeTime - sleepTime;
        }
    }

    private static double getADouble(double sleepTime, double wakeTime) {
        return (24 - sleepTime) + wakeTime;
    }

    /**
     * Mengevaluasi kualitas tidur berdasarkan durasi tidur.
     *
     * @param duration Durasi tidur dalam jam
     * @return Pesan evaluasi kualitas tidur
     */
    public String evaluateSleepQuality(double duration) {
        if (duration < 6) {
            return "Kualitas tidurmu kurang, usahakan tidur lebih lama!";
        } else if (duration <= 8) {
            return "Tidurmu cukup, pertahankan pola ini!";
        } else {
            return "Tidurmu berlebihan, kurangi sedikit ya.";
        }
    }
}

/**
 * Kelas utama SleepTrackerAfter yang menjalankan program.
 * <p>
 * Program ini berfungsi sebagai sistem pencatat waktu tidur sederhana
 * dengan input dari pengguna dan output berupa evaluasi tidur.
 * </p>
 *
 * @author Zalda
 * @version 1.0
 */
public class SleepTrackerAfter {

    /**
     * Method utama (entry point) program.
     * <p>
     * Mengambil input dari pengguna, menghitung durasi tidur, dan menampilkan hasilnya.
     * </p>
     *
     * @param args Argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("=== Sistem Pencatat Waktu Tidur ===");

        System.out.print("Masukkan nama Anda: ");
        String name = input.nextLine();
        System.out.print("Masukkan waktu tidur (contoh: 22.5 untuk 22:30): ");
        double sleepTime = input.nextDouble();
        System.out.print("Masukkan waktu bangun (contoh: 6.5 untuk 06:30): ");
        double wakeTime = input.nextDouble();

        SleepData data = new SleepData(name, sleepTime, wakeTime);
        SleepCalculator calculator = new SleepCalculator();

        double duration = calculator.calculateDuration(data.getSleepTime(), data.getWakeTime());
        String quality = calculator.evaluateSleepQuality(duration);

        displayResult(data.getName(), duration, quality);
        input.close();
    }

    /**
     * Menampilkan hasil durasi tidur dan evaluasi kualitas tidur.
     *
     * @param name     Nama pengguna
     * @param duration Durasi tidur dalam jam
     * @param quality  Hasil evaluasi kualitas tidur
     */
    private static void displayResult(String name, double duration, String quality) {
        System.out.println("\nHalo " + name + ", kamu tidur selama " + duration + " jam.");
        System.out.println(quality);
    }
}
