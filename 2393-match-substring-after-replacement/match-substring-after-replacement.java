class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }

        int n = s.length();
        int m = sub.length();
        for (int i = 0; i <= n - m; i++) {
            if (isMatch(s, i, sub, canReplace)) {
                return true;
            }
        }

        return false;
    }

    private boolean isMatch(String s, int start, String sub, boolean[][] canReplace) {
        for (int j = 0; j < sub.length(); j++) {
            char subChar = sub.charAt(j);
            char sChar = s.charAt(start + j);

            
            if (subChar != sChar && !canReplace[subChar][sChar]) {
                return false;
            }
        }
        return true;
    }
}