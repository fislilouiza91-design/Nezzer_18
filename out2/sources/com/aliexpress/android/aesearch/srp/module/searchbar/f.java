package com.aliexpress.android.aesearch.srp.module.searchbar;

import android.content.Context;
import androidx.lifecycle.a1;
import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends j00.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final j10.a c;

    @NotNull
    public final com.aliexpress.android.aesearch.srp.module.searchbar.a d;

    @NotNull
    public final String e;

    @NotNull
    public final e0<i10.c> f;

    @NotNull
    public String g;

    @NotNull
    public String h;

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final j10.a a;

        @NotNull
        public final com.aliexpress.android.aesearch.srp.module.searchbar.a b;

        public a(Context context) {
            j10.a aVar = new j10.a();
            DefaultSearchBarCacheProvider defaultSearchBarCacheProvider = new DefaultSearchBarCacheProvider(context);
            this.a = aVar;
            this.b = defaultSearchBarCacheProvider;
        }

        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1262488068")) {
                return (T) iSurgeon.surgeon$dispatch("1262488068", new Object[]{this, cls});
            }
            i.f(cls, "modelClass");
            return new f(this.a, this.b);
        }
    }

    public f(@NotNull j10.a aVar, @NotNull com.aliexpress.android.aesearch.srp.module.searchbar.a aVar2) {
        i.f(aVar, "useCase");
        i.f(aVar2, "cacheProvider");
        this.c = aVar;
        this.d = aVar2;
        this.e = "bigSaleBanner";
        this.f = new e0<>();
        this.g = InitSecurityBridge.BLANK_STRING;
        this.h = InitSecurityBridge.BLANK_STRING;
    }

    @NotNull
    public final String P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "435284963") ? (String) iSurgeon.surgeon$dispatch("435284963", new Object[]{this}) : this.g;
    }

    @NotNull
    public final e0<i10.c> S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1464586568") ? (e0) iSurgeon.surgeon$dispatch("-1464586568", new Object[]{this}) : this.f;
    }

    public final void T0(@Nullable String str, @NotNull Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1951193937")) {
            iSurgeon.surgeon$dispatch("-1951193937", new Object[]{this, map, str});
            return;
        }
        i.f(map, "params");
        j10.a aVar = this.c;
        i10.b bVarB = aVar.b(str, map);
        this.g = bVarB.b();
        this.h = bVarB.a();
        com.aliexpress.android.aesearch.srp.module.searchbar.a aVar2 = this.d;
        this.f.m(new i10.c(aVar.e(this.g, this.h, InitSecurityBridge.BLANK_STRING), !aVar.a(map), aVar2.f(), aVar2.b(), aVar2.a(), false, CommonSearchBar.STYLE_ALPHA_TRANSPARENT));
    }

    public final void U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "523434214")) {
            iSurgeon.surgeon$dispatch("523434214", new Object[]{this});
            return;
        }
        this.d.e();
        e0<i10.c> e0Var = this.f;
        i10.c cVar = (i10.c) e0Var.d();
        if (cVar == null) {
            return;
        }
        e0Var.m(i10.c.a(cVar, null, null, false, false, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE));
    }

    public final void V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272390781")) {
            iSurgeon.surgeon$dispatch("1272390781", new Object[]{this});
            return;
        }
        e0<i10.c> e0Var = this.f;
        i10.c cVar = (i10.c) e0Var.d();
        if (cVar == null) {
            return;
        }
        e0Var.m(i10.c.a(cVar, this.c.e(this.g, this.h, InitSecurityBridge.BLANK_STRING), null, false, false, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR));
    }

    public final void W0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1380920454")) {
            iSurgeon.surgeon$dispatch("1380920454", new Object[]{this, str});
            return;
        }
        e0<i10.c> e0Var = this.f;
        i10.c cVar = (i10.c) e0Var.d();
        if (cVar == null) {
            return;
        }
        e0Var.m(i10.c.a(cVar, this.c.e(this.g, this.h, str), null, false, false, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR));
    }

    public final void X0(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-431083352")) {
            iSurgeon.surgeon$dispatch("-431083352", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        com.aliexpress.android.aesearch.srp.module.searchbar.a aVar = this.d;
        aVar.d(str);
        aVar.c(z);
        e0<i10.c> e0Var = this.f;
        i10.c cVar = (i10.c) e0Var.d();
        if (cVar == null) {
            return;
        }
        e0Var.m(i10.c.a(cVar, null, str, z, false, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 103));
    }

    public final void Y0(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1544643512")) {
            iSurgeon.surgeon$dispatch("1544643512", new Object[]{this, Float.valueOf(f)});
            return;
        }
        e0<i10.c> e0Var = this.f;
        i10.c cVar = (i10.c) e0Var.d();
        if (cVar == null) {
            return;
        }
        float fD = cVar.d();
        j10.a aVar = this.c;
        if (aVar.d(fD) == aVar.d(f)) {
            return;
        }
        e0Var.m(i10.c.a(cVar, null, null, false, false, f, 63));
    }

    public final void Z0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2077006916")) {
            iSurgeon.surgeon$dispatch("2077006916", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        e0<i10.c> e0Var = this.f;
        i10.c cVar = (i10.c) e0Var.d();
        if (cVar == null) {
            return;
        }
        e0Var.m(i10.c.a(cVar, null, null, false, z, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 95));
    }

    @Override // wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1746082723") ? (String) iSurgeon.surgeon$dispatch("-1746082723", new Object[]{this}) : this.e;
    }
}
