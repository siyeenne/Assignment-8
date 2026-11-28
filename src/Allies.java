package PACKAGE_NAME;

public enum Allies {
    MAYSILEE, WYATT, AUTUMN, WELLIE, RINGINA, KERNA, AMPERT, LOULOU;

    public String team() {
        return "Autumn, Ringina, and Wellie team up";
    }

    public String team(Allies partner) {
        return "Wyatt is the one who got stabbed by Panache's sword to protect the young LouLou. Maysilee watches him die and avenges him by killing Panache later on.";
    }

    public String team(Allies partner1, Allies partner2) {
        return "Maysilee has an understanding with Autumn and Ringina that they don't target each other because they're part of the Newcomers.";
    }




}
