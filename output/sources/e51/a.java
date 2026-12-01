package e51;

import android.os.Build;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-538632655") ? ((Boolean) iSurgeon.surgeon$dispatch("-538632655", new Object[0])).booleanValue() : "HUAWEI".equals(Build.MANUFACTURER);
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "758357792") ? ((Boolean) iSurgeon.surgeon$dispatch("758357792", new Object[0])).booleanValue() : "samsung".equals(Build.MANUFACTURER);
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-547994356") ? ((Boolean) iSurgeon.surgeon$dispatch("-547994356", new Object[0])).booleanValue() : AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO.equalsIgnoreCase(Build.MANUFACTURER);
    }

    public static boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "946334429") ? ((Boolean) iSurgeon.surgeon$dispatch("946334429", new Object[0])).booleanValue() : "Xiaomi".equals(Build.MANUFACTURER);
    }
}
