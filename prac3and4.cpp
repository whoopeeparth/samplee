
#include <iostream>
#include <string>
#include <cmath>
using namespace std;

void hammingCode()
{
    string data;

    cout << "\nEnter 7 or 8 bit data: ";
    cin >> data;

    int m = data.length();
    int r = 0;

    while (pow(2, r) < (m + r + 1))
    {
        r++;
    }

    int n = m + r;
    int hamming[50];
    int j = 0;

    for (int i = 1; i <= n; i++)
    {
        if ((i & (i - 1)) == 0)
        {
            hamming[i] = 0;
        }
        else
        {
            hamming[i] = data[m - 1 - j++] - '0';
        }
    }

    for (int i = 0; i < r; i++)
    {
        int p = pow(2, i);
        int count = 0;

        for (int k = 1; k <= n; k++)
        {
            if (k & p)
            {
                count += hamming[k];
            }
        }

        hamming[p] = count % 2;
    }

    cout << "\nGenerated Hamming Code: ";

    for (int i = n; i >= 1; i--)
    {
        cout << hamming[i];
    }

    cout << "\n";

    string received;

    cout << "\nEnter received code: ";
    cin >> received;

    int rec[50];

    for (int i = 1; i <= n; i++)
    {
        rec[i] = received[n - i] - '0';
    }

    int error = 0;

    for (int i = 0; i < r; i++)
    {
        int p = pow(2, i);
        int count = 0;

        for (int k = 1; k <= n; k++)
        {
            if (k & p)
            {
                count += rec[k];
            }
        }

        if (count % 2)
        {
            error += p;
        }
    }

    if (error == 0)
    {
        cout << "\nNo Error Found\n";
    }
    else
    {
        cout << "\nError at position: " << error << endl;

        rec[error] ^= 1;

        cout << "Corrected Code: ";

        for (int i = n; i >= 1; i--)
        {
            cout << rec[i];
        }

        cout << endl;
    }
}

string xorOperation(string a, string b)
{
    string result = "";

    for (int i = 1; i < b.length(); i++)
    {
        if (a[i] == b[i])
        {
            result += '0';
        }
        else
        {
            result += '1';
        }
    }

    return result;
}

string mod2Division(string dividend, string divisor)
{
    int pick = divisor.length();

    string temp = dividend.substr(0, pick);

    while (pick < dividend.length())
    {
        if (temp[0] == '1')
        {
            temp = xorOperation(divisor, temp) +
                   dividend[pick];
        }
        else
        {
            temp = xorOperation(string(divisor.length(), '0'), temp) +
                   dividend[pick];
        }

        pick++;
    }

    if (temp[0] == '1')
    {
        temp = xorOperation(divisor, temp);
    }
    else
    {
        temp = xorOperation(string(divisor.length(), '0'), temp);
    }

    return temp;
}

void crc()
{
    string data, divisor;

    cout << "\nEnter Data: ";
    cin >> data;

    cout << "Enter Divisor: ";
    cin >> divisor;

    int m = divisor.length();

    string appendedData =
        data + string(m - 1, '0');

    string remainder =
        mod2Division(appendedData, divisor);

    string codeword =
        data + remainder;

    cout << "\nTransmitted Codeword: "
         << codeword << endl;

    string received;

    cout << "\nEnter Received Codeword: ";
    cin >> received;

    string check =
        mod2Division(received, divisor);

    bool error = false;

    for (char bit : check)
    {
        if (bit == '1')
        {
            error = true;
            break;
        }
    }

    if (error)
    {
        cout << "\nError Detected\n";
    }
    else
    {
        cout << "\nNo Error Detected\n";
    }
}

int main()
{
    int choice;

    while (true)
    {
        cout << "\n================================";
        cout << "\n       ERROR DETECTION";
        cout << "\n================================";
        cout << "\n1. Hamming Code";
        cout << "\n2. CRC";
        cout << "\n3. Exit";
        cout << "\n================================";

        cout << "\nEnter your choice: ";
        cin >> choice;

        switch (choice)
        {
            case 1:
                hammingCode();
                break;

            case 2:
                crc();
                break;

            case 3:
                cout << "\nProgram exited.\n";
                return 0;

            default:
                cout << "\nInvalid choice. Try again.\n";
        }
    }

    return 0;
}
