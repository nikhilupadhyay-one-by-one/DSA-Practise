#include <bits/stdc++.h>
using namespace std;

class Fundamentals{
    // public : void LinearSearch(){
    //     vector<int> v;
    //     int n;
    //     cin >> n;
    //     v.resize(n);
    //     for(int i=0;i<n;i++){
    //         cin >> v[i];
    //     }
    //     int a;
    //     cin >> a;
    //     for(int i=0;i<v.size();i++){
    //         if(v[i]==a){
    //             cout << "Element Found at " << i << " index";
    //             return;
    //         }
    //     }
    //     cout << "Element was not found in the array";
    // }
    public : void LargestElement(){
        vector<int> v;
        int n;
        cin >> n;
        v.resize(n);
        for(int i=0;i<n;i++){
            cin >> v[i];
        }
        sort(v.begin(),v.end());
        cout << "The Largest Element is " << v[n-1];
    }
};
int main(){
    Fundamentals obj1;
    // obj1.LinearSearch();
    obj1.LargestElement();
    return 0;
}