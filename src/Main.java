public class Main {
    static double[] temps = {21.5, 23.5, 19.5, 25.0, 22.5, 18.0, 24.5};

    static void average() {
        double sum = 0;
        for (int i = 0; i < temps.length; i++) {
            sum = sum + temps[i];
        }
        double avg = sum / temps.length;
        System.out.println("The mean is: " + avg);
    }

    public static void main(String[] args) {
        average();
    }
}
