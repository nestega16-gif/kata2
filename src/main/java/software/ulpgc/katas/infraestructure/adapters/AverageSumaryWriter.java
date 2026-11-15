package software.ulpgc.katas.infraestructure.adapters;

import software.ulpgc.katas.architecture.ports.SumaryWriter;

public class AverageSumaryWriter implements SumaryWriter {
    private final long average;

    public AverageSumaryWriter(long average) {
        this.average = average;
    }

    @Override
    public void write() {
        System.out.printf("La media de salarios es: %d", average);
    }
}
