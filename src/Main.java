import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Biblioteca para coletar a entrada do usuario
        Scanner scanner = new Scanner(System.in);

        //Array com 10 números, escolha do int por não estipularem um limite para o valor da entrada de dados
        int[] numbers = new int[10];

        //variavel para controlar o loop
        int i = 0;
        System.out.println("Atenção digite apenas valores inteiros!");
        //loop para coleta de dados
        while (i <= 9){
            System.out.println("Digite o " + ( i + 1 ) + "º número:");
            try {
                numbers[i] = scanner.nextInt(); //lê dado digitado pelo usuario
                i++; //soma 1 a cada iteração do loop while
            }catch (InputMismatchException e){
                System.out.println("Valor inválido! Digite apenas números inteiros.");
                scanner.nextLine(); // limpa a entrada inválida
            }
        }

        scanner.close();

        ExibirNumbers.exibir(numbers);
        System.out.println("A média entre os numeros digitados é " + Media.media(numbers) );
        System.out.println("O maior valor entre os numeros digitados é " + MaiorMenor.maior(numbers) );
        System.out.println("O menor valor entre os numeros digitados é " + MaiorMenor.menor(numbers) );

    }
}
