package com.aliexpress.adc.bridge.handlers;

import as.g;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface c {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static boolean a(@NotNull AbstractBridgeHandler abstractBridgeHandler) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-548095146")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-548095146", new Object[]{abstractBridgeHandler})).booleanValue();
            }
            return false;
        }
    }

    void destroy();

    void handle(@NotNull vp.a.C0222a c0222a, @NotNull JSONObject jSONObject, @NotNull b.a aVar);

    void init(@Nullable g gVar, @Nullable as.c cVar, @NotNull jq.c cVar2, @NotNull String str);
}
