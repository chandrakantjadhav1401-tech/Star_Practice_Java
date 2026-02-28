import java.util.*;
class Star6
{
public static void main(String args[])
{
Scanner IN=new Scanner(System.in);
int x,y,n;
System.out.println("Enter the any number");
n=IN.nextInt();
for(x=1;x<=n;x++)
{
for(y=1;y<=x;y++)
{

if((x+y)%2==0)
{
System.out.print("1");
}
else
{
System.out.print("0");
}
}
System.out.println();
}
}
}