class Solution {
public:
    long long findPermutationDifference(string s, string t) {
        vector<vector<int>> posS(26);
        vector<vector<int>> posT(26);
        int n = s.size();

        for(int i = 0; i < n; i++){
            posS[s[i] - 'a'].push_back(i);
        }

        for(int i = 0; i < n; i++){
            posT[t[i] - 'a'].push_back(i);
        }

        pair reqVar = pair(s , t);

        long long ans = 0;

        for(int c = 0; c < 26; c++){
            for(int i = 0; i < posS[c].size(); i++){
                ans += abs(posS[c][i] - posT[c][i]);
            }
        }
        return ans;
    }
    };