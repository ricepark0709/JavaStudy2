import java.io.*;
import java.util.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static Map<Integer, Integer> map = new HashMap<>();
    static boolean[] count = new boolean[10];

    static int num;

    public static void main(String[] args) throws IOException {
        setMap();
        game();
    }

    public static void setMap() {
        for (int i = 0; i < 3; i++) {
            while (true) {
                num = (int) (Math.random() * 9);
                if (!count[num]) {
                    count[num] = true;
                    break;
                }
            }
            map.put(i, num);
        }
    }

    public static void game() throws IOException {
        while (true) {
            int ball = 0, strike = 0, out = 3;
            int num = Integer.parseInt(br.readLine());
            int one = num / 100;
            int two = (num - one * 100) / 10;
            int three = (num - one * 100 - two * 10);

            if (map.containsValue(one) && map.get(0) != one) {
                out--;
                ball++;
            }
            if (map.containsValue(two) && map.get(1) != two) {
                out--;
                ball++;
            }
            if (map.containsValue(three) && map.get(2) != three) {
                out--;
                ball++;
            }
            if (map.containsValue(one) && map.get(0) == one) {
                out--;
                strike++;
            }
            if (map.containsValue(two) && map.get(1) == two) {
                out--;
                strike++;
            }
            if (map.containsValue(three) && map.get(2) == three) {
                out--;
                strike++;
            }

            if (strike == 3) {
                System.out.println("정답");
                break;
            }

            System.out.println(ball + "B " + strike + "S " + out + "O ");
        }
    }
}