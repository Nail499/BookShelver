import java.util.Scanner;

public class bookshelf {
    public static void main(String[] args) {
        int books;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of books");
        books = input.nextInt();
        for (int i = 1; i <= books; i++) {

                System.out.println("Kitab # [" + i + "]: Refe qoyuldu ve nomrelendi" );

        }
        System.out.println("Butun [" + books + "] say kitab refe yerlesdirildi.");
    }
}
