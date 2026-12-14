package Back_end;

public abstract class Property {
    protected String name; 
    protected int rooms; 
    protected int bedrooms; 
    protected int kitchen; 
    protected int toilet; 
    protected int price; 
    protected  int order_id;

    public Property(String name,int rooms,int bedrooms,int kitchen, int toilet, int price){
        this.name = name;
        this.rooms = rooms;
        this.bedrooms = bedrooms;
        this.kitchen = kitchen;
        this.toilet = toilet;
        this.price = price;
        
    }
    
    
    public int set_in_order(){
        return ++order_id;
    }
}
