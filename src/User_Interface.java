import Back_end.*;
public class User_Interface {
    public void main(){
        Villa man = new Villa("Villa2", 6, 3, 1, 2, 3500000);
        Villa ay = new Villa("Villa2", 6, 3, 1, 2, 3500000);
        IO.println(man.set_in_order());
        IO.print(ay.set_in_order());
        
    }
}
