public class Main {
    public static void main(String[] args) {
        ProductionLineController controller = new ProductionLineController();

        controller.addMachine(MachineFactory.createMachine("conveyor"));
        controller.addMachine(MachineFactory.createMachine("welding"));
        controller.addMachine(MachineFactory.createMachine("packaging"));

        controller.runAll();
    }
}