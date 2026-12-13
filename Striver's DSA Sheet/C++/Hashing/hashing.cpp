#include <bits/stdc++.h>
using namespace std;
// NOTES : Hashing can be applied via unordered_map, map
int main(){
    string name;
    getline(cin,name);
    unordered_map<char,int> freq;
    for(int i=0;i<name.length();i++){
        freq[name[i]]++;
    }
    cout << "Display by unordered_map" << endl;
    for(auto it : freq) {
        cout << it.first << " has frequency of " << it.second << endl;
    }
    cout << "Display by map" << endl;
    map<char,int> fre;
    for(int i=0;i<name.length();i++){
        fre[name[i]]++;
    }
    for(auto it: fre){
        cout << it.first << " has fre " << it.second << endl;
    }
}