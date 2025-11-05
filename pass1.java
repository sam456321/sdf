import java.io.*;
import java.util.*;

public class pass1 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("in.txt"));
        PrintWriter im = new PrintWriter("IM.txt");
        PrintWriter st = new PrintWriter("ST.txt");
        PrintWriter lt = new PrintWriter("LT.txt");

        String IS[] = {"STOP","ADD","SUB","MULT","MOVER","MOVEM","COMP","BC","DIV","READ","PRINT"};
        String DL[] = {"DC","DS"};
        String AD[] = {"START","END"};
        String REG[] = {"AREG","BREG","CREG","DREG"};

        String sym[] = new String[20], lit[] = new String[20];
        int saddr[] = new int[20], laddr[] = new int[20];
        int LC = 0, sc = 0, lc = 0;
        String line;

        while ((line = br.readLine()) != null) {
            String t[] = line.replace(",", "").split(" ");
            if (t[0].equals("START")) {
                LC = Integer.parseInt(t[1]);
                im.println("(AD,01)\t(C," + LC + ")");
            } 
            else if (t[0].equals("END")) {
                im.println("(AD,02)");
                for (int i = 0; i < lc; i++) laddr[i] = LC++;
            } 
            else {
                int idx = Arrays.asList(IS).indexOf(t[0]);
                if (idx != -1) { // imperative stmt
                    im.print("(IS," + (idx + 1) + ") ");
                    for (int i = 1; i < t.length; i++) {
                        if (Arrays.asList(REG).contains(t[i])) {
                            im.print("(" + (Arrays.asList(REG).indexOf(t[i]) + 1) + ") ");
                        } 
                        else if (t[i].startsWith("=")) {
                            lit[lc] = t[i];
                            im.print("(L," + lc + ") ");
                            lc++;
                        } 
                        else {
                            int pos = searchSymbol(sym, sc, t[i]);
                            if (pos == -1) { // symbol not present
                                sym[sc] = t[i];
                                saddr[sc] = LC;
                                im.print("(S," + sc + ") ");
                                sc++;
                            } else { // already exists
                                im.print("(S," + pos + ") ");
                            }
                        }
                    }
                    im.println();
                    LC++;
                } 
                else if (Arrays.asList(DL).contains(t[0])) { // declarative
                    int d = Arrays.asList(DL).indexOf(t[0]) + 1;
                    im.println("(DL,0" + d + ") (C," + t[1] + ")");
                    if (t[0].equals("DS")) LC += Integer.parseInt(t[1]);
                    else LC++;
                } 
                else { // label
                    int pos = searchSymbol(sym, sc, t[0]);
                    if (pos == -1) {
                        sym[sc] = t[0];
                        saddr[sc] = LC;
                        sc++;
                    }
                    int d = Arrays.asList(DL).indexOf(t[1]) + 1;
                    im.println("(DL,0" + d + ") (C," + t[2] + ")");
                    if (t[1].equals("DS")) LC += Integer.parseInt(t[2]);
                    else LC++;
                }
            }
        }

        // print symbol and literal tables
        for (int i = 0; i < sc; i++) st.println(i + "\t" + sym[i] + "\t" + saddr[i]);
        for (int i = 0; i < lc; i++) lt.println(i + "\t" + lit[i] + "\t" + laddr[i]);
        
        br.close();
        im.close();
        st.close();
        lt.close();

        System.out.println("✅ Pass 1 done! Check IM.txt, ST.txt, LT.txt");
    }

    // Helper function to check if symbol already exists
    static int searchSymbol(String[] sym, int sc, String s) {
        for (int i = 0; i < sc; i++) {
            if (sym[i].equals(s)) return i;
        }
        return -1;
    }
}
