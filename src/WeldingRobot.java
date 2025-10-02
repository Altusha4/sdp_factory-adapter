public class WeldingRobot implements Machine {
    @Override
    public void start() {
        System.out.println("WeldingRobot is starting");
    }
    @Override
    public void doWork() {
        System.out.println("WeldingRobot is working");
    }
    @Override
    public void stop() {
        System.out.println("WeldingRobot is stopping");
    }
}
