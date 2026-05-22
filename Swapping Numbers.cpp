#include<iostream>
using namespace std;

void swap(int a, int b) {
    a = a + b;
    b = a - b;
    a = a - b;
    cout << "After swap: " << endl << "a= " << a << endl << "b = " << b << endl;
}

int main() {
    int a, b;
    cout << "Enter two numbers: ";
    cin >> a >> b;
    cout << "Before swap: " << endl << "a= " << a << endl << "b = " << b << endl;
    swap(a, b);
    return 0;
}
