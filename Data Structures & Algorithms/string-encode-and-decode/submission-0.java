class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for(String str : strs){

            int len = str.length();
            sb.append(len);
            sb.append('#');
            sb.append(str);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> decoded = new ArrayList<>();
        int i = 0;
        while(i<str.length()){
            int delimiter = i;
            while(str.charAt(delimiter)!='#'){
                delimiter++;
            }

            int len = Integer.parseInt(str.substring(i,delimiter));
            decoded.add(str.substring(delimiter+1,delimiter+1+len));
            i = delimiter+1+len;
        }

        return decoded;
    }
}