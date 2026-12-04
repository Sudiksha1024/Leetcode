class Solution {
    public String reverseVowels(String s) {
        char arr[] = s.toCharArray();
        String v = "aeiouAEIOU";
        int left = 0;
        int right = arr.length - 1;
        while(left < right) {
            if(!v.contains(String.valueOf(arr[left]))) {
                left++;
            }
            else if(!v.contains(String.valueOf(arr[right]))) {
                right--;
            }
            else {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }
        return String.valueOf(arr);
    }
}