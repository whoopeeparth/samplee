
#include<iostream>
using namespace std;

int main()
{
    int n,lost,seq=0,i;

    cout<<"Enter number of frames: ";
    cin>>n;

    cout<<"Enter frame number to lose (0 for none): ";
    cin>>lost;

    for(i=1;i<=n;i++)
    {
        cout<<"\nSending Frame "<<i<<" Sequence No: "<<seq;

        if(i==lost)
        {
            cout<<"\nFrame lost!";
            cout<<"\nTimeout! Retransmitting Frame "<<i;
            cout<<"\nFrame received successfully";
        }
        else
        {
            cout<<"\nFrame received successfully";
        }

        cout<<"\nACK received for Frame "<<i;

        seq=1-seq;
    }

    cout<<"\n\nAll frames transmitted successfully.";

    return 0;
}
