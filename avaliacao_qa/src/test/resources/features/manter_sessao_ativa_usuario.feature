# language: pt
Funcionalidade: Manter a sessão ativa do usuário

  #Cenário Alternativo
  Cenário: Permanecer com a sessão ativa após fechar a aba do navegador
    Dado que o usuário está conectado na sua conta do site Swag Labs
    Quando o usuário fechar a aba do Swag Labs pelo botão "x" da aba do navegador
    E abrir o site Swag Labs novamente
    Então a sessão do usuário deve continuar ativa
