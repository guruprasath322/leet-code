class Solution {
    public String reverseVowels(String s) {
        int n=s.length();
        char ch[]=s.toCharArray();
        int st=0;
        int en=n-1;
        while(st<en){
            if(!isVowel(ch[st])){
                st++;
            }
            else if(!isVowel(ch[en])){
                en--;
            }
            else{
                char temp=ch[st];
                ch[st]=ch[en];
                ch[en]=temp;
                st++;
                en--;
            }
        }
        return String.valueOf(ch);
    }
    public static boolean isVowel(char c){
        if(c=='a'|| c=='e'|| c=='i'|| c=='o'|| c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U'){
            return true;
        }
        return false;
    }
}