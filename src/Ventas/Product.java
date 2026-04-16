package Ventas;

public class Product
{
    public Product(String name, Double price)
    {
        this.setName(name);
        this.setPrice(price);
        this.idProduct = Product.lastIdProduct;

        Product.lastIdProduct++;
    }

    // private int countProduct;
    private int idProduct;
    private static int lastIdProduct;
    private String name;
    private Double price;

    public String getName()
    {
        return this.name;
    }

    public void setPrice(Double v)
    {
        if (v < 0)
        {
            this.price = 0.0;
            return;
        }

        this.price = v;
    }

    public Double getPrice()
    {
        return this.price;
    }

    public void setName(String v)
    {
        this.name = v;
    }

    @Override
    public String toString()
    {
        return "#" + this.idProduct + "\t" + this.name + "\t" + this.price;
    }
}
