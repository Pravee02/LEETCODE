import java.util.Arrays;
class Solution {
    public int minMoves(int[] nums) {
//         Arrays.sort(nums);
//         int maxVal = nums[nums.length-1];
//         int moves = 0;
//         int i = 0;
//         int n = nums.length;
//         while(i < n)
//         {
            
//             moves +=   maxVal - nums[i];
//             i++;
//         } 
//         return moves;
//     }
// }

int max = 0;
int moves = 0;

for(int i = 0; i < nums.length; i++)
{
    if(nums[i] > max)
        max = nums[i];
}

for(int i = 0; i < nums.length; i++)
{
    moves += max - nums[i];
}
return moves;
    }
}