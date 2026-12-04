
#include<iostream>
using namespace std;

int main()
{
    int n,w,lost,i,j,end;

    cout<<"Enter number of frames: ";
    cin>>n;

    cout<<"Enter window size: ";
    cin>>w;

    cout<<"Enter frame number to lose (0 for none): ";
    cin>>lost;

    for(i=1;i<=n;i=i+w)
    {
        end=i+w-1;

        if(end>n)
            end=n;

        cout<<"\n\nSending Window:\n";

        for(j=i;j<=end;j++)
        {
            cout<<"Sending Frame "<<j<<endl;

            if(j==lost)
            {
                cout<<"Frame "<<j<<" lost!\n";
            }
            else
            {
                cout<<"Frame "<<j<<" received successfully\n";
                cout<<"ACK "<<j<<" received\n";
            }
        }

        if(lost>=i && lost<=end)
        {
            cout<<"\nRetransmitting only Frame "<<lost<<endl;
            cout<<"Frame "<<lost<<" received successfully";
            cout<<"\nACK "<<lost<<" received\n";
        }
    }

    cout<<"\nAll frames transmitted successfully.";

    return 0;
}
