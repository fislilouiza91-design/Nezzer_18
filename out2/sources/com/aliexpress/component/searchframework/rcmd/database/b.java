package com.aliexpress.component.searchframework.rcmd.database;

import android.content.ContentValues;
import android.os.Handler;
import androidx.core.app.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.ae_dai_wrapper.service.Conflict;
import com.aliexpress.component.searchframework.rcmd.database.b;
import du.c;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @NotNull
    public static final b c = new b();

    @NotNull
    public final Handler a = new Handler(a0.b("walleDataBaseHandler").getLooper());

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "519368294") ? (b) iSurgeon.surgeon$dispatch("519368294", new Object[]{this}) : b.c;
        }
    }

    public static void a(com.aliexpress.component.searchframework.rcmd.database.a aVar, boolean z, DetailIPVVIewModel detailIPVVIewModel, b bVar) throws JSONException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1513494182")) {
            iSurgeon.surgeon$dispatch("-1513494182", new Object[]{aVar, Boolean.valueOf(z), detailIPVVIewModel, bVar});
            return;
        }
        i.f(aVar, "$detailDTO");
        i.f(bVar, "this$0");
        du.b bVarA = c.b.a();
        if (bVarA == null || !bVarA.isBXEnable()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("click", 1);
        String string = jSONObject.toString();
        i.e(string, "clickObject.toString()");
        ContentValues contentValues = new ContentValues();
        if (aVar.s() != null) {
            contentValues.put("itemId", aVar.s());
        }
        contentValues.put("createTime", Long.valueOf(aVar.b()));
        contentValues.put("stayDuration", Long.valueOf(aVar.v()));
        if (aVar.e()) {
            contentValues.put("detailCart", string);
        }
        contentValues.put("fromScene", "Page_Home");
        if (aVar.d()) {
            contentValues.put("detailBuy", string);
        }
        if (aVar.h()) {
            contentValues.put("detailWangwang", string);
        }
        if (aVar.n()) {
            contentValues.put("detailShare", string);
        }
        if (aVar.i()) {
            contentValues.put("detailFav", string);
        }
        if (aVar.o()) {
            contentValues.put("detailShop", string);
        }
        if (aVar.g()) {
            contentValues.put("detailCoupon", string);
        }
        if (aVar.m()) {
            if (aVar.p() > 0) {
                jSONObject.put("stayTime", aVar.p());
                String string2 = jSONObject.toString();
                i.e(string2, "clickObject.toString()");
                contentValues.put("detailSKU", string2);
            } else {
                contentValues.put("detailSKU", string);
            }
        }
        if (aVar.f()) {
            contentValues.put("detailComment", string);
        }
        if (aVar.c()) {
            contentValues.put("detailPic", string);
        }
        if (aVar.l() != r14) {
            contentValues.put("detailRecommendDuration", Long.valueOf(aVar.l()));
        }
        if (aVar.j() != r14) {
            contentValues.put("detailProductDuration", Long.valueOf(aVar.j()));
        }
        if (aVar.t() != null) {
            contentValues.put("sellerId", aVar.t());
        }
        if (aVar.a() != null) {
            contentValues.put("categoryId", aVar.a());
        }
        if (aVar.k()) {
            contentValues.put("detailWDJ", string);
        }
        contentValues.put("stayDuration", Long.valueOf(aVar.v()));
        contentValues.put(INoCaptchaComponent.sessionId, String.valueOf(aVar.u()));
        try {
            if (z) {
                bVarA.insertOrUpdateBXDB("dc_userBehavior_ipv", true, contentValues, "createTime=" + aVar.b(), null, Conflict.NOTHING);
                detailIPVVIewModel.O0(true);
            } else if (bVarA.insertOrUpdateBXDB("dc_userBehavior_ipv", false, contentValues, null, null, Conflict.NOTHING) < 0) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-334035815")) {
                    iSurgeon2.surgeon$dispatch("-334035815", new Object[]{bVar});
                } else {
                    ke.i.t("WalleDB", "Walle_Insert_DB_Error", (Map) null);
                }
                detailIPVVIewModel.O0(false);
            } else {
                detailIPVVIewModel.O0(true);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void b(@NotNull final com.aliexpress.component.searchframework.rcmd.database.a aVar, final boolean z, @NotNull final DetailIPVVIewModel detailIPVVIewModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1466668734")) {
            iSurgeon.surgeon$dispatch("-1466668734", new Object[]{this, aVar, Boolean.valueOf(z), detailIPVVIewModel});
            return;
        }
        i.f(aVar, "detailDTO");
        Runnable runnable = new Runnable() { // from class: ce0.a
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                b.a(aVar, z, detailIPVVIewModel, this);
            }
        };
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-626556019")) {
            iSurgeon2.surgeon$dispatch("-626556019", new Object[]{this, runnable});
        } else {
            this.a.post(runnable);
        }
    }
}
