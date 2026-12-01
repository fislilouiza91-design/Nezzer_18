package com.alibaba.aliexpresshd.home.manager.lottie;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends d.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f8259a = "lottie/unify_nav_home.json";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f8260b = "lottie/unify_nav_category.json";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f8261c = "lottie/unify_nav_cart.json";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f8262d = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f8263e = "lottie/unify_nav_my_account.json";

    @Override // com.alibaba.aliexpresshd.home.manager.lottie.d.b
    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "442611840") ? (String) iSurgeon.surgeon$dispatch("442611840", new Object[]{this}) : this.f8261c;
    }

    @Override // com.alibaba.aliexpresshd.home.manager.lottie.d.b
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "892568798") ? (String) iSurgeon.surgeon$dispatch("892568798", new Object[]{this}) : this.f8260b;
    }

    @Override // com.alibaba.aliexpresshd.home.manager.lottie.d.b
    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-742868159") ? (String) iSurgeon.surgeon$dispatch("-742868159", new Object[]{this}) : this.f8262d;
    }

    @Override // com.alibaba.aliexpresshd.home.manager.lottie.d.b
    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1215505217") ? (String) iSurgeon.surgeon$dispatch("-1215505217", new Object[]{this}) : this.f8259a;
    }

    @Override // com.alibaba.aliexpresshd.home.manager.lottie.d.b
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "994042928") ? (String) iSurgeon.surgeon$dispatch("994042928", new Object[]{this}) : this.f8263e;
    }
}
