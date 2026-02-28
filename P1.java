import java.util.*;
class Pa
{
int n;
Pa(int n)
{
this.n=n;
}
void pattern()
{
for(int x=1;x<=n;x++)
{
for(int y=1;y<=n;y++)
{
System.out.print("*");
}
System.out.println();
}

}
}

class P1
{
public static void main(String args[])
{
Scanner IN=new Scanner(System.in);
int N;
System.out.println("Enter the  any Number");
N=IN.nextInt();

 Pa a=new Pa(N);
 a.pattern();

}
}