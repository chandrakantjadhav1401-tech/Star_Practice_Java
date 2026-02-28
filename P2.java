//calling the method by provide the value from N
//acept by in method n
//create a two class non parameteries constructor 

import java.util.*;
class Pat
{
Pat()
{
System.out.println("instance of block");
}
void pattern(int n)
{

for(int x=1;x<=n;x++)
{
for(int y=1;y<=x;y++)
{
System.out.print("*");
}
System.out.println();
}
}
}

class P2
{
public static void main(String args[])
{
Scanner IN=new Scanner(System.in);
int N;
System.out.println("Enter the any number");
N=IN.nextInt();
Pat pp=new Pat();
pp.pattern(N);

}
}