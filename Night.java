import java.util.*;

public class Night {
    // --------------> binary to ddecemal
    public static void binToDec(int binNum) {
        int pow = 0;
        int myNum = binNum;
        int decNum = 0;
        while (binNum > 0) {
            int lastD = binNum % 10;
            decNum = decNum + (lastD * (int) Math.pow(2, pow));
            pow++;
            binNum = binNum / 10;
        }
        System.out.println("binary to decimal ->\n" + myNum + " = " + decNum);
    }

    // --------------> decimal to binary
    public static void decTobin(int decNum) {
        int pow = 0;
        int myNum = decNum;
        int binNum = 0;
        while (decNum > 0) {
            int rem = decNum % 2;
            binNum = binNum + (rem * (int) Math.pow(10, pow));
            pow++;
            decNum = decNum / 2;
        }
        System.out.println("decemal to binary -\n" + myNum + " = " + binNum);
    }

    // -------------> Linear search O(n)
    public static int LinearSearch(int num[], int key) {
        for (int i = 0; i < num.length; i++) {
            if (num[i] == key) {
                return i;
            }
        }
        return -1;
    }

    // ---------------> Binary Search O(logn)
    public static int BinarySearch(int num[], int key) {
        int start = 0;
        int end = num.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (num[mid] == key) {
                return mid;
            }
            if (num[mid] < key) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }

    // reverse Array
    public static void reverse(int num[]) {
        int first = 0;
        int last = num.length - 1;
        while (first < last) {
            int temp = num[first];
            num[first] = num[last];
            num[last] = temp;
            first++;
            last--;
        }
    }

    // pairs
    public static void pair(int num[]) {
        int tp = 0;
        for (int i = 0; i < num.length; i++) {
            int curr = num[i];
            for (int j = i + 1; j < num.length; j++) {
                System.out.print("(" + curr + "," + num[j] + ")");
                tp++;
            }
            System.out.println();
        }
        System.out.println("total pair  = " + tp);
    }

    // sub array
    public static void subArray(int num[]) {
        int tp = 0;
        for (int i = 0; i < num.length; i++) {
            int start = i;
            for (int j = i; j < num.length; j++) {
                int end = j;
                for (int k = start; k <= end; k++) {
                    System.out.print(num[k] + " ");
                    tp++;
                }
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("total sbArray = " + tp);
    }

    // Max SubArray Sum (Brute force)
    public static void MaxSubArraySum(int num[]) {
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        for (int i = 0; i < num.length; i++) {
            int start = i;
            for (int j = i; j < num.length; j++) {
                int end = j;
                currSum = 0;
                for (int k = start; k <= end; k++) {
                    currSum += num[k];
                }
                System.out.println(currSum);
                if (maxSum < currSum) {
                    maxSum = currSum;
                }
            }
        }
        System.out.println("Max Sub Array Sum = " + maxSum);
    }

    public static void PrefixSum(int num[]) {
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        int prefix[] = new int[num.length];
        prefix[0] = num[0];
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + num[i];
        }
        for (int i = 0; i < num.length; i++) {
            int start = i;
            for (int j = i; j < num.length; j++) {
                int end = j;
                currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];
            }
            if (maxSum < currSum) {
                maxSum = currSum;
            }
        }
        System.out.println("Max Sub Array Sum = " + maxSum);
    }

    // kadance algorithm
    public static void Kadance(int num[]) {
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        for (int i = 0; i < num.length; i++) {

            currSum += num[i];
            if (currSum < 0) {
                currSum = 0;
            }
            maxSum = Math.max(maxSum, currSum);
        }
        System.out.println("maxSum = " + maxSum);

    }

