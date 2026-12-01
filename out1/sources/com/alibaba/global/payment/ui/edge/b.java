package com.alibaba.global.payment.ui.edge;

import android.content.res.Resources;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f11233d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final l<Resources, Boolean> f11236c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static b a(int i10, int i11) {
            SystemBarStyle$Companion$auto$1 systemBarStyle$Companion$auto$1 = new l<Resources, Boolean>() { // from class: com.alibaba.global.payment.ui.edge.SystemBarStyle$Companion$auto$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final Boolean invoke(@NotNull Resources resources) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "2010920562")) {
                        return (Boolean) iSurgeon.surgeon$dispatch("2010920562", new Object[]{this, resources});
                    }
                    i.f(resources, "resources");
                    return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
                }
            };
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1658038164")) {
                return (b) iSurgeon.surgeon$dispatch("1658038164", new Object[]{b.f11233d, Integer.valueOf(i10), Integer.valueOf(i11), systemBarStyle$Companion$auto$1});
            }
            i.f(systemBarStyle$Companion$auto$1, "detectDarkMode");
            return new b(i10, i11, systemBarStyle$Companion$auto$1);
        }
    }

    public b() {
        throw null;
    }

    public b(int i10, int i11, l lVar) {
        this.f11234a = i10;
        this.f11235b = i11;
        this.f11236c = lVar;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "762225784") ? ((Integer) iSurgeon.surgeon$dispatch("762225784", new Object[]{this})).intValue() : this.f11235b;
    }

    @NotNull
    public final l<Resources, Boolean> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1586409213") ? (l) iSurgeon.surgeon$dispatch("1586409213", new Object[]{this}) : this.f11236c;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1857146221")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1857146221", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final int d(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-711767112")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-711767112", new Object[]{this, Boolean.valueOf(z10)})).intValue();
        }
        return z10 ? this.f11235b : this.f11234a;
    }

    public final int e(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "87883426")) {
            return ((Integer) iSurgeon.surgeon$dispatch("87883426", new Object[]{this, Boolean.valueOf(z10)})).intValue();
        }
        return 0;
    }
}
