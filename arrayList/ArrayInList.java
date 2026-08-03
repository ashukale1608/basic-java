import java.util.ArrayList;
// import java.util.ArrayList.size();
class ArrayInList{
    public static void main(String args[]){
        ArrayList<String> arrayList= new ArrayList<String>();
        arrayList.add("Ashwini");
        arrayList.add("Ashu");
        arrayList.add("vaishu");
        arrayList.add("saurav");
        arrayList.add("abhi");
        System.out.println(arrayList.get(0));
        System.out.println(arrayList.get(1));
        System.out.println(arrayList.get(2));
        System.out.println(arrayList.get(3));
        System.out.println(arrayList.get(4));
        // System.out.println(arrayList.get(5)); get exception
    }


}