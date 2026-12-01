package kc;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ec.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f57666a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f57667b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f57668c = "";

    public static void a(@NonNull g.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1990534790")) {
            iSurgeon.surgeon$dispatch("1990534790", new Object[]{aVar});
        } else if (f57667b > 0) {
            aVar.a("f", f57668c);
        }
    }
}
