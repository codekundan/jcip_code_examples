/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package learningexecutor;

/**
 *
 * @author Dell
 */
public class LearningExecutor {

    private static int counter = 1;
    
    public static void main(String[] args) throws InterruptedException {
//        ThreadPerTaskExecutor executor = new ThreadPerTaskExecutor();
        
        WithinThreadExecutor executor = new WithinThreadExecutor();
        
        for(int i=0; i<10; ++i) {
            executor.execute(() -> {
                System.out.println((counter++) + " task running on "+Thread.currentThread().getName());
            });
            
            Thread.sleep(1000);
        }
    }
    
}
