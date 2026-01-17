public class Duplicate{
    public static void main(String args[]){
        String str = "appnaacollege";
        boolean map[] = new boolean[26];
        StringBuilder sb = new StringBuilder();
        String res = remove(str,0,sb,map);
        System.out.println(res); 
    }
    public static String remove(String str,int index, StringBuilder s,boolean map[]){
        if(index==str.length()){
            return s.toString();
        }
        char currchar = str.charAt(index);
        if(map[currchar - 'a']== true){
            return remove(str,index+1,s,map);

        }
        else{
            map[currchar - 'a'] = true;
            return remove(str,index+1,s.append(currchar),map);
        }
    }
}