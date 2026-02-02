
import java.util.Scanner;

public class WaterJug2 {

    static int gcd(int a, int b) {
        int result = 1;
        int min = (a < b) ? a : b;

        for (int i = 1; i <= min; i++) {
            if (a % i == 0 && b % i == 0) {
                result = i;
            }
        }
        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
//jug-0-max water in jug A , jug-1-max water in jug B , jug-3-target
//state-1-current water in jug A , state-2-current water in jug B/
        int jug[] = new int[3];
        int state[] = new int[2];

        System.out.print("Enter capacity of Jug A: ");
        jug[0] = sc.nextInt();

        System.out.print("Enter capacity of Jug B: ");
        jug[1] = sc.nextInt();

        System.out.print("Enter target amount: ");
        jug[2] = sc.nextInt();

        int g = gcd(jug[0], jug[1]);

        int maxJug = (jug[0] > jug[1]) ? jug[0] : jug[1];


        if (jug[2] > maxJug || jug[2] % g != 0) {
            System.out.println("\nNo solution possible.");
            return;
        }


        state[0] = 0;
        state[1] = 0;

        System.out.println("\nSteps:");
//loop will run until either of jug A and jug B is not currently equal to target
        while (state[0] != jug[2] && state[1] != jug[2]) {

//if jug A is empty , we will completetly fill jug A
            if (state[0] == 0) {
                state[0] = jug[0];
                System.out.println("Fill Jug A -> (" + state[0] + ", " + state[1] + ")");
            }


            int spaceInB = jug[1] - state[1];
// we are deciding how much water we are gonna transfer,condn true , 
// transfer will be equal to water currently in jug A 
//  otherwise we will transfer water avaible as spaceInB
            int transfer = (state[0] <= spaceInB) ? state[0] : spaceInB;

            state[0] -= transfer;
            state[1] += transfer;

            System.out.println("Pour A to B -> (" + state[0] + ", " + state[1] + ")");

//if currently jug B is full , we will empty it
            if (state[1] == jug[1]) {
                state[1] = 0;
                System.out.println("Empty Jug B -> (" + state[0] + ", " + state[1] + ")");
            }
        }

        System.out.println("\nTarget achieved");
    }
}
