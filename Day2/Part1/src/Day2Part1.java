import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class Day2Part1 {
    public static void main(String[] args) {
        try {
            BufferedReader myReader = new BufferedReader(new FileReader(Path.of("Day2\\Part1\\src\\Input.txt").toString()));

            String program = "";
            while (myReader.ready()) {
                program = myReader.readLine();
            }

            String waypoints = "roygbv";
            int ans = 0;

            int pos = 0;
            int ind;
            for (char c : program.toCharArray()){
                ind = waypoints.indexOf(c);
                if (ind == pos){
                    ans += 6;
                } else if (ind > pos){
                    ans += ind-pos;
                    pos = ind;
                } else {
                    ans += ind;
                    ans += 6 - pos;
                    pos = ind;
                }
            }

            System.out.println(ans);

        } catch (IOException e){
            System.out.println("There was an IO exception, the input file likely doesn't exist.");
            System.out.println(e.getMessage());
        }
    }
}