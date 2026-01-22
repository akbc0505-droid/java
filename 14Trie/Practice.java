import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class Practice {
    static class Node {
        Node children[] = new Node[26];
        List<String> group = new ArrayList<>();

        Node() {
            for (int i = 0; i < children.length; i++) {
                children[i] = null;
            }
        }
    }

    public static Node root = new Node();

    public static void insert(String word, String original) {
        Node curr = root;

        for (int level = 0; level < word.length(); level++) {
            int idx = word.charAt(level)-'a';
            if(curr.children[idx]==null) {
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
        }
        curr.group.add(original);
    }

    public static void collect(Node root, List<List<String>> result) {
        if(!root.group.isEmpty()) {
            result.add(root.group);
        }

        for (int i = 0; i < 26; i++) {
            if(root.children[i] != null) {
                collect(root.children[i], result);
            }
        }
    }

    public static List<List<String>> groupAnagram(String strs[]) {
        for (String word : strs) {
            char[] arr = word.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);
            insert(key, word);
        }

        List<List<String>> result = new ArrayList<>();
        collect(root, result);
        return result;
    }

    public static void main(String[] args) {
        String strs[] = {"eat","tea","tan","ate","nat","bat"};
        
        System.out.println(groupAnagram(strs));
    }
}