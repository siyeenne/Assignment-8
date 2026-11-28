package PACKAGE_NAME;

public class Assignment8 {
    public static void main(String[] args) {

        Newcomers newcomers = new Newcomers();
        Panache panache = new Panache();
        Haymitch haymitch = new Haymitch();



        haymitch.flee();
        panache.getWeapons();
        newcomers.cower();

        System.out.println(Allies.AUTUMN.team());

        System.out.println(Allies.MAYSILEE.team(Allies.WYATT));

        System.out.println(Allies.AUTUMN.team(Allies.RINGINA, Allies.WELLIE));


    }

}

