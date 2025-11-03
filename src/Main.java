import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner input = new Scanner(System.in);


        System.out.println("Bir kullanıcı adı giriniz");
        String name = input.nextLine();
        System.out.println("Bir şifre giriniz");
        String password = input.nextLine();

        if ("Ahmet".equals(name.trim()) || "asd".equals(password.trim())) {
            System.out.println("başarılı");
        }
        else {
            System.out.println("başarısız");
        }
}