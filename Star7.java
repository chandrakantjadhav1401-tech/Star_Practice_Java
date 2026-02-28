
import java.util.*;
class Star7

{
public static void main(String args[])
{
Scanner IN=new Scanner(System.in);
int x,y,n,k=1;
System.out.println("Enter the any number");
n=IN.nextInt();
for(x=1;x<=n;x++)
{
for(y=1;y<=x;y++,k++)
{
System.out.print(k+"\t");

}

System.out.println();
}
}
}