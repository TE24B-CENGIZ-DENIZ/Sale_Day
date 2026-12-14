package Back_end;
// added the class specific varibles area and cararea that was mistakingly left off from the planing 
public class Garage extends Property{
    protected int area; 
    protected int cararea;
    public Garage(String name,int rooms,int bedrooms,int kitchen, int toilet, int price,int area,int cararea){
        super(name, rooms, bedrooms, kitchen, toilet, price);
        this.area=area;
        this.cararea= cararea;

    }

    @Override
    public int set_in_order() {
        return super.set_in_order();
    }

}
