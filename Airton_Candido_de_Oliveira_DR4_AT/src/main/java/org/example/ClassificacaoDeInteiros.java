package org.example;


public enum ClassificacaoDeInteiros {
    ALTO("ALTO"),
    MEDIO("MEDIO"),
    BAIXO("BAIXO"),
    CASO_RARO("CASO RARO");

    private final String descricaoDaClassificacaoDoInteiro;

    ClassificacaoDeInteiros(String descricaoDaClassificacaoDoInteiro) {
        this.descricaoDaClassificacaoDoInteiro = descricaoDaClassificacaoDoInteiro;
    }

    public String getDescricao() {
        return descricaoDaClassificacaoDoInteiro;
    }
}
