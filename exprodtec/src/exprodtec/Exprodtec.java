/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exprodtec;

/**
 *
 * @author crisf
 */
public class Exprodtec {

    /**
     * @param args the command line arguments
     */
   

    public static void main(String[] args) {

        // Cria dois objetos de ProdutoTecnologia
        ProdutoTecnologia produto1 = new ProdutoTecnologia(
                "Smartphone X",
                "MarcaA",
                2500.00,
                10
        );

        ProdutoTecnologia produto2 = new ProdutoTecnologia(
                "Notebook Y",
                "MarcaB",
                4500.00,
                5
        );

        // Exibe os dados dos produtos
        produto1.exibirProduto();
        produto2.exibirProduto();
    }
}
