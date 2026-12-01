package com.alibaba.global.verifysdk;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f12521a = new a();

    /* JADX INFO: renamed from: com.alibaba.global.verifysdk.a$a, reason: collision with other inner class name */
    public interface InterfaceC0101a {
        void onResult(int i10, @Nullable Map<String, String> map);
    }

    public final void a(@NotNull Context context, @NotNull String str, @Nullable Map map, @Nullable com.aliexpress.module.global.payment.result.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1123065986")) {
            iSurgeon.surgeon$dispatch("1123065986", new Object[]{this, context, str, map, dVar});
        } else {
            i.f(context, "context");
            VerifyEntryActivity.INSTANCE.a(context, str, map, dVar);
        }
    }
}
