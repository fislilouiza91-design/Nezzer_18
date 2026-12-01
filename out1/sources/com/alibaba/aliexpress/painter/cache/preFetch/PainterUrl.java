package com.alibaba.aliexpress.painter.cache.preFetch;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.load.model.GlideUrl;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PainterUrl extends GlideUrl {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f7902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f7903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final e f7904d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PainterUrl(@NotNull String str, @Nullable String str2) {
        super(str);
        i.f(str, "url");
        this.f7902b = str;
        this.f7903c = str2;
        this.f7904d = f.b(new kv1.a<PainterUrl>() { // from class: com.alibaba.aliexpress.painter.cache.preFetch.PainterUrl$disCacheUrl$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final PainterUrl m157invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2093160514")) {
                    return (PainterUrl) iSurgeon.surgeon$dispatch("-2093160514", new Object[]{this});
                }
                String strD = this.this$0.d();
                if (strD == null || strD.length() <= 0) {
                    return null;
                }
                String strC = this.this$0.c();
                StringBuilder sb2 = new StringBuilder();
                sb2.append((Object) this.this$0.d());
                sb2.append('x');
                sb2.append((Object) this.this$0.d());
                return new PainterUrl(t.p(strC, sb2.toString(), "220x10000"), null);
            }
        });
    }

    @Nullable
    public final PainterUrl b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-693734106") ? (PainterUrl) iSurgeon.surgeon$dispatch("-693734106", new Object[]{this}) : (PainterUrl) this.f7904d.getValue();
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1290444196") ? (String) iSurgeon.surgeon$dispatch("1290444196", new Object[]{this}) : this.f7902b;
    }

    @Nullable
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1038716454") ? (String) iSurgeon.surgeon$dispatch("-1038716454", new Object[]{this}) : this.f7903c;
    }
}
