import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Bem vindo a calculadora");
        int escolha;
        double resultado;
        double a = 0;
        double b = 0;
        do {
            System.out.println("""
                    O que voce deseja:
                    1-Somar
                    2-Subtrair
                    3-Dividir
                    4-Multiplicar""");
            escolha = s.nextInt();
        } while (escolha < 1 || escolha > 4);
        switch (escolha) {
            case 1:
                System.out.println("Digite o primeiro valor: ");
                a = s.nextDouble();
                resultado = a;
                while (true) {
                    System.out.println("(Digite X para sair) Digite o próximo valor: ");
                    String entrada = s.next();

                    if (entrada.equalsIgnoreCase("x")) {
                        break;
                    }

                    b = Double.parseDouble(entrada);
                    resultado = Calculadora.somar(resultado, b);
                }
                System.out.println("Resultado:\n" + resultado);
                break;
            case 2:
                System.out.println("Digite o primeiro valor: ");
                a = s.nextDouble();
                resultado = a;
                while (true) {
                    System.out.println("(Digite X para sair) Digite o próximo valor: ");
                    String entrada = s.next();

                    if (entrada.equalsIgnoreCase("x")) {
                        break;
                    }

                    b = Double.parseDouble(entrada);
                    resultado = Calculadora.subtrair(resultado, b);

                }
                System.out.println("Resultado:\n" + resultado);
                break;
            case 3:
                System.out.println("Digite o primeiro valor: ");
                a = s.nextDouble();
                resultado = a;
                while (true) {
                    System.out.println("(Digite X para sair) Digite o próximo valor: ");
                    String entrada = s.next();

                    if (entrada.equalsIgnoreCase("x")) {
                        break;
                    }

                    b = Double.parseDouble(entrada);
                    resultado = Calculadora.dividir(resultado, b);

                }
                System.out.println("Resultado:\n" + resultado);
                break;
            case 4:
                System.out.println("Digite o primeiro valor: ");
                a = s.nextDouble();
                resultado = a;
                while (true) {
                    System.out.println("(Digite X para sair) Digite o próximo valor: ");
                    String entrada = s.next();

                    if (entrada.equalsIgnoreCase("x")) {
                        break;
                    }

                    b = Double.parseDouble(entrada);
                    resultado = Calculadora.multiplicar(resultado, b);

                }
                System.out.println("Resultado:\n" + resultado);
                break;
        }
    }

}
