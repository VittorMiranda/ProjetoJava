public class MaiorMenor {
    //Método para calcular o maior valor
    public static int maior(int[] numbers) {
        //Inicializa a variavel com o valor do primeiro indice do array
        int maior = numbers[0];
        //loop que percorrerá o array de inteiros
        for (int num : numbers) {
            //condição para atualizar a variavel menor com o menor valor
            if (num > maior) {
                maior = num;
            }
        }
        return maior;
    }
    //Método para calcular o menor valor
    public static int menor(int[] numbers) {
        //Inicializa a variavel com o valor do primeiro indice do array
        int menor = numbers[0];
        //loop que percorrerá o array de inteiros
        for (int num : numbers) {
            //condição para atualizar a variavel menor com o menor valor
            if (num < menor) {
                menor = num;
            }
        }
        return menor;
    }
}

