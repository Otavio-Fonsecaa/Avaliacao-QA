# Projeto de Automação de Testes - SauceDemo

Este projeto serve como minha avaliação para a entrada no setor de QA na IBM. Ele contém a automação de testes para o site SauceDemo, cobrindo os fluxos de acesso, gestão de produtos e segurança da conta.

## Tecnologias Utilizadas

* Linguagem: Java
* Framework: JUnit 4
* Ferramenta: Selenium WebDriver
* Padrão: Page Object Model (POM)

## Estrutura do Projeto

O projeto utiliza o padrão Page Object Model (POM) para organizar o código:

* Page: Classes que mapeiam os elementos da tela (BasePage, LoginPO, LogoutPO e classes do Carrinho).
* Test: Classes que contêm a lógica dos testes (BaseTest, LogoutTest e CarrinhoComprasTest).

## Funcionalidades Testadas

1. Login: Validação de entrada no sistema com utilizadores autorizados.
2. Logout: Encerramento de sessão através do menu lateral e confirmação de redirecionamento.
3. Carrinho de Compras: Adição de itens ao carrinho, validação de valores e fluxo de finalização de compra (checkout).
4. Segurança: Verificação de bloqueio de acesso a páginas internas para utilizadores não autenticados.

## Configurações e Estabilidade

Para garantir que os testes funcionem corretamente, foi aplicada a seguinte configuração:

* Modo Anônimo: O Chrome é iniciado com a opção --incognito para evitar pop-ups de salvar senha ou avisos de segurança que podem travar a automação.
* Driver: O arquivo chromedriver.exe encontra-se na pasta src/test/resources/drivers. O caminho deve ser ajustado na classe BaseTest conforme a localização no computador de execução.

## Como Executar

1. Importe o projeto para o seu ambiente de desenvolvimento (VS Code ou Eclipse).
2. Verifique se as dependências do Selenium e JUnit 4 estão configuradas no projeto.
3. Ajuste a variável CAMINHO_DRIVER na classe BaseTest.java.
4. Execute as classes presentes na pasta src/test/java/Test utilizando o executor do JUnit.

## Autor

Otávio Fonseca