import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Day2Part2 {
    public static void main(String[] args) {
            try {
                BufferedReader myReader = new BufferedReader(new FileReader(Path.of("Day2\\Part2\\src\\Input.txt").toString()));

                String program = "";
                while (myReader.ready()) {
                    program = myReader.readLine();
                }

                HashMap<Character, Integer> waypoints = new HashMap<>();

                for (char c : program.toCharArray()) {
                    waypoints.put(c, waypoints.getOrDefault(c, 0) + 1);
                }

                int ans = 0;
                if (waypoints.containsKey('r')) {
                    ans += 6 * waypoints.get('r');
                }

                if (waypoints.containsKey('v')) {
                    ans += 5;
                    ans += (waypoints.get('v') - 1) * 6;
                }

                if (waypoints.containsKey('b')) {
                    if (waypoints.containsKey('v')) {
                        ans += 5;
                    } else {
                        ans += 4;
                    }
                    ans += (waypoints.get('b') - 1) * 6;
                }

                if (waypoints.containsKey('g')) {
                    if (waypoints.containsKey('b')) {
                        ans += 5;
                    } else if (waypoints.containsKey('v')) {
                        ans += 4;
                    } else {
                        ans += 3;
                    }
                    ans += (waypoints.get('g') - 1) * 6;
                }

                if (waypoints.containsKey('y')) {
                    if (waypoints.containsKey('g')) {
                        ans += 5;
                    } else if (waypoints.containsKey('b')) {
                        ans += 4;
                    } else if (waypoints.containsKey('v')) {
                        ans += 3;
                    } else {
                        ans += 2;
                    }
                    ans += (waypoints.get('y') - 1) * 6;
                }

                if (waypoints.containsKey('o')) {
                    if (waypoints.containsKey('y')) {
                        ans += 5;
                    } else if (waypoints.containsKey('g')) {
                        ans += 4;
                    } else if (waypoints.containsKey('b')) {
                        ans += 3;
                    } else if (waypoints.containsKey('v')) {
                        ans += 2;
                    } else {
                        ans++;
                    }
                    ans += (waypoints.get('o') - 1) * 6;
                }

                System.out.println(ans);

            } catch (IOException e) {
                System.out.println("There was an IO exception, the input file likely doesn't exist.");
                System.out.println(e.getMessage());
            }
    }
}