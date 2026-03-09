public class Principal extends Personal {

    private String Skola;

    public Principal(String namn, int Månadslön, String Skola)
    {
        super(namn,Månadslön);
        this.Skola = Skola;
    }

    public void arbeta(String arbete){
            
      IO.println(namn + "styr över" + Skola);  

    }
}
