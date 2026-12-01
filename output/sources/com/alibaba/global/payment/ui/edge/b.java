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
    public static final a f13344d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final l<Resources, Boolean> f13347c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static b a(int i12, int i13) {
            SystemBarStyle$Companion$auto$1 detectDarkMode = new l<Resources, Boolean>() { // from class: com.alibaba.global.payment.ui.edge.SystemBarStyle$Companion$auto$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // kv1.l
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
                return (b) iSurgeon.surgeon$dispatch("1658038164", new Object[]{b.f13344d, Integer.valueOf(i12), Integer.valueOf(i13), detectDarkMode});
            }
            i.f(detectDarkMode, "detectDarkMode");
            return new b(i12, i13, detectDarkMode);
        }
    }

    public b() {
        throw null;
    }

    public b(int i12, int i13, l lVar) {
        this.f13345a = i12;
        this.f13346b = i13;
        this.f13347c = lVar;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "762225784") ? ((Integer) iSurgeon.surgeon$dispatch("762225784", new Object[]{this})).intValue() : this.f13346b;
    }

    @NotNull
    public final l<Resources, Boolean> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1586409213") ? (l) iSurgeon.surgeon$dispatch("1586409213", new Object[]{this}) : this.f13347c;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1857146221")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1857146221", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final int d(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-711767112")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-711767112", new Object[]{this, Boolean.valueOf(z12)})).intValue();
        }
        return z12 ? this.f13346b : this.f13345a;
    }

    public final int e(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "87883426")) {
            return ((Integer) iSurgeon.surgeon$dispatch("87883426", new Object[]{this, Boolean.valueOf(z12)})).intValue();
        }
        return 0;
    }
}
