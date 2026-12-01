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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final k0 f23753a = new k0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f23754b = new a(false, false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f23755c = new a(false, true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f23756d = new a(true, false);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f23757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f23758b;

        public a(boolean z12, boolean z13) {
            this.f23757a = z12;
            this.f23758b = z13;
        }

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1950060456") ? ((Boolean) iSurgeon.surgeon$dispatch("-1950060456", new Object[]{this})).booleanValue() : this.f23758b;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1457778930") ? ((Boolean) iSurgeon.surgeon$dispatch("1457778930", new Object[]{this})).booleanValue() : this.f23757a;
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
                if (this.f23757a == aVar.f23757a && this.f23758b == aVar.f23758b) {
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
            boolean z12 = this.f23757a;
            if (z12) {
                r1 = z12;
                r1 = 1;
            }
            r1 = z12;
            int i12 = r1 * 31;
            boolean z13 = this.f23758b;
            return (i12 + (z13 ? 1 : z13)) * 31;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-657536414")) {
                return (String) iSurgeon.surgeon$dispatch("-657536414", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("Decision(visible=");
            sb2.append(this.f23757a);
            sb2.append(", reportBlankScreen=");
            return z0.c(sb2, ", showToast=false)", this.f23758b);
        }
    }

    @NotNull
    public final HashMap<String, String> a(int i12, int i13, boolean z12, @NotNull String traceId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "584189723")) {
            return (HashMap) iSurgeon.surgeon$dispatch("584189723", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Boolean.valueOf(z12), traceId});
        }
        kotlin.jvm.internal.i.f(traceId, "traceId");
        HashMap<String, String> map = new HashMap<>();
        map.put("tag", "OrderSearchRecommendFloor_blankScreen");
        StringBuilder sbB = androidx.recyclerview.widget.b.b(i12, "itemCount=", i13, ", renderedCount=", ", isRefresh=");
        sbB.append(z12);
        sbB.append(", traceId=");
        sbB.append(traceId);
        map.put("print", sbB.toString());
        return map;
    }

    @NotNull
    public final a b(int i12, int i13, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1057318539")) {
            return (a) iSurgeon.surgeon$dispatch("-1057318539", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Boolean.valueOf(z12)});
        }
        if (z12 || i12 <= 0) {
            return f23754b;
        }
        return i13 < i12 ? f23755c : f23756d;
    }

    @NotNull
    public final a c(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1431821750") ? (a) iSurgeon.surgeon$dispatch("1431821750", new Object[]{this, Integer.valueOf(i12)}) : f23754b;
    }
}
