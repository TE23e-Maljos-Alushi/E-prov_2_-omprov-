public class Personal {
    protected String namn;
    protected int Månadslön;

    public Personal(String namn, int Månadslön){
    this.namn = namn;
    this.Månadslön = Månadslön;
    }

    public void getNamn(){
        IO.println(namn);
    }

    public void getMånadslön(){
        System.out.println(Månadslön);
    }

    public void setMånadslön(int Månadslön){
        setMånadslön(Månadslön);
    }

    public void arbeta(){
        IO.println(namn + "arbetar");
    }



}
