import java.util.Stack;
public class BlockStack{

  public static void main (String[]args){
    BlockStack demo = new BlockStack();
    demo.run();
  }

  public void run(){

    Stack<Block> blockStack = new Stack<Block>();

    for (int i = 0; i < 5; i++){
        Block block =  new Block();
        blockStack.push(block);
        System.out.println("push =>"+block+" to Stack   => "+blockStack);
    }
    //create reversed stack from original
    Stack<Block> reverse = new Stack<Block>();
    System.out.println("Stack   => "+blockStack);


    while (!blockStack.empty()){
		reverse.push(blockStack.pop());
		System.out.println("Reverse => "+reverse);
	}

  }

  // Inner Class of Thing to put in Stack
  class Block{
    private String color;
    private int size;

    public Block(){
      String[] colors = {"Red","Blue","Green","Pink","Yellow"};
      size = (int)(Math.random()*8+2);
      color = colors[(int)(Math.random()*colors.length)];
    }

    public String toString(){
      return size+"\"x"+size+"\"x"+size+"\" "+color+" Block";
    }
  }// end inner class


}