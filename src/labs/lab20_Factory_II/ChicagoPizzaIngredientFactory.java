package labs.lab20_Factory_II;

public final class ChicagoPizzaIngredientFactory implements PizzaIngredientFactory {
    @Override
    public Dough createDough() {
        // TODO 20A: return a new ThickCrustDough.
        return new ThickCrustDough();
    }

    @Override
    public Sauce createSauce() {
        // TODO 20B: return a new PlumTomatoSauce.
        return new PlumTomatoSauce();
    }

    @Override
    public Cheese createCheese() {
        // TODO 20C: return a new MozzarellaCheese.
        return new MozzarellaCheese();
    }
}
