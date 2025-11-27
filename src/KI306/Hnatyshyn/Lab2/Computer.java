package KI306.Hnatyshyn.Lab2;

import java.io.*;

/**
 * Клас, що описує комп'ютер.
 * @author Hnatyshyn
 * @version 1.0
 */
public class Computer {
    private Processor cpu;
    private RAM memory;
    private HDD storage;
    private boolean isPoweredOn;
    private PrintWriter fout;

    /**
     * Конструктор без параметрів.
     * @throws FileNotFoundException якщо не вдалося створити файл логу
     */
    public Computer() throws FileNotFoundException {
        cpu = new Processor("Intel Core i5", 2.5);
        memory = new RAM(8);
        storage = new HDD(512);
        isPoweredOn = false;
        fout = new PrintWriter(new File("Log.txt"));
        fout.print("Створено екземпляр класу Computer з базовими параметрами.\n");
        fout.flush();
    }

    /**
     * Конструктор з параметрами.
     * @param cpuName назва процесора
     * @param cpuFreq частота процесора
     * @param ramSize обсяг оперативної пам'яті
     * @param hddSize обсяг жорсткого диску
     * @throws FileNotFoundException якщо не вдалося створити файл логу
     */
    public Computer(String cpuName, double cpuFreq, int ramSize, int hddSize) throws FileNotFoundException {
        cpu = new Processor(cpuName, cpuFreq);
        memory = new RAM(ramSize);
        storage = new HDD(hddSize);
        isPoweredOn = false;
        fout = new PrintWriter(new File("Log.txt"));
        fout.print("Створено екземпляр класу Computer із заданими параметрами.\n");
        fout.flush();
    }

    /**
     * Метод для ввімкнення комп'ютера.
     */
    public void turnOn() {
        isPoweredOn = true;
        fout.print("Комп'ютер ввімкнено.\n");
        fout.flush();
        System.out.println("Computer is ON.");
    }

    /**
     * Метод для вимкнення комп'ютера.
     */
    public void turnOff() {
        isPoweredOn = false;
        fout.print("Комп'ютер вимкнено.\n");
        fout.flush();
        System.out.println("Computer is OFF.");
    }

    /**
     * Метод для запуску програми.
     * @param programName назва програми
     */
    public void runProgram(String programName) {
        if (isPoweredOn) {
            fout.print("Запущено програму: " + programName + ".\n");
            System.out.println("Running " + programName + "...");
        } else {
            fout.print("Спроба запустити програму " + programName + " на вимкненому ПК.\n");
            System.out.println("Error: Computer is OFF.");
        }
        fout.flush();
    }

    /**
     * Метод для апгрейду оперативної пам'яті.
     * @param additionalSize доданий обсяг пам'яті
     */
    public void upgradeRAM(int additionalSize) {
        int oldSize = memory.getSize();
        memory.setSize(oldSize + additionalSize);
        fout.print("RAM оновлено з " + oldSize + "GB до " + memory.getSize() + "GB.\n");
        fout.flush();
        System.out.println("RAM upgraded.");
    }

    /**
     * Метод перевірки на віруси.
     */
    public void scanForViruses() {
        if (isPoweredOn) {
            fout.print("Запущено сканування на віруси. Загроз не виявлено.\n");
            System.out.println("System is clean.");
        } else {
            fout.print("Неможливо сканувати вимкнений ПК.\n");
        }
        fout.flush();
    }

    /**
     * Метод для запису даних на диск.
     * @param dataSize розмір даних
     */
    public void saveFile(int dataSize) {
        if (storage.getUsedSpace() + dataSize <= storage.getCapacity()) {
            storage.setUsedSpace(storage.getUsedSpace() + dataSize);
            fout.print("Збережено файл розміром " + dataSize + "GB. Зайнято: " + storage.getUsedSpace() + "GB.\n");
        } else {
            fout.print("Помилка збереження: недостатньо місця.\n");
            System.out.println("Not enough space!");
        }
        fout.flush();
    }

    /**
     * Метод для очищення диска (форматування).
     */
    public void formatDrive() {
        storage.setUsedSpace(0);
        fout.print("Диск відформатовано. Весь простір вільний.\n");
        fout.flush();
        System.out.println("Drive formatted.");
    }

    /**
     * Отримати інформацію про процесор.
     * @return рядок з даними CPU
     */
    public String getProcessorInfo() {
        fout.print("Запитано інформацію про процесор.\n");
        fout.flush();
        return cpu.getName() + " (" + cpu.getFrequency() + "GHz)";
    }

    /**
     * Отримати загальний стан системи.
     */
    public void printSystemInfo() {
        System.out.println("CPU: " + cpu.getName());
        System.out.println("RAM: " + memory.getSize() + "GB");
        System.out.println("HDD: " + storage.getCapacity() + "GB");
        fout.print("Виведено системну інформацію в консоль.\n");
        fout.flush();
    }

    /**
     * Метод для закриття файлу логу (звільнення ресурсів).
     */
    public void dispose() {
        fout.print("Завершення роботи. Лог закрито.\n");
        fout.close();
    }
}

/**
 * Клас процесора.
 */
class Processor {
    private String name;
    private double frequency;

    public Processor(String name, double frequency) {
        this.name = name;
        this.frequency = frequency;
    }
    public String getName() { return name; }
    public double getFrequency() { return frequency; }
}

/**
 * Клас оперативної пам'яті.
 */
class RAM {
    private int size; // GB

    public RAM(int size) { this.size = size; }
    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }
}

/**
 * Клас жорсткого диску.
 */
class HDD {
    private int capacity; // GB
    private int usedSpace;

    public HDD(int capacity) {
        this.capacity = capacity;
        this.usedSpace = 0;
    }
    public int getCapacity() { return capacity; }
    public int getUsedSpace() { return usedSpace; }
    public void setUsedSpace(int usedSpace) { this.usedSpace = usedSpace; }
}