package com.aliexpress.adc.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nSandboxCacheManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SandboxCacheManager.kt\ncom/aliexpress/adc/cache/SandboxCacheManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n1855#2,2:82\n*S KotlinDebug\n*F\n+ 1 SandboxCacheManager.kt\ncom/aliexpress/adc/cache/SandboxCacheManager\n*L\n14#1:82,2\n*E\n"})
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final l a = new l();

    @NotNull
    public static final ConcurrentHashMap<String, h> b = new ConcurrentHashMap<>();

    public static void a(h hVar, String str, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1057840840")) {
            iSurgeon.surgeon$dispatch("-1057840840", new Object[]{hVar, str, bArr});
            return;
        }
        kotlin.jvm.internal.i.f(str, "$url");
        hVar.g(str, bArr);
        com.aliexpress.adc.utils.d.r("sandbox putItem success: ".concat(str));
    }

    @Nullable
    public final byte[] b(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "961505539")) {
            return (byte[]) iSurgeon.surgeon$dispatch("961505539", new Object[]{this, str, str2});
        }
        kotlin.jvm.internal.i.f(str, "nameSpace");
        kotlin.jvm.internal.i.f(str2, DialogData.ActionBtn.ACTION_URL);
        if (!com.aliexpress.adc.config.c.d.t()) {
            return null;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        h hVar = InstrumentAPI.support(iSurgeon2, "-1977324690") ? (h) iSurgeon2.surgeon$dispatch("-1977324690", new Object[]{this, str}) : b.get(str);
        if (hVar != null) {
            return hVar.a(str2);
        }
        return null;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1774130411")) {
            iSurgeon.surgeon$dispatch("1774130411", new Object[]{this});
            return;
        }
        try {
            for (String str : com.aliexpress.adc.config.c.d.j("sandbox_namespace", EmptyList.INSTANCE)) {
                b.put(str, new h(str, 15728640L));
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void d(@NotNull String str, @NotNull String str2, @Nullable byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1349920332")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1349920332", new Object[]{this, str, str2, bArr})).getClass();
            return;
        }
        kotlin.jvm.internal.i.f(str, "nameSpace");
        kotlin.jvm.internal.i.f(str2, DialogData.ActionBtn.ACTION_URL);
        if (com.aliexpress.adc.config.c.d.t()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            h hVar = InstrumentAPI.support(iSurgeon2, "-1977324690") ? (h) iSurgeon2.surgeon$dispatch("-1977324690", new Object[]{this, str}) : b.get(str);
            if (hVar == null) {
                return;
            }
            j.a.c(new k(0, hVar, str2, bArr));
        }
    }
}
