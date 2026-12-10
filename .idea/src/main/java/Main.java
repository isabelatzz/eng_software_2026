
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();

        int opcao;

        do {
            System.out.println("\n===== CALCULADORA JAVA =====");
            System.out.println("1 - Somar");
            System.out.println("2 - Subtrair");
            System.out.println("3 - Multiplicar");
            System.out.println("4 - Dividir");
            System.out.println("5 - Potenciação");
            System.out.println("6 - Resto da divisão");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            if (opcao >= 1 && opcao <= 6) {
                System.out.print("Digite o primeiro número: ");
                int a = scanner.nextInt();

                System.out.print("Digite o segundo número: ");
                int b = scanner.nextInt();

                try {
                    switch (opcao) {
                        case 1:
                            System.out.println("Resultado: " + calculadora.somar(a, b));
                            break;

                        case 2:
                            System.out.println("Resultado: " + calculadora.subtrair(a, b));
                            break;

                        case 3:
                            System.out.println("Resultado: " + calculadora.multiplicar(a, b));
                            break;

                        case 4:
                            System.out.println("Resultado: " + calculadora.dividir(a, b));
                            break;

                        case 5:
                            System.out.println("Resultado: " + calculadora.potencia(a, b));
                            break;

                        case 6:
                            System.out.println("Resultado: " + calculadora.resto(a, b));
                            break;
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Erro: " + e.getMessage());
                }

            } else if (opcao != 0) {
                System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        System.out.println("Calculadora encerrada!");
        scanner.close();
    }
}
