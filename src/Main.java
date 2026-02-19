import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;



public class Main {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLACK = "\u001B[30m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_WHITE = "\u001B[37m";

    public static void clearConsole()
    {
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
    }
    public static void main(String[] args) {
        String vyber;
        boolean operaceProbehla = false;
        int count;
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        Postava postava;
        String odpoved;
        ArrayList<Alkohol> alkoholData = new ArrayList<>();
        ArrayList<MichaniceDvou> michaniceDvouData = new ArrayList<>();
        try {
            File myObj = new File("alkohol.txt");
            Scanner myReader = new Scanner(myObj);
            while (myReader.hasNextLine()) {
                String radek = myReader.nextLine();
                String[] data = radek.split(";");
                alkoholData.add(new Alkohol(data[0], data[1], Float.parseFloat(data[2])));
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        try {
            File myObj = new File("michane_drinky.txt");
            Scanner myReader = new Scanner(myObj);
            while (myReader.hasNextLine()) {
                String radek = myReader.nextLine();
                String[] data = radek.split(";");
                michaniceDvouData.add(new MichaniceDvou(data[0], data[1], data[2], data[3]));
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        while(true)
        {
            do{

                System.out.println(ANSI_PURPLE + "Vyber si postavu: " + ANSI_RESET);
                vyber = scanner.nextLine();
                switch (vyber) {
                    case "Kamioňák Karel", "Kamionak Karel" -> {
                        postava = new Postava("Kamionak Karel", 5, 10000, "Muž", "", 58, "Takovou chcanku jsem ještě nepil.", "Pivák je samozřejmost.", "Chcanka pro buzny.", "Michal co to všechno smíchal.", "To bodlo.", "Slušnej vypínák");
                        operaceProbehla = true;
                    }
                    default -> postava = new Postava("", 0, 0, "", "", 0, "", "", "", "", "", "");
                }
            }while(!operaceProbehla);
            clearConsole();
            ArrayList<Alkohol> alkoholNaVyber = new ArrayList<>();
            ArrayList<Alkohol> alkoholVybrany = new ArrayList<>();
            int damage = 0;
            while(postava.zivoty>0)
            {
                String pokracovat = "";
                System.out.println(postava.vzhled);
                for (int i = 0; i < 5; i++) {
                    System.out.println(postava.jmeno);
                    System.out.println(postava.zivoty);
                    System.out.println(postava.odolnost);
                    int vyberPozitek = 0;
                    for (int j = 0; j < 3; j++) {
                        alkoholNaVyber.add(alkoholData.get(random.nextInt(alkoholData.size())));
                    }
                    count=0;
                    System.out.println("Vyber požitek pro " + postava.jmeno + ":");
                    for (Alkohol alkohol : alkoholNaVyber) {
                        count++;
                        System.out.print(count);
                        System.out.println(". " + alkohol.getNazev());
                    }

                    while(vyberPozitek > 3 || vyberPozitek <= 0)
                    {
                        vyberPozitek = scanner.nextInt();
                    }
                    vyberPozitek--;
                    alkoholVybrany.add(alkoholNaVyber.get(vyberPozitek));
                    alkoholNaVyber.clear();
                    clearConsole();
                }
                for (int i = 0; i < 5; i++) {
                    switch (alkoholVybrany.get(i).getDruh()) {
                        case "Tvrdý alkohol" -> damage = 4;
                        case "Pivo" -> damage = 50;
                        case "Víno" -> damage = 20;
                    }
                    damage =(int) (damage * alkoholVybrany.get(i).getProcentaAlkoholu())/ postava.odolnost;
                    System.out.println(alkoholVybrany.get(i).getNazev() + " dal damage: " + damage);
                    postava.zivoty = postava.zivoty - damage;
                }
                for (int i = 0; i < 5; i++) {
                    for (int j = 0; j < 5; j++) {
                        for (MichaniceDvou michaniceDvou: michaniceDvouData) {
                            if(michaniceDvou.alkohol_nazev1.equals(alkoholVybrany.get(i).getNazev()) && michaniceDvou.alkohol_nazev2.equals(alkoholVybrany.get(j).getNazev()))
                            {
                                System.out.println("\nVytvořil si míchanici: " + michaniceDvou.nazev + "!");
                                switch (michaniceDvou.rarita){
                                    case "common":
                                        System.out.print(ANSI_BLACK);
                                        damage = 500;
                                        break;
                                    case "uncommon":
                                        System.out.print(ANSI_GREEN);
                                        damage = 750;
                                        break;
                                    case "rare":
                                        System.out.print(ANSI_BLUE);
                                        damage = 1000;
                                        break;
                                    case "epic":
                                        System.out.print(ANSI_PURPLE);
                                        damage = 1500;
                                        break;
                                    case "legendary":
                                        System.out.print(ANSI_YELLOW);
                                        damage = 3000;
                                        break;
                                }
                                System.out.println(michaniceDvou.rarita);
                                postava.zivoty = postava.zivoty - (damage/ postava.odolnost);
                                System.out.println("Míchanica dala damage: " + (damage/ postava.odolnost) + ANSI_RESET);
                            }
                        }
                    }
                }
                System.out.println(postava.jmeno);
                System.out.println(postava.zivoty);
                System.out.println(postava.odolnost);
                System.out.println("Napište cokoliv pro pokračování ve hře");
                pokracovat = scanner.nextLine();
            }
            do {
                System.out.println("Chcete dát novou hru? (ano/ne)");
                odpoved = scanner.nextLine();
                if(odpoved.equals("ne")){
                    return;
                }
            }while (!odpoved.equals("ano") && !odpoved.equals("ne"));
            odpoved = "";
        }
    }
}
