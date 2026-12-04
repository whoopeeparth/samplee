
#include<iostream>
using namespace std;

int main()
{
    int n,w,lost,i,j,end,loss;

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

        loss=0;

        cout<<"\n\nSending Window:\n";

        for(j=i;j<=end;j++)
        {
            cout<<"Sending Frame "<<j<<endl;

            if(j==lost)
            {
                cout<<"Frame "<<j<<" lost!\n";
                loss=j;
            }
            else if(loss==0)
            {
                cout<<"Frame "<<j<<" received. ACK "<<j<<endl;
            }
            else
            {
                cout<<"Frame "<<j<<" discarded by receiver\n";
            }
        }

        if(loss!=0)
        {
            cout<<"\nTimeout! Go Back N";
            cout<<"\nRetransmitting frames:\n";

            for(j=loss;j<=end;j++)
            {
                cout<<"Retransmitting Frame "<<j<<endl;
                cout<<"ACK "<<j<<" received\n";
            }
        }
    }

    cout<<"\nAll frames transmitted successfully.";

    return 0;
}
