import java.util.ArrayList;
import java.util.Comparator;
import java.util.Arrays;

/*  You are given n activities with their start and end times. 
    Select the maximum number of activities that can be performed by a single person, 
    assuming that a person can only work on a single activity at a time. 
    Activities are sorted according to end time.  */

public class ActivitySelection {    

    public static void main(String[] args) {
        int start[] = {1, 3, 0, 5, 8, 5};
        int end [] = {2, 4, 6, 7, 9, 9};



        //sorting
        int activities[][] = new int[start.length][3];      //  if end is not sorted
        for (int i = 0; i < start.length; i++) {
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }
        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));



        int maxAct = 0;             // store maximum activity
        ArrayList<Integer> ans = new ArrayList<>();         // store activity's index  like A0, A1, A3
        
        ans.add(activities[0][0]);
        maxAct=1;
        int lastEnd = activities[0][2];

        for (int i = 1; i < end.length; i++) {
            if(activities[i][1] > lastEnd) {
                maxAct++;
                ans.add(activities[i][0]);
                lastEnd = activities[i][2];
            }
        }

        System.out.println("Maximum Activity = " + maxAct);
        for (int i = 0; i < ans.size(); i++) {
            System.out.print("A" + ans.get(i) + " ");
        }
    }
}
