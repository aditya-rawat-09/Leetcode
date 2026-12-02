class Solution {
    private int find(int x,int[] arr){
        if(arr[x]==x)return x;
        return arr[x]=find(arr[x],arr);
    }
    private void union(int a,int b,int[] arr){
        int pa=find(a,arr);
        int pb=find(b,arr);
        if(pa!=pb)arr[pb]=pa;
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=i;
        }
        for(List<Integer> pair:pairs){
            int a=pair.get(0);
            int b=pair.get(1);
            union(a,b,arr);
        }
        Map<Integer,PriorityQueue<Character>> map=new HashMap<>();
        for(int i=0;i<n;i++){
            int root=find(i,arr);
            map.putIfAbsent(root,new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<n;i++){
            int root=find(i,arr);
            ans.append(map.get(root).poll());
        }

    return ans.toString();   
    }
}