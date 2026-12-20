// TUF: NUMBER OF GREATER ELEMENTS TO THE RIGHT
// https://takeuforward.org/practice/dsa/number-of-greater-elements-to-the-right

import java.util.*;

public class NumberOfGreaterElementsRight {
  public List<Integer> count_NGE(int[] arr, int[] indices) {
    int n = arr.length;
    int q = indices.length;
    List<Integer> res = new ArrayList<>();
    for (int i = 0; i < q; i++) {
      int c = 0;
      int ind = indices[i];
      for(int j= ind+1; j<n;j++){
        if(arr[j]>arr[ind]) c++;
      }
      res.add(c);
    }
    return res;
  }
}
