public class Teacher extends Personal{
    private String ämne;
    private int antal_klasser;

    public  Teacher(String namn, int Månadslön, String ämne){
        super(namn, Månadslön);
        this.ämne = ämne;
        
    }
    
    public void add_klass(){
        this.antal_klasser = antal_klasser;
        System.out.println(antal_klasser + 1);
    }

    public void remove_klass(){
          
    }

    public void arbeta(String arbete){
            
        IO.println(namn + "undervisar i" + ämne + "med" + antal_klasser + "antal klasser");  
      }
  
}
