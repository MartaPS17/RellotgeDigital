package cat.paucasesnovescifp.ifc32c.perello_salom_marta_di03_tasca;
import java.util.EventObject;

public class AlarmaEvent extends EventObject {
    private String missatge;
    
    
    //constructor amb objecte source de es eventObject
    public AlarmaEvent (Object source, String missatge){
        super(source);
        this.missatge = missatge;
    }
    
    public String getMissatge(){
        return missatge;
    }
    
}
