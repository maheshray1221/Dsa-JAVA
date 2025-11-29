import java.util.*;
public class Greedy {
    public static void main(String[] args) {
        int n=4 , m = 6;
        Integer costver []= {2, 1, 3, 1, 4};    
        Integer costhor [] = {4,1,2};
        Arrays.sort(costver,Collections.reverseOrder());
        Arrays.sort(costhor,Collections.reverseOrder());
        int v = 0, h = 0;
        int vp = 1, hp = 1;
        int cost = 0;
        while(h < costhor.length && v < costver.length){
            if (costver[v]<=costhor[h]) {
                cost += (costhor[h]*vp);
                hp++;
                h++; 
            }else{
                cost += (costver[v]*hp);
                vp++;
                v++; 
            }
        } 
        while ( h < costhor.length) {
            cost += (costhor[h]*vp);
            hp++;
            h++; 
        }
        while (v < costver.length) {
            cost += (costver[v]*hp);
            vp++;
            v++; 
        }
        System.out.println(cost);
    }
}
    /*static class Job{
        int deadline ;
        int profit;
        int id;
        Job(int i,int d, int p){
             id = i;
             deadline = d;
             profit = p;
        }
    }
    public static void main(String[] args) {
        int jobInfo[][] = {{4,20},{1,10},{1,40},{1,30}};
        ArrayList<Job>jobs = new ArrayList<>();
        for(int i=0; i<jobInfo.length; i++){
            jobs.add(new Job(i,jobInfo[i][0],jobInfo[i][1]));
        }//decsending order -> lambda opration
        Collections.sort(jobs,(obj1,obj2) -> obj2.profit-obj1.profit);
        ArrayList<Integer>seq = new ArrayList<>();
        int Time = 0;
        for(int i=0; i<jobs.size(); i++){
            Job curr = jobs.get(i);
            if(curr.deadline>Time){
                seq.add(curr.id);
                Time++;
            }
        }
        System.out.println("max jobs = "+ seq.size());
        for(int i=0; i<seq.size(); i++){
            System.out.print(seq.get(i)+" ");
        }
        System.out.println();
    }
}
     /*public static void main(String arg[]){
        Integer curency[] = {1,10,20,50,100,500,2000};
        int countofCurency = 0;
        int Amount = 999;
        Arrays.sort(curency, Comparator.reverseOrder()) ;
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0; i<curency.length; i++){
            if(curency[i]<=Amount){
                while (curency[i]<=Amount) {
                    countofCurency++;
                    ans.add(curency[i]);
                    Amount -= curency[i];
                }
            }
        }
        System.out.println("count = "+countofCurency);
        for(int i=0; i<ans.size(); i++){
            System.out.print(ans.get(i)+" ");
        }
        System.out.println();
     }
}
    /*public static void main(String[] args) {
        int pairs[][] = {{5,24},{39,60},{5,28},{27,40},{50,90}};
        Arrays.sort(pairs,Comparator.comparing(o->o[1]));
        int chinLen = 1;
        int chainend = pairs[0][1];
        for(int i=1; i<pairs.length; i++){
            if(pairs[i][0]>chainend){
              chinLen++;
              chainend = pairs[i][1];
            }
        }
        System.out.println("max chin length = "+ chinLen);
    }

    // public static void main(String[] args) {
    //     int A []={4, 1, 8, 7};
    //     int B [] = {2, 3, 6, 5};
    //     Arrays.sort(A);
    //     Arrays.sort(B);
    //     int minDiff = 0;
    //     for(int i=0; i<A.length; i++){
    //         minDiff += Math.abs(A[i]-B[i]);
    //     } 
    //     System.out.println("minimum absulate value = "+ minDiff);
    //}
}
  /*   public static void main(String arg[]){
        int val [] = {60, 100, 120};
        int weight []={10, 20, 30};
        int w = 50;
        double ratio [][] = new double [val.length][2];
        // 0 col = indx , 1 col = ratio
        
        for(int i=0; i<ratio.length; i++){
            ratio[i][0] = i;
            ratio[i][1] = val[i]/(double)weight[i];
        }    
        // ascending order sort
        Arrays.sort(ratio,Comparator.comparingDouble(o->o[1]));
        int capacity = w;
        int finalVal = 0;
        for(int i=ratio.length-1; i>=0; i--){
            int indx = (int)ratio[i][0];
            if(capacity>=weight[indx]){
                finalVal += val[indx];
                capacity -= weight[indx];
            }else{
                 finalVal += ratio[i][1]*capacity; // fractional value
                 capacity = 0;
                 break;
            }
        }
        System.out.println("finalVal = "+finalVal);
    }*/
   /*  public static void main(String[] args) {
        int start[] = {1, 3, 0, 5, 8, 5};
        int end [] = {2, 4, 6, 7, 9, 9};
        // sorting
        int activity[][] = new int [start.length][3];
        for(int i=0; i<activity.length; i++){
            activity[i][0] = i;
            activity[i][1] = start[i];
            activity[i][2] = end[i];
        }
        Arrays.sort(activity,Comparator.comparingDouble(o->o[2]));
        ArrayList<Integer> ans = new ArrayList<>();
      // first activity
       int maxAct = 1;
        ans.add(activity[0][0]);
        int lastEnd = activity[0][2];
        // loop 1 to n
        for(int i = 1; i<end.length; i++){
            if(activity[i][1]>=lastEnd){
               maxAct++;
               ans.add(activity[i][0]);
               lastEnd = activity[i][2];
            }
        }
        System.out.println("max Activity = "+maxAct);
        for(int i=0; i<ans.size(); i++){
            System.out.print("A"+ans.get(i)+" ");
        }
        System.out.println();
    }*/

