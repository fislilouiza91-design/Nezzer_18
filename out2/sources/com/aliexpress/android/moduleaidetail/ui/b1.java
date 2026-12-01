package com.aliexpress.android.moduleaidetail.ui;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AIProductDetailFragment a;

    public b1(AIProductDetailFragment aIProductDetailFragment) {
        this.a = aIProductDetailFragment;
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "550187325")) {
            return (String) iSurgeon.surgeon$dispatch("550187325", new Object[]{this});
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            return aIProductDetailViewModel.F2();
        }
        kotlin.jvm.internal.i.o("viewModel");
        throw null;
    }

    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "262341970")) {
            iSurgeon.surgeon$dispatch("262341970", new Object[]{this, str});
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

    public final void c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "645719263")) {
            iSurgeon.surgeon$dispatch("645719263", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.A3(i);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1779608255")) {
            iSurgeon.surgeon$dispatch("1779608255", new Object[]{this});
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

    public final void e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1803697638")) {
            iSurgeon.surgeon$dispatch("-1803697638", new Object[]{this, str});
            return;
        }
        AIProductDetailFragment aIProductDetailFragment = this.a;
        FragmentActivity activity = aIProductDetailFragment.getActivity();
        if (activity != null) {
            com.aliexpress.android.moduleaidetail.ui.toolbar.e eVarL3 = AIProductDetailFragment.l3(aIProductDetailFragment, str);
            com.aliexpress.android.moduleaidetail.ui.toolbar.f fVar = com.aliexpress.android.moduleaidetail.ui.toolbar.f.a;
            AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
            if (aIProductDetailViewModel != null) {
                com.aliexpress.android.moduleaidetail.ui.toolbar.f.b(fVar, activity, (JSONObject) aIProductDetailViewModel.r2().d(), null, null, eVarL3, 12);
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    public final void f(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1504788000")) {
            iSurgeon.surgeon$dispatch("1504788000", new Object[]{this, str, str2, str3});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.I3(str, str2, str3);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }
}
