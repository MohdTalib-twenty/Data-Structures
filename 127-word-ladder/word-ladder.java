class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        int n = wordList.size();
        boolean exist = false;
        Set<String>exists = new HashSet<>();
        for(int i=0;i<n;i++){
            if(wordList.get(i).equals(endWord)){
                exist = true;
            }
            exists.add(wordList.get(i));
        }
        if(exist == false)return 0;

        Queue<String>q = new ArrayDeque<>();
        Set<String>st = new HashSet<>();

        st.add(beginWord);
        q.offer(beginWord);

        int res =1;
        while(!q.isEmpty()){
            int qs = q.size();
            for(int i=0;i<qs;i++){
                String s = q.poll();

                if(s.equals(endWord))return res;
                StringBuilder sb = new StringBuilder(s);
                for(int j=0;j<s.length(); j++){
                    for(char x = 'a' ; x<= 'z'; x++){
                        sb.setCharAt(j, x);
                        if(exists.contains(sb.toString()) && !st.contains(sb.toString())){
                            q.offer(sb.toString());
                            st.add(sb.toString());
                        }

                    }
                    sb = new StringBuilder(s);
                }
                
            }
            res++;
        }
        return 0;
    }
}