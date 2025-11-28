public abstract class Storage extends InventoryInteractable{
    public void store(Item item);
    public Item take();
    public abstract void interact(Player player);
}