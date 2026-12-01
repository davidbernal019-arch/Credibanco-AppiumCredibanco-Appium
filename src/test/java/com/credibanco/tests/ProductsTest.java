
package com.credibanco.tests;

import com.credibanco.pages.PaymentPage;
import com.credibanco.pages.ProductsPage;
import com.credibanco.pages.ProductDetailsPage;
import com.credibanco.pages.CartPage;
import com.credibanco.pages.CheckoutPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.credibanco.config.DriverManager;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;


public class ProductsTest extends BaseTest {

    @Test(description = "Validar que se visualice el catálogo de productos")
    public void shouldDisplayProductsCatalog() {

        ProductsPage productsPage = new ProductsPage();

        Assert.assertTrue(
                productsPage.isProductsScreenDisplayed(),
                "El catálogo de productos no se visualizó correctamente."
        );
    }

    @Test(description = "Validar que se visualice el detalle de un producto")
    public void shouldDisplayProductDetails() {

        ProductsPage productsPage = new ProductsPage();
        ProductDetailsPage productDetailsPage = new ProductDetailsPage();

        productsPage.selectFirstProduct();

        Assert.assertTrue(
                productDetailsPage.isProductDetailsDisplayed(),
                "El detalle del producto no se visualizó correctamente."
        );
    }

    @Test(description = "Validar que se agregue un producto al carrito con cantidad 2")
    public void shouldAddProductToCartWithQuantityTwo() {

        ProductsPage productsPage = new ProductsPage();
        ProductDetailsPage productDetailsPage = new ProductDetailsPage();
        CartPage cartPage = new CartPage();

        productsPage.selectFirstProduct();

        Assert.assertTrue(
                productDetailsPage.isProductDetailsDisplayed(),
                "No se abrió el detalle del producto."
        );

        productDetailsPage.increaseQuantity();
        productDetailsPage.addProductToCart();
        productDetailsPage.openCart();

        Assert.assertEquals(
                cartPage.getQuantity(),
                "2 Items",
                "La cantidad de productos en el carrito no es 2."
        );
    }

    @Test(description = "Validar navegación al formulario de datos de envío")
    public void shouldNavigateToShippingForm() {

        ProductsPage productsPage = new ProductsPage();
        ProductDetailsPage productDetailsPage = new ProductDetailsPage();
        CartPage cartPage = new CartPage();
        CheckoutPage checkoutPage = new CheckoutPage();

        productsPage.selectFirstProduct();

        productDetailsPage.increaseQuantity();
        productDetailsPage.addProductToCart();
        productDetailsPage.openCart();

        cartPage.proceedToCheckout();

        checkoutPage.login();

        Assert.assertTrue(checkoutPage.isShippingFormDisplayed(),
                "No se visualizó el formulario de datos de envío.");
    }

    @Test(description = "Validar diligenciamiento de envío, pago y navegación a revisión del pedido")
    public void shouldCompleteShippingInformationAndContinueToPayment() {

        ProductsPage productsPage = new ProductsPage();
        ProductDetailsPage productDetailsPage = new ProductDetailsPage();
        CartPage cartPage = new CartPage();
        CheckoutPage checkoutPage = new CheckoutPage();
        PaymentPage paymentPage = new PaymentPage();

        productsPage.selectFirstProduct();

        productDetailsPage.increaseQuantity();
        productDetailsPage.addProductToCart();
        productDetailsPage.openCart();

        cartPage.proceedToCheckout();
        checkoutPage.login();

        Assert.assertTrue(
                checkoutPage.isShippingFormDisplayed(),
                "No se visualizó el formulario de envío."
        );

        checkoutPage.enterShippingInformation(
                "Rebecca Winter",
                "Mandorley 112",
                "Truro",
                "89750",
                "Cornwall",
                "United Kingdom"
        );

        checkoutPage.continueToPayment();

        paymentPage.enterPaymentInformation(
                "Rebecca Winter",
                "3258125675687891",
                "03/30",
                "123"
        );

        paymentPage.selectSameBillingAddress();

        paymentPage.reviewOrder();
        paymentPage.placeOrder();
        WebDriverWait wait = new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(20)
        );

        boolean confirmationDisplayed = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.id("com.saucelabs.mydemoapp.android:id/completeTV")
                )
        ).isDisplayed();

        Assert.assertTrue(
                confirmationDisplayed,
                "No se mostró la confirmación de compra."
        );

        paymentPage.continueShopping();
    }
}
