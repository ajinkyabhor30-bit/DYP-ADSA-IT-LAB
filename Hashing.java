import java.util.*;

class Hashing {
    static int size = 10;
    static int[] hash = new int[size];

    static void linearInsert(int key) {
        int index = key % size;

        while (hash[index] != 0) {
            index = (index + 1) % size;
        }

        hash[index] = key;
    }

    static void quadraticInsert(int key) {
        int index = key % size;
        int i = 1;

        while (hash[index] != 0) {
            index = (index + i * i) % size;
            i++;
        }

        hash[index] = key;
    }

    public static void main(String args[]) {
        int[] arr = {23, 43, 13, 27};

        System.out.println("Linear Probing:");
        Arrays.fill(hash, 0);

        for (int x : arr)
            linearInsert(x);

        System.out.println(Arrays.toString(hash));

        System.out.println("\nQuadratic Probing:");
        Arrays.fill(hash, 0);

        for (int x : arr)
            quadraticInsert(x);

        System.out.println(Arrays.toString(hash));
    }
}