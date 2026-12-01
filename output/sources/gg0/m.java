package gg0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-371728501") ? (String) iSurgeon.surgeon$dispatch("-371728501", new Object[]{Long.valueOf(j12)}) : a.a(j12);
    }

    public static boolean b(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "348696092") ? ((Boolean) iSurgeon.surgeon$dispatch("348696092", new Object[]{file})).booleanValue() : g.a(file);
    }

    public static File c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "774186367") ? (File) iSurgeon.surgeon$dispatch("774186367", new Object[]{str}) : g.g(str);
    }

    public static boolean d(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "391645009") ? ((Boolean) iSurgeon.surgeon$dispatch("391645009", new Object[]{file})).booleanValue() : g.n(file);
    }

    public static boolean e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-97162108") ? ((Boolean) iSurgeon.surgeon$dispatch("-97162108", new Object[]{str})).booleanValue() : l.b(str);
    }
}
