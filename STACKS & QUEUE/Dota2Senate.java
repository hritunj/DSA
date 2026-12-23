//LC: DOTA2 SENATE
// https://leetcode.com/problems/dota2-senate

import java.util.*;

public class Dota2Senate {
     public String predictPartyVictory(String senate) {
        // Incorrect
        HashMap<Character,Integer> freq = new HashMap<>();
        for(int i=0;i<senate.length();i++) freq.put(senate.charAt(i), freq.getOrDefault(senate.charAt(i), 0)+1);
        if(!freq.containsKey('R')) return "Dire";
        if(!freq.containsKey('D')) return "Radiant";
        int i = 0;
        String res = ""; 
        while (true) {
            char c =senate.charAt(i);
            if(c == 'R'){
                freq.put('D', freq.get('D')-1);
                if(freq.get('D') ==0) {
                    res = "Radiant";
                    break;
                }
            } else{
                freq.put('R', freq.get('R')-1);
                if(freq.get('R') ==0) {
                    res = "Dire";
                    break;
                }
            }
            i++;
            if(i==senate.length()) i=0;
        }
        return res;
    }
}
