import java.util.Scanner;
import java.util.ArrayList;
import java.lang.Math;

public class Calculadora {
    static double ultimaConta = 0;

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        char resposta;
        String entrada = "Nenhuma";
        ArrayList<String> historico = new ArrayList<>();

        do {
            mostrarMenu(entrada, ultimaConta);
            try {
                System.out.print("Informe a operação completa desejada: ");
                entrada = leitor.nextLine();

                if (entrada.equalsIgnoreCase("h") || entrada.equalsIgnoreCase("historico")) {
                    mostrarHistorico(historico);
                } else {
                    processarConta(entrada, historico);
                }
            } catch (Exception e) {
                System.out.println("ERRO INESPERADO: " + e.getMessage());
            }

            System.out.print("Deseja realizar outra operação (S/N)? ");
            resposta = leitor.next().toUpperCase().charAt(0);
            leitor.nextLine();

        } while (resposta == 'S');

        System.out.println("Calculadora encerrada");
        leitor.close();
    }

    public static void processarConta(String entrada, ArrayList<String> historico) {
        try{
            String[] pedacos = entrada.split(" ");
            boolean contaValida = true;
            if (pedacos[0].equalsIgnoreCase("r")) {
                if (pedacos.length > 2) {
                    System.out.println("ERRO: Formato inválido.");
                    contaValida = false;
                } else {
                    double n1 = lerNumero(pedacos[1]);
                    System.out.println("√(" + n1 + ") = " + raiz(n1));
                    ultimaConta = raiz(n1);
                }
            }
            else {
                double n1 = lerNumero(pedacos[0]);
                double n2 = (pedacos.length > 2) ? lerNumero(pedacos[2]) : 0;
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
                            if (n2 == 0) {
                                System.out.println("ERRO: Não existe divisão por zero!");
                                contaValida = false;
                            } else {
                                System.out.println("Divisão: " + n1 + " / " + n2 + " = " + dividir(n1, n2));
                                ultimaConta = dividir(n1, n2);
                            }
                        break;
                        case "%":
                            System.out.println("Resto: " + n1 + " % " + n2 + " = " + resto(n1, n2));
                            ultimaConta = resto(n1, n2);
                            break;
                        case "^":
                            System.out.println("Potência de " + n1 + " ^ " + n2 + " = " + potencia(n1, n2));
                            ultimaConta = potencia(n1, n2);
                            break;
                        case "!":
                            if(n1 < 0) {
                                System.out.println("ERRO: Fatorial só aceita números positivos");
                                contaValida = false;
                            }
                            else {
                                System.out.println("Fatorial de " + n1 + " = " + fatorial(n1));
                                ultimaConta = fatorial(n1);
                                break;
                            }
                        default:
                            System.out.println("Operação inválida!");
                            contaValida = false;
                    }
                }
            if (contaValida) {
                String contaHistorico = entrada + " = " + ultimaConta;
                historico.add(contaHistorico);
            }

            } catch (NumberFormatException e) {
                System.out.println("ERRO: Número inválido. Digite '10 + 10' ou 'r 25' ou '5 !'.");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("ERRO: Formato incompleto. Não esqueça dos espaços!");
            }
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

    public static double raiz(double n1) {
        return Math.sqrt(n1);
    }

    public static double potencia(double n1, double n2) {
        return Math.pow(n1, n2);
    }

    public static double fatorial(double n1){
        if (n1 < 0) return -1;
        if (n1 == 0) return 1;

        double resultado = 1;

        for (int i=1; i <= (int)n1; i++) {
            resultado = resultado * i;
        }
        return resultado;
    }

    public static void mostrarMenu(String entrada, double ultima) {
        System.out.println("\n=== CALCULADORA ===");
        System.out.println("SÍMBOLO | OPERAÇÃO\n   +    | ADIÇÃO\n   -    | SUBTRAÇÃO\n   *    | MULTIPLICAÇÃO\n   /    | DIVISÃO\n   %    | RESTO\n   r    | RAIZ (Ex: r 25)\n   ^    | POTÊNCIA\n   !    | FATORIAL\n   H    | HISTÓRICO\n  ans   | VALOR DA ÚLTIMA CONTA\n");
        System.out.println("=====================");
        System.out.println("| ÚLTIMA CONTA: " + entrada + " = " + ultima + " |");
    }

    public static void mostrarHistorico(ArrayList<String> lista) {
        System.out.println("\n=== HISTÓRICO DE CONTAS ===");
        if (lista.isEmpty()) {
            System.out.println("Nenhuma conta realizada ainda.");
        } else {
            for (String item : lista) {
                System.out.println(item);
            }
        }
    }
    public static double lerNumero(String texto) {
        if (texto.equalsIgnoreCase("ans")) {
            return ultimaConta;
        }
        return Double.parseDouble(texto);
    }
}