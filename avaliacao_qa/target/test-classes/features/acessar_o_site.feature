# language: pt
Funcionalidade: Acessar a página principal do site

  Contexto: Dado que o usuário está na página de login

  #Cenário Positivo
  Cenário: Deve acessar a página principal ao entrar com login e senha corretos
    Quando inserir login e senha corretos nos respectivos campos
    Então o usuário deve acessar a página principal do site
    
  #Cenário Negativo
  Cenário: NÃO deve acessar a página principal ao entrar com login e senha incorretos.
    Quando inserir login e senha incorretos nos respectivos campos
    Então o acesso ao site deve ser negado para o usuário
    E uma mensagem de erro deve aparecer
