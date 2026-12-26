# Três Chances (Minecraft 26.3, Forge 66.1.12)

No hardcore você tem 3 vidas. Na 1ª e na 2ª morte aparece "-1 chance", os itens caem
e você volta para a cama ou para o spawn. Na 3ª, a morte é definitiva.

ATENÇÃO: este código ainda não foi compilado nem testado no jogo.
Teste em um mundo novo antes de usar no seu mundo principal.

## Gerar o .jar pelo GitHub (sem instalar nada)
1. Crie um repositório no GitHub e envie o conteúdo desta pasta, incluindo a pasta `.github`.
2. Abra a aba Actions e espere "Compilar mod" terminar.
3. Baixe `treschances-jar` e coloque o .jar na pasta `mods`.

## Gerar no computador
Com Java 25 e Gradle 9.7.1, rode `gradle build`. O .jar fica em `build/libs`.
