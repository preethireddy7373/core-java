class Cylinder 
{
    String cylindernames[] = new String[10];
    int index;

    public boolean addCylinder(String name) {
        if (name != null && !name.isEmpty()) {
            if (index < cylindernames.length) {
                cylindernames[index++] = name;
                return true;
            } else {
                System.out.println("Storage is full");
            }
        } else {
            System.out.println(name + " is invalid");
        }
        return false;
    }

    public void getCylinders() {
        System.out.println("Cylinder Names:");
        for (String c : cylindernames) {
            if (c != null) {
                System.out.println(c);
            }
        }
    }

    public String getCylinderByName(String name) {
        for (String c : cylindernames) {
            if (c != null && c.equals(name)) {
                return c;
            }
        }
        System.out.println(name + " is not found");
        return null;
    }

    public boolean updateCylinder(String oldName, String newName) {
        for (int i = 0; i < cylindernames.length; i++) {
            if (cylindernames[i] != null && cylindernames[i].equals(oldName))
			{
                cylindernames[i] = newName;
                return true;
            }
        }
        System.out.println(oldName + " is not found");
        return false;
    }

    public boolean deleteCylinder(String name) {
        for (int i = 0; i < cylindernames.length; i++) {
            if (cylindernames[i] != null && cylindernames[i].equals(name)) {

                // shifting
                for (int j = i; j < cylindernames.length - 1; j++) {
                    cylindernames[j] = cylindernames[j + 1];
                }
                cylindernames[cylindernames.length - 1] = null;

                return true;
            }
        }
        System.out.println(name + " is not found");
        return false;
    }
}