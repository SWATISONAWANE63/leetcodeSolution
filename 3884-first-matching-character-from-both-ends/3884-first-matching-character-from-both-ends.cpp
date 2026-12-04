class Solution {
public:
    int firstMatchingIndex(string s) {
        int n = s.length();
        // if (n % 2 != 0)
        //     return n / 2;

        int i = 0, j = n-1;
        while (i < n) {
            while (j >= 0) {
                if (s[i] == s[j]) {
                    return i;
                }
                 i++;
                j--;
               
            }
        }

        return -1;
    }
};