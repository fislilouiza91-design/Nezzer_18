package com.lazada.msg.ui.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.UTTrackProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public final class r0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Deprecated
    public static void a(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "992132689")) {
            iSurgeon.surgeon$dispatch("992132689", new Object[]{"Page_IM_ChatDetail", str, map});
            return;
        }
        UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
        if (utTrackProvider != null) {
            utTrackProvider.commitCustomUTEvent("Page_IM_ChatDetail", 2101, str, (String) null, (String) null, map);
        }
    }

    @Deprecated
    public static void b(@NonNull String str, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1457411576")) {
            iSurgeon.surgeon$dispatch("-1457411576", new Object[]{str, map});
            return;
        }
        UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
        if (utTrackProvider != null) {
            utTrackProvider.commitCustomEvent(str, map);
        }
    }

    @Deprecated
    public static void c(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1478776436")) {
            iSurgeon.surgeon$dispatch("-1478776436", new Object[]{"Page_IM_ChatDetail", "Page_IM_ChatDetail_ShopState_expand_Exposure_Event", map});
            return;
        }
        UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
        if (utTrackProvider != null) {
            utTrackProvider.commitCustomUTEvent("Page_IM_ChatDetail", 2201, "Page_IM_ChatDetail_ShopState_expand_Exposure_Event", (String) null, (String) null, map);
        }
    }

    @Deprecated
    public static void d(@Nullable String str, @NonNull String str2, @Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1963844824")) {
            iSurgeon.surgeon$dispatch("-1963844824", new Object[]{str, str2, map});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-613693932")) {
            iSurgeon2.surgeon$dispatch("-613693932", new Object[]{str, str2, null, null, map});
            return;
        }
        UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
        if (utTrackProvider != null) {
            utTrackProvider.commitExposureEvent(str, str2, (String) null, (String) null, map);
        }
    }

    @Deprecated
    public static void e(@NonNull String str, @Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1986489486")) {
            iSurgeon.surgeon$dispatch("-1986489486", new Object[]{str, map});
        } else {
            d(null, str, map);
        }
    }

    @Deprecated
    public static void f(@Nullable String str, @NonNull String str2, @Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1623083602")) {
            iSurgeon.surgeon$dispatch("1623083602", new Object[]{str, str2, map});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-996857794")) {
            iSurgeon2.surgeon$dispatch("-996857794", new Object[]{str, str2, null, null, map});
            return;
        }
        UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
        if (utTrackProvider != null) {
            utTrackProvider.commitUserClick(str, str2, (String) null, (String) null, map);
        }
    }

    @Deprecated
    public static void g(@Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1560864484")) {
            iSurgeon.surgeon$dispatch("-1560864484", new Object[]{"Collect_Coupon_Click", map});
        } else {
            f(null, "Collect_Coupon_Click", map);
        }
    }
}
