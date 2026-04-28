public class privateacess_mod {

    public static class show{
        private int pass = 1234;

        public int getpassword(){
            return this.pass;

        }
        public void setpassword(int password){
            this.pass = password;
        }   
    }
    public static class acessing extends show{

        int age = 22;
        }
    public static void main(String[] args) {

        show s1 = new show();
        acessing a1 = new acessing();
        System.out.println(a1.getpassword());
        a1.setpassword(5555);
        System.out.println(a1.getpassword());
        }
    }

