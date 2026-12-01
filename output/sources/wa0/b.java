package wa0;

import android.content.pm.PackageInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f71953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f71954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f71955c;

    static {
        PackageInfo packageInfo;
        try {
            packageInfo = com.aidc.immortal.a.f8351a.getPackageManager().getPackageInfo(com.aidc.immortal.a.f8351a.getPackageName(), 0);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        f71955c = com.aidc.immortal.a.f8351a.getPackageName();
        f71953a = packageInfo != null ? packageInfo.versionCode : 0;
        f71954b = packageInfo != null ? packageInfo.versionName : null;
    }

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "385588396") ? (String) iSurgeon.surgeon$dispatch("385588396", new Object[0]) : f71955c;
    }

    public static int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-382880013") ? ((Integer) iSurgeon.surgeon$dispatch("-382880013", new Object[0])).intValue() : f71953a;
    }

    public static String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "140472126") ? (String) iSurgeon.surgeon$dispatch("140472126", new Object[0]) : f71954b;
    }
}
