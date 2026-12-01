package l30;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.HashMap;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1786161998")) {
            iSurgeon.surgeon$dispatch("-1786161998", new Object[]{str});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("ProgramLogic", "trackPopFileHelperFix");
            map.put("pageJson", String.valueOf(str));
            map.put(InitSecurityBridge.ARGS_USER_ID, PopLayer.m().h().getUserId());
            map.put("deviceId", PopLayer.m().h().getDeviceId());
            e.a().c(CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, null, map);
        } catch (Throwable th) {
            f.h("UserTrackCommon.trackPopFileHelperFix.error.", th);
        }
    }

    public static void b(String str, HashMap map, BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-846086436")) {
            iSurgeon.surgeon$dispatch("-846086436", new Object[]{str, map, baseConfigItem});
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            HashMap map2 = new HashMap();
            map2.put("ProgramLogicName", str);
            map2.put("configItem", baseConfigItem.indexID);
            if (map != null) {
                map2.putAll(map);
            }
            e.a().c(CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, null, map2);
        } catch (Throwable th) {
            f.h("UserTrackCommon.trackProgramPoint.error.", th);
        }
    }
}
