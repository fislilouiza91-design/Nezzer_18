package com.alibaba.global.payment.ui.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f11724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f11725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f11726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ArrayList f11727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f11728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f11729f;

    public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull ArrayList arrayList, boolean z10, boolean z11) {
        this.f11724a = str;
        this.f11725b = str2;
        this.f11726c = str3;
        this.f11727d = arrayList;
        this.f11728e = z10;
        this.f11729f = z11;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "748412443") ? (String) iSurgeon.surgeon$dispatch("748412443", new Object[]{this}) : this.f11726c;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2079161672") ? ((Boolean) iSurgeon.surgeon$dispatch("-2079161672", new Object[]{this})).booleanValue() : this.f11728e;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1033987055") ? (String) iSurgeon.surgeon$dispatch("1033987055", new Object[]{this}) : this.f11725b;
    }

    @NotNull
    public final List<c> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1130817174") ? (List) iSurgeon.surgeon$dispatch("1130817174", new Object[]{this}) : this.f11727d;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-839776905") ? (String) iSurgeon.surgeon$dispatch("-839776905", new Object[]{this}) : this.f11724a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1091789716")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1091789716", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (kotlin.jvm.internal.i.a(this.f11724a, aVar.f11724a) && kotlin.jvm.internal.i.a(this.f11725b, aVar.f11725b) && kotlin.jvm.internal.i.a(this.f11726c, aVar.f11726c) && this.f11727d.equals(aVar.f11727d) && this.f11728e == aVar.f11728e && this.f11729f == aVar.f11729f) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264837085")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-264837085", new Object[]{this})).intValue();
        }
        String str = this.f11724a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f11725b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f11726c;
        int iHashCode3 = (this.f11727d.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31;
        boolean z10 = this.f11728e;
        ?? r6 = z10;
        if (z10) {
            r6 = 1;
        }
        int i10 = (iHashCode3 + r6) * 31;
        boolean z11 = this.f11729f;
        return i10 + (z11 ? 1 : z11);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1625933377")) {
            return (String) iSurgeon.surgeon$dispatch("1625933377", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("FastPaymentMethodListRenderData(title=");
        sb2.append(this.f11724a);
        sb2.append(", subTitle=");
        sb2.append(this.f11725b);
        sb2.append(", description=");
        sb2.append(this.f11726c);
        sb2.append(", tips=");
        sb2.append(this.f11727d);
        sb2.append(", payPalButtonVisible=");
        sb2.append(this.f11728e);
        sb2.append(", payPalSelected=");
        return androidx.recyclerview.widget.c.c(sb2, this.f11729f, ')');
    }
}
