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
    public static final a f7154e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7158d;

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
        return this.f7155a == vVar.f7155a && this.f7156b == vVar.f7156b && this.f7157c == vVar.f7157c && this.f7158d == vVar.f7158d;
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
        int i10 = ((this.f7155a * 31) + this.f7156b) * 31;
        boolean z10 = this.f7157c;
        return ((i10 + (z10 ? 1 : z10)) * 31) + this.f7158d;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712946534")) {
            return (String) iSurgeon.surgeon$dispatch("-712946534", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("UserFeedBackToastConfig(displayPosition=");
        sb2.append(this.f7155a);
        sb2.append(", displayLessThan=");
        sb2.append(this.f7156b);
        sb2.append(", displayWhenFilter=");
        sb2.append(this.f7157c);
        sb2.append(", hideDaysAfterSelect=");
        return android.taobao.windvane.webview.c.a(sb2, this.f7158d, ')');
    }

    public v(int i10, int i11, int i12, boolean z10) {
        this.f7155a = i10;
        this.f7156b = i11;
        this.f7157c = z10;
        this.f7158d = i12;
    }
}
