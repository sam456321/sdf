import java.io.*;
import java.util.*;

public class MacroPass1 {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("Input.txt"));
            PrintWriter mnt = new PrintWriter("mnt.txt");
            PrintWriter mdt = new PrintWriter("mdt.txt");
            PrintWriter ala = new PrintWriter("ala.txt");

            String line;
            String macroName = "";
            boolean inMacro = false;
            int mdtIndex = 1;
            List<String> ALA = new ArrayList<>();

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                StringTokenizer st = new StringTokenizer(line, " ");
                String token = st.nextToken();

                // ----- Start of macro -----
                if (token.equals("MACRO")) {
                    inMacro = true;
                    ALA.clear();

                    // ✅ Read next line if macro name not on same line
                    if (!st.hasMoreTokens()) {
                        line = br.readLine();
                        if (line == null) break;
                        line = line.trim();
                        st = new StringTokenizer(line, " ");
                    }

                    macroName = st.nextToken();
                    mnt.println(macroName + "\t" + mdtIndex);

                    // ✅ Process arguments (if any)
                    if (st.hasMoreTokens()) {
                        String argsLine = st.nextToken("").trim(); // get remaining part
                        if (!argsLine.isEmpty()) {
                            String[] argsList = argsLine.split(",");
                            for (String arg : argsList) {
                                arg = arg.trim();
                                if (arg.startsWith("&")) {
                                    ALA.add(arg);
                                    ala.println(arg);
                                }
                            }
                        }
                    }

                    mdt.println(macroName);
                    mdtIndex++;
                }

                // ----- End of macro -----
                else if (token.equals("MEND")) {
                    mdt.println("MEND");
                    inMacro = false;
                    mdtIndex++;
                }

                // ----- Inside macro body -----
                else if (inMacro) {
                    StringBuilder body = new StringBuilder();
                    String[] parts = line.split(" ");
                    for (String part : parts) {
                        int idx = ALA.indexOf(part.trim());
                        if (idx != -1)
                            body.append("AR" + (idx + 1) + " ");
                        else
                            body.append(part + " ");
                    }
                    mdt.println(body.toString().trim());
                    mdtIndex++;
                }
            }

            br.close();
            mnt.close();
            mdt.close();
            ala.close();

            System.out.println("✅ Pass 1 completed successfully!");
            System.out.println("   Check files: mnt.txt, mdt.txt, ala.txt");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
