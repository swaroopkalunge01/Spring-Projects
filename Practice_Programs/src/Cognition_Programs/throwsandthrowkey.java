package Cognition_Programs;

import java.io.IOException;

public class throwsandthrowkey {

    void m() throws IOException {        // declares exception
        throw new IOException("Device Error"); // throws exception manually
    }

    void n() throws IOException {        // again declares the exception
        m();                             // calling m()
    }

    void p() {                           // handles the exception
        try {
            n();
        } catch (Exception e) {
            System.out.println("Exception Handled: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        throwsandthrowkey obj = new throwsandthrowkey();
        obj.p();
    }
}
