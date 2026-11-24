package homeworks.hw03;

/** A concrete Decorator. Complete only the two TODO methods. */
public class PowerWeapon extends WeaponDecorator {
    // Supplied constructor. Keep it unchanged.
    public PowerWeapon(WeaponBehavior wrapped) {
        super(wrapped);
    }

    @Override
    public int damage() {
        // TODO 7: Call wrapped.damage() once and return the adjusted value.
        return wrapped.damage() * 2;
    }

    @Override
    public String description() {
        // TODO 8: Preserve the wrapped description, then append " x2".
        return wrapped.description() + " x2";
    }
}
