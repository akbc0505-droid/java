import java.util.*;

public class shortestpath {
    public static void shortestdistance(String str)
    {
        int x = 0, y = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'W') {
                x--;
            }
            else if (ch == 'E') {
                x++;
            }
            else if (ch == 'S') {
                y--;
            }
            else{
                y++;
            }
        }
        double square = (x*x)+(y*y);
        System.out.println("Shortest distance "+ (float)Math.sqrt(square));
    }
    public static void main(String[] args) {
        String str = "SWENNSWEEE";
        // System.out.println(str.charAt(0));
        shortestdistance(str);
    }
}
