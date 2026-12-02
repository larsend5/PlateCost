package com.larsen;

public class MenuComponent {
    private String name;
    private String category;

    public MenuComponent(String name, String category) {
        String cleanedName = name.trim();

        if (cleanedName == "" || cleanedName == null) { throw new IllegalArgumentException("Name can not be empry"); }
        else this.name = cleanedName;

        this.category = category;
    }

    public String getName() {
        String cleanedName = name.trim();

        if (cleanedName == "" || cleanedName == null) { throw new IllegalArgumentException("Name can not be empry"); }
        else return cleanedName;
    }

    public String getCategory() { return category; }


}
