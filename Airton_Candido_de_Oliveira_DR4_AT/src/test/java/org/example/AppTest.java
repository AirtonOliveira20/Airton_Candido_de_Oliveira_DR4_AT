package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static junit.framework.Assert.assertEquals;


public class AppTest
{

    private ClassificadorDeInteiros classificador;

    @BeforeEach
    void setUp() {
        classificador = new ClassificadorDeInteiros();
    }

    @Test
    @DisplayName("Teste para classificar número inteiro como Alto")
    void classificarComoCasoALTO() {
        ClassificacaoDeInteiros resultado = classificador.classificarInteiro(11);

        assertEquals(ClassificacaoDeInteiros.ALTO, resultado);
    }
    @Test
    @DisplayName("Teste para classificar número inteiro como Médio")
    void classificarComoCasoMEDIO() {
        ClassificacaoDeInteiros resultado = classificador.classificarInteiro(10);

        assertEquals(ClassificacaoDeInteiros.MEDIO, resultado);
    }
    @Test
    @DisplayName("Teste para classificar número inteiro como Raro")
    void classificarComoCasoRARO() {
        ClassificacaoDeInteiros resultado = classificador.classificarInteiro(-9999);

        assertEquals(ClassificacaoDeInteiros.CASO_RARO, resultado);
    }
    @Test
    @DisplayName("Teste para classificar número inteiro como Baixo")
    void classificarComoCasoBAIXO() {
        ClassificacaoDeInteiros resultado = classificador.classificarInteiro(1);

        assertEquals(ClassificacaoDeInteiros.BAIXO, resultado);
    }


}
