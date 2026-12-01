package com.aliexpress.android.home.base.lawfulpermission.ru;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/home/base/lawfulpermission/ru/e;", "Landroidx/lifecycle/v0;", "<init>", "()V", "a", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class e extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c a = new c();

    @NotNull
    public final e0<a> b;

    @NotNull
    public final d0 c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @Nullable
        public final String b;

        public a(@NotNull String str, @Nullable String str2) {
            i.f(str, "language");
            this.a = str;
            this.b = str2;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "420427971") ? (String) iSurgeon.surgeon$dispatch("420427971", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-659299829")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-659299829", new Object[]{this, obj})).booleanValue();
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
            if (InstrumentAPI.support(iSurgeon, "-1750905918")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1750905918", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2146749310")) {
                return (String) iSurgeon.surgeon$dispatch("-2146749310", new Object[]{this});
            }
            return "CountryRequest(language=" + this.a + ", countryCode=" + ((Object) this.b) + ')';
        }
    }

    public e() {
        e0<a> e0Var = new e0<>();
        this.b = e0Var;
        final int i = 0;
        this.c = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.android.home.base.lawfulpermission.ru.d
            public final Object apply(Object obj) {
                switch (i) {
                    case 0:
                        return e.N0((e) this, (e.a) obj);
                    default:
                        return sd1.d.N0(this, (String) obj);
                }
            }
        });
    }

    public static LiveData N0(e eVar, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1323437860")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1323437860", new Object[]{eVar, aVar});
        }
        if ("RU".equalsIgnoreCase(aVar.a())) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-457833865") ? ((Boolean) iSurgeon2.surgeon$dispatch("-457833865", new Object[]{eVar})).booleanValue() : false) {
                return eVar.a.b();
            }
        }
        e0 e0Var = new e0();
        e0Var.m(Boolean.FALSE);
        return e0Var;
    }

    public final void O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-803445262")) {
            iSurgeon.surgeon$dispatch("-803445262", new Object[]{this});
            return;
        }
        String appLanguage = tg0.i.e().getAppLanguage();
        Object obj = "en";
        if (appLanguage != null) {
            try {
                obj = w.M(appLanguage, new String[]{"_"}, 0, 6).get(0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.b.m(new a((String) obj, tg0.e.q().g()));
    }

    @NotNull
    public final LiveData<Boolean> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "951819664") ? (LiveData) iSurgeon.surgeon$dispatch("951819664", new Object[]{this}) : this.c;
    }

    public final void S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432648425")) {
            iSurgeon.surgeon$dispatch("432648425", new Object[]{this});
        } else {
            this.a.c();
        }
    }
}
