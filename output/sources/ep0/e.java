package ep0;

import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.placeorder.service.internal.PlaceOrderPageFlash;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "95974746")) {
            iSurgeon.surgeon$dispatch("95974746", new Object[]{PlaceOrderPageFlash.BIZ_CODE, str, str2, str3, str4});
        } else {
            try {
                AppMonitor.Alarm.commitFail(PlaceOrderPageFlash.BIZ_CODE, str, str2, str3, str4);
            } catch (Throwable unused) {
            }
        }
    }

    public static void b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "800397887")) {
            iSurgeon.surgeon$dispatch("800397887", new Object[]{PlaceOrderPageFlash.BIZ_CODE, str, str2});
        } else {
            try {
                AppMonitor.Alarm.commitSuccess(PlaceOrderPageFlash.BIZ_CODE, str, str2);
            } catch (Throwable unused) {
            }
        }
    }
}
