import java.util.*;
class DRstar5
{
public static void main(String args[])
{
Scanner IN=new Scanner(System.in);
int x,y,n,t;
System.out.println("Enter the number");
n=IN.nextInt();
for(x=1;x<=n;x++)
{
t=65;
for(y=1;y<=n-x+1;y++)
{

System.out.print((char)(t+x-1)+"\t");

}
t++;
System.out.println();
}
}
}