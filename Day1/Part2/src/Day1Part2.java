import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Day1Part2 {
    public static void main(String[] args) {
        try {
            BufferedReader myReader = new BufferedReader(new FileReader(Path.of("Day1\\Part2\\src\\Input.txt").toString()));

            HashMap<String, Integer> counter = new HashMap<>();

            String input;
            while (myReader.ready()) {
                input = myReader.readLine();
                counter.put(input, counter.getOrDefault(input, 0) + 1);
            }

            long ans = 1;
            Map.Entry<String, Integer>[] sorted = counter.entrySet().toArray(new Map.Entry[0]);

            Arrays.sort(sorted, Map.Entry.comparingByValue());

            for (int i = 0; i < 3; i++) {
                ans *= Integer.parseInt(sorted[i].getKey());
            }

            System.out.println(ans);

        } catch (IOException e){
            System.out.println("There was an IO exception, the input file likely doesn't exist.");
            System.out.println(e.getMessage());
        }
    }
}