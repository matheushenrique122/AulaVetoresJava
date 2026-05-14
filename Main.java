import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        boolean posicaoocupada[] = new boolean[11];
        int numero[] = new int[11];
        int opcao;

            do {
                System.out.println(" =================================================== ");
                System.out.println(" Escolha sua Opcçao ");
                System.out.println(" 1 - Inserir numero na posição ");
                System.out.println(" 2 - Exibir Vetor ");
                System.out.println(" 3 - Ordenar Vetor ");
                System.out.println(" 4 - Remover Numero de uma poição ");
                System.out.println(" 0 - Sair ");
                System.out.println(" Escolha: ");
                System.out.println(" ===================================================: ");
                opcao = teclado.nextInt();

                switch (opcao){
                    case 1:
                        System.out.println("Digite uma posição de (1 a 10) ");
                        int pos = teclado.nextInt();
                        if (pos < 1 || pos > 10){
                            System.out.println(" Posição invalida!! ");
                            break;
                        }
                        System.out.println(" Digite o numero: ");
                        int num = teclado.nextInt();

                        numero[pos] = num;
                        posicaoocupada[pos] = true;
                        System.out.println(" Numero inserido com sucesso ");
                        break;

                    case 2:
                        System.out.println("\n Vetor Atual: ");
                        for (int i = 1; i < numero.length; i++){
                            if (posicaoocupada[i]){
                                System.out.println(" Posição [ " + i + "]: " + numero[i]);
                            } else {
                                System.out.println(" Posição [ " + i + "]: vazia");
                }
            }
                        break;

                    case 3:
                        for (int i = 0 ; i < numero.length - 1; i++){
                            for (int j = 1; j < numero.length - 1 - i; j++){
                                if (posicaoocupada[i] && posicaoocupada[j]){
                                    if (numero[i] > numero[j + 1]){
                                        int temp = numero[i];
                                        numero[i] = numero[j];
                                        numero[j] = temp;
                                    }
                                }
                            }
                        }
                        System.out.println(" Vetor ordenado com sucesso ");
                        System.out.println("\n Vetor Atual: ");
                        for (int i = 1; i < numero.length; i++){
                            if (posicaoocupada[i]){
                                System.out.println(" Posição [ " + i + "]: " + numero[i]);
                            } else {
                                System.out.println(" Posição [ " + i + "]: vazia");
                            }
                        }
                        break;

                    case 4:
                        System.out.println("Escolha a posição para remover entre" +
                                " ( 1 e 10)");
                        int posRemover = teclado.nextInt();

                        if (posRemover < 1 || posRemover > 10){
                            System.out.println(" Posição invalida ");
                            break;
                        }
                        if (!posicaoocupada[posRemover]){
                            System.out.println(" Esta posição ja esta vazia ");
                            break;
                        }
                        numero[posRemover] = 0;
                        posicaoocupada[posRemover] = false;
                        System.out.println("Numero removido com sucesso");
                        break;

                    case 0:
                        System.out.println(" Encerrando ");
                        break;
                    default:
                        System.out.println(" Opcão invalida ");
        }
            } while (opcao != 0);


    }
}