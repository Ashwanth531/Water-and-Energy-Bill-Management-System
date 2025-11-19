package ui;

import java.awt.*;
import java.awt.event.AWTEventListener;
import java.awt.event.AWTEventListenerProxy;

public class MainApp {
    public static void main(String[] args) {
        // Set system look and feel
        try {
            System.setProperty("sun.awt.noerasebackground", "true");
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Install a global uncaught exception handler and wrap the EDT dispatch to log unhandled exceptions
        Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
            System.out.println("[MainApp] Uncaught exception in thread " + thread.getName());
            throwable.printStackTrace();
        });

        EventQueue.invokeLater(() -> {
            // Push an EventQueue that logs any exceptions thrown during event dispatch
            EventQueue systemQueue = Toolkit.getDefaultToolkit().getSystemEventQueue();
            systemQueue.push(new EventQueue() {
                protected void dispatchEvent(AWTEvent event) {
                    try {
                        super.dispatchEvent(event);
                    } catch (Throwable t) {
                        System.out.println("[MainApp] Exception during event dispatch: " + t.getMessage());
                        t.printStackTrace();
                        // Optionally show a dialog or take other recovery actions here
                    }
                }
            });

            new LoginUI().setVisible(true);
        });
    }
}