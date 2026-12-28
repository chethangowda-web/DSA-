
class Solution {
public:
    int minLights(vector<int>& lights) {
        int n = lights.size();

        vector<int> diff(n + 1, 0);

        // Step 1: Mark ranges illuminated by existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = max(0, i - lights[i]);
                int r = min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        // Step 2: Find which positions are already illuminated
        vector<bool> visible(n, false);
        int active = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];
            visible[i] = (active > 0);
        }

        // Step 3: Greedily install new bulbs
        int ans = 0;
        int coveredEnd = -1;

        for (int i = 0; i < n; i++) {
            if (visible[i] || i <= coveredEnd) {
                continue;
            }

            // Place bulb as far right as possible
            int pos = min(n - 1, i + 1);

            ans++;

            // New bulb illuminates up to pos + 1
            coveredEnd = pos + 1;
        }

        return ans;
    }
};
