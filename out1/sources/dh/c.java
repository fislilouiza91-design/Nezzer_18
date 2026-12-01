package dh;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869522626")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1869522626", new Object[]{context})).intValue();
        }
        try {
            return ((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4);
        } catch (Throwable th2) {
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage());
            aj1.j.f("Page_Push", "getBatteryLevel_error", map);
            return -1;
        }
    }

    public static int b(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "96549764")) {
            return ((Integer) iSurgeon.surgeon$dispatch("96549764", new Object[]{application})).intValue();
        }
        try {
            BatteryManager batteryManager = (BatteryManager) application.getSystemService("batterymanager");
            if (Build.VERSION.SDK_INT < 26) {
                return -1;
            }
            int intProperty = batteryManager.getIntProperty(6);
            if (intProperty == 2) {
                return 1;
            }
            if (intProperty == 5) {
                return 2;
            }
            return intProperty == 3 ? 0 : -1;
        } catch (Throwable th2) {
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage());
            aj1.j.f("Page_Push", "getBatteryStatus_error", map);
            return -1;
        }
    }

    public static String c(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-84296025")) {
            return (String) iSurgeon.surgeon$dispatch("-84296025", new Object[]{application});
        }
        try {
            Intent intentRegisterReceiver = application.registerReceiver(null, new IntentFilter("android.intent.action.DOCK_EVENT"));
            if (intentRegisterReceiver == null) {
                return "No Dock";
            }
            int intExtra = intentRegisterReceiver.getIntExtra("android.intent.extra.DOCK_STATE", -1);
            if (intExtra == 1) {
                return "Desk Dock";
            }
            if (intExtra != 2) {
                return (intExtra == 3 || intExtra == 4) ? "Desk Dock" : "No Dock or Unknown";
            }
            return "Car Dock";
        } catch (Throwable th2) {
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage());
            aj1.j.f("Page_Push", "getDockStatus_error", map);
            return CodeInputView.EMPTY_TEXT;
        }
    }
}
