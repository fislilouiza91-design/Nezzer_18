package y4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static List<String> f17072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static List<String> f17073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HashMap<String, String> f17074c;

    public static boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-325107531")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-325107531", new Object[]{str})).booleanValue();
        }
        if (f17072a != null) {
            for (int i10 = 0; i10 < f17072a.size(); i10++) {
                if (str.contains(f17072a.get(i10))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1772972304")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1772972304", new Object[]{str})).booleanValue();
        }
        if (f17073b != null) {
            for (int i10 = 0; i10 < f17073b.size(); i10++) {
                if (str.contains(f17073b.get(i10))) {
                    return true;
                }
            }
        }
        return false;
    }
}
