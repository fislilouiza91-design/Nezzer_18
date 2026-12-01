package gx;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.repo.CategoryCacheRepository$1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final b a;

    @NotNull
    public final kv1.a<String> b;

    public a(int i) {
        b bVar = new b();
        CategoryCacheRepository$1 categoryCacheRepository$1 = new kv1.a() { // from class: com.aliexpress.android.aesearch.category.repo.CategoryCacheRepository$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final Void invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2099405012")) {
                    return (Void) iSurgeon.surgeon$dispatch("-2099405012", new Object[]{this});
                }
                return null;
            }
        };
        kotlin.jvm.internal.i.f(categoryCacheRepository$1, "fallbackTemplateLoader");
        this.a = bVar;
        this.b = categoryCacheRepository$1;
    }

    @NotNull
    public final String a(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1037510814")) {
            return (String) iSurgeon.surgeon$dispatch("-1037510814", new Object[]{this, str, str2});
        }
        kotlin.jvm.internal.i.f(str, "pageId");
        kotlin.jvm.internal.i.f(str2, "selectedTab");
        return a0.b(new StringBuilder("page_cache"), str, str2);
    }

    @NotNull
    public final String b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1831070683")) {
            return (String) iSurgeon.surgeon$dispatch("-1831070683", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "selectedTab");
        return "rcmd_cache".concat(str);
    }

    @Nullable
    public final String c(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1442002603")) {
            return (String) iSurgeon.surgeon$dispatch("-1442002603", new Object[]{this, str, str2});
        }
        kotlin.jvm.internal.i.f(str, "pageId");
        kotlin.jvm.internal.i.f(str2, "selectedTab");
        String strD = d(str, str2);
        return (strD == null || strD.length() == 0) ? (String) this.b.invoke() : strD;
    }

    @Nullable
    public final String d(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2038141356")) {
            return (String) iSurgeon.surgeon$dispatch("2038141356", new Object[]{this, str, str2});
        }
        kotlin.jvm.internal.i.f(str, "pageId");
        kotlin.jvm.internal.i.f(str2, "selectedTab");
        return this.a.b(a(str, str2));
    }

    @Nullable
    public final String e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1164121350")) {
            return (String) iSurgeon.surgeon$dispatch("1164121350", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "selectedTab");
        return this.a.b(b(str));
    }

    public final void f(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1159854560")) {
            iSurgeon.surgeon$dispatch("-1159854560", new Object[]{this, str, str2, str3});
            return;
        }
        kotlin.jvm.internal.i.f(str, "pageId");
        kotlin.jvm.internal.i.f(str2, "selectedTab");
        kotlin.jvm.internal.i.f(str3, "content");
        this.a.c(a(str, str2), str3);
    }

    public final void g(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1571781297")) {
            iSurgeon.surgeon$dispatch("-1571781297", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "selectedTab");
        kotlin.jvm.internal.i.f(str2, "content");
        this.a.c(b(str), str2);
    }
}
