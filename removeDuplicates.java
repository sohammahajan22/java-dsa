public class removeDuplicates {

    public static void removeDuplicates(String str, int idx, StringBuilder newStr, boolean[] map) {

        if (idx == str.length()) {
            System.out.println(newStr.toString());
            return;
        }

        char currChar = str.charAt(idx);

        if (map[currChar - 'a']) {
            removeDuplicates(str, idx + 1, newStr, map);
        } else {
            map[currChar - 'a'] = true;
            newStr.append(currChar);
            removeDuplicates(str, idx + 1, newStr, map);
        }
    }

    public static void main(String[] args) {
        String str = "sohaammmahajan";
        boolean[] map = new boolean[26];
        removeDuplicates(str, 0, new StringBuilder(""), map);
    }
}
