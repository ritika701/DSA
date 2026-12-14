import java.util.*;
public class TC{
    //--------------------------------8 nov, 21----------------------------------------------------------------------------
    //only theoritcal concepts

    //--------------------------------9 nov, 21----------------------------------------------------------------------------
    /////////Bubble Sort
    public static void bubbleSort(int[] arr) {
        //write your code here
        for(int itr = 1; itr <= arr.length - 1; itr++){
            for(int j = 0; j <= arr.length - 1 - itr; j++){
                if(isSmaller(arr, j + 1, j) == true){
                    swap(arr, j + 1, j);
                }
            }
        }
    }

    // used for swapping ith and jth elements of array
    public static void swap(int[] arr, int i, int j) {
        // System.out.println("Swapping " + arr[i] + " and " + arr[j]);
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // return true if ith element is smaller than jth element
    public static boolean isSmaller(int[] arr, int i, int j) {
        // System.out.println("Comparing " + arr[i] + " and " + arr[j]);
        if (arr[i] < arr[j]) {
            return true;
        } else {
            return false;
        }
    }

    /////////Selection Sort
    public static void selectionSort(int[] arr) {
        for(int str = 0; str <= arr.length - 2; str++){
            int minidx = str;

            for(int j = str + 1; j <= arr.length - 1; j++){
                if(isSmaller(arr, j, minidx) == true){
                    minidx = j;
                }
            }
            swap(arr, str, minidx);
        }
    }

    /////////print
    public static void print(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    //--------------------------------10 nov, 21----------------------------------------------------------------------------
    /////////Calculate Polynomial
    public static void calculatePolynomial(int x,int n){
        int c = n;
        int pox = x;
        int ans = 0;
        while(c >= 1){
            int term = c * pox;
            ans += term;
            c--;
            pox = pox * x;
        }

        System.out.println(ans);
    }

    /////////Highest Freq Char
    public static void hfc(String str){
        int[] farr = new int[26]; // 0 pe a ki freq, 1 pe b ki freq
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            int idx = ch - 'a';
            farr[idx]++;
        }

        int maxIdx = 0;
        for(int i = 1; i < farr.length; i++){
            if(farr[i] > farr[maxIdx]){
                maxIdx = i;
            }
        }

        char mfc = (char)(maxIdx + 'a');
        // System.out.println(maxIdx + 'a');
        System.out.println(mfc);
    }

    /////////Insertion Sort
    public static void insertionSort(int[] arr){
        for(int i = 1; i <= arr.length - 1; i++){
            for(int j = i - 1; j >= 0; j--){
                if(arr[j] > arr[j + 1]){
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                } else {
                    break;
                }
            }
        }

        for(int val: arr){
            System.out.print(val + " ");
        }
        System.out.println(".");
    }

    //--------------------------------11 nov, 21----------------------------------------------------------------------------
    /////////Sieve Of Eratosthenes
    public static void soe(int n){
        boolean[] arr = new boolean[n + 1];

        for(int i = 2; i * i < arr.length; i++){
            if(arr[i] == false){
                for(int ja = i; i * ja < arr.length; ja++){
                    arr[i * ja] = true;
                }
            }
        }

        for(int i = 2; i < arr.length; i++){
            if(arr[i] == false){
                System.out.println(i);
            }
        }
    }

    /////////Merge Two Sorted Arrays
    public static int[] mergeTwoSortedArrays(int[] a, int[] b){
        int[] ans = new int[a.length + b.length];
        int i = 0;
        int j = 0;
        int k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                ans[k] = a[i];
                i++;
                k++;
            } else {
                ans[k] = b[j];
                j++;
                k++;
            }
        }

        if (i == a.length) {
            while (j < b.length) {
                ans[k] = b[j];
                j++;
                k++;
            }
        } else if (j == b.length) {
            while (i < a.length) {
                ans[k] = a[i];
                i++;
                k++;
            }
        }

