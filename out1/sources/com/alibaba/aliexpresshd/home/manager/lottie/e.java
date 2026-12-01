package com.alibaba.aliexpresshd.home.manager.lottie;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends d.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f8254a = "lottie/unify_nav_home.json";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f8255b = "lottie/unify_nav_category.json";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f8256c = "lottie/me_nav_cart.json";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f8257d = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f8258e = "lottie/unify_nav_my_account.json";

    @Override // com.alibaba.aliexpresshd.home.manager.lottie.d.b
    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-639981446") ? (String) iSurgeon.surgeon$dispatch("-639981446", new Object[]{this}) : this.f8256c;
    }

    @Override // com.alibaba.aliexpresshd.home.manager.lottie.d.b
    @NotNull
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1369446440") ? (String) iSurgeon.surgeon$dispatch("-1369446440", new Object[]{this}) : this.f8255b;
    }

    @Override // com.alibaba.aliexpresshd.home.manager.lottie.d.b
    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1732930373") ? (String) iSurgeon.surgeon$dispatch("-1732930373", new Object[]{this}) : this.f8257d;
    }

    @Override // com.alibaba.aliexpresshd.home.manager.lottie.d.b
    @NotNull
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1996868793") ? (String) iSurgeon.surgeon$dispatch("1996868793", new Object[]{this}) : this.f8254a;
    }

    @Override // com.alibaba.aliexpresshd.home.manager.lottie.d.b
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-88550358") ? (String) iSurgeon.surgeon$dispatch("-88550358", new Object[]{this}) : this.f8258e;
    }
}
