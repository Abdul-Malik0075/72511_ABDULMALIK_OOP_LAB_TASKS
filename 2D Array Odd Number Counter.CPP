#include<iostream>
using namespace std;

int main() {
    int rows, cols;
    cout << "Enter No. of rows: ";
    cin >> rows;
    cout << "Enter No. of columns: ";
    cin >> cols;

    int array[rows][cols];
    cout << "Enter Values:" << endl;
    for(int i = 0; i < rows; i++) {
        for(int j = 0; j < cols; j++) {
            cin >> array[i][j];
        }
    }

    int count = 0, x = 0;
    for(int i = 0; i < rows; i++) {
        for(int j = 0; j < cols; j++) {
            if(array[i][j] % 2 != 0) {
                count++;
            }
        }
    }

    int odd[count];
    for(int i = 0; i < rows; i++) {
        for(int j = 0; j < cols; j++) {
            if(array[i][j] % 2 != 0) {
                odd[x] = array[i][j];
                x++;
            }
        }
    }

    cout << "Odd Values are: ";
    for(int i = 0; i < count; i++) {
        cout << odd[i] << " ";
    }
    cout << endl << "Total Odd Numbers: " << count << endl;

    return 0;
}
