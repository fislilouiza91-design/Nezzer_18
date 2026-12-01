package vp;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.StatusBarApi;
import com.aliexpress.adc.bridge.api.UserTrackApi;
import com.aliexpress.adc.config.AdcConfigManager;
import java.util.ArrayList;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final ArrayList b = r.i(new String[]{UserTrackApi.NAME, StatusBarApi.NAME});

    @SourceDebugExtension({"SMAP\nBridgeOptimize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BridgeOptimize.kt\ncom/aliexpress/adc/bridge/BridgeOptimize$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,27:1\n1#2:28\n*E\n"})
    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Code duplicated, block: B:17:0x0056 A[RETURN] */
        @JvmStatic
        public final boolean a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-20483981")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-20483981", new Object[]{this, str})).booleanValue();
            }
            i.f(str, "module");
            AdcConfigManager adcConfigManager = AdcConfigManager.a;
            if (adcConfigManager.e("enableBridgeOpt", false)) {
                for (Object obj : adcConfigManager.j("ignoreList", d.b)) {
                    if (w.u(str, (String) obj, false)) {
                        if (obj != null) {
                            return true;
                        }
                    }
                }
                obj = null;
                if (obj != null) {
                    return true;
                }
            }
            return false;
        }
    }

    @JvmStatic
    public static final boolean a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1746399547") ? ((Boolean) iSurgeon.surgeon$dispatch("1746399547", new Object[]{str})).booleanValue() : a.a(str);
    }
}
