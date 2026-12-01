package com.aliexpress.android.order.ui;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.usecase.OrderCheckBoxContext;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c0 implements com.aliexpress.android.order.viewmodel.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.order.viewmodel.j0 a;

    @NotNull
    public final com.aliexpress.android.order.viewmodel.r b;

    @NotNull
    public final OrderCheckBoxContext c;

    @NotNull
    public final WeakReference<Activity> d;

    public c0(@NotNull FragmentActivity fragmentActivity, @NotNull com.aliexpress.android.order.viewmodel.j0 j0Var, @NotNull com.aliexpress.android.order.viewmodel.r rVar, @NotNull OrderCheckBoxContext orderCheckBoxContext) {
        kotlin.jvm.internal.i.f(j0Var, "sharedStore");
        kotlin.jvm.internal.i.f(rVar, "eventHub");
        kotlin.jvm.internal.i.f(orderCheckBoxContext, "checkBoxContext");
        this.a = j0Var;
        this.b = rVar;
        this.c = orderCheckBoxContext;
        this.d = new WeakReference<>(fragmentActivity);
    }

    @Override // com.aliexpress.android.order.viewmodel.g
    @NotNull
    public final com.aliexpress.android.order.viewmodel.j0 a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-303245336") ? (com.aliexpress.android.order.viewmodel.j0) iSurgeon.surgeon$dispatch("-303245336", new Object[]{this}) : this.a;
    }

    @Override // com.aliexpress.android.order.viewmodel.g
    @NotNull
    public final com.aliexpress.android.order.viewmodel.r b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1811768124") ? (com.aliexpress.android.order.viewmodel.r) iSurgeon.surgeon$dispatch("-1811768124", new Object[]{this}) : this.b;
    }

    @Override // com.aliexpress.android.order.viewmodel.g
    @NotNull
    public final OrderCheckBoxContext c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "564127899") ? (OrderCheckBoxContext) iSurgeon.surgeon$dispatch("564127899", new Object[]{this}) : this.c;
    }

    @Override // com.aliexpress.android.order.viewmodel.g
    @Nullable
    public final Activity getActivity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1965246455") ? (Activity) iSurgeon.surgeon$dispatch("-1965246455", new Object[]{this}) : this.d.get();
    }
}
