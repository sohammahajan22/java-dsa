public class SubString {
    public static String SubString(String str, int si, int ei) {
        String substr = "";
        for(int i=si; i<ei; i++) {
            substr += str.charAt(i);
        }
        return substr;
    }
    public static void main(String [] args) {
        //substring
        String str = "SohamMahajan";
        System.out.println(SubString(str, 2, 8));

    }
}
