# Hardcore 3 Chances — Minecraft Java 26.3 / Forge 66.1.3

Este é um **projeto-fonte inicial**, não um `.jar` compilado.

## Regras planejadas
- Cada jogador começa com 3 chances por mundo.
- Ao morrer, perde 1 chance e recebe uma mensagem em português.
- Com chances restantes, deve voltar ao ponto de renascimento válido (cama/âncora); sem ponto válido, ao spawn do mundo.
- Ao chegar a zero, fica definitivamente fora da partida (modo espectador/bloqueio de retorno).
- O contador deve ser salvo no mundo e ser individual no multiplayer.

## Como transformar em mod instalável
1. Baixe o MDK oficial do Forge **26.3-66.1.3**.
2. Extraia o MDK em uma pasta.
3. Copie a pasta `src` deste projeto para dentro da pasta do MDK, substituindo apenas os arquivos de exemplo.
4. Confira o `modid` `hardcore3chances` e a classe principal no MDK.
5. Compile com `gradlew build` (Windows: `gradlew.bat build`).
6. O `.jar` será gerado em `build/libs`.

Documentação oficial do processo: https://docs.minecraftforge.net/en/latest/gettingstarted/

## Importante
O sistema de morte/renascimento do Hardcore mudou em versões recentes. Este pacote não foi compilado nem testado nesta sessão e, portanto, **não deve ser tratado como um mod pronto**. O MDK oficial fornece os metadados e a configuração Gradle exatos da versão instalada; implemente e teste os eventos de morte, cópia de dados do jogador e posição de renascimento nessa base antes de usar em um mundo importante.


## Compilação automática pelo GitHub Actions

O repositório inclui `.github/workflows/build.yml`. Ao enviar (`push`) alterações para
`main` ou `master`, abrir um pull request ou executar manualmente o workflow,
o GitHub Actions baixa o MDK Forge `26.3-66.1.3`, coloca a pasta `src` do projeto
dentro dele e executa `gradlew clean build`.

Para baixar o resultado:
1. Abra a aba **Actions** do repositório no GitHub.
2. Entre na execução concluída com sucesso.
3. Na seção **Artifacts**, baixe `Hardcore3Chances`.
4. O arquivo `.jar` estará dentro do ZIP do artefato.

**Atenção:** o workflow prepara e compila a estrutura do Forge, mas não implementa
as regras de três chances. O código-fonte enviado ainda é um ponto de partida;
a compilação bem-sucedida não significa que as mecânicas estejam prontas.
