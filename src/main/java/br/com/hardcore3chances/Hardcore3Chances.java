package br.com.hardcore3chances;

import net.minecraftforge.fml.common.Mod;

/**
 * Ponto de entrada do mod.
 *
 * O comportamento de morte/renascimento precisa ser ligado aos eventos
 * e APIs de dados persistentes da versão exata do MDK Forge 26.3-66.1.3.
 * Este arquivo é deliberadamente um ponto de partida, não uma implementação
 * funcional de vidas: não altera o Hardcore até os eventos serem adicionados.
 */
@Mod(Hardcore3Chances.MOD_ID)
public final class Hardcore3Chances {
    public static final String MOD_ID = "hardcore3chances";

    public Hardcore3Chances() {
        // Registrar aqui os listeners de morte, clonagem e respawn
        // usando as assinaturas presentes no MDK Forge 26.3-66.1.3.
    }
}
