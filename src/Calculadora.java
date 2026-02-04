import java.util.Scanner;
import java.util.ArrayList;

public class Calculadora{
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        char resposta;
        String entrada = "Nenhuma";
        double ultimaConta = 0;
        ArrayList<String> historico = new ArrayList<>();
        do {
            System.out.println("\n=== CALCULADORA ===");
            System.out.println("SÍMBOLO | OPERAÇÃO\n   +    | ADIÇÃO\n   -    | SUBTRAÇÃO\n   *    | MULTIPLICAÇÃO\n   /    | DIVISÃO\n   %    | RESTO\n   H    | HISTÓRICO\n  ans   | VALOR DA ÚLTIMA CONTA");
            System.out.println("=====================");
            System.out.println("| ÚLTIMA CONTA: " + entrada + " = " + ultimaConta + " |");
            try {
                System.out.print("Informe a operação completa desejada: ");
                entrada = leitor.nextLine();
                if (entrada.equalsIgnoreCase("h") || entrada.equalsIgnoreCase("historico")) {
                    System.out.println("\n=== HISTÓRICO DE CONTAS ===");
                    if (historico.isEmpty()) {
                        System.out.println("Nenhuma conta realizada ainda.");
                    } else {
                        for (String item : historico) {
                            System.out.println(item);
                        }
                    }
                }
                else{
                    String[] pedacos = entrada.split(" ");
                    double n1 = (pedacos[0].equalsIgnoreCase("ans")) ? ultimaConta : Double.parseDouble(pedacos[0]);
                    double n2 = (pedacos[2].equalsIgnoreCase("ans")) ? ultimaConta : Double.parseDouble(pedacos[2]);
                    switch (pedacos[1]) {
                        case "+":
                            System.out.println("Soma: " + n1 + " + " + n2 + " = " + somar(n1, n2));
                            ultimaConta = somar(n1, n2);
                            break;
                        case "-":
                            System.out.println("Subtração: " + n1 + " - " + n2 + " = " + subtrair(n1, n2));
                            ultimaConta = subtrair(n1, n2);
                            break;
                        case "*":
                            System.out.println("Multiplicação: " + n1 + " X " + n2 + " = " + multiplicar(n1, n2));
                            ultimaConta = multiplicar(n1, n2);
                            break;
                        case "/":
                            System.out.println("Divisão: " + n1 + " / " + n2 + " = " + dividir(n1, n2));
                            ultimaConta = dividir(n1, n2);
                            break;
                        case "%":
                            System.out.println("Resto: " + n1 + " % " + n2 + " = " + resto(n1, n2));
                            ultimaConta = resto(n1, n2);
                            break;
                        default:
                            System.out.println("Operação inválida!");
                    }
                    String contaHistorico = entrada + " = " + ultimaConta;
                    historico.add(contaHistorico);
                }
            }catch(NumberFormatException e){
                System.out.println("ERRO: Digite no formato correto. Ex: 10 + 10");
            }catch(ArrayIndexOutOfBoundsException e){
                System.out.println("ERRO: Digite TUDO separado por ESPAÇOS");
            }
            System.out.print("Deseja realizar outra operação (S/N)? ");
            resposta = leitor.next().toUpperCase().charAt(0);
            leitor.nextLine();
        } while (resposta == 'S');
        System.out.println("Calculadora encerrada");
        leitor.close();
    }

    public static double somar(double n1, double n2) {
        return n1 + n2;
    }
    public static double subtrair(double n1, double n2) {
        return n1 - n2;
    }
    public static double multiplicar(double n1, double n2) {
        return n1 * n2;
    }
    public static double dividir(double n1, double n2) {
        return n1 / n2;
    }
    public static double resto(double n1, double n2) {
        return n1 % n2;
    }
}