public abstract class ItemEntity implements Interactable{
    private Item item;

    public void onPickup(){

    }

    public void interact(Player player){

    }

    public Item getItem(){
        return item;
    }
}