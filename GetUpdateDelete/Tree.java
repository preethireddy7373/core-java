class Tree 
{
    String treenames[] = new String[10];
    int index;

    public boolean addTree(String name) {
        if (name != null && !name.isEmpty()) {
            if (index < treenames.length) {
                treenames[index++] = name;
                return true;
            } else {
                System.out.println("Storage is full");
            }
        } else {
            System.out.println(name + " is invalid");
        }
        return false;
    }

    public void getTrees() {
        System.out.println("Tree Names:");
        for (String t : treenames) {
            if (t != null) {
                System.out.println(t);
            }
        }
    }

    public String getTreeByName(String name) {
        for (String t : treenames) {
            if (t != null && t.equals(name)) {
                return t;
            }
        }
        System.out.println(name + " is not found");
        return null;
    }

    public boolean updateTree(String oldName, String newName) {
        for (int i = 0; i < treenames.length; i++) {
            if (treenames[i] != null && treenames[i].equals(oldName)) {
                treenames[i] = newName;
                return true;
            }
        }
        System.out.println(oldName + " is not found");
        return false;
    }

    public boolean deleteTree(String name) {
        for (int i = 0; i < treenames.length; i++) {
            if (treenames[i] != null && treenames[i].equals(name)) {

                // shifting
                for (int j = i; j < treenames.length - 1; j++) {
                    treenames[j] = treenames[j + 1];
                }
                treenames[treenames.length - 1] = null;

                return true;
            }
        }
        System.out.println(name + " is not found");
        return false;
    }
}