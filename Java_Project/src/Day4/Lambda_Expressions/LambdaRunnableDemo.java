package Day4.Lambda_Expressions;
//What are Lambda Expressions?

//A lambda expression is a short block of code which takes in parameters and is easy to pass around.
//They are similar to methods, but they do not need a name and they can be implemented right in the body of a method.

public class LambdaRunnableDemo {
    public static void main(String[] args) {

        Runnable task = () -> System.out.println("Thread is running using Lambda!");

        Thread t = new Thread(task);
        t.start();
    }
}
