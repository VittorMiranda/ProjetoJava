//Classe para mostrar numeros digitados
public class ExibirNumbers {

    public static void exibir(int[] numbers){
        System.out.println("Números digitados: ");

        //loop que percorrerá o array e mostrará os numeros no console
        for(int num : numbers){
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
