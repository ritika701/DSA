import java.util.*;
public class Main{
    public static void main(String[] args) {
        // System.out.println(getDigitFrequency(78666546,6));
        // System.out.println(getValueInBase(784,8)); 
        // System.out.println(getValueInDecimal(1420,8));
        // System.out.println(convertFromb1tob2(2345,6,7));
        // System.out.println(getSum(8,754,347));
        // System.out.println(getDifference(8,377,456));
        // span(new int[]{10,20,30,40,50});
        // find(new int[]{10,20,30,40,50},40);
        // barChart(new int[]{2,3,1,4,5});
        // sumOfTwoArrays(new int[]{3,4,7}, new int[]{9,9,9,9});
        // diffOfTwoArrays(new int[]{4,7},new int[]{1,0,0,0});

        // int[] a = {10,20,30,40,50};
        // reverse(a); 
        // display(a);

        // subArray(new int[]{1,2,3});

        // int[] a1 = {3,2,4,1,0};
        // int[] inv = inverse(a1);
        // display(a1);
        // display(inv);

        // int[] a2 = {1,2,3,4};
        // display(a2);
        // rotate(a2, 2);
        // display(a2);

        // binarySearch(new int[]{2,4,6,7,8,90},6);

        // subSets(new int[]{1,2,3});

        // firstIndex_lastIndex(new int[]{1,1,2,2,2,3,3,4,5},2);

        // brokenEconomy(new int[]{5,10,15,22,33,40,42,55},41);

        // System.out.println(getProduct(8, 467, 27));
    }

    //---------------------------------------14 sept 2021-------------------------------------------------------------------------------
    public static int getDigitFrequency(int num, int dig){
        int f = 0;

        while(num > 0){
            int rem = num % 10;
            num = num / 10;

            if(rem == dig){
                f++;
            }
        }

        return f;
    }

    //---------------------------------------15 sept 2021-------------------------------------------------------------------------------
    ///////////decimal to any base
    public static int getValueInBase(int n, int b){  
        int dn = 0;
        int tp = 1;

        while(n > 0){
            int r = n % b;
            n = n / b;
            dn = dn + r * tp;
            tp = tp * 10;
        }
        return dn;
    }

    ///////////any base to decimal
    public static int getValueInDecimal(int n, int b){
        int dn = 0;
        int bp = 1;

        while(n > 0){
            int r = n % 10;
            n = n / 10;
            dn = dn + r * bp;
            bp = bp * b;
        }
        return dn;
    }

    ///////////any base to any base
    public static int convertFromb1tob2(int n, int b1, int b2){
        int dec = getValueInDecimal(n,b1);
        int ans = getValueInBase(dec,b2);
        return ans;
    }

    //---------------------------------------16 sept 2021-------------------------------------------------------------------------------
    public static int getSum(int b, int n1, int n2){
        int sum = 0;
        int c = 0;
        int tp = 1; // 10 ^ 0
        while(n1 > 0 || n2 > 0 || c > 0){
            int d1 = n1 % 10;
            n1 = n1 / 10;

            int d2 = n2 % 10;
            n2 = n2 / 10;

            int d = d1 + d2 + c;

            c = d / b;
            d = d % b;

            sum = sum + d * tp;
            tp = tp * 10;
        }

        return sum;
    }

    public static int getDifference(int b, int n1, int n2){
        int res = 0;
        int c = 0;
        int tp = 1;
        while(n2 > 0){
            int d1 = n1 % 10;
            int d2 = n2 % 10;

            n1 = n1 / 10;
            n2 = n2 / 10;

            int d = d2 - c - d1;
            if(d < 0){
                c = 1;
                d = d + b;
            } else {
                c = 0;
            }

            res = res + d * tp;
            tp = tp * 10;
        }

        return res;
    }

