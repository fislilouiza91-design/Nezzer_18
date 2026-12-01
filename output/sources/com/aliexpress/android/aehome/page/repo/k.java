package com.aliexpress.android.aehome.page.repo;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f18163d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final k f18164e = new k(null, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f18165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f18166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f18167c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final k a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1800825248") ? (k) iSurgeon.surgeon$dispatch("1800825248", new Object[]{this}) : k.f18164e;
        }
    }

    public k() {
        this(null, null, null);
    }

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "744430346") ? (String) iSurgeon.surgeon$dispatch("744430346", new Object[]{this}) : this.f18165a;
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1471411245") ? (String) iSurgeon.surgeon$dispatch("-1471411245", new Object[]{this}) : this.f18167c;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "160384410") ? (String) iSurgeon.surgeon$dispatch("160384410", new Object[]{this}) : this.f18166b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1526688713")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1526688713", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.i.a(this.f18165a, kVar.f18165a) && kotlin.jvm.internal.i.a(this.f18166b, kVar.f18166b) && kotlin.jvm.internal.i.a(this.f18167c, kVar.f18167c);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1861102098")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1861102098", new Object[]{this})).intValue();
        }
        String str = this.f18165a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f18166b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f18167c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1028966358")) {
            return (String) iSurgeon.surgeon$dispatch("1028966358", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("HomeStreamMergeEnv(country=");
        sb2.append(this.f18165a);
        sb2.append(", language=");
        sb2.append(this.f18166b);
        sb2.append(", currency=");
        return z0.b(sb2, this.f18167c, ')');
    }

    public k(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.f18165a = str;
        this.f18166b = str2;
        this.f18167c = str3;
    }
}
