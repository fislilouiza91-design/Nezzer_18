package com.aliexpress.android.aesearch.category.module.categorynav;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.usecase.x0;
import com.aliexpress.android.aesearch.category.usecase.y0;
import hx.m;
import hx.n;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/category/module/categorynav/e;", "Ley/a;", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class e extends ey.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final x0 b;

    @NotNull
    public final y0 c;

    @NotNull
    public final String d;

    @NotNull
    public final e0<List<m>> e;

    @NotNull
    public final e0 f;

    @NotNull
    public final e0<Integer> g;

    @NotNull
    public final e0 h;

    @JvmOverloads
    public e() {
        x0 x0Var = new x0();
        y0 y0Var = new y0();
        this.b = x0Var;
        this.c = y0Var;
        this.d = "categories";
        e0<List<m>> e0Var = new e0<>(EmptyList.INSTANCE);
        this.e = e0Var;
        this.f = e0Var;
        e0<Integer> e0Var2 = new e0<>();
        this.g = e0Var2;
        this.h = e0Var2;
    }

    @NotNull
    public final LiveData<Integer> N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "282822154") ? (LiveData) iSurgeon.surgeon$dispatch("282822154", new Object[]{this}) : this.h;
    }

    @NotNull
    public final LiveData<List<m>> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1582922423") ? (LiveData) iSurgeon.surgeon$dispatch("-1582922423", new Object[]{this}) : this.f;
    }

    public final void P0(@NotNull n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-376002413")) {
            iSurgeon.surgeon$dispatch("-376002413", new Object[]{this, nVar});
            return;
        }
        List<m> listA = this.b.a(nVar.b().e());
        int iA = this.c.a(nVar.d(), listA);
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = d.a("CategoryNav", ": ", "[nav/setData] rawItems=", sb);
            sbA.append(nVar.b().e().size());
            sbA.append(" parsedTabs=");
            sbA.append(listA.size());
            sbA.append(" isEmpty=");
            sbA.append(nVar.b().l());
            sbA.append(" selectedTab=");
            sbA.append(nVar.d());
            sbA.append(" resolvedPos=");
            sbA.append(iA);
            sbA.append(" renderFrom=");
            sbA.append(nVar.b().i());
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        this.e.m(listA);
        U0(iA);
    }

    public final void S0(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1448798939")) {
            iSurgeon.surgeon$dispatch("1448798939", new Object[]{this, Integer.valueOf(i)});
        } else {
            U0(i);
        }
    }

    public final void T0(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2122749902")) {
            iSurgeon.surgeon$dispatch("-2122749902", new Object[]{this, Integer.valueOf(i)});
        } else {
            U0(i);
        }
    }

    public final void U0(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1557187281")) {
            iSurgeon.surgeon$dispatch("1557187281", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        e0<Integer> e0Var = this.g;
        Integer num = (Integer) e0Var.d();
        if (num != null && num.intValue() == i) {
            return;
        }
        e0Var.m(Integer.valueOf(i));
    }

    @Override // wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-282744644") ? (String) iSurgeon.surgeon$dispatch("-282744644", new Object[]{this}) : this.d;
    }
}
