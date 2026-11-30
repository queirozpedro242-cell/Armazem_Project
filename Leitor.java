import java.util.Scanner;

//try e catch servem pro código verificar erros sem fechar, se encontrar retorna false.

public class Leitor {
    private static Scanner sc = new Scanner(System.in);

    public static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        if (!sc.hasNextLine()) {
            System.exit(0);
        }
        return sc.nextLine().trim();
    }

    public static int lerInteiro(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero inteiro.");
            }
        }
    }

    public static double lerDecimal(String mensagem) {
        while (true) {
            try {
                return Double.parseDouble(lerTexto(mensagem).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero.");
            }
        }
    }

    public static boolean lerSimNao(String mensagem) {
        while (true) {
            String resposta = lerTexto(mensagem + " (s/n): ");
            if (resposta.equalsIgnoreCase("s")) {
                return true;
            }
            if (resposta.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Responda com s ou n.");
        }
    }

    public static Data lerData(String mensagem) {
        while (true) {
            String[] partes = lerTexto(mensagem).split("/");
            if (partes.length == 3) {
                try {
                    int dia = Integer.parseInt(partes[0]);
                    int mes = Integer.parseInt(partes[1]);
                    int ano = Integer.parseInt(partes[2]);
                    if (Data.dataValida(dia, mes, ano)) {
                        return new Data(dia, mes, ano);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Use apenas numeros.");
                }
            }
            System.out.println("Data invalida.");
        }
    }
}
