// class Solution {
//     public String largestOddNumber(String num) {
//         int n=num.length();
//         // for(int i=0; i<n; i++){
//         //     if(num.charAt(i)%2==0){
//         //         return "";
//         //     }
//         // }
//         String ans="";
//         for(int i=n-1; i>=0; i--){
//             if(num.charAt(i)%2!=0){
//                 for(int j=0; j<=i; j++){
//                     ans+=num.charAt(j);
//                 }
//             }
//             return ans;
//         }
//         return "";
//     }
// }
class Solution {
    public String largestOddNumber(String num) {
        int n = num.length();

        for(int i = n - 1; i >= 0; i--) {
            if((num.charAt(i) - '0') % 2 != 0) {
                return num.substring(0, i + 1);
            }
        }

        return "";
    }
}