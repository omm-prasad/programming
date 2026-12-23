package BinarySearchTree;



public class BinarySearch {
    Node root;
    int count = 0;
    boolean flag = true;

    public boolean add(int n) {
        flag = true;
        root = add(n, root);
        System.out.println(root.hashCode());
        return flag;
    }

    public Node add(int key, Node n) {
        if (n == null) {
            n = new Node(key);
            count++;
            return n;
        }

        if (key < n.key) {
            n.left= add(key, n.left);
        } else if (key > n.key) {
            n.right =add(key, n.right);
        } else {
            flag = false;
        }

        return n; 
    }
    public void postorder() {
    	postorder(root);
    }
    public void preorder() {
    	preorder(root);
    }
    public void inorder() {
    	inorder(root);
    }
    public  void preorder(Node n) {
    	if(n==null)
    		return;
    System.out.print(n.key+" ");
    	preorder(n.left);
    	preorder(n.right);
   
    }
    
    public  void inorder(Node n) {
    	if(n==null)
    		return;
    	inorder(n.left);
    	System.out.print(n.key+" ");
    inorder(n.right);
    
    }
    public  void postorder(Node n) {
    	if(n==null)
    		return;
    	postorder(n.left);
    	postorder(n.right);
    	System.out.print(n.key+" ");
    }
    public int size() {
        return count;
    }
    
    
}