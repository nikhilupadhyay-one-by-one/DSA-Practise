#include <bits/stdc++.h>
using namespace std;

class Fundamentals{
    // public : void LinearSearch(){
    //     // NOTEs : VECTOR IS ARRAY IN C++ (ASSUME FOR STL) and perform search in loop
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
    // public : void LargestElement(){
    //     // NOTES : use sort(v.begin(),v.end()) - unlike java this does not require v=v.sort - it directly sorts
    //     vector<int> v;
    //     int n;
    //     cin >> n;
    //     v.resize(n);
    //     for(int i=0;i<n;i++){
    //         cin >> v[i];
    //     }
    //     sort(v.begin(),v.end());
    //     cout << "The Largest Element is " << v[n-1];
    // }
    public : void SecondLargestElement(){
        // NOTES : use v.eraze(unique(v.begin(),v.end(),v.end())) for distinct sorted arrays
        vector<int> v;
        int n;
        cin >> n;
        v.resize(n);
        for(int i=0;i<v.size();i++){
            cin >> v[i];
        }
        sort(v.begin(),v.end());
        v.erase(unique(v.begin(),v.end(),v.end()));
        cout << "The Second Largest Array Element is " << v[n-2];
    }
};
int main(){
    Fundamentals obj1;
    // obj1.LinearSearch();
    // obj1.LargestElement();
    obj1.SecondLargestElement();
    return 0;
}