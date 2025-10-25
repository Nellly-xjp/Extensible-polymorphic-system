public class GPU implements Component {
  private final String name;
  private final double price;
  private final GpuBrand brand;

  private GPU(Builder builder) {
    this.name = builder.name;
    this.price = builder.price;
    this.brand = builder.brand;
  }

  public static class Builder {
    private String name;
    private double price;
    private GpuBrand brand;

    public Builder setName(String name) {
      this.name = name;
      return this;
    }

    public Builder setPrice(double price) {
      this.price = price;
      return this;
    }

    public Builder setBrand(GpuBrand brand) {
      this.brand = brand;
      return this;
    }

    public GPU build() {
      if (name == null || brand == null || price <= 0)
        throw new RuntimeException("Неправильні дані GPU!");
      return new GPU(this);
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

  @Override
  public String toString() {
    return name + " (" + brand + ") - " + price + " грн";
  }
}
