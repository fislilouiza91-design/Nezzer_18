package com.aliexpress.android.aeaicart.ui.floor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final n a = new n();

    @NotNull
    public static final a b = new a(false, false);

    @NotNull
    public static final a c = new a(false, true);

    @NotNull
    public static final a d = new a(true, false);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final boolean a;
        public final boolean b;

        public a(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2096686700") ? ((Boolean) iSurgeon.surgeon$dispatch("2096686700", new Object[]{this})).booleanValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "847964197")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("847964197", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.a == aVar.a && this.b == aVar.b) {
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
            boolean z = this.a;
            if (z) {
                r1 = z;
                r1 = 1;
            }
            r1 = z;
            int i = r1 * 31;
            boolean z2 = this.b;
            return i + (z2 ? 1 : z2);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1628762536")) {
                return (String) iSurgeon.surgeon$dispatch("1628762536", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Decision(visible=");
            sb.append(this.a);
            sb.append(", reportBlankScreen=");
            return androidx.recyclerview.widget.c.c(sb, this.b, ')');
        }
    }

    @NotNull
    public final a a(int i, int i2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "563017864")) {
            return (a) iSurgeon.surgeon$dispatch("563017864", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)});
        }
        if (z || i <= 0) {
            return b;
        }
        return i2 < i ? c : d;
    }

    @NotNull
    public final a b(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1117505813") ? (a) iSurgeon.surgeon$dispatch("1117505813", new Object[]{this, Integer.valueOf(i)}) : b;
    }
}
