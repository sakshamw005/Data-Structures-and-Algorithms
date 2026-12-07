class Solution {
public:
    int minimumBuckets(string s) {
        int n = s.size();
        int ans = 0;
        if(n == 1 && s[0] == 'H') return -1;
        for(int i = 0; i < n; i++) {
            if(s[i] != 'H') continue;
            if(i+1 < n && i-1 >= 0 && s[i] == 'H' && s[i-1] == 'H' && s[i+1] == 'H') {
                return -1;
            }
            if(i+1 < n) {
                if(i > 0 && s[i-1] == 'F') continue;
                if(s[i+1] == 'F') continue;

                if(s[i+1] == '.') {
                    s[i+1] = 'F';
                    ans++;
                }
                else if(i > 0 && s[i-1] == '.') {
                    s[i-1] = 'F';
                    ans++;
                }
                else {
                    return -1;
                }
            }
            else {
                if(i > 0 && s[i-1] == 'F') continue;

                if(s[i-1] == '.') {
                    s[i-1] = 'F';
                    ans++;
                }
                else {
                    return -1;
                }
            }
        }
        return ans;
    }
};