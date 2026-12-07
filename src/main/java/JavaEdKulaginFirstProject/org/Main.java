package JavaEdKulaginFirstProject.org;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String input = scanner.nextLine();

        String result = ReverseString.reverse(input);

        System.out.println("Выполнен риверс строки:");
        System.out.println(result);

    }
}