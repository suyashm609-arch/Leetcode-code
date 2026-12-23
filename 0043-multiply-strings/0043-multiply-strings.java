class Solution {
    public String multiply(String num1, String num2) {
        int m=num1.length();
        int n=num2.length();
        int arr[]=new int[m + n];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int a = num1.charAt(i) - '0';
                int b = num2.charAt(j) - '0';
                arr[i + j + 1] += a * b;
            }
        }
        for (int i = arr.length - 1; i > 0; i--) {
            arr[i - 1] += arr[i] / 10;
            arr[i] = arr[i] % 10;
        }
        StringBuilder ans = new StringBuilder();
        for (int x : arr) {
            if (ans.length() > 0 || x != 0) ans.append(x);
        }
        return ans.length() == 0 ? "0" : ans.toString();
    }
}