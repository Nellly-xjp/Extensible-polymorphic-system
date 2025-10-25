public class CPU implements Component {
  private final String name;
  private final double price;
  private final CpuType type;

  private CPU(Builder builder) {
    this.name = builder.name;
    this.price = builder.price;
    this.type = builder.type;
  }

  public static class Builder {
    private String name;
    private double price;
    private CpuType type;

    public Builder setName(String name) {
      this.name = name;
      return this;
    }

    public Builder setPrice(double price) {
      this.price = price;
      return this;
    }

    public Builder setType(CpuType type) {
      this.type = type;
      return this;
    }

    public CPU build() {
      if (name == null || type == null || price <= 0)
        throw new RuntimeException("Неправильні дані CPU!");
      return new CPU(this);
    }
  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public double getPrice() {
    return price;
  }

  public CpuType getType() {
    return type;
  }

  @Override
  public String toString() {
    return name + " (" + type + ") - " + price + " грн";
  }
}
