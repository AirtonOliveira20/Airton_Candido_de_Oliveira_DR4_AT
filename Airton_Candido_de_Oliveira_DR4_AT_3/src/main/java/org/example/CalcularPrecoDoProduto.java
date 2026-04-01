package org.example;

public class CalcularPrecoDoProduto {
    public static final double DESCONTO_FERIADO = 0.05;
    public static final double DESCONTO_CLIENTE_TIPO_1= 0.10;
    public static final double DESCONTO_CLIENTE_TIPO_2 = 0.15;
    public static final double DESCONTO_PADRAO = 0.00;


    public double calcularPrecoFinalDeProduto(double precoSemDesconto, int tipoDeCliente, boolean descontoSeForFeriado) {

        return calcularDescontoDoProduto(precoSemDesconto, tipoDeCliente, descontoSeForFeriado);
    }

    private static double calcularDescontoDoProduto(double precoSemDesconto, int tipoDeCliente, boolean descontoSeForFeriado) {
        double totalDesconto = calcularDescontoPorTipoCliente(tipoDeCliente) + descontoPorFeriado(descontoSeForFeriado);
        return precoSemDesconto * (1 - totalDesconto);

    }

    private static double descontoPorFeriado(boolean descontoSeForFeriado){
        if(descontoSeForFeriado){
            return DESCONTO_FERIADO;
        } else {
            return DESCONTO_PADRAO;
        }
    }

    private static double calcularDescontoPorTipoCliente(int tipoDeCliente){
        switch (tipoDeCliente) {
            case 1:
                return DESCONTO_CLIENTE_TIPO_1;
            case 2:
                return DESCONTO_CLIENTE_TIPO_2;
            default:
                return DESCONTO_PADRAO;
        }
    }
}
