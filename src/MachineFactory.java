public class MachineFactory {
    public static Machine createMachine(String type) {
        switch (type.toLowerCase()) {
            case "conveyor": return new ConveyorBelt();
            case "welding": return new WeldingRobot();
            case "packaging": return new PackagingAdapter(new LegacyPackagingMachine());
            default: throw new IllegalArgumentException("Invalid machine type" + type);
        }
    }
}
