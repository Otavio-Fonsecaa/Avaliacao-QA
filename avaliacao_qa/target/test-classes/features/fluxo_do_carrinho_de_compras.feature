# language: pt
Funcionalidade: Gerenciar o fluxo do carrinho de compras

  #Cenário Positivo
  Cenário: Deve adicionar produtos ao carrinho de compras
    Dado que o usuário escolheu um ou mais produtos para comprar
    Quando clicar no botão "add to cart"
    Então os produtos devem ser adicionados ao carrinho de compras
    E o botão "add to cart" deve se transformar no botão "remove"
    E um número representando a quantidade de produtos deve aparecer no ícone do carrinho
    
  #Cenário Negativo
  Cenário: Deve remover produtos do carrinho de compras
    Dado que o usuário já adicionou um produto ao carrinho
    Quando o usuário clicar no botão "remove" do mesmo produto
    Então o produto deve ser removido do carrinho de compras
    E o botão "remove" deve se transformar no botão "add to cart"
    E o número de itens no carrinho deve diminuir
