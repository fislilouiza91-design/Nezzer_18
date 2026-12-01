package com.aliexpress.android.aesearch.srp.module.appbar.couponfloor.repo;

import ab0.b;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.l;
import kotlin.text.w;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CouponFloorFatigueRepoImpl {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a = f.b(new a<SharedPreferences>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.couponfloor.repo.CouponFloorFatigueRepoImpl$prefs$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences m496invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "588747530") ? (SharedPreferences) iSurgeon.surgeon$dispatch("588747530", new Object[]{this}) : b.c(com.aidc.immortal.a.a.getApplicationContext(), "search_coupon_floor_fatigue");
        }
    });

    @Nullable
    public final b00.a a() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1980611949")) {
            return (b00.a) iSurgeon.surgeon$dispatch("1980611949", new Object[]{this, "srp_coupon_floor_day_count"});
        }
        if (w.E("srp_coupon_floor_day_count")) {
            return null;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            obj = Result.constructor-impl((InstrumentAPI.support(iSurgeon2, "908618594") ? (SharedPreferences) iSurgeon2.surgeon$dispatch("908618594", new Object[]{this}) : (SharedPreferences) this.a.getValue()).getString(b(), null));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        return a00.a.a.a((String) (Result.isFailure-impl(obj) ? null : obj));
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-690974256") ? (String) iSurgeon.surgeon$dispatch("-690974256", new Object[]{this, "srp_coupon_floor_day_count"}) : "search_coupon_floor_fatigue_srp_coupon_floor_day_count";
    }

    public final void c(@NotNull b00.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2134734602")) {
            iSurgeon.surgeon$dispatch("-2134734602", new Object[]{this, "srp_coupon_floor_day_count", aVar});
            return;
        }
        if (w.E("srp_coupon_floor_day_count")) {
            return;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "908618594") ? (SharedPreferences) iSurgeon2.surgeon$dispatch("908618594", new Object[]{this}) : (SharedPreferences) this.a.getValue()).edit().putString(b(), a00.a.a.b(aVar)).apply();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
