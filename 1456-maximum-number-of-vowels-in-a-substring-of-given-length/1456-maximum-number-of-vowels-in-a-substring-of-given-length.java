class Solution {
    public int maxVowels(String s, int k) {
        int windowLeft = 0;
        int windowVowelsCount = 0;
        int maxVowelsCount = 0;
        for(int windowRight = 0; windowRight < s.length(); windowRight++ )
        {
            char recievedChar = s.charAt(windowRight);
            if(recievedChar == 'a' || recievedChar == 'e' 
            || recievedChar == 'i' || recievedChar == 'o'
            || recievedChar == 'u')
            {
                windowVowelsCount++;
            }

            if(windowRight - windowLeft + 1 >= k)
            {
                maxVowelsCount = Math.max(windowVowelsCount, maxVowelsCount);
                
                char leftChar = s.charAt(windowLeft);
                
                if(leftChar == 'a' || leftChar == 'e' || leftChar == 'i' ||
                leftChar == 'o' || leftChar == 'u' )
                {
                    windowVowelsCount--;
                }

                windowLeft++;

            }
        }

        return maxVowelsCount;



    }
}