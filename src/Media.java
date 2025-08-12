//classe para calcular a média aritimética
public class Media {
    public static double media(int[] numbers){

        //variavel para guardar valores somados
        int soma = 0;

        //variavel para guardar a média aritimética
        double resultado;

        //loop para percorrer o array e realizar a soma
        for(int num : numbers) {
            soma += num;
        }

        //Calculo para média aritimética
        resultado = (double) soma / numbers.length;

        return resultado;
    }
}
