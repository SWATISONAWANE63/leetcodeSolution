import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {

        Hashtable<Character, Integer> ht = new Hashtable<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            ht.put(ch, ht.getOrDefault(ch, 0) + 1);
        }

        int dist = ht.size();

        if (dist <= k) {
            return 0;
        }

        ArrayList<Integer> list = new ArrayList<>(ht.values());

        Collections.sort(list);

        int mini = 0;

        for (int i = 0; i < dist - k; i++) {
            mini += list.get(i);
        }

        return mini;
    }
}