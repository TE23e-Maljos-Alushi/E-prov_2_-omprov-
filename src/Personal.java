public class Personal {
    protected String namn;
    protected int Månadslön;

    public Personal(String namn, int Månadslön){
    this.namn = namn;
    this.Månadslön = Månadslön;
    }

    public String getNamn(){
       return namn;
    }

    public int getMånadslön(){
        return Månadslön;
    }

    public void setMånadslön(int Månadslön){
        this.Månadslön = Månadslön;
        
    }

    public void arbeta(){
        IO.println(namn + "arbetar");
    }


}


