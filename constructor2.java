public class constructor2{
    public static class Students{
        String name;
        int age;
        final int rno; 

        private static int valid;

         static int printage(int a , int b){
            return a + b;
            
        }
        public void show(){
            System.out.println("hello world!");
        }


    Students(String name ,  int age , int rno){
        this.name = name;
        this.age = age;
        this.rno = rno;
        valid++;
} }
    public static void main(String[] args) {
        System.out.println(Students.printage(5, 6));

        
        Students s1 = new Students("Azhan", 22, 13);
        System.out.println(s1.valid);
        Students s2 = new Students("hasnain", 20, 8);
        System.out.println(s2.valid);
        Students s3 = new Students("sarfaraz", 21,9);
        System.out.println(s3.valid);
        Students s4 = new Students("adeel", 21, 16);
        System.out.println(s4.valid);
        s4.show();
        

        
    }
    
}
