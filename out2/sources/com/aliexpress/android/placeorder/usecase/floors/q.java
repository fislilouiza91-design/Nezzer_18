package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.placeorder.viewmodel.g a;

    @NotNull
    public final String b;

    public q(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar, @NotNull String str) {
        kotlin.jvm.internal.i.f(str, "scriptKey");
        this.a = gVar;
        this.b = str;
    }

    @NotNull
    public final Map<String, Object> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1138609523")) {
            return (Map) iSurgeon.surgeon$dispatch("1138609523", new Object[]{this});
        }
        Map<String, String> mapO = this.a.a().o();
        return mapO.isEmpty() ? i0.e() : h0.b(new Pair("memoMap", i0.q(mapO)));
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "900093926") ? (String) iSurgeon.surgeon$dispatch("900093926", new Object[]{this}) : this.a.a().o().get(this.b);
    }

    @NotNull
    public final String c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "337146376")) {
            return (String) iSurgeon.surgeon$dispatch("337146376", new Object[]{this, str});
        }
        String string = w.X(str).toString();
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        int length = string.length();
        com.aliexpress.android.placeorder.viewmodel.g gVar = this.a;
        String str2 = this.b;
        if (length == 0) {
            gVar.a().o().remove(str2);
            return string;
        }
        gVar.a().o().put(str2, string);
        return string;
    }
}
