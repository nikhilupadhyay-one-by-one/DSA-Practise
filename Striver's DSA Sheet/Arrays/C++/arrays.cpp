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
    // public : void SecondLargestElement(){
    //     // NOTES : use v.eraze(unique(v.begin(),v.end(),v.end())) for distinct sorted arrays
    //     vector<int> v;
    //     int n;
    //     cin >> n;
    //     v.resize(n);
    //     for(int i=0;i<v.size();i++){
    //         cin >> v[i];
    //     }
    //     sort(v.begin(),v.end());
    //     v.erase(unique(v.begin(),v.end(),v.end()));
    //     cout << "The Second Largest Array Element is " << v[n-2];
    // }
    public : void MaxConsequtiveOnes(){
        // NOTES : please bring brain in exam seriously - just check for ones and increment if 1 not found in index "x" then count is 0 for fresh start count again and reiterate to find the max ones.
        vector<int> v;
        int n;
        cin >> n;
        v.resize(n);
        for(int i=0;i<n;i++){
            cin >> v[i];
        }
        int count=0,max=0;
        for(int i=0;i<v.size();i++){
            if(v[i]==1){
                count++;
            }
            else{
                if(count>max){
                    max=count;
                }
                count=0;
            }
        }
        cout << max;
    }
};
int main(){
    Fundamentals obj1;
    // obj1.LinearSearch();
    // obj1.LargestElement();
    // obj1.SecondLargestElement();
    obj1.MaxConsequtiveOnes();
    return 0;
}