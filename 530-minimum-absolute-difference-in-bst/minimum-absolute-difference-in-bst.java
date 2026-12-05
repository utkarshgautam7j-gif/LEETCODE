class Solution {
    public int getMinimumDifference(TreeNode root) {
        List<Integer> l = new ArrayList<>();
        inorder(root,l);
        int ans =Integer.MAX_VALUE;
        for(int i =0;i<l.size()-1;i++){
            ans = Math.min(ans,l.get(i+1)-l.get(i));
        }
        return ans;
       
    }

    public void inorder(TreeNode root,List<Integer> l) {

        if (root == null) {
            return;
        }

        inorder(root.left,l);

        l.add(root.val);

        inorder(root.right,l);
    }
}