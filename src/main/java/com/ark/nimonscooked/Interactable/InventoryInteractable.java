public abstract class InventoryInteractable implements Interactable{
    private InventoryItem inventory;

    public InventoryItem getInventory(){
        return inventory;
    }

    public abstract void interact(Player player);

}