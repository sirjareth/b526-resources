package com.joysistvi.s12.discussion;



public class Printer {

    public static void main(String[] args) {
        VariableScope.b();
        VariableScope obj = new VariableScope();
        obj.a();
    }

    void d() {
        VariableScope obj = new VariableScope();
        obj.a();
    }
}
/*
    static property belongs to the class
    instance property belongs to the instance/object
 */
