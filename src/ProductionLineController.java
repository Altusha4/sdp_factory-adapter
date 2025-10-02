import java.util.ArrayList;
import java.util.List;

public class ProductionLineController {
    private List<Machine> machines = new ArrayList<>();

    public void addMachine(Machine m) {
        machines.add(m);
    }
    public void runAll() {
        for (Machine m : machines) m.start();
        for (Machine m : machines) m.doWork();
        for (Machine m : machines) m.stop();
    }
}
