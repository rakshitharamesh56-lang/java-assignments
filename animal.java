package abstraction;

abstract class animal {
    abstract void eat();
    void run(){
        System.out.println("running..");
    }
}
class lion extends animal{
    void eat(){                     // here void eat is overidden...using this body can be written here
        System.out.println("meat");
    }
}
class Driver{
    public static void main(String[] args) {
        lion l = new lion();
        l.eat();
        l.run();
    }
}
