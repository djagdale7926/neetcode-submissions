class Solution {
    public long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
        int n=nums1.length;
        int m=nums2.length;
        long[] product=new long[n*m];
        int index=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                product[index++]=1L*nums1[i]*nums2[j];
            }
        }
        Arrays.sort(product);
        return product[(int)k-1];
    }
}