package builder_pattern;

public class Car {

    private String model;
    private String manufacturer;
    private String type;
    private String engine;
    private double price;


    private Car(CarBuilder builder) {
        this.model = builder.model;
        this.manufacturer = builder.manufacturer;
        this.type = builder.type;
        this.engine = builder.engine;
        this.price = builder.price;

    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getEngine() {
        return engine;
    }

    public void setEngine(String engine) {
        this.engine = engine;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Car{" +
                "model='" + model + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", type='" + type + '\'' +
                ", engine='" + engine + '\'' +
                ", price=" + price +
                '}';
    }

    public static CarBuilder builder(){
        return new CarBuilder();
    }

    public static class CarBuilder {
        private String model;
        private String manufacturer;
        private String type;
        private String engine;
        private double price;

        public CarBuilder model(String model) {
            this.model = model;
            return this;
        }

        public CarBuilder manufacturer(String manufacturer) {
            this.manufacturer = manufacturer;
            return this;
        }

        public CarBuilder type(String type) {
            this.type = type;
            return this;
        }

        public CarBuilder engine(String engine) {
            this.engine = engine;
            return this;
        }

        public CarBuilder price(double price) {
            this.price = price;
            return this;
        }

        public Car build() {
            return new Car(this);
        }

    }

}
