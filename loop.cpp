#include<conio.h>
#include<iostream.h>
void main()
{
clrscr();



int n=11;
     for(int i=n;i>=1;i=i-2)
     {
		for(int k=i;k>=1;k=k-2)
		 {
			 cout<<" ";
		 }
		 for(int j=i;j<=n;j=j+2)
		 {
	     cout<<j;
	 }
		
    cout<<endl;
     }
	getch();}