package org.adrionrid.aston.task3;

import org.adrionrid.aston.task3.adapter.MyUsbDevice;
import org.adrionrid.aston.task3.adapter.TypeC;
import org.adrionrid.aston.task3.adapter.USB;
import org.adrionrid.aston.task3.adapter.UsbToTypeCAdapter;
import org.adrionrid.aston.task3.builder.Computer;
import org.adrionrid.aston.task3.chain.ConsoleLogger;
import org.adrionrid.aston.task3.chain.EmailLogger;
import org.adrionrid.aston.task3.chain.Logger;
import org.adrionrid.aston.task3.decorator.BracketDecorator;
import org.adrionrid.aston.task3.decorator.Printer;
import org.adrionrid.aston.task3.decorator.SimplePrinter;
import org.adrionrid.aston.task3.proxy.Image;
import org.adrionrid.aston.task3.proxy.ProxyImage;
import org.adrionrid.aston.task3.strategy.CreditCardPayment;
import org.adrionrid.aston.task3.strategy.Order;
import org.adrionrid.aston.task3.strategy.PayPalPayment;

public final class Task3 {
    public static void main(final String[] args) {
        System.out.println("=== 1. ПАТТЕРН: СТРАТЕГИЯ ===");
        final Order order = new Order();
        order.setPaymentStrategy(new CreditCardPayment());
        order.processOrder(1500);
        order.setPaymentStrategy(new PayPalPayment());
        order.processOrder(3000);

        System.out.println("\n=== 2. ПАТТЕРН: ЦЕПОЧКА ОБЯЗАННОСТЕЙ ===");
        final Logger consoleLogger = new ConsoleLogger();
        final Logger emailLogger = new EmailLogger();
        consoleLogger.setNext(emailLogger);
        
        consoleLogger.log(1, "Обычное системное сообщение");
        consoleLogger.log(2, "Критическая ошибка отправлена на почту");

        System.out.println("\n=== 3. ПАТТЕРН: БИЛДЕР ===");
        final Computer computer = new Computer.Builder()
                .setCpu("Intel i7")
                .setRam("32GB")
                .build();
        System.out.println("Создан компьютер: CPU = " + computer.getCpu() + ", RAM = " + computer.getRam());

        System.out.println("\n=== 4. ПАТТЕРН: ПРОКСИ ===");
        final Image image = new ProxyImage();
        System.out.println("Первый вызов (инициализация + показ):");
        image.display();
        System.out.println("Второй вызов (только показ из кэша):");
        image.display();

        System.out.println("\n=== 5. ПАТТЕРН: ДЕКОРАТОР ===");
        final Printer simplePrinter = new SimplePrinter();
        final Printer decoratedPrinter = new BracketDecorator(simplePrinter);
        System.out.print("Обычный принтер: ");
        simplePrinter.print();
        System.out.print("\nДекорированный принтер: ");
        decoratedPrinter.print();
        System.out.println();

        System.out.println("\n=== 6. ПАТТЕРН: АДАПТЕР ===");
        final USB oldUsbDevice = new MyUsbDevice();
        final TypeC adapter = new UsbToTypeCAdapter(oldUsbDevice);
        System.out.print("Клиент думает, что подключает Type-C: ");
        adapter.connectTypeC();
    }
}
