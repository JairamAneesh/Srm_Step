public class OOPSBannerUC3 {

    public static void main(String[] args) {

        // Each row of the OOPS banner using String.join()

        String row1 = String.join("  ",
        
                " OOO ",
                " OOO ",
                "PPPP ",
                " SSSS"
        );

        String row2 = String.join("  ",
                "O   O",
                "O   O",
                "P   P",
                "S    "
        );

        String row3 = String.join("  ",
                "O   O",
                "O   O",
                "PPPP ",
                " SSS "
        );

        String row4 = String.join("  ",
                "O   O",
                "O   O",
                "P    ",
                "    S"
        );

        String row5 = String.join("  ",
                " OOO ",
                " OOO ",
                "P    ",
                "SSSS "
        );

        System.out.println(row1);
        System.out.println(row2);
        System.out.println(row3);
        System.out.println(row4);
        System.out.println(row5);
    }
}