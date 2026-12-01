package com.alibaba.aliexpresshd.home.manager.lottie;

import com.airbnb.lottie.LottieDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final LottieDrawable f8246c;

    public a(int i10, int i11, @NotNull LottieDrawable lottieDrawable) {
        i.f(lottieDrawable, "lottieDrawable");
        this.f8244a = i10;
        this.f8245b = i11;
        this.f8246c = lottieDrawable;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1758105181") ? ((Integer) iSurgeon.surgeon$dispatch("1758105181", new Object[]{this})).intValue() : this.f8245b;
    }

    @NotNull
    public final LottieDrawable b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2112433102") ? (LottieDrawable) iSurgeon.surgeon$dispatch("-2112433102", new Object[]{this}) : this.f8246c;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24009571")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-24009571", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f8244a == aVar.f8244a && this.f8245b == aVar.f8245b && i.a(this.f8246c, aVar.f8246c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1213435308") ? ((Integer) iSurgeon.surgeon$dispatch("-1213435308", new Object[]{this})).intValue() : this.f8246c.hashCode() + (((this.f8244a * 31) + this.f8245b) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "367379504")) {
            return (String) iSurgeon.surgeon$dispatch("367379504", new Object[]{this});
        }
        return "LottieMenuData(stringId=" + this.f8244a + ", itemId=" + this.f8245b + ", lottieDrawable=" + this.f8246c + ')';
    }
}
