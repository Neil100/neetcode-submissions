class Solution {
    Map<Character, Set<Character>> adj;
    Map<Character, Boolean> visited;
    List<Character> result;

    public String foreignDictionary(String[] words) {

        adj = new HashMap<>();

        for(int i=0; i<words.length; i++) {
            for(char ch : words[i].toCharArray()) {
                adj.putIfAbsent(ch, new HashSet<>());
            }
        }

        // Create the list
        for(int i=0; i<words.length-1; i++) {
            String w1 = words[i], w2 = words[i+1];
            int minLen = Integer.min(w1.length(), w2.length());

            if(w1.length() > w2.length() && w1.substring(0, minLen).equals(w2.substring(0, minLen))) {
                return "";
            }

            for(int j=0; j<minLen; j++) {
                if(w1.charAt(j) != w2.charAt(j)) {
                    adj.get(w1.charAt(j)).add(w2.charAt(j));
                    break;
                }
            }
        }

        // Traverse the list
        visited = new HashMap<>();
        result = new ArrayList<>();

        for(char ch : adj.keySet()) {
            if(dfs(ch)) {
                return "";
            }
        }

        // Return the reverse of result
        Collections.reverse(result);
        StringBuilder sol = new StringBuilder();

        for(char ch : result) {
            sol.append(ch);
        }

        return sol.toString();
    }

    boolean dfs(char ch) {
        if(visited.containsKey(ch)) {
            return visited.get(ch);
        }

        visited.put(ch, true);
        for(char ng : adj.get(ch)) {
            if(dfs(ng)) {
                return true;
            }
        }
        result.add(ch);
        visited.put(ch, false);
        return false;
    }
}
