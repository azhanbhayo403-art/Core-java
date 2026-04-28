public class bits_manipulation {
    
    public static void main(String[] args) {

       //GET BIT
       
        int a = 5;//0101
        int pos = 3;

        int bitmask = 1<<pos;
        if((bitmask & a) == 0){
            System.out.println("bit was zero");
        }
        else{
            System.out.println("bit was one");
        }
        //SET BIT
        int new_number = bitmask | a;
        System.out.println(new_number);

        //CLEAR BIT
        int c = 5;
        int position = 2;

        int bit_mask = 1<<position;
        int not_bitmask = ~(bit_mask);

        int clear_bit = not_bitmask & c;
        System.out.println(clear_bit);

    }
}