    // traping rain Water
    public static int TrapedRainWater(int height[]) {
        // traped water = water level - height * width
        int n = height.length;
        // left max boundry
        int leftMax[] = new int[n];
        leftMax[0] = height[0];

        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(height[i], leftMax[i - 1]);
        }
        // Right max
        int rightMax[] = new int[n];
        rightMax[n - 1] = height[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(height[i], rightMax[i + 1]);
        }
        int trapedWater = 0;
        for (int i = 0; i < n; i++) {
            int waterLevel = Math.min(leftMax[i], rightMax[i]);

            trapedWater += waterLevel - height[i];
        }
        return trapedWater;
    }

    // buy and Sell stocks
    public static int stocks(int sellPrice[]) {
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int i = 0; i < sellPrice.length; i++) {
            if (buyPrice < sellPrice[i]) {
                int profit = sellPrice[i] - buyPrice;
                maxProfit = Math.max(maxProfit, profit);
            } else {
                buyPrice = sellPrice[i];
            }
        }
        return maxProfit;
    }

    // ----------------Questions
    public static boolean Twice(int num[]) {

        for (int i = 0; i < num.length - 1; i++) {
            for (int j = i + 1; j < num.length; j++) {
                if (num[i] == num[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    // profit
    public static int MaxProfit(int price[]) {
        int maxProfit = 0;
        int buyPrice = Integer.MAX_VALUE;
        for (int i = 0; i < price.length; i++) {
            if (buyPrice < price[i]) {
                // profit
                int profit = price[i] - buyPrice;
                maxProfit = Math.max(maxProfit, profit);
            } else {
                buyPrice = price[i];
            }
        }
        return maxProfit;
    }

    public static int trapedRainWater(int height[]) {
        // tarped water = water level - height
        int n = height.length;
        int trapedWater = 0;
        // left max Boundry
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(height[i], leftMax[i - 1]);
        }

        // rigth max boundry
        int rightMax[] = new int[n];
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(height[i], rightMax[i + 1]);
        }
        // water level = (leftmax, rightmax)min
        for (int i = 0; i < n; i++) {
            int waterLevel = Math.min(leftMax[i], rightMax[i]);

            trapedWater += waterLevel - height[i];
        }
        return trapedWater;
    }

    public static void Treplet(int num[]) {

        for (int i = 0; i < num.length; i++) {
            for (int j = i; j < num.length; j++) {
                for (int k = j; k < num.length; k++) {
                    if (num[i] + num[j] + num[k] == 0) {

                    }
                }
            }
        }

    }

    // ---------------->>>>> Sorting <<<<<---------------------
    // Bouble Sort
    public static void BoubleSort(int num[]) {
        int sort = 0;
        for (int i = 0; i < num.length - 1; i++) {
            for (int j = 0; j < num.length - 1 - i; j++) {
                if (num[j] < num[j + 1]) {
                    int temp = num[j];
                    num[j] = num[j + 1];
                    num[j + 1] = temp;
                    sort++;
                }
            }
        }
        System.out.println("sorting round = " + sort);
    }

    public static void SelectionSort(int num[]) {
        int sort = 0;
        for (int i = 0; i < num.length - 1; i++) {
            int smallest = i;
            for (int j = i + 1; j < num.length; j++) {
                if (num[smallest] > num[j]) {
                    smallest = j;
                }
            }
            int temp = num[smallest];
            num[smallest] = num[i];
            num[i] = temp;
            sort++;
        }
        System.out.println("sorting round = " + sort);
    }

    // insertion sort
    public static void IntertionSort(int num[]) {

        for (int i = 1; i < num.length; i++) {
            int curr = num[i];
            int prev = i - 1;
            while (prev >= 0 && num[prev] > curr) {
                num[prev + 1] = num[prev];
                prev--;
            }
            // intertion
            num[prev + 1] = curr;
        }

    }

    public static void Counting(int num[]) {
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < num.length; i++) {
            largest = Math.max(largest, num[i]);
        }
        int count[] = new int[largest + 1];
        for (int i = 0; i < num.length; i++) {
            count[num[i]]++;
        }
        // sorting
        int j = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i] > 0) {
                num[j] = i;
                j++;
                count[i]--;
            }
        }
    }

    public static void bouble(int num[]) {
        for (int i = 0; i < num.length - 1; i++) {
            for (int j = 0; j < num.length - 1 - i; j++) {
                if (num[j] > num[j + 1]) {
                    int temp = num[j];
                    num[j] = num[j + 1];
                    num[j + 1] = temp;
                }
            }
        }
    }

    public static void selection(int num[]) {
        int smallest = 0;
        for (int i = 0; i < num.length - 1; i++) {
            smallest = i;
            for (int j = i + 1; j < num.length; j++) {
                if (num[smallest] > num[j]) {
                    smallest = j;
                }
            }
            int temp = num[smallest];
            num[smallest] = num[i];
            num[i] = temp;
        }
    }

    public static void main(String[] args) {
        // int start[] = { 1, 3, 0, 5, 8, 5 };
        // int end[] = { 2, 4, 6, 7, 9, 9 };
        // int activity[][] = new int [start.length][3];
        // for(int i=0; i<activity.length; i++ ){
        //     activity[i][0] = i;
        //     activity[i][1] = start[i];
        //     activity[i][2] = end[i];

        // }
        // Arrays.sort(activity,Comparator.comparingDouble(o->o[2]));
        // ArrayList<Integer>ans = new ArrayList<>();
        // int maxAct = 1;
        // ans.add(activity[0][0] );
        // int lastEnd = activity[0][2];
        // for(int i=1; i<end.length; i++){
        //     if (activity[i][1]>=lastEnd) {
        //         maxAct++;
        //         ans.add(activity[i][0]);
        //         lastEnd = activity[i][2];
        //     }
        // }
        // System.out.println("max activity = "+maxAct);
        // for (int i = 0; i < ans.size(); i++) {
        //     System.out.print(ans.get(i)+" ");
        // }
        // System.out.println();
        //------------------------------------------------------------------
        // w = 50
        // value = 60 100 120
        //weight = 10 20 30
        // int value []={60, 100, 120};
        // int weight [] = {10, 20, 30};
        // int w = 50;
        // double ratio[][] = new double [value.length][2];
        // for(int i=0; i<value.length; i++){
        //     ratio[i][0] = i;
        //     ratio[i][1] = value[i]/(double)weight[i];
        // } 
        // Arrays.sort(ratio,Comparator.comparingDouble(o->o[1]));
        // ArrayList<Integer>List = new ArrayList<>();
        // int capacity = w;
        // int finalVal = 0;
        // for(int i=ratio.length-1; i>=0; i--){
        //     int indx = (int)ratio[i][0];
        //     if (capacity >= weight[indx]) {
        //         finalVal += value[indx];
        //         capacity -= weight[indx];
        //     }else{
        //         finalVal += (ratio[i][1]*capacity);
        //         capacity = 0;
        //         break;
        //     }
        // }
        // System.out.println("max value = "+finalVal);
        // ---------------------------------------------------------------
        // int A [] = {4, 1, 8, 7};
        // int B [] = {2, 3, 6, 5};
        // Arrays.sort(A);
        // Arrays.sort(B);
        // int minDiff = 0;
        // for(int i=0; i<A.length; i++){
        //     minDiff += Math.abs(A[i]-B[i]);
        // }
        // System.out.println("Minimum Diffrence = "+minDiff);
        // ---------------------------------------------------------------
        int pair[][] = {{5,24},{39,60},{5,28},{27,40},{50,90}};
        Arrays.sort(pair,Comparator.comparingDouble(o->o[1]));
            int lastEnd = pair[0][1] ;
            int chinLength = 1;
            for(int i=1; i<pair.length; i++){
               if(pair[i][0]>lastEnd){
                 chinLength++;
                 lastEnd = pair[i][1];
               }
             }
             System.out.println("chin length = "+chinLength);
    }
}