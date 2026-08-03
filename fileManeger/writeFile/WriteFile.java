import java.io.File;
import java.io.FileWriter;
class WriteFile{
    public static void main(String[] args) {
        try{
            FileWriter create=new FileWrite("my.java");
            create.Write("class my{public static void main(String args[]){System.out.println}}");
        }catch(Exception e){
            e.printStackTrace();
        }        
    }
}