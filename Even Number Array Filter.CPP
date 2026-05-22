#include<iostream>
using namespace std;

int main() {
    int arr[10], count = 0, x = 0;
    cout << "Enter values: ";
    for(int i = 0; i < 10; i++) {
        cin >> arr[i];
    }
    for(int i = 0; i < 10; i++) {
        if(arr[i] % 2 == 0) {
            count++;
        }
    }
    int arrr[count];
    for(int i = 0; i < 10; i++) {
        if(arr[i] % 2 == 0) {
            arrr[x] = arr[i];
            x++;
        }
    }
    for(int i = 0; i < count; i++) {
        cout << arrr[i] << " ";
    }
    return 0;
}
