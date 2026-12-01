package wa0;

import android.content.pm.PackageInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final int a;
    public static final String b;
    public static final String c;

    static {
        PackageInfo packageInfo;
        try {
            packageInfo = com.aidc.immortal.a.a.getPackageManager().getPackageInfo(com.aidc.immortal.a.a.getPackageName(), 0);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        c = com.aidc.immortal.a.a.getPackageName();
        a = packageInfo != null ? packageInfo.versionCode : 0;
        b = packageInfo != null ? packageInfo.versionName : null;
    }

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "385588396") ? (String) iSurgeon.surgeon$dispatch("385588396", new Object[0]) : c;
    }

    public static int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-382880013") ? ((Integer) iSurgeon.surgeon$dispatch("-382880013", new Object[0])).intValue() : a;
    }

    public static String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "140472126") ? (String) iSurgeon.surgeon$dispatch("140472126", new Object[0]) : b;
    }
}
