import java.util.Scanner;
public class ConversaoIdade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(("Digite sua idade em anos: "));
        int idade = input.nextInt();
        int meses = idade * 12;
        int dias = idade * 365;
        System.out.println("Idade: "+idade+" anos.");
        System.out.println("Equivale a "+meses+" meses ou "+dias+" dias."); 
        input.close();
    }
}
