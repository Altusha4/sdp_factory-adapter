public class ConveyorBelt implements Machine {
    @Override
    public void start() {
        System.out.println("ConveyorBelt is starting");
    }
    @Override
    public void doWork() {
        System.out.println("ConveyorBelt is working");
    }
    @Override
    public void stop() {
        System.out.println("ConveyorBelt is stopping");
    }
}
