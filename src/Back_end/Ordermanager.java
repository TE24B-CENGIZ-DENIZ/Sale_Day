package Back_end;
import java.util.ArrayList;
public class Ordermanager implements Interface {
    
    protected String orders = new ArrayList<Oreder>;

    @Override
    public void orders_add() {
        orders.add();
    }

    public void  orders_remove(){
        orders.remove();
    }
    public void list_orders(){
        for (orders a : Order) {
            IO.println(a);
        }
            
        
    }
    public void calculate_total(){
        int total;
        for (orders b : Order) {
            total += price;



            
            
        }
        
    }

}
