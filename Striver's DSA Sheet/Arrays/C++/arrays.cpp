#include <bits/stdc++.h>
using namespace std;

class Fundamentals{
    public : void LinearSearch(){
        vector<int> v;
        int n;
        cin >> n;
        v.resize(n);
        for(int i=0;i<n;i++){
            cin >> v[i];
        }
        int a;
        cin >> a;
        for(int i=0;i<v.size();i++){
            if(v[i]==a){
                cout << "Element Found at " << i << " index";
                return;
            }
        }
        cout << "Element was not found in the array";
    }
};
int main(){
    Fundamentals obj;
    obj.LinearSearch();
    return 0;
}