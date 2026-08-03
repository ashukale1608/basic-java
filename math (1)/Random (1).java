





class Random{
  public static void main(String[] args){
     int[][][] nums=new int[3][3][4];
     for(int n=0;n<3;n++){
        for(int m=0;m<3;m++){
          for(int i=0;i<4;i++){
            nums[n][m][i]=(int)(Math.random() * 10);
            System.out.print(" "+nums[n][m][i]);
          }
          System.out.println();
        }
        System.out.println();
     }
  }
}