import java.io.File;
import java.io.FileWriter;

class FileCreateUsingFileClass{
    public static void main(String[] args) {
        try{
            FileWriter f=new FileWriter("my.java");
            f.write("class my{public static void main(String[] args){System.out.println('hii java');}}");
            f.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}