package com.aliexpress.android.aeaicart.ui.floor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final n f16829a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f16830b = new a(false, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f16831c = new a(false, true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f16832d = new a(true, false);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f16833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f16834b;

        public a(boolean z12, boolean z13) {
            this.f16833a = z12;
            this.f16834b = z13;
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2096686700") ? ((Boolean) iSurgeon.surgeon$dispatch("2096686700", new Object[]{this})).booleanValue() : this.f16833a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "847964197")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("847964197", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.f16833a == aVar.f16833a && this.f16834b == aVar.f16834b) {
                    }
                }
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r1v2, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v6 */
        public final int hashCode() {
            ?? r1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1603418660")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1603418660", new Object[]{this})).intValue();
            }
            boolean z12 = this.f16833a;
            if (z12) {
                r1 = z12;
                r1 = 1;
            }
            r1 = z12;
            int i12 = r1 * 31;
            boolean z13 = this.f16834b;
            return i12 + (z13 ? 1 : z13);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1628762536")) {
                return (String) iSurgeon.surgeon$dispatch("1628762536", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("Decision(visible=");
            sb2.append(this.f16833a);
            sb2.append(", reportBlankScreen=");
            return androidx.recyclerview.widget.c.c(sb2, this.f16834b, ')');
        }
    }

    @NotNull
    public final a a(int i12, int i13, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "563017864")) {
            return (a) iSurgeon.surgeon$dispatch("563017864", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Boolean.valueOf(z12)});
        }
        if (z12 || i12 <= 0) {
            return f16830b;
        }
        return i13 < i12 ? f16831c : f16832d;
    }

    @NotNull
    public final a b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1117505813") ? (a) iSurgeon.surgeon$dispatch("1117505813", new Object[]{this, Integer.valueOf(i12)}) : f16830b;
    }
}
