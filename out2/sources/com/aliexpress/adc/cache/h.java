package com.aliexpress.adc.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final cq.b a;

    public h(@NotNull String str, long j) {
        kotlin.jvm.internal.i.f(str, "name");
        this.a = new cq.b(new cq.a().e(str).g(str).f(j));
    }

    public static void d(h hVar, String str, byte[] bArr) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "906847893")) {
            iSurgeon.surgeon$dispatch("906847893", new Object[]{hVar, str, bArr});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "this$0");
        kotlin.jvm.internal.i.f(str, "$key");
        hVar.a.a(str, bArr);
    }

    @Override // com.aliexpress.adc.cache.c
    @Nullable
    public final byte[] a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1115843096")) {
            return (byte[]) iSurgeon.surgeon$dispatch("-1115843096", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        return this.a.e(e(str));
    }

    @Override // com.aliexpress.adc.cache.c
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "638685527")) {
            iSurgeon.surgeon$dispatch("638685527", new Object[]{this});
        } else {
            this.a.b();
        }
    }

    @Override // com.aliexpress.adc.cache.c
    public final boolean c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1904477528")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1904477528", new Object[]{this, str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        return this.a.c(e(str));
    }

    @NotNull
    public final String e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "523877295")) {
            return (String) iSurgeon.surgeon$dispatch("523877295", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        return c.a.a(this, str);
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "975771744")) {
            iSurgeon.surgeon$dispatch("975771744", new Object[]{this});
        }
    }

    public final boolean g(@NotNull String str, @Nullable final byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1923362361")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1923362361", new Object[]{this, str, bArr})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        final String strE = e(str);
        j.a.c(new Runnable() { // from class: com.aliexpress.adc.cache.g
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                h.d(this.a, strE, bArr);
            }
        });
        return true;
    }

    public final boolean h(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-890240819")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-890240819", new Object[]{this, str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        return this.a.g(e(str));
    }
}
