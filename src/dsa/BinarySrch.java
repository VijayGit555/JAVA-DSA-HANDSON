package dsa;

public class BinarySrch {

    public static void main(String[] args) {
        int[] descArry = {100, 90, 40, 60, 32, 22, 11, 5, -1};
        int[] ascArry = {10, 11, 15, 20, 700, 900};
        int[] rotatedSortedArray = {1,2,3,4,5};
        int[][] arr1 = {{3,-1,-3,-3,-3},{2,-2,-3,-3,-3},{1,-2,-3,-3,-3},{0,-3,-3,-3,-3}};
//        System.out.println(orderAgnosticBinarySearch(ascArry,700));
        char[] arr = {'e', 'e', 'e', 'g'};
//        System.out.println(nextGreatestLetter(arr, 'e'));
//        System.out.println(recursiveBS(ascArry,0,ascArry.length,10));
        System.out.println(rotatedSortedArray(rotatedSortedArray,2));
//        System.out.println(countNegatives(arr1));
    }

    public static int orderAgnosticBinarySearch(int[] ary, int target) {
        int start = 0;
        int end = ary.length - 1;
        boolean isAsc = ary[start] < ary[end];
        System.out.println(" isAsc " + isAsc);
        while (start <= end) {
            int mid = start + (end - start) / 2;
            System.out.println("mid  index " + mid);
            if (ary[mid] == target) {
                System.out.println(" index found ");
                return mid;
            }
            if (isAsc) {
                if (ary[mid] < target) {
                    System.out.println("in if ");
                    start = mid + 1;
                } else {
                    System.out.println("in else if");
                    end = mid - 1;
                }
            } else {
                if (ary[mid] < target) {
                    System.out.println("in if ");
                    end = mid - 1;
                } else {
                    System.out.println("in else if");
                    start = mid + 1;
                }
            }
        }
        return -1;
    }

    public static int recursiveBS(int[] arr, int start, int end, int target) {
        if (start > end) {
            int mid = (start + end) / 2;
            if (arr[mid] == target) {
                return mid;
            }
            if (arr[mid] > target) {
                return recursiveBS(arr, start, mid - 1, target);
            }
            if (arr[mid] < target) {
                return recursiveBS(arr, mid + 1, end, target);
            }
        }
        return -1;
    }

    public static char nextGreatestLetter(char[] nums, char target) {
        int start = 0;
        int end = nums.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;
            if (mid < nums.length-1 && nums[mid] == target && nums[mid+1]!=target) {
                return nums[mid + 1];
            }
            if (nums[mid] > target) {
                if (mid > 0 && nums[mid - 1] < target) {
                    return nums[mid];
                }
                end = mid - 1;
            } else {
                if (mid < nums.length - 1 && nums[mid] < target && nums[mid + 1] > target) {
                    return nums[mid + 1];
                }
                start = mid + 1;
            }
        }
        return nums[0];
    }
    public static int countNegatives(int[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length ; i++) {
            int start = 0;
            int end = grid[i].length - 1;
            while (start <= end) {

                int mid = (start + end) / 2;
                if (grid[i][mid] >= 0) {
                    start = mid + 1;
                }else if(grid[i][mid] <= 0){
                    end = mid - 1;

                }
            }
            count = count + grid[i].length - start;
        }


        return count;
    }

    public static int rotatedSortedArray(int[] nums, int target) {
        int start = 0;
        int end = nums.length-1;boolean dsc = nums[start] < nums[end];
        while(start<=end){
            int mid = (start+end)/2;
            if(nums[mid]==target) return mid;
            if(nums[start]==target) return start;
            if(nums[end]==target) return end;
            if(nums[start]<=nums[mid]){
                if(target<nums[mid] && target>nums[end]){
                    end = mid - 1;
                }else{
                    if(nums[start]<target && nums[mid]>target){
                        end = mid - 1;
                    }else {
                        start = mid + 1;
                    }
                }
            }else{
                if(target>nums[mid] && target<nums[end]){
                    start = mid + 1;
                }else{
                    end = mid - 1;
                }
            }

        }
        return -1;
    }
}
