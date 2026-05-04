// Crop.java (Base Class)
public abstract class Crop {
    private String name;
        private double area; // hectares
            private double pricePerTon;

                public Crop(String name, double area, double pricePerTon) {
                        this.name = name;
                                this.area = area;
                                        this.pricePerTon = pricePerTon;
                                            }

                                                public String getName() {
                                                        return name;
                                                            }

                                                                public double getArea() {
                                                                        return area;
                                                                            }

                                                                                public double getPricePerTon() {
                                                                                        return pricePerTon;
                                                                                            }

                                                                                                // Abstract method (polymorphism)
                                                                                                    public abstract double calculateYield();

                                                                                                        public double calculateRevenue() {
                                                                                                                return calculateYield() * pricePerTon;
                                                                                                                    }

                                                                                                                        public abstract int getHarvestDays();
                                                                                                                        }