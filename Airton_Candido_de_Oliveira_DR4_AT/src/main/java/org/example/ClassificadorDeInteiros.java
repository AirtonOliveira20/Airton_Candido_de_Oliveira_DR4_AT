package org.example;

public class ClassificadorDeInteiros {


public void exibirClassificacaoDoInteiro(int numeroInteiro){
    ClassificacaoDeInteiros status = classificarInteiro(numeroInteiro);

    debug(numeroInteiro, status);

    System.out.println(status.getDescricao());

}


    public ClassificacaoDeInteiros classificarInteiro(int numeroInteiro){
        if(numeroInteiro > 10) {
            return ClassificacaoDeInteiros.ALTO;

        } else if (numeroInteiro == 10) {
            return ClassificacaoDeInteiros.MEDIO;

        } else if (numeroInteiro == -9999) {
            return ClassificacaoDeInteiros.CASO_RARO;

        } else {
            return ClassificacaoDeInteiros.BAIXO;
        }

    }

    private void debug(int numeroInteiro, ClassificacaoDeInteiros classificacaoDeInteiros) {
        System.out.println("numeroInteiro = " + numeroInteiro);
    }
}
