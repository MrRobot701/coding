import java.io.Serializable;

class Example implements Serializable {

    private String name;
    private int age;
    public static final long serialVersionUID = 1234L;

    public static void main(String[] args) {
        Example example = new Example();
        for(int i = 0; i < 10; i++) {
            example.hello();
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void hello() {
        System.out.println("Hello");
    }
}