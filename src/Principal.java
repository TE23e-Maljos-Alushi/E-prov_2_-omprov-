public class Principal extends Personal {

    private String Skola;

    public Principal(String namn, int Månadslön, String Skola)
    {
        super(namn,Månadslön);
        this.Skola = Skola;
    }

    @Override
    public void arbeta(){
            
      IO.println(namn + " styr över " + Skola);  

    }
}
