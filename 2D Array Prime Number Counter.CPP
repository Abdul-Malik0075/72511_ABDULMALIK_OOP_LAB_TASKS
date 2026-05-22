#include <iostream>
#include <cmath>
using namespace std;

bool isPrime(int n) {
    if (n <= 1) return false;
    for (int i = 2; i <= sqrt(n); i++) {
        if (n % i == 0) return false;
    }
    return true;
}

int main() {
    int rows, cols;
    cout << "Enter No. of rows: ";
    cin >> rows;
    cout << "Enter No. of columns: ";
    cin >> cols;

    int array[rows][cols];
    cout << "Enter Values:" << endl;
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            cin >> array[i][j];
        }
    }

    int count = 0;
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            if (isPrime(array[i][j])) {
                count++;
            }
        }
    }

    int primes[count];
    int x = 0;
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            if (isPrime(array[i][j])) {
                primes[x] = array[i][j];
                x++;
            }
        }
    }

    cout << "\nPrime Values are: ";
    for (int i = 0; i < count; i++) {
        cout << primes[i] << " ";
    }
    cout << endl << "Total Prime Numbers: " << count << endl;

    return 0;
}
