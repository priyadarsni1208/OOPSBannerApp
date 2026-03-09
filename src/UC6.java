public class UC6 {

    public static void main(String[] args) {
        String[] banner = {
            getRow(0), getRow(1), getRow(2), getRow(3), getRow(4), getRow(5), getRow(6)
        };

        for (String line : banner) {
            System.out.println(line);
        }
    }

    public static String getRow(int row) {
        return String.join("  ", getO(row), getO(row), getP(row), getS(row));
    }

    public static String getO(int row) {
        String[] o = {" OOO ", "O   O", "O   O", "O   O", "O   O", "O   O", " OOO "};
        return o[row];
    }

    public static String getP(int row) {
        String[] p = {"PPPP ", "P   P", "P   P", "PPPP ", "P    ", "P    ", "P    "};
        return p[row];
    }

    public static String getS(int row) {
        String[] s = {" SSSS", "S    ", "S    ", " SSS ", "    S", "    S", "SSSS "};
        return s[row];
    }
}