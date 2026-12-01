package com.alibaba.aliexpress.android.search.core.ahe.holder;

import android.view.View;
import androidx.credentials.d1;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.datasource.ListStyle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final AHEListBean f6925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ListStyle f6927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final View f6928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final y9.b<?> f6929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final RecyclerView f6930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f6932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final w9.b f6933i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final Boolean f6934j;

    public q(@Nullable AHEListBean aHEListBean, int i10, @NotNull ListStyle listStyle, @Nullable View view, @Nullable y9.b bVar, @Nullable RecyclerView recyclerView, int i11, @NotNull String str, @Nullable w9.b bVar2, @Nullable Boolean bool) {
        kotlin.jvm.internal.i.f(listStyle, "listStyle");
        this.f6925a = aHEListBean;
        this.f6926b = i10;
        this.f6927c = listStyle;
        this.f6928d = view;
        this.f6929e = bVar;
        this.f6930f = recyclerView;
        this.f6931g = i11;
        this.f6932h = str;
        this.f6933i = bVar2;
        this.f6934j = bool;
    }

    @Nullable
    public final AHEListBean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-837585073") ? (AHEListBean) iSurgeon.surgeon$dispatch("-837585073", new Object[]{this}) : this.f6925a;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1669071769")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1669071769", new Object[]{this})).intValue();
        }
        return 6;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "32812828") ? ((Integer) iSurgeon.surgeon$dispatch("32812828", new Object[]{this})).intValue() : this.f6931g;
    }

    @Nullable
    public final y9.b<?> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-12422670") ? (y9.b) iSurgeon.surgeon$dispatch("-12422670", new Object[]{this}) : this.f6929e;
    }

    @Nullable
    public final Boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-284512525") ? (Boolean) iSurgeon.surgeon$dispatch("-284512525", new Object[]{this}) : this.f6934j;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1345336967")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1345336967", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof q) {
                q qVar = (q) obj;
                if (kotlin.jvm.internal.i.a(this.f6925a, qVar.f6925a) && this.f6926b == qVar.f6926b && this.f6927c == qVar.f6927c && kotlin.jvm.internal.i.a(this.f6928d, qVar.f6928d) && kotlin.jvm.internal.i.a(this.f6929e, qVar.f6929e) && kotlin.jvm.internal.i.a(this.f6930f, qVar.f6930f) && this.f6931g == qVar.f6931g && this.f6932h.equals(qVar.f6932h) && kotlin.jvm.internal.i.a(this.f6933i, qVar.f6933i) && kotlin.jvm.internal.i.a(this.f6934j, qVar.f6934j)) {
                }
            }
            return false;
        }
        return true;
    }

    @Nullable
    public final View f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "279314744") ? (View) iSurgeon.surgeon$dispatch("279314744", new Object[]{this}) : this.f6928d;
    }

    @NotNull
    public final ListStyle g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1519701594") ? (ListStyle) iSurgeon.surgeon$dispatch("1519701594", new Object[]{this}) : this.f6927c;
    }

    @NotNull
    public final String h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-446883508") ? (String) iSurgeon.surgeon$dispatch("-446883508", new Object[]{this}) : this.f6932h;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1209001922")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1209001922", new Object[]{this})).intValue();
        }
        AHEListBean aHEListBean = this.f6925a;
        int iHashCode = (this.f6927c.hashCode() + ((((aHEListBean == null ? 0 : aHEListBean.hashCode()) * 31) + this.f6926b) * 31)) * 31;
        View view = this.f6928d;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        y9.b<?> bVar = this.f6929e;
        int iHashCode3 = (((iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31) + 6) * 31;
        RecyclerView recyclerView = this.f6930f;
        int iA = d1.a((((iHashCode3 + (recyclerView == null ? 0 : recyclerView.hashCode())) * 31) + this.f6931g) * 31, 31, this.f6932h);
        w9.b bVar2 = this.f6933i;
        int iHashCode4 = (iA + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        Boolean bool = this.f6934j;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final int i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-655381512") ? ((Integer) iSurgeon.surgeon$dispatch("-655381512", new Object[]{this})).intValue() : this.f6926b;
    }

    @Nullable
    public final RecyclerView j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1692738319") ? (RecyclerView) iSurgeon.surgeon$dispatch("-1692738319", new Object[]{this}) : this.f6930f;
    }

    @Nullable
    public final w9.b k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "456887728") ? (w9.b) iSurgeon.surgeon$dispatch("456887728", new Object[]{this}) : this.f6933i;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-132550778")) {
            return (String) iSurgeon.surgeon$dispatch("-132550778", new Object[]{this});
        }
        return "NativeToJSDataHolder(bean=" + this.f6925a + ", position=" + this.f6926b + ", listStyle=" + this.f6927c + ", itemView=" + this.f6928d + ", dataSource=" + this.f6929e + ", boundWidth=6, recyclerView=" + this.f6930f + ", containerWidth=" + this.f6931g + ", pageName=" + this.f6932h + ", result=" + this.f6933i + ", dsaSwitch=" + this.f6934j + ')';
    }
}
