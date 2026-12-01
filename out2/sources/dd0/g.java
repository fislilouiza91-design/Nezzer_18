package dd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final HashSet a;

    static {
        HashSet hashSet = new HashSet();
        a = hashSet;
        s6.a.b(hashSet, "com.ali", "ahe.", "aidc.", "alipay.");
        s6.a.b(hashSet, "taobao.", "mtop", "com.uc.", "com.ut");
        hashSet.add("anet.");
        hashSet.add("anetwork.");
    }

    public static int a(StackTraceElement[] stackTraceElementArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1614179619")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1614179619", new Object[]{stackTraceElementArr})).intValue();
        }
        for (int length = stackTraceElementArr.length - 1; length >= 0; length--) {
            StackTraceElement stackTraceElement = stackTraceElementArr[length];
            Iterator it = a.iterator();
            while (it.hasNext()) {
                if (stackTraceElement.getClassName().contains((String) it.next())) {
                    return length;
                }
            }
        }
        return -1;
    }

    public static String b(StackTraceElement[] stackTraceElementArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1843177247")) {
            return (String) iSurgeon.surgeon$dispatch("1843177247", new Object[]{stackTraceElementArr});
        }
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb.append("\tat ");
            sb.append(stackTraceElement);
            sb.append("\n");
        }
        return sb.toString();
    }

    public static String c(StackTraceElement[] stackTraceElementArr) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666985158")) {
            return (String) iSurgeon.surgeon$dispatch("-666985158", new Object[]{stackTraceElementArr});
        }
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb.append("\tat ");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1084364401")) {
                string = (String) iSurgeon2.surgeon$dispatch("-1084364401", new Object[]{stackTraceElement});
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(stackTraceElement.getClassName());
                sb2.append(".");
                sb2.append(stackTraceElement.getMethodName());
                if (stackTraceElement.isNativeMethod()) {
                    sb2.append("(Native Method)");
                } else if (stackTraceElement.getFileName() != null) {
                    sb2.append("(");
                    sb2.append(stackTraceElement.getFileName());
                    sb2.append(")");
                } else if (stackTraceElement.getLineNumber() >= 0) {
                    sb2.append("(Unknown Source:");
                    sb2.append(stackTraceElement.getLineNumber());
                    sb2.append(")");
                } else {
                    sb2.append("(Unknown Source)");
                }
                string = sb2.toString();
            }
            sb.append(string);
            sb.append("\n");
        }
        return sb.toString();
    }

    public static boolean d(StackTraceElement[] stackTraceElementArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1647766810")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1647766810", new Object[]{null, stackTraceElementArr})).booleanValue();
        }
        return false;
    }
}
