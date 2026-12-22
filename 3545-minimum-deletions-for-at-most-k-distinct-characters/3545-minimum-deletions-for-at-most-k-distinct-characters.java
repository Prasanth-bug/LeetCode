import java.util.*;
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(int i=0;i<s.length();i++){
          freq[s.charAt(i)-'a']++;
        }
        int dis =0;
        for(int i=0;i<26;i++){
          if(freq[i]>0){
            dis++;
          }
        }
        if(dis<=k){
          return 0;
        }
        Arrays.sort(freq);
        int del=0;
       
        for(int i=0;i<26-k;i++){
          del+=freq[i];
        }
        return del;
    }
}