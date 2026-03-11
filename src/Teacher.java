public class Teacher extends Personal{
    private String ämne;
    private int antal_klasser;

    public  Teacher(String namn, int Månadslön, String ämne){
        super(namn, Månadslön);
        this.ämne = ämne;
        
    }
    
    public void add_klass(){
        antal_klasser ++;
    }

    public void remove_klass(){
          
    }

    @Override
    public void arbeta(){
            
        IO.println(namn + " undervisar i "  + ämne +  " med " +  antal_klasser + " antal klasser");  
      }
  
}
