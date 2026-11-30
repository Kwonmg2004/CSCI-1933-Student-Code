import java.util.Arrays;

public class BinarySearchTree implements BST{
    private Node root;

    @Override
    public boolean insert(int data){
        if(root == null){
            root = new Node(data);
            return true;
        }
        return insertHelper(root, data);
    }

    private boolean insertHelper(Node curr, int data){
        if(curr.getData() == data){
            return false;
        }
        if(data < curr.getData()){
            if(curr.getLeft() == null){
                curr.setLeft(new Node(data));
                return true;
            }
            return insertHelper(curr.getLeft(), data);
        }
        if(curr.getRight() == null){
            curr.setRight(new Node(data));
            return true;
        }    
        return insertHelper(curr.getRight(), data);
    }

    @Override
    public boolean contains(int data){
        return containsHelper(root, data);
    }

    private boolean containsHelper(Node curr, int data){
        if(curr == null){
            return false;
        }
        if(curr.getData() == data){
            return true;
        }
        if(data < curr.getData()){
            return containsHelper(curr.getLeft(), data);
        }
        return containsHelper(curr.getRight(), data);
    }

    private int getHeight(Node node) {
      if (node == null) return 0;
      return 1 + Math.max(getHeight(node.getLeft()), getHeight(node.getRight()));
    }

    public String toString() {
      int height = getHeight(root);
      if (height == 0) return "Empty Tree";

      int rows = height * 2 - 1;
      int cols = (int)(Math.pow(2, height)) * 3;
      char[][] grid = new char[rows][cols];
      for (char[] row : grid) Arrays.fill(row, ' ');

      fillGrid(grid, root, 0, 0, cols - 1);

      StringBuilder sb = new StringBuilder();
      for (char[] row : grid) {
        String line = new String(row).stripTrailing();
        if (!line.isEmpty()) sb.append(line).append("\n");
      }
      return sb.toString();
    }

    private void fillGrid(char[][] grid, Node node, int row, int left, int right) {
      if (node == null) return;

      int mid = (left + right) / 2;
      String valStr = String.valueOf(node.getData());
      for (int i = 0; i < valStr.length(); i++) {
        grid[row][mid + i] = valStr.charAt(i);
      }

      if (node.getLeft() != null) {
        int childMid = (left + mid - 1) / 2;
        grid[row + 1][(mid + childMid) / 2] = '/';
        fillGrid(grid, node.getLeft(), row + 2, left, mid - 1);
      }
      if (node.getRight() != null) {
        int childMid = (mid + 1 + right) / 2;
        grid[row + 1][(mid + childMid) / 2] = '\\';
        fillGrid(grid, node.getRight(), row + 2, mid + 1, right);
      }
    }

    public static void main(String[] args){
        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(10);
        bst.insert(5);
        bst.insert(20);
        bst.insert(2);
        bst.insert(3);
        bst.insert(40);
        bst.insert(30);
        System.out.println(bst.contains(20));
        System.out.println(bst.contains(40));
        System.out.println(bst.contains(1));
        System.out.println(bst.contains(3));
        System.out.println(bst.contains(25));
        System.out.println(bst.contains(30));
        System.out.println(bst);
    }
}