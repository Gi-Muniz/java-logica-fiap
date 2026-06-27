/*
 * Programa: Comparador de Precos
 * Objetivo: Simular os precos de 12 produtos em 5 lojas diferentes
 * e identificar o produto mais caro e o mais barato.
 *
 * Conceitos praticados:
 * - matrizes bidimensionais
 * - lacos de repeticao
 * - arrays
 * - comparacao de maior e menor valor
 * - saida formatada
 */

public class ComparadorPrecos {

    public static void main(String[] args) {

        double[][] precos = new double[12][5];

        String[] produtos = {
                "Arroz", "Feijao", "Macarrao", "Acucar",
                "Cafe", "Leite", "Oleo", "Farinha",
                "Molho de Tomate", "Sal", "Manteiga", "Queijo"
        };

        String[] lojas = {
                "Loja A", "Loja B", "Loja C", "Loja D", "Loja E"
        };

        int indiceProdutoMaisCaro = 0;
        int indiceLojaMaisCara = 0;
        int indiceProdutoMaisBarato = 0;
        int indiceLojaMaisBarata = 0;

        double maiorPreco;
        double menorPreco;

        // Entrada de dados simulada: precos de 12 produtos em 5 lojas
        for (int produto = 0; produto < produtos.length; produto++) {
            System.out.println("----- " + produtos[produto] + " -----");

            for (int loja = 0; loja < lojas.length; loja++) {
                precos[produto][loja] = Math.random() * 200;

                System.out.printf("%s: R$ %.2f%n", lojas[loja], precos[produto][loja]);
            }

            System.out.println();
        }

        maiorPreco = precos[0][0];
        menorPreco = precos[0][0];

        // Processamento: identificacao do maior e do menor preco
        for (int produto = 0; produto < produtos.length; produto++) {
            for (int loja = 0; loja < lojas.length; loja++) {

                if (precos[produto][loja] > maiorPreco) {
                    maiorPreco = precos[produto][loja];
                    indiceProdutoMaisCaro = produto;
                    indiceLojaMaisCara = loja;
                }

                if (precos[produto][loja] < menorPreco) {
                    menorPreco = precos[produto][loja];
                    indiceProdutoMaisBarato = produto;
                    indiceLojaMaisBarata = loja;
                }
            }
        }

        // Saida de dados
        System.out.println("-----------------------------------");
        System.out.println("RESULTADO DA COMPARACAO DE PRECOS");
        System.out.println("-----------------------------------");

        System.out.println();

        System.out.println("Produto mais barato:");
        System.out.println("Produto: " + produtos[indiceProdutoMaisBarato]);
        System.out.println("Loja: " + lojas[indiceLojaMaisBarata]);
        System.out.printf("Preco: R$ %.2f%n", menorPreco);

        System.out.println();

        System.out.println("Produto mais caro:");
        System.out.println("Produto: " + produtos[indiceProdutoMaisCaro]);
        System.out.println("Loja: " + lojas[indiceLojaMaisCara]);
        System.out.printf("Preco: R$ %.2f%n", maiorPreco);
    }
}