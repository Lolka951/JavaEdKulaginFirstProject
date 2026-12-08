package JavaEdKulaginFirstProject.org;

public class ReverseString {
    public static String reverse(String text) {

        if (text == null) {
            return "";
        }
        char[] chars = text.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            char tempLeftChar = chars[left];
            char tempRightChar = chars[right];
            if (Character.isLetter(tempLeftChar) && Character.isLetter(tempRightChar)) {
                char tmp = chars[left];
                chars[left] = chars[right];
                chars[right] = tmp;
                left++;
                right--;
            }
            else {
                if (!Character.isLetter(tempLeftChar)) {
                    left++;
                }
                if (!Character.isLetter(tempRightChar)) {
                    right--;
                }
            }
        }

        return new String(chars);
    }
}
