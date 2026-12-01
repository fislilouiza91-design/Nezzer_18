package com.aliexpress.android.aehome.page.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Comparator;
import java.util.Map;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final l a = new l();

    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n*L\n1#1,328:1\n*E\n"})
    public static final class a<T> implements Comparator {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1077257087") ? ((Integer) iSurgeon.surgeon$dispatch("-1077257087", new Object[]{this, t, t2})).intValue() : fv1.a.a((String) ((Map.Entry) t).getKey(), (String) ((Map.Entry) t2).getKey());
        }
    }

    public final void a(String str, StringBuilder sb) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1861306615")) {
            iSurgeon.surgeon$dispatch("-1861306615", new Object[]{this, sb, str});
            return;
        }
        sb.append(str.length());
        sb.append(':');
        sb.append(str);
    }

    public final void b(String str, StringBuilder sb) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1058281526")) {
            iSurgeon.surgeon$dispatch("-1058281526", new Object[]{this, sb, str});
        } else if (str == null) {
            sb.append('-');
        } else {
            a(str, sb);
        }
    }

    @NotNull
    public final String c(@NotNull f fVar, @NotNull k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-945063903")) {
            return (String) iSurgeon.surgeon$dispatch("-945063903", new Object[]{this, fVar, kVar});
        }
        kotlin.jvm.internal.i.f(fVar, "request");
        kotlin.jvm.internal.i.f(kVar, "env");
        StringBuilder sb = new StringBuilder(64);
        a(fVar.d(), sb);
        a(fVar.f(), sb);
        b(fVar.h(), sb);
        b(fVar.b(), sb);
        b(kVar.a(), sb);
        b(kVar.c(), sb);
        b(kVar.b(), sb);
        for (Map.Entry entry : y.e0(fVar.c().entrySet(), new a())) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            l lVar = a;
            lVar.a(str, sb);
            lVar.a(str2, sb);
        }
        String string = sb.toString();
        kotlin.jvm.internal.i.e(string, "sb.toString()");
        return string;
    }
}
