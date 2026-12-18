package game;

public interface PickUpable {
    boolean canPickup(PickupCollector collector);
    void onPickup(PickupCollector collector);
    boolean isCollected();
}
