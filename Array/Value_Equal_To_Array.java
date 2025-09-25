import java.util.ArrayList;
import java.util.List;

public class Value_Equal_To_Array {
    public List<Integer> valueEqualToIndex(List<Integer> nums) {
        // code here
        List<Integer> answer = new ArrayList<Integer>();
        
        for(int i=0;i<nums.size();i++){
             if(nums.get(i)==(i+1)) {
                 answer.add(i+1);
             }
        }
        return answer;
    }
}
