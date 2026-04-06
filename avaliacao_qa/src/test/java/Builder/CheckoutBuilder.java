package Builder;

import Page.CheckoutPO;

/** Classe que sabe construir ou adicionar um produto na tela. */
public class CheckoutBuilder {

    private String nome = "teste";
    private String sobrenome = "teste2";
    private String zip = "0000";

    private CheckoutPO checkoutPO;

    /** Construtor do ProdutoBuilder que recebe a página de controle de produtos. */
    public CheckoutBuilder(CheckoutPO checkoutPO) {
        this.checkoutPO = checkoutPO;
    }

    /**
     * Método que sabe adicionar um nome ao Builder.
     * 
     * @param nome Nome que será adicionado.
     * @return Retorna a própria classe ProdutoBuilder.
     */
    public CheckoutBuilder adicionarNome(String nome) {
        this.nome = nome;
        return this;
    }
    /**
     * Método que sabe adicionar um sobrenome ao Builder.
     * 
     * @param sobrenome Sobrenome que será adicionado.
     * @return Retorna a própria classe ProdutoBuilder.
     */
    public CheckoutBuilder adicionarSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
        return this;
    }
    /**
     * Método que sabe adicionar um zip ao Builder.
     * 
     * @param zip ZIP que será adicionado.
     * @return Retorna a própria classe ProdutoBuilder.
     */
    public CheckoutBuilder adicionarZIP(String zip) {
        this.zip = zip;
        return this;
    }

   
    /**
     * Método que constrói as informações. Ou seja, informa as informações de endereço
     * para a entrega
     */
    public void builder() {

        checkoutPO.escrever(checkoutPO.inputNome, nome);
        checkoutPO.escrever(checkoutPO.inputSobrenome, sobrenome);
        checkoutPO.escrever(checkoutPO.inputZIP, zip);

        checkoutPO.buttonContinue.click();
    }

}
