package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface f0 {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f18569a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final e0 f18570b = new e0();

        public static void a(JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2029061778")) {
                iSurgeon.surgeon$dispatch("-2029061778", new Object[]{jSONObject});
            }
        }

        @NotNull
        public final f0 b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1582773807") ? (f0) iSurgeon.surgeon$dispatch("-1582773807", new Object[]{this}) : f18570b;
        }
    }

    void a(@NotNull JSONObject jSONObject);
}
