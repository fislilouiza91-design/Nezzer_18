package wq;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import com.ut.mini.UTTracker;
import com.ut.mini.module.trackerlistener.UTTrackerListener;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends UTTrackerListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(Object obj, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1320559599")) {
            iSurgeon.surgeon$dispatch("1320559599", new Object[]{this, str, str2, obj});
            return;
        }
        try {
            if (w.u(str, "pageDisAppear", false) || w.u(str, "pageAppear", false)) {
                l.c("==ut====", "[" + str + "]:  " + str2 + "  props: " + JSON.toJSONString(obj), new Object[0]);
            } else {
                l.c("==ut====", "[" + str + "]:  " + str2 + "  props: " + JSON.toJSONString(obj), new Object[0]);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void pageAppear(@Nullable UTTracker uTTracker, @Nullable Object obj, @Nullable String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1412153090")) {
            iSurgeon.surgeon$dispatch("1412153090", new Object[]{this, uTTracker, obj, str, Boolean.valueOf(z)});
        } else {
            super.pageAppear(uTTracker, obj, str, z);
            a(str, "pageAppear", String.valueOf(obj));
        }
    }

    public final void pageDisAppear(@Nullable UTTracker uTTracker, @Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1317426458")) {
            iSurgeon.surgeon$dispatch("1317426458", new Object[]{this, uTTracker, obj});
        } else {
            super.pageDisAppear(uTTracker, obj);
            a(InitSecurityBridge.BLANK_STRING, "pageDisAppear", String.valueOf(obj));
        }
    }

    public final void pageDisAppearEnd(@Nullable UTTracker uTTracker, @Nullable Object obj, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "965639258")) {
            iSurgeon.surgeon$dispatch("965639258", new Object[]{this, uTTracker, obj, map});
        } else {
            super.pageDisAppearEnd(uTTracker, obj, map);
            a(map, "pageDisAppearEnd", String.valueOf(obj));
        }
    }

    @NotNull
    public final String trackerListenerName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-122209277") ? (String) iSurgeon.surgeon$dispatch("-122209277", new Object[]{this}) : "adcContainer";
    }

    public final void updateNextPageProperties(@Nullable UTTracker uTTracker, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-862823041")) {
            iSurgeon.surgeon$dispatch("-862823041", new Object[]{this, uTTracker, map});
        } else {
            super.updateNextPageProperties(uTTracker, map);
            a(map, "updateNextPageProperties", InitSecurityBridge.BLANK_STRING);
        }
    }

    public final void updatePageName(@Nullable UTTracker uTTracker, @Nullable Object obj, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875161841")) {
            iSurgeon.surgeon$dispatch("1875161841", new Object[]{this, uTTracker, obj, str});
        } else {
            super.updatePageName(uTTracker, obj, str);
            a(str, "updatePageName", String.valueOf(obj));
        }
    }

    public final void updatePageProperties(@Nullable UTTracker uTTracker, @Nullable Object obj, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1629584726")) {
            iSurgeon.surgeon$dispatch("1629584726", new Object[]{this, uTTracker, obj, map});
        } else {
            super.updatePageProperties(uTTracker, obj, map);
            a(map, "updatePageProperties", String.valueOf(obj));
        }
    }
}
