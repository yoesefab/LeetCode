class Solution {
    public static boolean contains(int[] arr, int value) {
    for (int n : arr) {
        if (n == value) {
            return true;
        }
    }
    return false;
}
    public int[] intersection(int[] nums1, int[] nums2) {
        ArrayList<Integer> sol = new ArrayList<Integer>();
        for (int i = 0 ; i < nums1.length ; i++) {
            if (contains(nums2 , nums1[i]) && !sol.contains(nums1[i])) sol.add(nums1[i]); 
        }
        return sol.stream().mapToInt(Integer::intValue).toArray();
    }
}