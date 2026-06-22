/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package learningexecutor;

import java.util.concurrent.Executor;

/**
 *
 * @author Dell
 */
public class WithinThreadExecutor implements Executor {   

    @Override
    public void execute(Runnable command) {
        command.run();
    }
    
    
}
