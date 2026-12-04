public class StringCompre {
     /*public static String Compre(String str) {
        String newStr = " ";
        for(int i=0; i<str.length(); i++) {
            int Count =1;
            while(i<str.length()-1 && str.charAt(i) ==  str.charAt(i+1)) {
                Count++;
                i++;
            }
        
        newStr += str.charAt(i);
        if (Count > 1) {
              newStr += Count;

        }

    }
    return newStr;
}
public static void main(String [] args) {
    String Str = "aaabbcccdd";
    System.out.println(Compre(Str));
   }/* */

   // We can use Builder and time O(n)
      public static String Compre(String str) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            int count = 1;

            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }

            sb.append(str.charAt(i));
            if (count > 1) {
                sb.append(count);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String str = "aaabbcccdd";
        System.out.println(Compre(str));
    }
}