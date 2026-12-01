package com.aliexpress.android.moduleaidetail.ui;

import android.content.Context;
import android.content.Intent;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AIProductDetailFragment a;

    public h1(AIProductDetailFragment aIProductDetailFragment) {
        this.a = aIProductDetailFragment;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1205295861")) {
            return (String) iSurgeon.surgeon$dispatch("-1205295861", new Object[]{this});
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            return aIProductDetailViewModel.F2();
        }
        kotlin.jvm.internal.i.o("viewModel");
        throw null;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2101029854")) {
            iSurgeon.surgeon$dispatch("-2101029854", new Object[]{this});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            AIProductDetailViewModel.m1(aIProductDetailViewModel);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-873547493")) {
            iSurgeon.surgeon$dispatch("-873547493", new Object[]{this});
            return;
        }
        AIProductDetailFragment aIProductDetailFragment = this.a;
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        AIProductDetailViewModel.m1(aIProductDetailViewModel);
        aIProductDetailFragment.B3();
    }

    public final void d(@Nullable JSONObject jSONObject, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "793231222")) {
            iSurgeon.surgeon$dispatch("793231222", new Object[]{this, str, jSONObject});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.B4(jSONObject);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "142842070")) {
            iSurgeon.surgeon$dispatch("142842070", new Object[]{this});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            AIProductDetailViewModel.m1(aIProductDetailViewModel);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567239220")) {
            iSurgeon.surgeon$dispatch("-1567239220", new Object[]{this});
            return;
        }
        AIProductDetailFragment aIProductDetailFragment = this.a;
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        AIProductDetailViewModel.m1(aIProductDetailViewModel);
        AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
        if (aIProductDetailViewModel2 != null) {
            aIProductDetailViewModel2.g4();
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void g(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387165857")) {
            iSurgeon.surgeon$dispatch("1387165857", new Object[]{this, jSONObject});
            return;
        }
        AIProductDetailFragment aIProductDetailFragment = this.a;
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aIProductDetailViewModel.X3(jSONObject);
        AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
        if (aIProductDetailViewModel2 != null) {
            AIProductDetailViewModel.m1(aIProductDetailViewModel2);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void h() {
        Context applicationContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-766318687")) {
            iSurgeon.surgeon$dispatch("-766318687", new Object[]{this});
            return;
        }
        Intent intent = new Intent("PRIME_STATUS_CHANGED");
        Context context = this.a.getContext();
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        l2.a.b(applicationContext).d(intent);
    }
}
