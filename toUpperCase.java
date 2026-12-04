public class toUpperCase {

    public static String toUpperCase(String str) {
        StringBuilder sb = new StringBuilder("");

        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if(Character.isLowerCase(ch)) {
                sb.append(Character.toUpperCase(ch));
            } 
            else if(Character.isUpperCase(ch)) {
                sb.append(Character.toLowerCase(ch)); 
            } 
            else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    public static void main(String [] args) {
        String str = "capiTalIze tHe titLe";
        System.out.println(toUpperCase(str));
    }
}
