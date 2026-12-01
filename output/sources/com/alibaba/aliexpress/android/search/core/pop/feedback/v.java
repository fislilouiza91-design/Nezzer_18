package com.alibaba.aliexpress.android.search.core.pop.feedback;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f9259e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9263d;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final v a(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "387648642")) {
                return (v) iSurgeon.surgeon$dispatch("387648642", new Object[]{this, jSONObject});
            }
            return new v(jSONObject != null ? jSONObject.getIntValue("displayPosition") : 9, jSONObject != null ? jSONObject.getIntValue("displayLessThan") : 20, jSONObject != null ? jSONObject.getIntValue("hideDaysAfterSelect") : 14, jSONObject != null ? jSONObject.getBooleanValue("displayWhenFilter") : true);
        }
    }

    public v() {
        this(9, 20, 14, true);
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049519859")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1049519859", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f9260a == vVar.f9260a && this.f9261b == vVar.f9261b && this.f9262c == vVar.f9262c && this.f9263d == vVar.f9263d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756668074")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1756668074", new Object[]{this})).intValue();
        }
        int i12 = ((this.f9260a * 31) + this.f9261b) * 31;
        boolean z12 = this.f9262c;
        return ((i12 + (z12 ? 1 : z12)) * 31) + this.f9263d;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712946534")) {
            return (String) iSurgeon.surgeon$dispatch("-712946534", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("UserFeedBackToastConfig(displayPosition=");
        sb2.append(this.f9260a);
        sb2.append(", displayLessThan=");
        sb2.append(this.f9261b);
        sb2.append(", displayWhenFilter=");
        sb2.append(this.f9262c);
        sb2.append(", hideDaysAfterSelect=");
        return android.taobao.windvane.webview.c.a(sb2, this.f9263d, ')');
    }

    public v(int i12, int i13, int i14, boolean z12) {
        this.f9260a = i12;
        this.f9261b = i13;
        this.f9262c = z12;
        this.f9263d = i14;
    }
}
