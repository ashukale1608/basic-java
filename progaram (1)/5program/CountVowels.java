public class CountVowels {
    public static void main(String[] args) {
        String sen=args[0];
        int count=0;
        System.out.println(sen);
        for(int i=0;i<sen.length();i++){
            if(sen.charAt(i) =='a' || sen.charAt(i)=='A' || sen.charAt(i)=='i' || sen.charAt(i)=='I' || sen.charAt(i)=='o' || sen.charAt(i)=='O' || sen.charAt(i)=='u' || sen.charAt(i)=='U' || sen.charAt(i)=='e' || sen.charAt(i)=='E'){
                count++;
            }
        }
        System.out.printf("In that sentenc has %d vowels .",count);

    }
}
