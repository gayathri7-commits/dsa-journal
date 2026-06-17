class Solution {
    public String vowelOrConsonant(char ch) {
        ch=Character.toLowerCase(ch);
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
            return "Vowel";
        }
        return "Consonant";
    }
}