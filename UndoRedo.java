import java.util.Scanner ;
public class Stack
{
private StringBuilder document;
private static class Stackarray
{private String[] stack;
      private int top;
      private static final int max_size=100;
      
      public Stackarray()
      {
         stack=new String[max_size];
         top=-1;
      }
      public void push(String data)
      {
       if(top>= max_size-1){
         System.out.println("Stack overflow");
         return;
       }  
       stack[++top] = data;
      }
      public String pop()
      {
       if(top==-1){
         return null; 
       }  
       return stack[top--];
      }
      public void clear()
      {
        top=-1;  
      }
      public boolean isEmpty()
      {
        return top==-1;  
      }
    }
    private Stackarray undostack;
    private Stackarray redostack;
    
    public Stack()
    {
      document = new StringBuilder();
      undostack= new Stackarray();
      redostack= new Stackarray();
    }
    
    
    public void Makechange(String change)
    {
     undostack.push(document.toString());
     document.append(change);
     redostack.clear();
     System.out.println("\nChange made");
     displaystate();
     }
    public void undoaction(){
      if(!undostack.isEmpty()){
        redostack.push(document.toString());
        document= new StringBuilder(undostack.pop());
        System.out.println("undo performed");
        
      }
      else{
      System.out.println("no more actions to undo");  
      }
      displaystate();
    }
    public void redoaction()
    {
       if(!redostack.isEmpty())
       {
        undostack.push(document.toString());
        document= new StringBuilder(redostack.pop());
        System.out.println("redo performed");
        
      }
      else
      {
      System.out.println("no more actions to redo");  
      }
      displaystate();
    }
    public void displaystate()
    {
      System.out.println("Current document state:"+ document.toString());
      
    }
    public void runeditor()
    {
      Scanner in= new Scanner(System.in);
      while(true)
      {
        System.out.println("----Menu----");
        System.out.println("1) Make change");
        System.out.println("2) Undo");
        System.out.println("2) Redo");
        System.out.println("4) Display document state");
        System.out.println("5) Exit");
        System.out.println("Enter your choice");
        
        String choice= in.nextLine();
        switch(choice)
       {
          case "1":
              System.out.println("enter text to add:");
              String change=in.nextLine();
              Makechange(change);
              break;
          case "2":
              undoaction();
              break;
          case "3":
              redoaction();
              break;
          case "4":
              displaystate();
              break;
          case "5":
              System.out.println("Exiting");
              in.close();
              return;
          default:
              System.out.println("Invalid choice");              
        }
      }
    }
    public static void main(String[] args)
    {
      Stack obj= new Stack();
      obj.runeditor();
    }
}
