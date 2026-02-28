import java.util.*;
class Ltriangle1
{
public static void main(String args[])
{
Scanner IN=new Scanner(System.in);
int x,y,n;
System.out.println("Enter the number");
n=IN.nextInt();
for(x=1;x<=n;x++)
{

for(y=1;y<=n-x+1;y++)
{
System.out.print(" ");
}


for(y=1;y<=x;y++)
{
if(x==1)
{
System.out.print("#");
}

else if(x==2)
{
System.out.print("@");
}

else if(x==3)
{

System.out.print("?");
}

else if(x==4)
{
System.out.print("$");
}

else if(x==5)
{
System.out.print("!");
}
}
System.out.println();
}
}
}