class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        int len = words[0].length();
        int count = words.length;

        Map<String, Integer> need = new HashMap<>();
        for (String w : words) need.merge(w, 1, Integer::sum);

        // Each offset gives a different word alignment
        for (int offset = 0; offset < len; offset++) {
            Map<String, Integer> window = new HashMap<>();
            int left = offset, used = 0;

            for (int right = offset; right + len <= s.length(); right += len) {
                String word = s.substring(right, right + len);

                if (!need.containsKey(word)) {   // invalid word: reset
                    window.clear();
                    used = 0;
                    left = right + len;
                    continue;
                }

                window.merge(word, 1, Integer::sum);
                used++;

                // Too many copies: shrink from the left
                while (window.get(word) > need.get(word)) {
                    String first = s.substring(left, left + len);
                    window.merge(first, -1, Integer::sum);
                    left += len;
                    used--;
                }

                if (used == count) result.add(left);
            }
        }
        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna