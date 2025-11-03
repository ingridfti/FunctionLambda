/* A UpperCaseName é um transformador (ou mapeador) que pega um objeto Product
e o converte em uma String contendo o nome desse produto em caixa alta */

package util;

import java.util.function.Function;

import entities.Product;

// funcionalidade de implementaçao Function
public class UpperCaseName implements Function<Product, String> {

    @Override
    public String apply(Product p) {
        return p.getName().toUpperCase();
    }
}