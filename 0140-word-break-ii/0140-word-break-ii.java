class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        int maxLen = 0;
        for (String word : wordDict) {
            maxLen = Math.max(maxLen, word.length());
        }

        Map<Integer, List<String>> memo = new HashMap<>();
        return dfs(s, 0, dict, maxLen, memo);
    }

    private List<String> dfs(
        String s,
        int start,
        Set<String> dict,
        int maxLen,
        Map<Integer, List<String>> memo
    ) {
        if (memo.containsKey(start)) {
            return memo.get(start);
        }

        List<String> res = new ArrayList<>();
        if (start == s.length()) {
            res.add("");
            return res;
        }

        int limit = Math.min(s.length(), start + maxLen);
        for (int end = start + 1; end <= limit; end++) {
            String word = s.substring(start, end);
            if (!dict.contains(word)) {
                continue;
            }

            List<String> suffixes = dfs(s, end, dict, maxLen, memo);
            for (String suffix : suffixes) {
                if (suffix.isEmpty()) {
                    res.add(word);
                } else {
                    res.add(word + " " + suffix);
                }
            }
        }

        memo.put(start, res);
        return res;
    }
}