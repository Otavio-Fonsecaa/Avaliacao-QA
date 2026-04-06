# language: pt
Funcionalidade: Finalizar a compra

  #Cenário Positivo
  Cenário: Deve finalizar a compra com o carrinho cheio
    Dado que o usuário tem um ou mais produtos no carrinho de compras
    Quando clicar no botão "checkout"
    E for encaminhado para a página de checkout
    E preencher os respectivos campos com seus dados para entrega
    E clicar em "finish"
    Então a compra deve ser finalizada

  #Cenário Alternativo
  Cenário: Deve finalizar a compra com o carrinho vazio
    Dado que o usuário não tem nenhum produto no carrinho de compras
    Quando clicar no botão "checkout"
    E for encaminhado para a página de checkout
    E preencher os respectivos campos com seus dados para entrega
    E clicar em "finish"
    Então a compra deve ser finalizada
