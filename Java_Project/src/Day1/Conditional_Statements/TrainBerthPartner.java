package Day1.Conditional_Statements;

import java.util.Scanner;

public class TrainBerthPartner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int seat = sc.nextInt();
        int mod = seat % 8;

        int partner = 0;
        String berth = "";

        switch (mod) {
            case 1:
                partner = seat + 3;
                berth = "LB";
                break;
            case 2:
                partner = seat + 3;
                berth = "MB";
                break;
            case 3:
                partner = seat + 3;
                berth = "UB";
                break;
            case 4:
                partner = seat - 3;
                berth = "LB";
                break;
            case 5:
                partner = seat - 3;
                berth = "MB";
                break;
            case 6:
                partner = seat - 3;
                berth = "UB";
                break;
            case 7:
                partner = seat + 1;
                berth = "SL";
                break;
            case 0:
                partner = seat - 1;
                berth = "SU";
                break;
        }

        System.out.println(partner + " " + berth);

        sc.close();
    }
}
