abstract class Recipe {
    abstract void bake(byte quantity, String breadType);

    float calculatePrice(byte quantity, float price)
    {
        return quantity*price;
    }
}
