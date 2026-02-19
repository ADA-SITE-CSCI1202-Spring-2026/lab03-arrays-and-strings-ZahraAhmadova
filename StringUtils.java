import java.util.Arrays;
public class StringUtils {
  public static String reverse(String s) {
    StringBuilder sb = new StringBuilder();
    for (int i=s.length()-1; i>=0;i--) {
      char c = s.charAt(i);
      sb.append(c);
    }
    return sb.toString();
  }

      public static String explode(String str) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            result.append(str.substring(0, i + 1));
        }

        return result.toString();
    }

        public static String sortString(String str) {
        char[] characters = str.toCharArray();  
        Arrays.sort(characters);                
        return new String(characters);          
    }

    public static boolean isAnagram(String s1,String s2) {
      String n_s1 = sortString(s1);
      String n_s2 = sortString(s2);
      return n_s1.equals(n_s2);
    }

    public static String swap(String sentence) {
      String[] words = sentence.split(" ");
      StringBuilder result = new StringBuilder();
      for (String word : words) {
        if (word.length() > 1) {
            char[] chars = word.toCharArray();
            char temp = chars[0];
            chars[0] = chars[chars.length - 1];
            chars[chars.length - 1] = temp;
            result.append(new String(chars));
        } else {
            result.append(word);
            }
        result.append(" ");
        }
        return result.toString().trim();
    }

    public static void main(String[] args) {
        String s1 = "Hello";
        System.out.println(reverse(s1));
        String s2 = "Baku";
        System.out.println(explode(s2)); 
        String s3 = "hfdac";
        System.out.println(sortString(s3));
        String s4 = "Angel";
        String s5 = "Angle";
        System.out.println(isAnagram(s4,s5));
        String s6 = "This is PP2 Fall 2021";
        System.out.println(swap(s6));
    }

}

