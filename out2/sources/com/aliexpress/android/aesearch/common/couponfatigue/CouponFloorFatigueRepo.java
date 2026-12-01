package com.aliexpress.android.aesearch.common.couponfatigue;

import ab0.b;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.l;
import kv1.a;
import mx.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CouponFloorFatigueRepo implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a = f.b(new a<SharedPreferences>() { // from class: com.aliexpress.android.aesearch.common.couponfatigue.CouponFloorFatigueRepo$prefs$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences m376invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2119013129") ? (SharedPreferences) iSurgeon.surgeon$dispatch("-2119013129", new Object[]{this}) : b.c(com.aidc.immortal.a.a.getApplicationContext(), "category_coupon_floor_fatigue");
        }
    });

    @Override // mx.d
    @Nullable
    public final mx.a a() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-863533121")) {
            return (mx.a) iSurgeon.surgeon$dispatch("-863533121", new Object[]{this});
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            SharedPreferences sharedPreferences = InstrumentAPI.support(iSurgeon2, "1890876175") ? (SharedPreferences) iSurgeon2.surgeon$dispatch("1890876175", new Object[]{this}) : (SharedPreferences) this.a.getValue();
            ISurgeon iSurgeon3 = $surgeonFlag;
            obj = Result.constructor-impl(sharedPreferences.getString(InstrumentAPI.support(iSurgeon3, "-692545081") ? (String) iSurgeon3.surgeon$dispatch("-692545081", new Object[]{this}) : "category_coupon_floor_fatigue_category_coupon_floor_day_count", null));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        return mx.b.a.a((String) (Result.isFailure-impl(obj) ? null : obj));
    }

    @Override // mx.d
    public final void b(@NotNull mx.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2129441174")) {
            iSurgeon.surgeon$dispatch("-2129441174", new Object[]{this, aVar});
            return;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            SharedPreferences.Editor editorEdit = (InstrumentAPI.support(iSurgeon2, "1890876175") ? (SharedPreferences) iSurgeon2.surgeon$dispatch("1890876175", new Object[]{this}) : (SharedPreferences) this.a.getValue()).edit();
            ISurgeon iSurgeon3 = $surgeonFlag;
            editorEdit.putString(InstrumentAPI.support(iSurgeon3, "-692545081") ? (String) iSurgeon3.surgeon$dispatch("-692545081", new Object[]{this}) : "category_coupon_floor_fatigue_category_coupon_floor_day_count", mx.b.a.b(aVar)).apply();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
