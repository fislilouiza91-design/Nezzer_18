package com.aliexpress.android.order.ui;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final k0 a = new k0();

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
            return InstrumentAPI.support(iSurgeon, "-1950060456") ? ((Boolean) iSurgeon.surgeon$dispatch("-1950060456", new Object[]{this})).booleanValue() : this.b;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1457778930") ? ((Boolean) iSurgeon.surgeon$dispatch("1457778930", new Object[]{this})).booleanValue() : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1882591275")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1882591275", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.a == aVar.a && this.b == aVar.b) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r1v2, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v7 */
        public final int hashCode() {
            ?? r1;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "545634786")) {
                return ((Integer) iSurgeon.surgeon$dispatch("545634786", new Object[]{this})).intValue();
            }
            boolean z = this.a;
            if (z) {
                r1 = z;
                r1 = 1;
            }
            r1 = z;
            int i = r1 * 31;
            boolean z2 = this.b;
            return (i + (z2 ? 1 : z2)) * 31;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-657536414")) {
                return (String) iSurgeon.surgeon$dispatch("-657536414", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Decision(visible=");
            sb.append(this.a);
            sb.append(", reportBlankScreen=");
            return z0.c(sb, ", showToast=false)", this.b);
        }
    }

    @NotNull
    public final HashMap<String, String> a(int i, int i2, boolean z, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "584189723")) {
            return (HashMap) iSurgeon.surgeon$dispatch("584189723", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), str});
        }
        kotlin.jvm.internal.i.f(str, "traceId");
        HashMap<String, String> map = new HashMap<>();
        map.put("tag", "OrderSearchRecommendFloor_blankScreen");
        StringBuilder sbB = androidx.recyclerview.widget.b.b(i, "itemCount=", i2, ", renderedCount=", ", isRefresh=");
        sbB.append(z);
        sbB.append(", traceId=");
        sbB.append(str);
        map.put("print", sbB.toString());
        return map;
    }

    @NotNull
    public final a b(int i, int i2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1057318539")) {
            return (a) iSurgeon.surgeon$dispatch("-1057318539", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)});
        }
        if (z || i <= 0) {
            return b;
        }
        return i2 < i ? c : d;
    }

    @NotNull
    public final a c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1431821750") ? (a) iSurgeon.surgeon$dispatch("1431821750", new Object[]{this, Integer.valueOf(i)}) : b;
    }
}
