# language: pt
Funcionalidade: Desconectar da conta do Swag Labs

  #Cenário Positivo
  Cenário: Desconectar da conta do Swag Labs pela função logout
    Dado que o usuário está conectado na sua conta do site Swag Labs
    Quando clicar no menu hamburguer
    E clicar em logout
    Então o usuário deve desconectar da sua conta
    E voltar para a página de login
