import java.util.*;

class Sequence {
    String seq;
    int seqLen;
    boolean[] used;
    int remStr;
    public Sequence(String s) {
        seq = s;
        seqLen = s.length();
        remStr = seqLen;
        used = new boolean[seqLen];
    }

    public void  getSubSequence() {
        int loopCount = seqLen / 6;
        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i < loopCount; i++) {
                StringBuilder builder = new StringBuilder();
                char next = '1';
                Queue<Integer> q = new LinkedList<>();
                while (remStr > 0) {
                    for (int j = 0; j < seqLen; j++) {
                        if (builder.toString().length() == 6) break;
                        if (used[j]) continue;
                        if (seq.charAt(j) != next) continue;

                        used[j] = true;
                        remStr--;
                        builder.append(seq.charAt(j));
                        q.add(j + 1);
                        if (builder.toString().length() == 1) {
                            next = '1';
                        } else if (builder.toString().length() == 2) {
                            next = '2';
                        } else if (builder.toString().length() == 3) {
                            next = '0';
                        } else if (builder.toString().length() == 4) {
                            next = '1';
                        } else if (builder.toString().length() == 5) {
                            next = '2';
                        }
                    }
                    if (builder.toString().length() == 6) break;
                }
                    while (!q.isEmpty()) {
                        System.out.print(q.remove());
                        if (!q.isEmpty()) System.out.print(" ");
                    }
                    System.out.println();

        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int T = in.nextInt();
        for (int i = 0; i < T; i++){
            String str = in.next();
            Sequence seq = new Sequence(str);
            seq.getSubSequence();
        }

    }
}
