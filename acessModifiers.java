class Passw{
    private int password;

    public int getpassword(){
        return this.password; 
    }
    public void setpassword(int pass){
        this.password = pass;
    }

}


//getters and setters are used for private acess modifier
public class acessModifiers {
    public static void main(String[] args) {
        Passw p1 = new Passw();
        p1.setpassword(1234);
        System.out.println(p1.getpassword());

    }
    
}
