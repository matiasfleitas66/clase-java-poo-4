public class App
{
    public static void main(String[] args) throws Exception
    {
        // System.out.println("Hello, World!");

        var producto0 = new Ventas.Product("Coca Cola 2.25L", 4800.0);
        var producto1 = new Ventas.Product("Sprite 1L", 2400.0);
        var producto2 = new Ventas.Product("Don Satur (Salada)", 1400.0);
        var producto3 = new Ventas.Product("Don Satur (Dulce)", 1600.0);
        var producto4 = new Ventas.Product("Rumba Grande", 3200.0);
        var producto5 = new Ventas.Product("Manaos Cola 2L", 2100.0);

        // 

        var orden0 = new Ventas.Order();
        orden0.addProduct(producto3);
        orden0.addProduct(producto2);
        orden0.addProduct(producto1);
        orden0.showOrders();

        var orden1 = new Ventas.Order();
        orden1.addProduct(producto4);
        orden1.addProduct(producto5);
        orden1.addProduct(producto0);
        orden1.showOrders();

        var orden2 = new Ventas.Order();
        orden2.addProduct(producto0);
        orden2.addProduct(producto3);
        orden2.addProduct(producto4);
        orden2.showOrders();

        var orden3 = new Ventas.Order();
        orden3.addProduct(producto5);
        orden3.addProduct(producto1);
        orden3.addProduct(producto2);
        orden3.showOrders();
    }
}
