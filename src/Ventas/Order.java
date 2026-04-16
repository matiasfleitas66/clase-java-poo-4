package Ventas;

public class Order
{
    public final int MAX_PRODUCTS = 10;

    private Product[] products;
    private int countProducts;
    // private int countOrders;
    private int idOrder;
    private static int lastIdOrder;

    public Order()
    {
        this.products = new Product[this.MAX_PRODUCTS];
        this.countProducts = 0;
        // this.countOrders = 0;
        this.idOrder = Order.lastIdOrder;

        Order.lastIdOrder++;
    }

    public Double calculateTotal()
    {
        Double total = 0.0;

        for (int i = 0; i < this.countProducts; i++)
        {
            total += this.products[i].getPrice();
        }

        return total;
    }

    public void addProduct(Product p)
    {
        if (this.countProducts == this.MAX_PRODUCTS)
        {
            return;
        }

        this.products[this.countProducts] = p;
        this.countProducts++;
    }

    public void showOrders()
    {
        System.out.println("================");
        System.out.println("ORDEN: #" + this.idOrder);
        // System.out.println("NUM. ORDEN: " + this.countOrders);
        System.out.println("NUM. PRODUCTOS: " + this.countProducts + " / " + this.MAX_PRODUCTS);
        System.out.println("----------------");

        for (int i = 0; i < this.countProducts; i++)
        {
            var product = this.products[i];

            System.out.println("- " + product.toString());
        }

        System.out.println("TOTAL: " + this.calculateTotal());

        System.out.println("================");
    }
}
