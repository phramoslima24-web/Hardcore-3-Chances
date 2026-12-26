# Hardcore 3 Chances

Mod para **Minecraft 26.3 + Forge 66.1.12 + Java 25**.

## Regras implementadas no código
- Cada jogador recebe 3 chances ao entrar pela primeira vez em um mundo Hardcore.
- O contador é individual e salvo no NBT persistente do jogador.
- As duas primeiras mortes são canceladas no servidor; o jogador recupera a vida e retorna ao ponto de renascimento salvo no mesmo mundo/dimensão ou ao spawn geral.
- A terceira morte é definitiva; em Hardcore, o fluxo vanilla do jogo coloca o jogador em espectador.
- O contador é copiado no evento de clonagem e jogadores com zero chances voltam em espectador.
- As regras são processadas no servidor, portanto valem também em multiplayer.

## Compilação automática
O workflow `.github/workflows/build.yml` baixa o MDK oficial `26.3-66.1.12`, usa Java 25 e compila com o Gradle Wrapper incluído no MDK. O JAR aparece como artefato na execução do GitHub Actions.

## Limitações importantes desta entrega
- O retorno usa o ponto de renascimento salvo quando ele pertence à dimensão atual; caso contrário, usa o spawn geral. O comportamento de cama/âncora deve ser validado no jogo nesta versão.
- O evento de morte cancelado mantém o mesmo jogador vivo e não executa o respawn vanilla nas duas primeiras chances.
- Este ambiente não conseguiu baixar o MDK nem executar Gradle; portanto, o código ainda precisa passar pelo build do GitHub Actions e por teste em mundo de cópia antes de ser considerado validado.
- Este mod não corrige por si só o crash `LootModifierManager` do relatório. O crash não aponta o mod como suspeito (`Suspected Mods: NONE`); é uma investigação separada de compatibilidade/inicialização de recursos.

## Instalação
Depois que o GitHub Actions concluir com sucesso, baixe o artefato `Hardcore3Chances-Forge-66.1.12`, extraia o JAR e coloque-o na pasta `mods` do perfil Forge 26.3.
