package com.aliexpress.android.aesearch.category.module.content.floor.lv3;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.usecase.z;
import ke.i;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final z a = new z();

    public g(int i) {
    }

    public final void a(z.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2040118387")) {
            iSurgeon.surgeon$dispatch("-2040118387", new Object[]{this, aVar});
            return;
        }
        try {
            i.F("Page_Category_MainPage", aVar.b(), aVar.a());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void b(z.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1570437802")) {
            iSurgeon.surgeon$dispatch("-1570437802", new Object[]{this, aVar});
            return;
        }
        try {
            i.f("Page_Category_MainPage", aVar.b(), aVar.a());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void c(@NotNull hx.f fVar, int i) {
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1148241457")) {
            iSurgeon.surgeon$dispatch("1148241457", new Object[]{this, fVar, Integer.valueOf(i), Boolean.FALSE});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "model");
        z zVar = this.a;
        b(zVar.b(fVar, i));
        for (Object obj : fVar.e()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                r.l();
                throw null;
            }
            b(zVar.d((hx.g) obj, i2, fVar.f()));
            i2 = i3;
        }
        if (fVar.c()) {
            b(zVar.f());
        }
    }

    public final void d(@NotNull hx.f fVar, int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1727235388")) {
            iSurgeon.surgeon$dispatch("1727235388", new Object[]{this, fVar, Integer.valueOf(i), Boolean.valueOf(z)});
        } else {
            kotlin.jvm.internal.i.f(fVar, "model");
            a(this.a.a(fVar, i, z));
        }
    }

    public final void e(@NotNull hx.f fVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-104461087")) {
            iSurgeon.surgeon$dispatch("-104461087", new Object[]{this, fVar, Integer.valueOf(i)});
        } else {
            kotlin.jvm.internal.i.f(fVar, "model");
            a(this.a.c(fVar.e().get(i), i, fVar.f()));
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1182805595")) {
            iSurgeon.surgeon$dispatch("-1182805595", new Object[]{this, Boolean.FALSE});
        } else {
            a(this.a.e());
        }
    }
}
