package org.fieldupdator.chainofresponsibility.logging;

public class DebugLogProcessor extends LogProcessor{

   public DebugLogProcessor(LogProcessor logProcessor) {
        super(logProcessor);
    }
    public void log(int logLevel, String msg){
        if(logLevel == DEBUG){
            System.out.println("DEBUG: "+ msg);
        }else{
            super.log(logLevel, msg);
        }
    }
}
