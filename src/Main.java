class CustomElement {
    private int number;
    private boolean isNumber = false;
    private String str;

    public CustomElement(int number) {
        this.number = number;
        this.isNumber = true;
    }

    public CustomElement(String str) {
        this.str = str;
    }

    public boolean isNumber() {
        return isNumber;
    }

    public int getNumber() {
        return number;
    }

    public String getString() {
        return str;
    }

    public void print() {
        if (isNumber) {
            System.out.println(this.getNumber());
        } else {
            System.out.println(this.getString());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        String test;
        CustomElement[] array = new CustomElement[4];

        array[0] = new CustomElement(1);
        array[1] = new CustomElement("второй");
        array[2] = new CustomElement(3);
        array[3] = new CustomElement("четвёртый");

        for (CustomElement element : array) {
            element.print();
        }
    }
}