public class Data {
    private static Data hoje;
    private int dia = 1;
    private int mes = 1;
    private int ano = 2000;

    public Data() {
    }

    public Data(int dia, int mes, int ano) {
        if (dataValida(dia, mes, ano)) {
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
        } else {
            System.out.println("Erro: data invalida.");
        }
    }

    public static boolean dataValida(int dia, int mes, int ano) {
        if (ano < 1900 || ano > 9999 || mes < 1 || mes > 12 || dia < 1) {
            return false;
        }
        int[] diasDoMes = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        boolean bissexto = (ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0;
        if (mes == 2 && bissexto) {
            return dia <= 29;
        }
        return dia <= diasDoMes[mes - 1];
    }

    public static Data getHoje() {
        return hoje;
    }

    public static void setHoje(Data data) {
        hoje = data;
    }

    public boolean antesDe(Data outra) {
        if (ano != outra.ano) {
            return ano < outra.ano;
        }
        if (mes != outra.mes) {
            return mes < outra.mes;
        }
        return dia < outra.dia;
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", dia, mes, ano);
    }
}