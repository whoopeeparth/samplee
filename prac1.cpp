
#include<iostream>
using namespace std;

int main()
{
    int a[50],n,ch,i,prev=1;

    cout<<"Enter number of bits: ";
    cin>>n;

    cout<<"Enter data bits: ";
    for(i=0;i<n;i++)
        cin>>a[i];

    do
    {
        cout<<"\n\n1.Unipolar NRZ";
        cout<<"\n2.Unipolar RZ";
        cout<<"\n3.Polar NRZ-L";
        cout<<"\n4.Polar NRZ-I";
        cout<<"\n5.Polar RZ";
        cout<<"\n6.Manchester";
        cout<<"\n7.Differential Manchester";
        cout<<"\n8.Bipolar AMI";
        cout<<"\n9.Exit";
        cout<<"\nEnter choice: ";
        cin>>ch;

        switch(ch)
        {
            case 1:
                for(i=0;i<n;i++)
                {
                    if(a[i]==1)
                        cout<<"+V ";
                    else
                        cout<<"0 ";
                }
                break;

            case 2:
                for(i=0;i<n;i++)
                {
                    if(a[i]==1)
                        cout<<"+V 0 ";
                    else
                        cout<<"0 0 ";
                }
                break;

            case 3:
                for(i=0;i<n;i++)
                {
                    if(a[i]==1)
                        cout<<"+V ";
                    else
                        cout<<"-V ";
                }
                break;

            case 4:
                prev=1;
                for(i=0;i<n;i++)
                {
                    if(a[i]==1)
                        prev=-prev;

                    if(prev==1)
                        cout<<"+V ";
                    else
                        cout<<"-V ";
                }
                break;

            case 5:
                for(i=0;i<n;i++)
                {
                    if(a[i]==1)
                        cout<<"+V 0 ";
                    else
                        cout<<"-V 0 ";
                }
                break;

            case 6:
                for(i=0;i<n;i++)
                {
                    if(a[i]==0)
                        cout<<"+V -V ";
                    else
                        cout<<"-V +V ";
                }
                break;

            case 7:
                prev=1;
                for(i=0;i<n;i++)
                {
                    if(a[i]==0)
                        prev=-prev;

                    if(prev==1)
                        cout<<"+V ";
                    else
                        cout<<"-V ";

                    prev=-prev;

                    if(prev==1)
                        cout<<"+V ";
                    else
                        cout<<"-V ";
                }
                break;

            case 8:
                prev=-1;
                for(i=0;i<n;i++)
                {
                    if(a[i]==1)
                    {
                        prev=-prev;

                        if(prev==1)
                            cout<<"+V ";
                        else
                            cout<<"-V ";
                    }
                    else
                        cout<<"0 ";
                }
                break;

            case 9:
                cout<<"Exiting...";
                break;

            default:
                cout<<"Invalid choice!";
        }

    }while(ch!=9);

    return 0;
}
