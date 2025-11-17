public class Demo {
    // метод findBestSeat отдельно, внутри класса, но вне main
    public static int findBestSeat(int[] seats) {
        int n = seats.length;
        int bestIndex = -1;
        int maxDist = -1;

        int lastOne = -1;

        for (int i = 0; i < n; i++) {
            if (seats[i] == 1) {
                if (lastOne == -1) {
                    // первые нули до первой единицы
                    if (i > maxDist) {
                        maxDist = i;
                        bestIndex = 0;
                    }
                } else {
                    int dist = (i - lastOne) / 2;
                    if (dist > maxDist) {
                        maxDist = dist;
                        bestIndex = lastOne + dist;
                    }
                }
                lastOne = i;
            }
        }

        // проверяем хвост (нули после последней 1)
        if (n - 1 - lastOne > maxDist) {
            bestIndex = n - 1;
        }

        return bestIndex;
    }

    public static void main(String[] args) {
        int[] seats = {1, 0, 0, 1, 1, 0 ,0 , 0, 0, 0, 0, 1, 0, 1};
        System.out.println(findBestSeat(seats)); // 👉 2
    }
}

