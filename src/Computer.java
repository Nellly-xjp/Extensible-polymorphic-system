public class Computer {
  private final CPU cpu;
  private final GPU gpu;

  private Computer(Builder builder) {
    this.cpu = builder.cpu;
    this.gpu = builder.gpu;
  }

  public static class Builder {
    private CPU cpu;
    private GPU gpu;

    public Builder setCPU(CPU cpu) {
      this.cpu = cpu;
      return this;
    }

    public Builder setGPU(GPU gpu) {
      this.gpu = gpu;
      return this;
    }

    public Computer build() {
      if (cpu == null) {
        throw new RuntimeException("Неможливо створити ПК без процесора!");
      }
      return new Computer(this);
    }
  }

  public double getTotalPrice() {
    double sum = cpu.getPrice();
    if (gpu != null) sum += gpu.getPrice();
    return sum;
  }

  @Override
  public String toString() {
    return "ПК:\n" +
        "Процесор: " + cpu + "\n" +
        (gpu != null ? "Відеокарта: " + gpu + "\n" : "Без відеокарти\n") +
        "Загальна ціна: " + getTotalPrice() + " грн";
  }
}
