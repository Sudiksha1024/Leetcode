class Solution {
    public String reversePrefix(String s, int k) {
        char [] arr = s.toCharArray();
        int left=0;
        int right=k-1;
        while(left<right){
            char temp = arr[right];
            arr[right]=arr[left];
            arr[left]=temp;
            left++;
            right--;
        }
        String s1 = String.valueOf(arr);
        return s1 ;
    } 
}