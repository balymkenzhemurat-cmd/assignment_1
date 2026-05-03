package org.example;
public class MyTestingClass {
    int a;
    int b;

    public MyTestingClass(int a, int b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public int hashCode() {
        return 31 * a + b;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MyTestingClass)) return false;
        MyTestingClass other = (MyTestingClass) o;
        return a == other.a && b == other.b;
    }
}