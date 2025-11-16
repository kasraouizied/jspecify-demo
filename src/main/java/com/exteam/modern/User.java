package com.exteam.modern;

public class User {
    private final String name;

    public User(String name) {
        this.name = name; // Le nom ne peut pas être null ici
    }

    String getName() {
        return name;
    }

    public int getNameLength() {
        return name.length();
    }


    public User findUser(String id) {
        if (id.equals("admin")) {
            return new User("Administrator");
        }
        // L'utilisateur n'est pas trouvé, on peut pas  retourner null
        // return null;
        return new User("guest");
    }
}
