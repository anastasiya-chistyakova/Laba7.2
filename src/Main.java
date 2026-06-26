import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader("26.txt"));
        PrintWriter log = new PrintWriter(new FileWriter("debug.log"));

        int N = Integer.parseInt(br.readLine());

        int[] arr = new int[N];
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(br.readLine());
            set.add(arr[i]);

            log.println("Прочитано число: " + arr[i]);
        }

        int count = 0;
        int maxAvg = 0;

        for (int i = 0; i < N; i++) {

            if (arr[i] % 2 != 0)
                continue;

            for (int j = i + 1; j < N; j++) {

                if (arr[j] % 2 != 0)
                    continue;

                int sum = arr[i] + arr[j];

                if (sum % 2 == 0) {

                    int avg = sum / 2;

                    log.println("Проверяется пара: "
                            + arr[i] + " и "
                            + arr[j]
                            + ", среднее = "
                            + avg);

                    if (set.contains(avg)) {

                        count++;

                        maxAvg = Math.max(maxAvg, avg);

                        log.println("Среднее найдено.");
                        log.println("count = " + count);
                        log.println("maxAvg = " + maxAvg);
                    }
                }
            }
        }

        log.println("Ответ: " + count + " " + maxAvg);

        log.close();

        System.out.println(count + " " + maxAvg);
    }
}