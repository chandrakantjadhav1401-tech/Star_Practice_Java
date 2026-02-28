import java.util.*;
class Star2
{
public static void main(String args[])
{
Scanner IN=new Scanner(System.in);

int x,y,n;
System.out.println("Enter the number");
n=IN.nextInt();

for(x=1;x<=n;x++)
{
for(y=1;y<=x;y++)
{
System.out.print(x);
}
System.out.println();
}
}
}