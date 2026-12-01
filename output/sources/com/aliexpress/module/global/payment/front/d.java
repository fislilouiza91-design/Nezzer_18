package com.aliexpress.module.global.payment.front;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.test.j;
import java.util.Map;
import kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface d extends zj.a {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull j jVar, @Nullable Map map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "669510635")) {
                iSurgeon.surgeon$dispatch("669510635", new Object[]{jVar, map});
            }
        }

        public static void b(@NotNull j jVar, @Nullable String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1948399086")) {
                iSurgeon.surgeon$dispatch("1948399086", new Object[]{jVar, str, str2});
            }
        }
    }

    void a0(@Nullable Map<String, String> map);

    @Deprecated(message = "旧下单接口，新的 validate 方法已增加 callback")
    void b0(@Nullable String str);

    void u0(@Nullable String str, @Nullable String str2);
}
