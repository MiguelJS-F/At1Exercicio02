//Nome: Miguel José
//Ra: 1261944632
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        Scanner scanner = new Scanner(System.in);

        int l1, l2, l3 ;

        System.out.print("Digite l1: ");
        l1 = scanner.nextInt();
        System.out.print("Digite l2: ");
        l2 = scanner.nextInt();
        System.out.print("Digite l3: ");
        l3 = scanner.nextInt();

        if (l1==l2 && l1==l3) 
        {
            System.out.print("Seu triangulo é equilatero");
        }
        else if (l1!=l2 && l1!=l3) 
        {
            System.out.print("Seu triangulo é escaleno");
        }
        else{ System.out.print("Seu triangulo é isosceles");}
    }
}
