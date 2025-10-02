public class PackagingAdapter implements Machine {
    private LegacyPackagingMachine legacy;

    public PackagingAdapter(LegacyPackagingMachine legacy) {
        this.legacy = legacy;
    }
    @Override
    public void start() {
        System.out.println("init");
    }
    @Override
    public void doWork() {
        System.out.println("working");
    }
    @Override
    public void stop() {
        System.out.println("stop");
    }
}
