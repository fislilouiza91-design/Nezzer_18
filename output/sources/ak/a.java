package ak;

import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308899841")) {
            iSurgeon.surgeon$dispatch("1308899841", new Object[]{"payment", str, str2, str3, str4});
        } else {
            AppMonitor.Alarm.commitFail("payment", str, str2, str3, str4);
        }
    }

    public static void b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727369912")) {
            iSurgeon.surgeon$dispatch("727369912", new Object[]{"payment", str, str2});
        } else {
            AppMonitor.Alarm.commitSuccess("payment", str, str2);
        }
    }
}
