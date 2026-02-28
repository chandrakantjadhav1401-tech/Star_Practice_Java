//a pattern progam for the getMethod and PutMethod are used

import java.util.*;
class Patt
{
Scanner IN=new Scanner(System.in);
int n;

void getInput()
{
System.out.println("Enter the any number");
n=IN.nextInt();
}

void Display()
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



class P3
{
public static void main(String args[])
{
Patt e=new Patt();
e.getInput();
e.Display();
}
}