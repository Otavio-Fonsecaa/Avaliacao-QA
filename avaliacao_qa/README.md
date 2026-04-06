# Projeto de Automacao de Testes - SauceDemo

Este projeto serve como minha avaliação para a entrada no setor de QA na IBM. Ele contem a automacao de testes para o site SauceDemo, cobrindo os fluxos de acesso, gestao de produtos e seguranca da conta.

## Tecnologias Utilizadas

* Linguagem: Java
* Framework: JUnit 4
* Ferramenta: Selenium WebDriver
* Padrao: Page Object Model (POM)

## Estrutura do Projeto

O projeto utiliza o padrao Page Object Model (POM) para organizar o código:

* Page: Classes que mapeiam os elementos da tela (BasePage, LoginPO, LogoutPO e classes do Carrinho).
* Test: Classes que contêm a lógica dos testes (BaseTest, LogoutTest e CarrinhoComprasTest).

## Funcionalidades Testadas

1. Login: Validacao de entrada no sistema com utilizadores autorizados.
2. Logout: Encerramento de sessao atraves do menu lateral e confirmacao de redirecionamento.
3. Carrinho de Compras: Adicao de itens ao carrinho, validacao de valores e fluxo de finalizacao de compra (checkout).
4. Seguranca: Verificacao de bloqueio de acesso a paginas internas para utilizadores nao autenticados.

## Configuracoes e Estabilidade

Para garantir que os testes funcionem corretamente, foi aplicada a seguinte configuracao:

* Modo Anonimo: O Chrome e iniciado com a opcao --incognito para evitar pop-ups de salvar senha ou avisos de seguranca que podem travar a automacao.
* Driver: O arquivo chromedriver.exe encontra-se na pasta src/test/resources/drivers. O caminho deve ser ajustado na classe BaseTest conforme a localizacao no computador de execucao.

## Como Executar

1. Importe o projeto para o seu ambiente de desenvolvimento (VS Code ou Eclipse).
2. Verifique se as dependencias do Selenium e JUnit 4 estao configuradas no projeto.
3. Ajuste a variavel CAMINHO_DRIVER na classe BaseTest.java.
4. Execute as classes presentes na pasta src/test/java/Test utilizando o executor do JUnit.

## Autor

Otavio Fonseca