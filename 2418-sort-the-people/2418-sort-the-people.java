class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n=names.length;
        for(int j=0;j<n-1;j++){
            for(int i=0;i<n-1-j;i++){
                if(heights[i]<heights[i+1]){
                    int temp=heights[i];
                    heights[i]=heights[i+1];
                    heights[i+1]=temp;
                    String temp1=names[i];
                    names[i]=names[i+1];
                    names[i+1]=temp1;
                }
            }
        }
        return names;
        
    }
}