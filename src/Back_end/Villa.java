package Back_end;

public class Villa extends Property {
    public Villa(String name,int rooms,int bedrooms,int kitchen, int toilet, int price){
        super(name, rooms, bedrooms, kitchen, toilet, price);
    }

    @Override
    public int set_in_order() {
        return super.set_in_order();
    }

}