    public static  void span(int[] arr){
        // // part 1.1
        // Scanner scn = new Scanner(System.in);
        // int n = scn.nextInt();
        // int[] arr = new int[n];

        // // part 1.2
        // for(int i = 0; i < arr.length; i++){
        //     arr[i] = scn.nextInt();
        // }

        // part 2
        int min = arr[0];
        int max = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] < min){
                min = arr[i];
            }

            if(arr[i] > max){
                max = arr[i];
            }
        }

        // part 3
        int span = max - min;
        System.out.println(span);
    }

    public static  void find(int[] arr, int num){
        int foundAt = -1;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == num){
                foundAt = i;
                break;
            }
        }
        System.out.println(foundAt);
    }

    //---------------------------------------17 sept 2021-------------------------------------------------------------------------------
    public static void barChart(int[] arr){
        int max = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }

        for(int ht = max; ht >= 1; ht--){
            for(int i = 0; i < arr.length; i++){
                if(arr[i] >= ht){
                    System.out.print("*\t");
                } else {
                    System.out.print("\t");
                }
            }

            System.out.println();
        }
    }

    public static void sumOfTwoArrays(int[] one, int[] two){
        int n1 = one.length;
        int n2 = two.length;

        int[] sum = new int[n2 > n1? n2: n1];

        int i = one.length - 1;
        int j = two.length - 1;
        int k = sum.length - 1;

        int c = 0;
        while(k >= 0){
            int d = c;
            if(i >= 0){
                d = d + one[i];
            }
            if(j >= 0){
                d = d + two[j];
            }

            c = d / 10;
            d = d % 10;
            sum[k] = d;

            i--;
            j--;
            k--;
        }

        if(c > 0){
            System.out.println(c);
        }

        for(int x = 0; x < sum.length; x++){
            System.out.println(sum[x]);
        }
    }

    public static void diffOfTwoArrays(int[] one, int[] two){
        int n1 = one.length;
        int n2 = two.length;

        int[] diff = new int[n2];

        int i = one.length - 1;
        int j = two.length - 1;
        int k = diff.length - 1;

        int c = 0;
        while(k >= 0){
            int d = two[j] - c;
            if(i >= 0){
                d = d - one[i];
            }

            if(d < 0){
                d = d + 10;
                c = 1;
            } else {
                // nothing with d
                c = 0;
            }

            diff[k] = d;

            i--;
            j--;
            k--;
        }

        // don't print leading zeroes
        int idx = 0;
        while(idx < diff.length){
            if(diff[idx] != 0){
                break;
            } else {
                idx++;
            }
        }
        
        while(idx < diff.length){
            System.out.println(diff[idx]);
            idx++;
        }
    }

    public static void reverse(int[] a){
        int left = 0;
        int right = a.length - 1;

        while(left < right){
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;

            left++;
            right--;
        }
    }

    public static void display(int[] a){
        StringBuilder sb = new StringBuilder();

        for(int val: a){
            sb.append(val + " ");
        }
        System.out.println(sb);
    }

    public static void subArray(int[] arr){
        for(int si = 0; si < arr.length; si++){
            for(int ei = si; ei < arr.length; ei++){
                for(int i = si; i <= ei; i++){
                    System.out.print(arr[i] + "\t");
                }
                System.out.println();
            }
        }
    }

    //---------------------------------------18 sept 2021-------------------------------------------------------------------------------
    public static int[] inverse(int[] a){
    
        int[] inv = new int[a.length];

        for(int i = 0; i < a.length; i++){
            inv[a[i]] = i;
        }

        return inv;
    }

    public static void reverse2(int[] arr, int low, int hi){  //for rotate in array function
        while(low <= hi){
            int temp = arr[low];
            arr[low] = arr[hi];
            arr[hi] = temp;

            low++;
            hi--;
        }
    }

    public static void rotate(int[] a, int k){
        k = k % a.length;
        if(k < 0){
            k = k + a.length;
        }

        reverse2(a, 0, a.length - 1 - k);
        reverse2(a, a.length - k, a.length - 1);
        reverse2(a, 0, a.length - 1);
    }

    public static void binarySearch(int[] arr, int data){
        int lo = 0;
        int hi = arr.length - 1;
        int foundAt = -1;
        while(lo <= hi){
            int mid = (lo + hi) / 2;

            if(data > arr[mid]){
                lo = mid + 1;
            } else if(data < arr[mid]){
                hi = mid - 1;
            } else {
                foundAt = mid;
                break;
            }
        }

        System.out.println(foundAt);
    }

    //---------------------------------------20 sept 2021-------------------------------------------------------------------------------
    public static void subSets(int[] arr){
        int n = arr.length;
        int lim = (1 << n);
        for(int i = 0; i < lim; i++){
            int dec = i;
            String str = "";
            for(int j = 0; j < arr.length; j++){
                int rem = dec % 2;
                dec = dec / 2;

                if(rem == 0){
                    str = "-\t" + str;
                } else {
                    str = arr[arr.length - 1 - j] + "\t" + str;
                }
            }

            System.out.println(str);
        }
    }

    public static void firstIndex_lastIndex(int[] arr, int data){
        int left = 0;
        int right = arr.length - 1;
        int fi = -1;

        while(left <= right){
            int mid = (left + right) / 2;
            if(data > arr[mid]){
                left = mid + 1;
            } else if(data < arr[mid]){
                right = mid - 1;
            } else {
                fi = mid;
                right = mid - 1;
            }
        }
        System.out.println(fi);

        left = 0;
        right = arr.length - 1;
        int li = -1;
        while(left <= right){
            int mid = (left + right) / 2;
            if(data > arr[mid]){
                left = mid + 1;
            } else if(data < arr[mid]){
                right = mid - 1;
            } else {
                li = mid;
                left = mid + 1;
            }
        }

        System.out.println(li);
    }

    //---------------------------------------21 sept 2021-------------------------------------------------------------------------------
    public static void brokenEconomy(int[] arr, int data){
        int left = 0;
        int right = arr.length - 1;
        int ceil = -1;
        int floor = -1;
        while(left <= right){
            int mid = (left + right)/2;

            if(data > arr[mid]){
                left = mid + 1;
                floor = arr[mid];
            } else if (data < arr[mid]){
                right = mid - 1;
                ceil = arr[mid];
            } else {
                ceil = arr[mid];
                floor = arr[mid];
                break;
            }
        }

        System.out.println(ceil);
        System.out.println(floor);
    }

    public static int getProduct(int b, int n1, int n2){
        int ans = 0;

        int p = 1;
        while(n2 > 0){
            int d2 = n2 % 10;
            n2 = n2 / 10;

            int psd = getProductWithSingleDigit(b, n1, d2);
            ans = getSum2(b, ans, psd * p);
            p = p * 10;
        }

        return ans;
    }

    public static int getProductWithSingleDigit(int b, int n1, int d2){
        int ans = 0;

        int c = 0;
        int p = 1;
        while(n1 > 0 || c > 0){
            int d1 = n1 % 10;
            n1 = n1 / 10;

            int d = d1 * d2 + c;
            c = d / b;
            d = d % b;

            ans = ans + d * p;
            p = p * 10;
        }

        return ans;
    }

    public static int getSum2(int b, int m1, int m2){  // for getProduct function
        int ans = 0;

        int c = 0;
        int p = 1;
        while(m1 > 0 || m2 > 0 || c > 0){
            int d1 = m1 % 10;
            int d2 = m2 % 10;

            m1 = m1 / 10;
            m2 = m2 / 10;

            int d = d1 + d2 + c;
            c = d / b;
            d = d % b;

            ans = ans + d * p;
            p = p * 10;
        }

        return ans;
    }
}