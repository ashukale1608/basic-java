class AlternateString{
    public static void main(String[] args) {
        
        String[] sen={"I an Ashwini.","I am from kakadvadi.","I complited 12th.","I am working on java.","i like java .","java is very esay.","The Baap Company","it is IT company","I love Baap Company","java is very popular language"};

        for(int i=0;i<sen.length;i=i+2){
            System.out.println(sen[i]);
        }
    }
}