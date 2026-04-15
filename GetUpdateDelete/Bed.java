class Bed 
{
    String brandNames[] = new String[10];
    int index;

    public boolean addBrand(String brand) {
        if (brand != null && !brand.isEmpty()) {
            if (index < brandNames.length) {
                brandNames[index++] = brand;
                return true;
            } else {
                System.out.println("Storage is full");
            }
        } else {
            System.out.println(brand + " is invalid");
        }
        return false;
    }

    public void getBrands() {
        System.out.println("Bed Brand Names:");
        for (String b : brandNames) {
            if (b != null) {
                System.out.println(b);
            }
        }
    }

    public String getBrandByName(String name) {
        for (String b : brandNames) {
            if (b != null && b.equals(name)) {
                return b;
            }
        }
        System.out.println(name + " is not found");
        return null;
    }

    public boolean updateBrand(String oldName, String newName) {
        for (int i = 0; i < brandNames.length; i++) {
            if (brandNames[i] != null && brandNames[i].equals(oldName)) {
                brandNames[i] = newName;
                return true;
            }
        }
        System.out.println(oldName + " is not found");
        return false;
    }

    public boolean deleteBrand(String name) {
        for (int i = 0; i < brandNames.length; i++) {
            if (brandNames[i] != null && brandNames[i].equals(name)) {

                // shifting
                for (int j = i; j < brandNames.length - 1; j++) {
                    brandNames[j] = brandNames[j + 1];
                }
                brandNames[brandNames.length - 1] = null;

                return true;
            }
        }
        System.out.println(name + " is not found");
        return false;
    }
}