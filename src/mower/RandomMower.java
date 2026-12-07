package mower;

import java.io.IOException;
import java.util.Random;

public class RandomMower extends Mower {

    RandomMower(int size, int ant) {
        float a = size;
        float b = ant;
        float c = (b / ((a - 2) * (a - 2)));

        if (c > 0.30) {
            System.out.printf("Too many ants\n");
            System.out.printf("Maximum: 30,0 %%\n");
            System.out.printf("Currently: %.1f %%\n", (c * 100));
            System.exit(0);
        } else {
            this.size = size;
            totalGrass = (((size - 2) * (size - 2)) - ant);
            lawn = new String[size][size];
            newLawn(size, ant);
        }
    }

    public void cut() throws IOException, InterruptedException {

        for (int i = 0; i < size; i++) {
            for (int i2 = 0; i2 < size; i2++) {
                if ("w".equals(lawn[i][i2])) {
                    lawn[i][i2] = "C";
                    alreadyCut++;
                    print();
                    _cut();
                    return;
                }
            }
        }
    }

    private void _cut() throws IOException, InterruptedException {

        int x;
        Random rand = new Random();

        do {
            for (int i = 1; i < size - 1; i++) {
                for (int i2 = 1; i2 < size - 1; i2++) {
                    if (alreadyCut >= totalGrass)
                        return;
                    if ("C".equals(lawn[i][i2])) {
                        if (diagonal == true) {
                            x = rand.nextInt(8);
                            if ("w".equals(lawn[i][i2 + 1])) {
                                right();
                            } else if ("w".equals(lawn[i][i2 - 1])) {
                                left();
                            } else if ("w".equals(lawn[i - 1][i2])) {
                                up();
                            } else if ("w".equals(lawn[i + 1][i2])) {
                                down();
                            } else if ("w".equals(lawn[i - 1][i2 + 1])) {
                                rightUp();
                            } else if ("w".equals(lawn[i + 1][i2 + 1])) {
                                rightDown();
                            } else if ("w".equals(lawn[i + 1][i2 - 1])) {
                                leftDown();
                            } else if ("w".equals(lawn[i - 1][i2 - 1])) {
                                leftUp();
                            } else if (x == 0) {
                                right();
                                right();
                                right();
                            } else if (x == 1) {
                                left();
                                left();
                                left();
                            } else if (x == 2) {
                                up();
                                up();
                                up();
                            } else if (x == 3) {
                                down();
                                down();
                                down();
                            } else if (x == 4) {
                                rightUp();
                                rightUp();
                                rightUp();
                            } else if (x == 5) {
                                rightDown();
                                rightDown();
                                rightDown();
                            } else if (x == 6) {
                                leftUp();
                                leftUp();
                                leftUp();
                            } else if (x == 7) {
                                leftDown();
                                leftDown();
                                leftDown();
                            }
                        }
                        if (diagonal == false) {
                            x = rand.nextInt(4);
                            if ("w".equals(lawn[i][i2 + 1])) {
                                right();
                            } else if ("w".equals(lawn[i][i2 - 1])) {
                                left();
                            } else if ("w".equals(lawn[i - 1][i2])) {
                                up();
                            } else if ("w".equals(lawn[i + 1][i2])) {
                                down();
                            } else if (("w".equals(lawn[i - 1][i2 + 1])) && (up())) {
                                right();
                            } else if (("w".equals(lawn[i - 1][i2 + 1])) && (right())) {
                                up();
                            } else if (("w".equals(lawn[i + 1][i2 + 1])) && (down())) {
                                right();
                            } else if (("w".equals(lawn[i + 1][i2 + 1])) && (right())) {
                                down();
                            } else if (("w".equals(lawn[i + 1][i2 - 1])) && (down())) {
                                left();
                            } else if (("w".equals(lawn[i + 1][i2 - 1])) && (left())) {
                                down();
                            } else if (("w".equals(lawn[i - 1][i2 - 1])) && (up())) {
                                left();
                            } else if (("w".equals(lawn[i - 1][i2 - 1])) && (left())) {
                                up();
                            } else if (x == 0) {
                                right();
                                right();
                                right();
                            } else if (x == 1) {
                                left();
                                left();
                                left();
                            } else if (x == 2) {
                                up();
                                up();
                                up();
                            } else if (x == 3) {
                                down();
                                down();
                                down();
                            }
                        }
                    }
                }
            }
        } while (alreadyCut < totalGrass);
    }
}