        return ans;
    }

    //--------------------------------12 nov, 21----------------------------------------------------------------------------
    /////////Check Duplicate
    public static void checkDuplicate(int[] arr){
        Arrays.sort(arr); // nlogn
       
        int dup = -1;
        for(int i = 0; i <= arr.length - 2; i++){ // n
            if(arr[i] == arr[i + 1]){
                dup = arr[i];
                break;
            }
        }

        System.out.println(dup);
    }

    /////////Target Sum Pair
    public static void tsp(int[] arr, int tar){
        // sort
        Arrays.sort(arr); //nlogn

        // meet in the middle
        int left = 0;
        int right = arr.length - 1;
        while(left < right){ // n
            if(arr[left] + arr[right] > tar){
                right--;
            } else if(arr[left] + arr[right] < tar){
                left++;
            } else {
                System.out.println(arr[left] + " " + arr[right]);
                left++;
                right--;
            }
        }
    }

    /////////Target Sum Pair With BS
    public static void tsp_bs(int[] arr, int tar){
        // sort
        Arrays.sort(arr); //nlogn

        // binary search the compliment
        for(int i = 0; i < arr.length; i++){
            int theOtherNumber = tar - arr[i];

            // binary search the new Target
            int left = i + 1;
            int right = arr.length - 1;
            while(left <= right){
                int mid = (left + right) / 2;
                if(theOtherNumber < arr[mid]){
                    right = mid - 1;
                } else if (theOtherNumber > arr[mid]){
                    left = mid + 1;
                } else {
                    System.out.println(arr[i] + " " + arr[mid]);
                    break;
                }
            }
        }
    }

    /////////Target Sum Pair With BS method 2 (by me)
    public static void tsp_bs2(int[] arr, int tar){
        // sort
        Arrays.sort(arr); //nlogn

        for(int i = 0; i < arr.length; i++){
            int theOtherNumber = tar - arr[i];
            int left = 0;
            int right = arr.length - 1;
            while(left <= right){
                int mid = (left + right) / 2;
                if(theOtherNumber < arr[mid]){
                    right = mid - 1;
                } else if (theOtherNumber > arr[mid]){
                    left = mid + 1;
                } else {
                    if(tar - arr[i] > arr[i]){
                       System.out.println(arr[i] + " " + arr[mid]);
                    }
                    break;
                }
            }
        }
    }

    /////////Target Sum Triplet
    public static void tst(int[] arr, int tar){
        // sort = nlogn
        Arrays.sort(arr);

        for(int i = 0; i < arr.length; i++){
            int ntar = tar - arr[i];
            
            int j = i + 1;
            int k = arr.length - 1;
            while(j < k){
                if(arr[j] + arr[k] > ntar){
                    k--;
                } else if(arr[j] + arr[k] < ntar){
                    j++;
                } else {
                    System.out.println(arr[i] + " " + arr[j] + " " + arr[k]);
                    j++;
                    k--;
                }
            }
        }
    }

    /////////Merge Sort
    public static int[] mergeSort(int[] arr, int lo, int hi){
        if(lo == hi){
            int[] ba = new int[1];
            ba[0] = arr[lo];
            return ba;
        }

        int mid = (lo + hi) / 2;
        int[] fsh = mergeSort(arr, lo, mid);
        int[] ssh = mergeSort(arr, mid + 1, hi);
        int[] fsa = merge2sortedarrays(fsh, ssh);
        return fsa;
    }

    public static int[] merge2sortedarrays(int[] a, int[] b) {
       int[] ans = new int[a.length + b.length];
       int i = 0;
       int j = 0;
       int k = 0;
       while(i < a.length && j < b.length){
           if(a[i] <= b[j]){
               ans[k] = a[i];
               i++;
               k++;
           } else {
               ans[k] = b[j];
               j++;
               k++;
           }
       }

       if(i == a.length){
           while(j < b.length){
              ans[k] = b[j];
               j++;
               k++; 
           }
       } else {
           while(i < a.length){
              ans[k] = a[i];
              i++;
              k++;
           }
       }

       return ans;
    }

    //--------------------------------17 nov, 21----------------------------------------------------------------------------
    /////////Sort 01
    public static int[] sort01(int[] arr){
        int i = 0;
        int j = 0;
        while(i < arr.length){
            if(arr[i] == 1){
                i++;
            } else {
                swap(arr, i, j);
                i++;
                j++;
            }
        }

        return arr;
    }

    /////////Move all 0's to end, preserving relative order of non-zeroes
    public static int[] moveZeroesToEnd(int[] arr){
        int i = 0;
        int j = 0;
        while(i < arr.length){
            if(arr[i] == 0){
                i++;
            } else {
                swap(arr, i, j);
                i++;
                j++;
            }
        }

        return arr;
    }

    /////////Move all 0's to front, preserving relative order of non-zeroes
    public static int[] moveZeroesToFront(int[] arr){
        int i = arr.length-1;
        int j = arr.length-1;
        while(i >= 0){
            if(arr[i] == 0){
                i--;
            } else {
                swap(arr, i, j);
                i--;
                j--;
            }
        }
            
        return arr;
    }

    //--------------------------------18 nov, 21----------------------------------------------------------------------------
    /////////Partition An array
    public static int[] partition(int[] arr, int pivot){
        int i = 0;
        int j = 0;
        while(i < arr.length){
            if(arr[i] > pivot){
                i++;
            } else {
                swap(arr, i, j);
                i++;
                j++;
            }
        }

        return arr;
    }

    /////////Sort 012
    public static int[] sort012(int[] arr){
        int i = 0;
        int j = 0;
        int k = arr.length - 1;
        
        // 0 to j - 1 => is all 0's
        // j to i - 1 => is all 1's
        // i to k => unknowns
        // k + 1 to end => is all 2's
        while(i <= k){
            if(arr[i] == 1){
                i++;
            } else if(arr[i] == 2){
                swap(arr, i, k);
                k--;
            } else {
                // i.e it is 0
                swap(arr, i, j);
                i++;
                j++;
            }
        }
        return arr;
    }

    /////////Sort low high
    public static int[] sortLowHigh(int[] arr, int lo, int hi){
        int i = 0;
        int j = 0;
        int k = arr.length - 1;
        
        while(i <= k){
            if(arr[i] >= lo && arr[i] <= hi){
                i++;
            } else if(arr[i] > hi){
                swap(arr, i, k);
                k--;
            } else {
                swap(arr, i, j);
                i++;
                j++;
            }
        }
        return arr;
    }

    /////////Quick Select
    public static int quickSelect(int[] arr, int lo, int hi, int k) {
        int pivot = arr[hi];
        int pidx = partition2(arr, pivot, lo, hi);
        if(k == pidx){
            return pivot;
        } else if(k > pidx){
            return quickSelect(arr, pidx + 1, hi, k);
        } else {
            return quickSelect(arr, lo, pidx - 1, k);
        }
    }

    public static int partition2(int[] arr, int pivot, int lo, int hi) {
        // System.out.println("pivot -> " + pivot);
        int i = lo, j = lo;
        while (i <= hi) {
            if (arr[i] <= pivot) {
                swap(arr, i, j);
                i++;
                j++;
            } else {
                i++;
            }
        }
        // System.out.println("pivot index -> " + (j - 1));
        return (j - 1);
        // j is first among (larger than pivot) numbers
        // pivot lives at j - 1, and it is at it's correct sorted postion
    }

    //--------------------------------20 nov, 21----------------------------------------------------------------------------
    /////////Count Sort
    public static void countSort(int[] arr, int min, int max) {
        // creating the frequency array and the answer array
        int range = max - min + 1;
        int[] farr = new int[range];
        int[] ans = new int[arr.length];

        // collecting the frequencies
        for(int i = 0; i < arr.length; i++){
            int val = arr[i];
            farr[val - min]++;
        } 

        // convert the freq to psa
        for(int i = 1; i < farr.length; i++){
            farr[i] += farr[i - 1];
        }

        // fill the ans
        for(int i = arr.length - 1; i >= 0; i--){
            int val = arr[i];
            int pos = farr[val - min];
            ans[pos - 1] = val;
            farr[val - min]--;
        }

        // fill the original array
        for(int i = 0; i < ans.length; i++){
            arr[i] = ans[i];
        }
    }

    //--------------------------------21 nov, 21----------------------------------------------------------------------------
    /////////Radix Sort
    public static void radixSort(int[] arr) {
        int max = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        } 

        int place = 1;
        while(max / place > 0){ //loop will run till the number of digits in a biggest (max) number. 4376 / 10000 = 0 -> loop will not run. Will run till thousands place
            countSort2(arr, place);
            place = place * 10;
        }
    }

    public static void countSort2(int[] arr, int exp) {
        // creating the frequency array and the answer array
        int[] farr = new int[10];
        int[] ans = new int[arr.length];

        // collecting the frequencies
        for(int i = 0; i < arr.length; i++){
            int val = arr[i] / exp % 10; //extract the digit of the required place (exp is 1 -> ones place, exp is 10 -> tens place etc)
            farr[val]++;
        } 

        // convert the freq to psa
        for(int i = 1; i < farr.length; i++){
            farr[i] += farr[i - 1];
        }

        // fill the ans
        for(int i = arr.length - 1; i >= 0; i--){
            int val = arr[i] / exp % 10;
            int pos = farr[val];
            ans[pos - 1] = arr[i];
            farr[val]--;
        }

        // fill the original array
        for(int i = 0; i < ans.length; i++){
            arr[i] = ans[i];
        }

        System.out.print("After sorting on " + exp + " place -> ");
        print(arr);
    }

    /////////Sort Dates
    public static void sortDates(String[] arr) {
        // dates
        countSort3(arr, 1000000, 100, 32); // 0 to 31 indexes in farr
        // month
        countSort3(arr, 10000, 100, 13); // 0 to 12 indexes in farr
        // year
        countSort3(arr, 1, 10000, 2501); // 0 to 2500 indexes in farr
    }

    public static void countSort3(String[] arr,int div, int mod, int range) {
        int[] farr = new int[range];
        String[] ans = new String[arr.length];

        // collecting the frequencies
        for(int i = 0; i < arr.length; i++){
            int val = Integer.parseInt(arr[i]) / div % mod;
            farr[val]++;
        } 

        // convert the freq to psa
        for(int i = 1; i < farr.length; i++){
            farr[i] += farr[i - 1];
        }

        // fill the ans
        for(int i = arr.length - 1; i >= 0; i--){
            int val = Integer.parseInt(arr[i]) / div % mod;
            int pos = farr[val];
            ans[pos - 1] = arr[i];
            farr[val]--;
        }

        // fill the original array
        for(int i = 0; i < ans.length; i++){
            arr[i] = ans[i];
        }
    }

    /////////Quick Sort
    public static void quickSort(int[] arr, int lo, int hi) {
        if(lo > hi){
            return;
        }
        
        int pivot = arr[hi];
        int pidx = partition3(arr, pivot, lo, hi);
        quickSort(arr, lo, pidx - 1); // sort the smaller elements
        quickSort(arr, pidx + 1, hi); // sort the larger elements
    }

    // pivot reaches its correct spot
    // j is at the first larger number
    // j - 1 is where the pivot is
    public static int partition3(int[] arr, int pivot, int lo, int hi) {
        // System.out.println("pivot -> " + pivot);
        int i = lo, j = lo;
        while (i <= hi) {
            if (arr[i] <= pivot) {
                swap(arr, i, j);
                i++;
                j++;
            } else {
                i++;
            }
        }
        // System.out.println("pivot index -> " + (j - 1));
        return (j - 1);
    }
    
    public static void main(String[] args){
        // int[] arr = {20,90,30,40,10};

        // print(arr);
        // bubbleSort(arr);
        // selectionSort(arr);
        // print(arr);
        // calculatePolynomial(10,3);
        // hfc("aabbaacccfbbbgbbbh");
        // insertionSort(arr);
        // soe(30);
        // System.out.println(Arrays.toString(mergeTwoSortedArrays(new int[]{10,20,30,40,50}, new int[]{11,15,22,28,44,66,88})));
        // checkDuplicate(new int[]{10,20,5,44,88,5,3});
        // tsp(new int[]{20,22,18,19,25,4,5,7}, 25);
        // tsp_bs(new int[]{20,22,18,19,25,4,5,7}, 25);
        // tsp_bs2(new int[]{20,22,18,19,25,4,5,7}, 25);
        // tst(new int[]{1, 9, 6, 4, 8, 3, 12, 14, 24, 10, 15}, 25);
        // System.out.println(Arrays.toString(mergeSort(new int[]{5, 4, 9, 3, 1, 8, 2, 7}, 0, (new int[]{5, 4, 9, 3, 1, 8, 2, 7}).length - 1)));
        // System.out.println(Arrays.toString(sort01(new int[]{0,1,1,0,1,0,1,1,0,1,1})));
        // System.out.println(Arrays.toString(moveZeroesToEnd(new int[]{9,5,0,4,8,2,0,3,0,6})));
        // System.out.println(Arrays.toString(moveZeroesToFront(new int[]{0,9,5,0,6,1,0,4})));
        // System.out.println(Arrays.toString(partition(new int[]{5,7,15,18,9,1,14}, 8)));
        // System.out.println(Arrays.toString(sort012(new int[]{1,1,0,2,0,2,2,0,1,1})));
        // System.out.println(Arrays.toString(sortLowHigh(new int[]{5,9,6,18,14,3,12,7,4}, 8, 11)));
        
        // int k = 5;
        // int[] arr2 = {17,9,3,2,6,8,5};
        // System.out.println(quickSelect(arr2,0,arr2.length - 1,k - 1));

        // int[] arr3 = {5,3,7,3,5,7,2,5,2,7,6,5,6};
        // int max = Integer.MIN_VALUE;
        // int min = Integer.MAX_VALUE;
        // for (int i = 0; i < arr3.length; i++) {
        //     max = Math.max(max, arr3[i]);
        //     min = Math.min(min, arr3[i]);
        // }
        // countSort(arr3,min,max);
        // print(arr3);

        // int[] arr4 = {7449, 3265, 2786, 3232, 8529, 9383, 2174, 7515, 9311};
        // radixSort(arr4);
        // print(arr4);


        // String[] arr5 = {"12041996", "20101996", "05061997", "12041989", "11081987"};
        // sortDates(arr5);
        // System.out.println(Arrays.toString(arr5));

        // int[] arr6 = {40, 60, 30, 20, 90, 70, 80, 50};
        // quickSort(arr6, 0, arr6.length - 1);
        // print(arr6);

        // char & int & ascii values analysis
        // char val = 'E';
        // char val1 = 'p' - 'E';
        // char val2 = 'z' - 'A' + 23;
        // int val3 = 'E';
        // int val4 = 'E' - 'a';
        // System.out.println(val + " " +  val1 +  " " +  val2 +  " " +  val3 + " " + val4);
    }
}