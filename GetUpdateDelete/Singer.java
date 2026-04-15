class Singer 
{
    String songNames[] = new String[10];
    int index;

    public boolean addSong(String song) {
        if (song != null && !song.isEmpty()) {
            if (index < songNames.length) {
                songNames[index++] = song;
                return true;
            } else {
                System.out.println("Storage is full");
            }
        } else {
            System.out.println(song + " is invalid");
        }
        return false;
    }

    public void getSongs() {
        System.out.println("Shreya Ghoshal Songs:");
        for (String s : songNames) {
            if (s != null) {
                System.out.println(s);
            }
        }
    }

    public String getSongByName(String name) {
        for (String s : songNames) {
            if (s != null && s.equals(name)) {
                return s;
            }
        }
        System.out.println(name + " is not found");
        return null;
    }

    public boolean updateSong(String oldName, String newName) {
        for (int i = 0; i < songNames.length; i++) {
            if (songNames[i] != null && songNames[i].equals(oldName)) {
                songNames[i] = newName;
                return true;
            }
        }
        System.out.println(oldName + " is not found");
        return false;
    }

    public boolean deleteSong(String name) {
        for (int i = 0; i < songNames.length; i++) {
            if (songNames[i] != null && songNames[i].equals(name)) {

                // shifting
                for (int j = i; j < songNames.length - 1; j++) {
                    songNames[j] = songNames[j + 1];
                }
                songNames[songNames.length - 1] = null;

                return true;
            }
        }
        System.out.println(name + " is not found");
        return false;
    }
}