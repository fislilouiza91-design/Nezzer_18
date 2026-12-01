package com.alibaba.aliexpress.painter.url.urlOpt.processor.builder;

import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gf.a;
import jf.b;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ProcessorListBuilder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f7962a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final e<gf.a[]> f7963b = f.b(new kv1.a<gf.a[]>() { // from class: com.alibaba.aliexpress.painter.url.urlOpt.processor.builder.ProcessorListBuilder$Companion$gifProcessorList$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a[] invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1382423362")) {
                return (a[]) iSurgeon.surgeon$dispatch("-1382423362", new Object[]{this});
            }
            b.a aVar = b.f14232a;
            return new a[]{aVar.g(), aVar.b()};
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final e<gf.a[]> f7964c = f.b(new kv1.a<gf.a[]>() { // from class: com.alibaba.aliexpress.painter.url.urlOpt.processor.builder.ProcessorListBuilder$Companion$newProcessorList$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a[] invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "562185114")) {
                return (a[]) iSurgeon.surgeon$dispatch("562185114", new Object[]{this});
            }
            b.a aVar = b.f14232a;
            return new a[]{aVar.g(), aVar.b(), aVar.a(), aVar.f(), aVar.c(), aVar.e()};
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @Nullable
        public final gf.a[] a(@NotNull RequestParams requestParams) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "63905828")) {
                return (gf.a[]) iSurgeon.surgeon$dispatch("63905828", new Object[]{this, requestParams});
            }
            i.f(requestParams, "model");
            String strL = requestParams.L();
            if (strL == null || !jf.a.c(requestParams.B())) {
                return null;
            }
            if (t.l(strL, ".gif", false)) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "1086138420") ? (gf.a[]) iSurgeon2.surgeon$dispatch("1086138420", new Object[]{this}) : (gf.a[]) ProcessorListBuilder.f7963b.getValue();
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon3, "40446480") ? (gf.a[]) iSurgeon3.surgeon$dispatch("40446480", new Object[]{this}) : (gf.a[]) ProcessorListBuilder.f7964c.getValue();
        }
    }
}
