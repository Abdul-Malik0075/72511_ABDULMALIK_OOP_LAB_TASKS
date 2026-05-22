#include<iostream>
using namespace std;

void sum(int, int);
void sub(int, int);
void prod(int, int);
void divide(int, int);
void mod(int, int);

int main() {
    int a, b;
    char op;
    cout << "Enter two numbers: ";
    cin >> a >> b;
    cout << "Enter operation: ";
    cin >> op;

    switch(op) {
        case '+':
            sum(a, b);
            break;
        case '-':
            sub(a, b);
            break;
        case '*':
            prod(a, b);
            break;
        case '/':
            divide(a, b);
            break;
        case '%':
            mod(a, b);
            break;
    }
    return 0;
}

void sum(int a, int b) {
    int s = a + b;
    cout << a << " + " << b << " = " << s << endl;
}

void sub(int a, int b) {
    int s = a - b;
    cout << a << " - " << b << " = " << s << endl;
}

void prod(int a, int b) {
    int product = a * b;
    cout << a << " * " << b << " = " << product << endl;
}

void divide(int a, int b) {
    if(b == 0) {
        cout << "Error, division by zero!" << endl;
    } else {
        float d = (float)a / b;
        cout << a << " / " << b << " = " << d << endl;
    }
}

void mod(int a, int b) {
    int modulus = a % b;
    cout << a << " % " << b << " = " << modulus << endl;
}
