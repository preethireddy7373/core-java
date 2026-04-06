class WeatherStation 
{

    String temperatureReadings[] = new String[17];
    int index;

    public boolean addTemperature(String temperature) {
        boolean isTemperatureAdded = false;

        if (index < temperatureReadings.length) {
            if (temperature != null && !temperature.isEmpty()) {

                temperatureReadings[index++] = temperature;
                isTemperatureAdded = true;

            } else {
                System.out.println(temperature + " is not valid");
            }
        } else {
            System.out.println("Temperature list is full");
        }
        return isTemperatureAdded;
    }

    public void getAddTemperatures() {
        for (String temperature : temperatureReadings)
            System.out.println(temperature);
    }
}