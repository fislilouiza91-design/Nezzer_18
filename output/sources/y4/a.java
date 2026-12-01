package y4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static List<String> f73730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static List<String> f73731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HashMap<String, String> f73732c;

    public static boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-325107531")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-325107531", new Object[]{str})).booleanValue();
        }
        if (f73730a != null) {
            for (int i12 = 0; i12 < f73730a.size(); i12++) {
                if (str.contains(f73730a.get(i12))) {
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
        if (f73731b != null) {
            for (int i12 = 0; i12 < f73731b.size(); i12++) {
                if (str.contains(f73731b.get(i12))) {
                    return true;
                }
            }
        }
        return false;
    }
}
