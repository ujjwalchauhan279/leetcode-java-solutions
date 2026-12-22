class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder sb = new StringBuilder();
        String arr[]={"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S", "T","U","V","W","X","Y","Z"};
        while(columnNumber>0){
            if(columnNumber%26==0){
                sb.append("Z");
                columnNumber--;
            }

            else sb.append(arr[(columnNumber%26)-1]);
            columnNumber/=26;
        }
        return sb.reverse().toString();
    }
}