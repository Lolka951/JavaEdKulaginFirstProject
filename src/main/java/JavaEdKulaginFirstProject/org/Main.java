package JavaEdKulaginFirstProject.org;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        char[] chars = "h22534$JafZ*&&".toCharArray();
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

        System.out.println(new String(chars));

    }
}