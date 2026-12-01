package com.aliexpress.adc.utils;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(String str, zg0.c cVar, String str2, Map map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1684256764")) {
                iSurgeon.surgeon$dispatch("-1684256764", new Object[]{str, cVar, str2, map});
                return;
            }
            kotlin.jvm.internal.i.f(str, "$nameSpace");
            if (com.aliexpress.service.utils.x.a(str, str2)) {
                cVar.onConfigUpdate(str2, OrangeConfig.getInstance().getConfigs(str));
            }
        }

        @JvmStatic
        @Nullable
        public final void b(@NotNull final String str, @NotNull final zg0.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1424734775")) {
                return;
            }
            kotlin.jvm.internal.i.f(str, "nameSpace");
            OrangeConfig.getInstance().getConfigs(str);
            OrangeConfig.getInstance().registerListener(new String[]{str}, new OConfigListener() { // from class: com.aliexpress.adc.utils.p
                public final void onConfigUpdate(String str2, Map map) {
                    q.a.a(str, cVar, str2, map);
                }
            }, true);
        }
    }
}
