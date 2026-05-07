package security;

public class LoggingDecorator extends DataSourceDecorator {

    public LoggingDecorator(DataSource source) {
        super(source);
    }

    @Override
    public void writeData(String data) {
        System.out.println("Logging: Writing data -> " + data);
        super.writeData(data);
    }

    @Override
    public String readData() {
        System.out.println("Logging: Reading data");
        return super.readData();
    }
}