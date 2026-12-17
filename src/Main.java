//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Book firtBook = new Book("Java 17", 120);

        firtBook.printInfo();
        System.out.println(firtBook.getPages());

        firtBook.setPages(150);
        firtBook.printInfo();
    }
}