import java.util.Random;

public class RainfallAnalysis {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║   QN4 — NARO Rainfall Analysis (Namulonge Farm)    ║");
        System.out.println("╚══════════════════════════════════════════════════════╝\n");

        System.out.println("══════════════════════════════════════════════════════");
        System.out.println("Part (a) — for loop vs while loop:");
        System.out.println("══════════════════════════════════════════════════════\n");

        double[] rainfallFor = new double[30];
        Random rand = new Random(42);

        System.out.println("--- Recording rainfall using a FOR loop ---");
        System.out.println("A for loop is a count-controlled loop. It is ideal when the");
        System.out.println("number of iterations is known in advance (e.g., 30 days).\n");
        System.out.println("Code:");
        System.out.println("  for (int day = 0; day < 30; day++) {");
        System.out.println("      rainfallFor[day] = rand.nextDouble() * 60;");
        System.out.println("  }\n");

        for (int day = 0; day < 30; day++) {
            rainfallFor[day] = rand.nextDouble() * 60;
        }
        System.out.println("First 5 days (for loop): ");
        for (int i = 0; i < 5; i++) {
            System.out.printf("  Day %2d: %.2f mm%n", (i + 1), rainfallFor[i]);
        }

        double[] rainfallWhile = new double[30];
        rand = new Random(42);

        System.out.println("\n--- Recording rainfall using a WHILE loop ---");
        System.out.println("A while loop is a condition-controlled loop. It repeats as long");
        System.out.println("as a condition remains true. Useful when the number of iterations");
        System.out.println("is not known in advance, but can also be used for fixed counts.\n");
        System.out.println("Code:");
        System.out.println("  int day = 0;");
        System.out.println("  while (day < 30) {");
        System.out.println("      rainfallWhile[day] = rand.nextDouble() * 60;");
        System.out.println("      day++;");
        System.out.println("  }\n");

        int day = 0;
        while (day < 30) {
            rainfallWhile[day] = rand.nextDouble() * 60;
            day++;
        }
        System.out.println("First 5 days (while loop): ");
        for (int i = 0; i < 5; i++) {
            System.out.printf("  Day %2d: %.2f mm%n", (i + 1), rainfallWhile[i]);
        }

        System.out.println("\nKey Difference:");
        System.out.println("  • for loop: initialization, condition, and update are in ONE line.");
        System.out.println("  • while loop: initialization is BEFORE the loop; update is INSIDE.");
        System.out.println("  Both can achieve the same result, but for loops are preferred");
        System.out.println("  when the iteration count is known (like 30 days).");

        System.out.println("\n══════════════════════════════════════════════════════");
        System.out.println("Part (b) — Single-dimensional vs Multi-dimensional Arrays:");
        System.out.println("══════════════════════════════════════════════════════\n");

        System.out.println("Single-dimensional array:");
        System.out.println("  double[] dailyRainfall = new double[30];");
        System.out.println("  Stores one reading per day for a single month.");
        System.out.println("  Index = day number (0-29). Simple and sufficient for one sensor.\n");

        System.out.println("Multi-dimensional array:");
        System.out.println("  double[][] sensorData = new double[12][30]; // 12 months × 30 days");
        System.out.println("  OR: double[][] multiSensor = new double[5][30]; // 5 sensors × 30 days");
        System.out.println("  Useful for storing data across multiple months or multiple");
        System.out.println("  sensors. Row = month/sensor, Column = day.");
        System.out.println("  Allows year-long analysis or cross-sensor comparison.\n");

        double[][] yearlyRainfall = new double[12][30];
        yearlyRainfall[0] = rainfallFor;
        System.out.println("  Example: yearlyRainfall[0][0] (Jan Day 1) = "
                + String.format("%.2f", yearlyRainfall[0][0]) + " mm");

        System.out.println("\n══════════════════════════════════════════════════════");
        System.out.println("Part (c) — Code Analysis (exact output):");
        System.out.println("══════════════════════════════════════════════════════\n");

        System.out.println("Given code:");
        System.out.println("  int[] data = {10, 20, 30, 40, 50};");
        System.out.println("  int sum = 0;");
        System.out.println("  for (int i = 0; i < data.length; i += 2) {");
        System.out.println("      sum += data[i];");
        System.out.println("      System.out.println(\"i=\" + i + \" sum=\" + sum);");
        System.out.println("  }");
        System.out.println("  System.out.println(\"Total: \" + sum);");
        System.out.println();
        System.out.println("Exact output:");

        int[] data = {10, 20, 30, 40, 50};
        int sum = 0;
        for (int i = 0; i < data.length; i += 2) {
            sum += data[i];
            System.out.println("i=" + i + " sum=" + sum);
        }
        System.out.println("Total: " + sum);

        System.out.println();
        System.out.println("Explanation: i increments by 2 (i += 2), so it visits indices 0, 2, 4.");
        System.out.println("  i=0: sum = 0 + data[0] = 0 + 10 = 10");
        System.out.println("  i=2: sum = 10 + data[2] = 10 + 30 = 40");
        System.out.println("  i=4: sum = 40 + data[4] = 40 + 50 = 90");
        System.out.println("  Loop ends (i=6 >= 5). Total: 90");

        System.out.println("\n══════════════════════════════════════════════════════");
        System.out.println("Part (d) — Complete Rainfall Program:");
        System.out.println("══════════════════════════════════════════════════════\n");

        Random random = new Random();
        double[] rainfall = new double[30];

        System.out.println("── Daily Rainfall Readings (0–60 mm) ──");
        double total = 0;
        int wetDays = 0;

        for (int d = 0; d < 30; d++) {
            rainfall[d] = random.nextDouble() * 60;
            total += rainfall[d];

            if (rainfall[d] > 30) {
                wetDays++;
            }

            System.out.printf("  Day %2d: %6.2f mm%s%n",
                    (d + 1), rainfall[d],
                    rainfall[d] > 30 ? "  ← WET DAY" : "");
        }

        double average = total / 30.0;
        System.out.println("\n── Monthly Summary ──");
        System.out.printf("  Total rainfall   : %.2f mm%n", total);
        System.out.printf("  Average rainfall : %.2f mm%n", average);

        System.out.printf("  Wet days (>30 mm): %d out of 30%n", wetDays);

        System.out.println("\n── Month Classification ──");
        if (total <= 300) {
            System.out.printf("  Classification: DRY (total %.2f mm ≤ 300 mm)%n", total);
            System.out.println("  Advisory: Consider irrigation for the maize crops.");
        } else if (total <= 600) {
            System.out.printf("  Classification: NORMAL (300 mm < total %.2f mm ≤ 600 mm)%n", total);
            System.out.println("  Advisory: Adequate rainfall for maize growth.");
        } else {
            System.out.printf("  Classification: FLOOD-RISK (total %.2f mm > 600 mm)%n", total);
            System.out.println("  Advisory: WARNING — Risk of flooding and crop damage!");
        }
    }
}
