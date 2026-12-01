package com.aliexpress.android.moduleaidetail.ui.event;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.h1;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final h1 a;

    @NotNull
    public final x b;

    public m(@NotNull h1 h1Var, @NotNull x xVar) {
        this.a = h1Var;
        this.b = xVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final z0.c a(Object[] objArr) {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "280309888")) {
            return (z0.c) iSurgeon.surgeon$dispatch("280309888", new Object[]{this, objArr});
        }
        Object objN = kotlin.collections.o.n(objArr);
        String string = objN != null ? objN.toString() : null;
        JSONObject object = string != null ? JSON.parseObject(string) : null;
        String string2 = object != null ? object.getString("event") : null;
        JSONObject jSONObject = object != null ? object.getJSONObject("param") : null;
        if (string2 != null) {
            int iHashCode = string2.hashCode();
            h1 h1Var = this.a;
            switch (iHashCode) {
                case -2051796043:
                    if (string2.equals("AEDetailH5UltronAsyncRefresh")) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "2097165625")) {
                            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("2097165625", new Object[]{this, jSONObject})).booleanValue();
                        } else if (!e50.d.a.a() || this.b.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
                            h1Var.g(jSONObject);
                            zBooleanValue = true;
                        }
                    }
                    break;
                case -1834365208:
                    if (string2.equals("CoinChannelBackToPDP")) {
                        h1Var.b();
                        zBooleanValue = true;
                    }
                    break;
                case -833445024:
                    if (string2.equals("prime_member_paysuccess")) {
                        h1Var.h();
                        zBooleanValue = true;
                    }
                    break;
                case -280637155:
                    if (string2.equals("AECouponUpdateData")) {
                        String string3 = jSONObject != null ? jSONObject.getString("productId") : null;
                        if (kotlin.jvm.internal.i.a(string3, h1Var.a())) {
                            JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("marketingInfo") : null;
                            h1Var.d(jSONObject2 != null ? jSONObject2.getJSONObject("availableDiscount") : null, string3);
                        }
                        zBooleanValue = true;
                    }
                    break;
                case -277088159:
                    if (string2.equals("AECouponDidAcquire")) {
                        h1Var.c();
                        zBooleanValue = true;
                    }
                    break;
                case 495497811:
                    if (string2.equals("PdpH5GetCoupon")) {
                        h1Var.f();
                        zBooleanValue = true;
                    }
                    break;
                case 1990160509:
                    if (string2.equals("AEDetailPageReload")) {
                        h1Var.e();
                        zBooleanValue = true;
                    }
                    break;
            }
            if (zBooleanValue) {
                return new z0.c(true);
            }
        }
        return null;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-503949249")) {
            iSurgeon.surgeon$dispatch("-503949249", new Object[]{this});
        } else {
            z0.d.c().a(this);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1691484358")) {
            iSurgeon.surgeon$dispatch("1691484358", new Object[]{this});
        } else {
            z0.d.c().f(this);
        }
    }

    @Nullable
    public final z0.c onEvent(int i, @Nullable z0.a aVar, @NotNull Object... objArr) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1784281067")) {
            return (z0.c) iSurgeon.surgeon$dispatch("-1784281067", new Object[]{this, Integer.valueOf(i), aVar, objArr});
        }
        if (i != 3005) {
            return null;
        }
        try {
            obj = Result.constructor-impl(a(objArr));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (z0.c) (Result.isFailure-impl(obj) ? null : obj);
    }
}
