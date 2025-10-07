import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Пример 1
        //нам нужно распечатать "Hello" 5 раз.
//        System.out.println("Hello");
//        System.out.println("Hello");
//        System.out.println("Hello");
//        System.out.println("Hello");
//        System.out.println("Hello");

        //но есть циклы. как раз чтобы одним кодом выполнить 5 действий
        //1 цикл For (первоначальный код)
//        int i = 0;
//        for (; ; ) {
//            if (i >= 5) {
//                break;
//            }
//            System.out.println("Hello");
//            i = i + 1;
//        }
        // код с упращениями
//        for (int i = 0;i < 5; i++) {
//            System.out.println("Hello");

        // пропуск итерации
//        for (int i = 0;i < 5; i++) {
//            if (i == 3) {
//                continue;
//            }
//            System.out.println("Hello");
//        }
        // пример более сложного кода (но даже этот код можно написать очень легко: for (int i = 3;i <= 7; i++) { )
//        for (int i = 0;i < 10; i++) {
//            if (i < 3 || i > 7) {
//                continue;
//            }
//            System.out.println(i);
//        }

        //следующий цикл while (этот код будет также, как и первый в for, выполняться вечно)
//        while (true) {
//            System.out.println("Hello");
//        }
        //пример на деле (можно не писать while (isContinue == true) {, достаточно, как в примере)
//        boolean isContinue = true;
//        while (isContinue) {
//            System.out.println("Hello");
//            System.out.println("Cotinue? (1/0)");
//            //1 это продолжить, 0 - нет
//            int input = new Scanner(System.in).nextInt();
//            if (input == 0) {
//                isContinue = false;
//            }

        // есть еще метод do while (do)
//        boolean isContinue = false;
//        do {
//            System.out.println("Hello");
//        } while (isContinue);

       // программа мы управляем роботом
        boolean isContinue = true;
        int x = 0;
        int y = 0;
        while (isContinue) {
            System.out.println("выберите, куда двинуться \n 1 - вверх \n 2 - вниз\n 3 - вправо \n 4 - влево");
            int input = new Scanner(System.in).nextInt();
            if (input == 1) {
                y++;
            } else if (input == 2) {
                y--;
            } else if (input == 3) {
                x++;
            } else if (input == 4) {
                x--;
            } else {
                System.out.println("Error");
                isContinue = false;
            }
            System.out.println("Координаты робота по вертикали " + y + ", по горизонтали " + x);
        }

    }

}
