import java.util.Scanner;

class SleepData {
    private String name;
    private double sleepTime;
    private double wakeTime;

    public SleepData(String name, double sleepTime, double wakeTime) {
        this.name = name;
        this.sleepTime = sleepTime;
        this.wakeTime = wakeTime;
    }

    public String getName() {
        return name;
    }

    public double getSleepTime() {
        return sleepTime;
    }

    public double getWakeTime() {
        return wakeTime;
    }
}

class SleepCalculator {
    public double calculateDuration(double sleepTime, double wakeTime) {
        if (wakeTime < sleepTime) {
            return (24 - sleepTime) + wakeTime;
        } else {
            return wakeTime - sleepTime;
        }
    }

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

public class SleepTrackerAfter {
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

    private static void displayResult(String name, double duration, String quality) {
        System.out.println("\nHalo " + name + ", kamu tidur selama " + duration + " jam.");
        System.out.println(quality);
    }
}