package com.practice.marketplace

/**
 * Abstract class representing an action in the marketplace.
 * It defines a method to execute the action on a cart, optionally with a product.
 */
abstract class MarketplaceAction {
    abstract fun execute(cart: Cart, product: Product? = null)
}

/**
 * Concrete action to add a product to the cart.
 * It overrides the execute method to perform the addition and print a confirmation message.
 *
 * if the product is null, no action is taken.
 *
 * @param cart The shopping cart to which the product will be added.
 * @param product The product to be added to the cart.
 */
// ДОДАНО : MarketplaceAction() і тіло класу
class AddProductAction : MarketplaceAction() {
    override fun execute(cart: Cart, product: Product?) {
        if (product != null) {
            cart.addProduct(product)
            println("'${product.name}' додано до корзини.")
        }
    }
}

/**
 * Concrete action to remove a product from the cart.
 * It overrides the execute method to perform the removal and print a confirmation message.
 *
 * if the product is null, no action is taken.
 *
 * @param cart The shopping cart to which the product will be added.
 * @param product The product to be added to the cart.
 */
// ДОДАНО : MarketplaceAction() і тіло класу
class RemoveProductAction : MarketplaceAction() {
    override fun execute(cart: Cart, product: Product?) {
        if (product != null) {
            cart.removeProduct(product)
            println("'${product.name}' видалено з корзини.")
        }
    }
}

/**
 * Concrete action to view the cart contents.
 * It overrides the execute method to perform the removal and print a confirmation message.
 * if the product is null, no action is taken.
 * @param cart The shopping cart from which the product will be removed.
 * @param product The product to be removed from the cart.
 */
// ДОДАНО : MarketplaceAction() і тіло класу
class ViewCartAction : MarketplaceAction() {
    override fun execute(cart: Cart, product: Product?) {
        cart.printCart()
    }
}