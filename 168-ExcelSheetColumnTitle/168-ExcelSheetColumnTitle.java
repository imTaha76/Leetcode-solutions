// Last updated: 12/31/2026, 4:33:37 PM
class Solution {
    public String convertToTitle(int columnNumber) {
        if(columnNumber <= 26){
            int asciiValue = 64 + columnNumber;
            char letter = (char) asciiValue;
            return Character.toString(letter);

        }

        StringBuilder str = new StringBuilder();
        while(columnNumber > 0){
            // if(columnNumber % 26 == 0){
            //     str.append(Character.toString('Z'));
            //     columnNumber = (columnNumber-1)/26;
            //     continue;
            // }

            int value = ((columnNumber-1) % 26) + 65;
            char letter = (char) value;
            str.append(Character.toString(letter));
            columnNumber = (columnNumber-1)/26;
        }

        return str.reverse().toString();
    }
}