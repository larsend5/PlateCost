package com.larsen;

abstract class MenuComponent {
    private String name;
    private String category;

    public MenuComponent(String name, String category) {
        String cleanedName = name.trim();

        if (cleanedName == "" || cleanedName == null) { throw new IllegalArgumentException("Name can not be empty"); }
        else this.name = cleanedName;

        this.category = category;
    }

    public String getName() { return name; }

    public void setName(String name) {
        String cleanedName = name.trim();

        if (cleanedName == "" || cleanedName == null) { throw new IllegalArgumentException("Name can not be empty"); }
        else this.name = name;
    }

    public String getCategory() { return category; }

    public void setCategory(String category) { this.category = category; }

    public boolean canUseUnit(Unit other) { return getDefaultUnit().isCompatible(other); }

    public abstract void costPer(Unit unit);

    public abstract Unit getDefaultUnit();
}
