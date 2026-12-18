package week5;

import java.util.Arrays;

class worker{
    int id;
    String name;

    public int getId() {
        return id;
    }

    public worker(int id) {
        this.id = id;
    }

    public worker(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;

    }
}

public class TostringExample {
    public static void main(String[] args) {
        worker obj = new worker(101);
        System.out.println(obj);



    }
}
