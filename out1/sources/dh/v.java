package dh;

import android.os.PowerManager;
import androidx.p004work.WorkRequest;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434571114")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-434571114", new Object[0])).booleanValue();
        }
        return true;
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1647820609")) {
            iSurgeon.surgeon$dispatch("1647820609", new Object[0]);
            return;
        }
        if (a()) {
            try {
                sf.a.a("BrightScreenUtil", "wakeUpScreen,process:" + com.aliexpress.service.utils.u.c(com.aidc.immortal.a.f6247a) + ",thread:" + Thread.currentThread().getName());
                PowerManager powerManager = (PowerManager) com.aidc.immortal.a.f6247a.getSystemService("power");
                if (powerManager.isInteractive()) {
                    return;
                }
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(268435466, "bright");
                wakeLockNewWakeLock.acquire(WorkRequest.MIN_BACKOFF_MILLIS);
                wakeLockNewWakeLock.release();
            } catch (Exception e10) {
                HashMap map = new HashMap();
                map.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage());
                aj1.j.f("Page_Push", "WakeupScreen_Error", map);
            }
        }
    }
}
