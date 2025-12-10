package naiveString;
import java.util.*;

public class naive {

    static void count(String s, String p) {
        ArrayList<Integer> found = new ArrayList<Integer>();


        if (p.length() == 0 || p.length() > s.length()) {
            return;
        }


        for (int i = 0; i <= s.length() - p.length(); i++) {
            boolean match = true;
            for (int j = 0; j < p.length(); j++) {
                if (s.charAt(i + j) != p.charAt(j)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                found.add(i);
            }
        }

        for (int i = 0; i < found.size(); i++) {
            System.out.println( "Found match at index " + found.get(i));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String p = sc.next();
        count(s, p);
    }
}