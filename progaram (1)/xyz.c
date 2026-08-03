

#include<stdio.h>
void main()

{
int x = 10 , y ;
int *ptr; 
ptr = &x;
Printf (“Address of x is %u \n” , &x);
Printf (“Value of x is %d \n” , x);
Printf (“Address of ptr is %u \n” , ptr);
Printf (“Content of ptr is %d” , *ptr);
return 0;
}