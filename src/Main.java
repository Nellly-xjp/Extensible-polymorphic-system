import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("=== Конфігуратор ПК ===");
    System.out.println("Оберіть тип процесора:");
    System.out.println("1. Intel\n2. AMD");
    int cpuChoice = sc.nextInt();
    CpuType cpuType = (cpuChoice == 1) ? CpuType.INTEL : CpuType.AMD;

    CPU cpu = new CPU.Builder()
        .setName(cpuType == CpuType.INTEL ? "Intel Core i5" : "AMD Ryzen 5")
        .setPrice(cpuType == CpuType.INTEL ? 7000 : 6500)
        .setType(cpuType)
        .build();

    System.out.println("Додати відеокарту? (1 - так, 0 - ні)");
    int addGpu = sc.nextInt();

    GPU gpu = null;
    if (addGpu == 1) {
      gpu = new GPU.Builder()
          .setName("NVIDIA RTX 4060")
          .setBrand(GpuBrand.NVIDIA)
          .setPrice(15000)
          .build();
    }

    Computer pc = new Computer.Builder()
        .setCPU(cpu)
        .setGPU(gpu)
        .build();

    System.out.println("\nВаша збірка готова!");
    System.out.println(pc);
  }
}
