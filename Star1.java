import java.util.*;
class Star1
{
public static void main(String args[])
{
Scanner IN=new Scanner(System.in);

int n,x,y;
System.out.println("Enter the number");
n=IN.nextInt();
for(x=1;x<=n;x++)
{
for(y=1;y<=x;y++)
{
System.out.print(y);
}
System.out.println();
}
}
}