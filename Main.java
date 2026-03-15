import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        long[] N_values = {
                1_000_000L,
                10_000_000L,
                100_000_000L,
                1_000_000_000L,
                10_000_000_000L,
                100_000_000_000L
        };

        String filePath = "results/pi_monte_carlo_results.csv";

        new File("results").mkdirs();

        try (FileWriter writer = new FileWriter(filePath)) {

            writer.append("N,pi_est,accuracy,execution_time_sec,time_per_point\n");

            for (long N : N_values) {

                Result result = computePi(N);

                writer.append(
                        N + "," +
                                result.pi_est + "," +
                                result.accuracy + "," +
                                result.execution_time + "," +
                                result.time_per_point + "\n"
                );

                System.out.println("Done N = " + N);
            }

            System.out.println("Results saved to " + filePath);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static Result computePi(long N) {

        Random random = new Random();

        long inside = 0;

        long start = System.nanoTime();

        for (long i = 0; i < N; i++) {

            double x = random.nextDouble();
            double y = random.nextDouble();

            if (x * x + y * y <= 1.0) {
                inside++;
            }
        }

        long end = System.nanoTime();

        double executionTimeSec = (end - start) / 1_000_000_000.0;

        double pi_est = 4.0 * inside / N;

        double accuracy = Math.abs(pi_est - Math.PI);

        double time_per_point = executionTimeSec / N;

        return new Result(pi_est, accuracy, executionTimeSec, time_per_point);
    }

    static class Result {

        double pi_est;
        double accuracy;
        double execution_time;
        double time_per_point;

        Result(double pi_est, double accuracy, double execution_time, double time_per_point) {
            this.pi_est = pi_est;
            this.accuracy = accuracy;
            this.execution_time = execution_time;
            this.time_per_point = time_per_point;
        }
    }
}