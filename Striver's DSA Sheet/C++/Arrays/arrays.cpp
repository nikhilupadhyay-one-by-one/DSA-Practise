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
    // public : void MaxConsequtiveOnes(){
    //     // NOTES : please bring brain in exam seriously - just check for ones and increment if 1 not found in index "x" then count is 0 for fresh start count again and reiterate to find the max ones.
    //     vector<int> v;
    //     int n;
    //     cin >> n;
    //     v.resize(n);
    //     for(int i=0;i<n;i++){
    //         cin >> v[i];
    //     }
    //     int count=0,max=0;
    //     for(int i=0;i<v.size();i++){
    //         if(v[i]==1){
    //             count++;
    //         }
    //         else{
    //             if(count>max){
    //                 max=count;
    //             }
    //             count=0;
    //         }
    //     }
    //     cout << max;
    // }
    // public : void LeftRotateByOne(){
    //     // NOTES : use one more vector and push the elements into it from the first vector - use 2 for loops 1 starts from i=k to i<n and the other starts from i=0 to i<k
    //     vector<int> v;
    //     int n;
    //     cin >> n;
    //     v.resize(n);
    //     for(int i=0;i<n;i++){
    //         cin >> v[i];
    //     }
    //     vector<int> v_new;
    //     for(int i=1;i<v.size();i++){
    //         v_new.push_back(v[i]);
    //     }
    //     for(int i=0;i<1;i++){
    //         v_new.push_back(v[i]);
    //     }
    //     for(int i=0;i<n;i++){
    //         cout << v_new[i] << " ";
    //     }
    // }
    public : void LeftRotateByK(){
        // NOTES : similarly here get k from input use the same logic of 2 loops from before.
        vector<int> v;
        int n;
        cin >> n;
        v.resize(n);
        for(int i=0;i<n;i++){
            cin >> v[i];
        }
        vector<int> v_new;
        int k;
        cin >> k;
        for(int i=k;i<n;i++){
            v_new.emplace_back(v[i]);
        }
        for(int i=0;i<k;i++){
            v_new.emplace_back(v[i]);
        }
        for(int i=0;i<n;i++){
            cout << v_new[i] << " ";
        }
    }
};
class LogicBuilding{
    public : void MoveZeroesToEnd(){
        // NOTES : here we have implemented it in brute force method - this is unoptimised but it works. just put counter and apped it if u encounter 0 if u dont encouter just keep psuheing the elements in the new vector - finally run a for loop for appending all the zeross at the final.
        vector<int> v;
        int n;
        cin >> n;
        v.resize(n);
        for(int i=0;i<n;i++){
            cin >> v[i];
        }
        int count=0;
        vector<int> v_new;
        for(int i=0;i<v.size();i++){
            if(v[i]==0){
                count++;
            }
            else{
                v_new.emplace_back(v[i]);
            }
        }
        for(int i=0;i<count;i++){
            v_new.emplace_back(0);
        }
        for(int i=0;i<v.size();i++){
            cout << v_new[i];
        }
    }
    public : void RemoveDuplicatesFromSortedArray(){
        // NOTES : Here the best method is - take input - use set as set automatically removes and sorts the arrays.
        vector<int> v;
        int n;
        cin >> n;
        v.resize(n);
        for(int i=0;i<n;i++){
            cin >> v[i];
        }
        set<int> s;
        for(int i=0;i<n;i++){
            s.emplace(v[i]);
        }
        for(int i : s){
            cout << i << " ";
        }
    }
    public : void FindMissingNumber(){
        // NOTES : here the method is get min, max and then iterate through a loop to get the missing element - as soon as you find it cout and return;
        vector<int> v;
        int n;
        cin >> n;
        v.resize(n);
        for(int i=0;i<v.size();i++){
            cin >> v[i];
        }
        int max = *max_element(v.begin(),v.end());
        int min = *min_element(v.begin(),v.end());
        for(int i=min;i<max;i++){
            if(v[i]!=i){
                cout << "The Missing Number is " << i ; return;
            }
        }
        // get max - get min - iterate thriguh the loop - if not available in index[] then cout and break the loop
    }
    public : void UnionOfTwoSortedArrays(){
        // NOTES : here get input in vector as usual - they are already given in sorted order - use a set and use a for loop to push elements one by one since full emplace_back is not allowed by set then displpay using for each loop using auto iterator
        vector<int> v1 = {1,2,3,4,5};
        vector<int> v2 = {0,6};
        set<int> s;
        for(int x : v1){
            s.emplace(x);
        }
        for(int x : v2){
            s.emplace(x);
        }
        for(auto it : s){
            cout << it << " ";
        }
    }
    public: void IntersectionOfTwoSortedArrays() {
        // NOTES : get 2 loops check if they are equal then push
        vector<int> v1 = {1,2,3,4,5};
        vector<int> v2 = {0,1,2,5,6};
        vector<int> v;

        for(auto x : v1) {
            for(auto y : v2) {
                if(x == y) {
                    v.emplace_back(x);
                    break;
                }
            }
        }

        for(auto it : v) {
            cout << it << " ";
        }
    }
};
int main(){
    Fundamentals obj1;
    // obj1.LinearSearch();
    // obj1.LargestElement();
    // obj1.SecondLargestElement();
    // obj1.MaxConsequtiveOnes();
    // obj1.LeftRotateByOne();
    // obj1.LeftRotateByK();
    LogicBuilding obj2;
    // obj2.MoveZeroesToEnd();
    // obj2.RemoveDuplicatesFromSortedArray();
    // obj2.FindMissingNumber();
    // obj2.UnionOfTwoSortedArrays();
    obj2.IntersectionOfTwoSortedArrays();
    return 0;
}