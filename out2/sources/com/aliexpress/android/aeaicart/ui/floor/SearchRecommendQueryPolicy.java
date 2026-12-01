package com.aliexpress.android.aeaicart.ui.floor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchRecommendQueryPolicy {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final SearchRecommendQueryPolicy a = new SearchRecommendQueryPolicy();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/floor/SearchRecommendQueryPolicy$Decision;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "CREATE", "REFRESH", "SKIP_EMPTY_QUERY", "SKIP_SAME_QUERY", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Decision {
        CREATE,
        REFRESH,
        SKIP_EMPTY_QUERY,
        SKIP_SAME_QUERY
    }

    @NotNull
    public final Decision a(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1988408627")) {
            return (Decision) iSurgeon.surgeon$dispatch("1988408627", new Object[]{this, str, str2});
        }
        String strB = b(str2);
        if (strB.length() == 0) {
            return Decision.SKIP_EMPTY_QUERY;
        }
        if (str == null) {
            return Decision.CREATE;
        }
        return kotlin.jvm.internal.i.a(b(str), strB) ? Decision.SKIP_SAME_QUERY : Decision.REFRESH;
    }

    @NotNull
    public final String b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-96022961")) {
            return (String) iSurgeon.surgeon$dispatch("-96022961", new Object[]{this, str});
        }
        String string = str != null ? w.X(str).toString() : null;
        return string == null ? InitSecurityBridge.BLANK_STRING : string;
    }

    @NotNull
    public final Map<String, String> c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-346746446")) {
            return (Map) iSurgeon.surgeon$dispatch("-346746446", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "query");
        return com.alibaba.global.payment.cards.d.a("q", b(str));
    }
}
