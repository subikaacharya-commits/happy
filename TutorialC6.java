
/**
 * Write a description of class CAT_R here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TutorialC6
{
    int agr;
    static int rtr;
    public static void main (String[] args)
    {
        int age =19;
        System.out.println(age);
        //<class Name ><variable>= new<className>();
        TutorialC6 t1=new TutorialC6();
        System.out.println(t1.agr);
        // implicit Typecasting 
        double db= age;
        System.out.println(db);
        //explicit Typecasting
        double dbr=10.90;
        int itr=(int)dbr;
        System.out.println(itr);
        // Exception ;
        short st=10;
        short str=11;
        
        short sum=(short)(st + str);
        //Maximum, minnimum,bits,bytes
        System.out.println(Byte.MAX_VALUE);
        System.out.println(Byte.MIN_VALUE);
        System.out.println(Byte.SIZE);
        System.out.println(Byte.BYTES);
        //Escape Sequence
        System.out.println("Hello\nworld");
        System.out.println("Hamro\tNepal");
        System.out.println("She said\"Hi!");
        
        
        
        
        
        
        
        
        
        
    }
    
    

    
}