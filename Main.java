import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PasswordChecker psch = new PasswordChecker();
        int minLenght, maxCount;


        try {
            System.out.println("Введите мин. длину пароля:");
            String input = scanner.nextLine();
            minLenght = Integer.parseInt(input);
            psch.setMinLength(minLenght);

            System.out.println("Введите макс. допустимое количество повторений символа подряд:");
            input = scanner.nextLine();
            maxCount = Integer.parseInt(input);
            psch.setMaxRepeat(maxCount);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            while (true) {

                System.out.println("Введите пароль или end:");
                String input1 = scanner.nextLine();
                if ("end".equals(input1)) {
                    break;
                }

                if (psch.isVerified) {
                    System.out.println("Подходит");
                } else {
                    System.out.println("Не подходит");
                }


            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

}