package com.aliexpress.android.aesearch.recommend.common.testhost;

import android.view.ViewGroup;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aesearch.service.recommend.CommonRecommendRefreshPolicy;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements lz.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public CommonRecommendTestHostFragment b;

    @Nullable
    public lz.a c;

    @NotNull
    public final ArrayList a = new ArrayList();

    @NotNull
    public List<? extends List<? extends IAncItemModel>> d = EmptyList.INSTANCE;

    @NotNull
    public lz.d e = lz.d.f.a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Class<? extends IAncItemModel> a;

        @NotNull
        public final st.a<?> b;

        public a(@NotNull Class<? extends IAncItemModel> cls, @NotNull st.a<?> aVar) {
            this.a = cls;
            this.b = aVar;
        }

        @NotNull
        public final st.a<?> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1547463848") ? (st.a) iSurgeon.surgeon$dispatch("1547463848", new Object[]{this}) : this.b;
        }

        @NotNull
        public final Class<? extends IAncItemModel> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2031066432") ? (Class) iSurgeon.surgeon$dispatch("-2031066432", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1828314963")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1828314963", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2128402698") ? ((Integer) iSurgeon.surgeon$dispatch("2128402698", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1954865210")) {
                return (String) iSurgeon.surgeon$dispatch("1954865210", new Object[]{this});
            }
            return "DelegateRegistration(modelClass=" + this.a + ", delegate=" + this.b + ')';
        }
    }

    @Override // lz.c
    public final void a(@NotNull List<? extends List<? extends IAncItemModel>> list, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756596540")) {
            iSurgeon.surgeon$dispatch("1756596540", new Object[]{this, list, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        i.f(list, "sections");
        this.d = list;
        CommonRecommendTestHostFragment commonRecommendTestHostFragment = this.b;
        if (commonRecommendTestHostFragment != null) {
            commonRecommendTestHostFragment.I2(list);
        }
    }

    @Override // lz.c
    @Nullable
    public final ViewGroup b(@NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1864377393")) {
            return (ViewGroup) iSurgeon.surgeon$dispatch("-1864377393", new Object[]{this, dVar});
        }
        i.f(dVar, "model");
        CommonRecommendTestHostFragment commonRecommendTestHostFragment = this.b;
        if (commonRecommendTestHostFragment != null) {
            return commonRecommendTestHostFragment.E2(dVar);
        }
        return null;
    }

    @Override // lz.c
    public final void c(@NotNull Class<? extends IAncItemModel> cls, @NotNull st.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "944603392")) {
            iSurgeon.surgeon$dispatch("944603392", new Object[]{this, cls, aVar});
            return;
        }
        this.a.add(new a(cls, aVar));
        CommonRecommendTestHostFragment commonRecommendTestHostFragment = this.b;
        if (commonRecommendTestHostFragment != null) {
            commonRecommendTestHostFragment.G2(cls, aVar);
        }
    }

    @Override // lz.c
    public final void d(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "110364730")) {
            iSurgeon.surgeon$dispatch("110364730", new Object[]{this, str, Integer.valueOf(i)});
        } else {
            lz.c.a.a(this, str, i);
        }
    }

    @Override // lz.c
    public final void e(@NotNull lz.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-116689152")) {
            iSurgeon.surgeon$dispatch("-116689152", new Object[]{this, dVar});
            return;
        }
        i.f(dVar, "state");
        this.e = dVar;
        CommonRecommendTestHostFragment commonRecommendTestHostFragment = this.b;
        if (commonRecommendTestHostFragment != null) {
            commonRecommendTestHostFragment.J2(dVar);
        }
    }

    @Override // lz.c
    public final void f(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-728753795")) {
            iSurgeon.surgeon$dispatch("-728753795", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        CommonRecommendTestHostFragment commonRecommendTestHostFragment = this.b;
        if (commonRecommendTestHostFragment != null) {
            commonRecommendTestHostFragment.H2(str);
        }
    }

    @Override // lz.c
    public final void g(@NotNull JSONObject jSONObject, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-36846951")) {
            iSurgeon.surgeon$dispatch("-36846951", new Object[]{this, str, jSONObject});
            return;
        }
        CommonRecommendTestHostFragment commonRecommendTestHostFragment = this.b;
        if (commonRecommendTestHostFragment != null) {
            commonRecommendTestHostFragment.F2(jSONObject, str);
        }
    }

    public final void h(@NotNull lz.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1754678942")) {
            iSurgeon.surgeon$dispatch("-1754678942", new Object[]{this, aVar});
        } else {
            this.c = aVar;
            this.e = aVar.getState();
        }
    }

    public final void i(@NotNull CommonRecommendTestHostFragment commonRecommendTestHostFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227363489")) {
            iSurgeon.surgeon$dispatch("-1227363489", new Object[]{this, commonRecommendTestHostFragment});
            return;
        }
        this.b = commonRecommendTestHostFragment;
        for (a aVar : this.a) {
            commonRecommendTestHostFragment.G2(aVar.b(), aVar.a());
        }
        commonRecommendTestHostFragment.I2(this.d);
        commonRecommendTestHostFragment.J2(this.e);
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1685138746")) {
            iSurgeon.surgeon$dispatch("-1685138746", new Object[]{this});
        } else {
            this.b = null;
        }
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1888090141")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1888090141", new Object[]{this})).booleanValue();
        }
        lz.a aVar = this.c;
        if (aVar != null) {
            return aVar.a();
        }
        return false;
    }

    public final void l(@NotNull ANCContainerView aNCContainerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "760738991")) {
            iSurgeon.surgeon$dispatch("760738991", new Object[]{this, aNCContainerView});
            return;
        }
        i.f(aNCContainerView, "container");
        lz.a aVar = this.c;
        if (aVar != null) {
            aVar.c(aNCContainerView);
        }
    }

    public final void m(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-326321956")) {
            iSurgeon.surgeon$dispatch("-326321956", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        lz.a aVar = this.c;
        if (aVar != null) {
            aVar.b(i, i2);
        }
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1669910785")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1669910785", new Object[]{this})).booleanValue();
        }
        lz.a aVar = this.c;
        if (aVar != null) {
            return aVar.d(CommonRecommendRefreshPolicy.CACHE_THEN_NETWORK);
        }
        return false;
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1776127058")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1776127058", new Object[]{this})).booleanValue();
        }
        return this.e.d() == 0 ? n() : k();
    }
}
