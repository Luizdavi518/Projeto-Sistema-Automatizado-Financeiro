import java.util.Scanner;

public class ImparPar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1;

        System.out.println("Digite um número inteiro: ");
        num1 = sc.nextInt();

        if (num1 % 2 ==0 ){
            System.out.println("Par");
        } else {
            System.out.println("Impar");
        }
    }
}
