package com.aliexpress.android.aesearch.srp.share;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.service.nav.Nav;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @NotNull
    public static final cy.b b = new cy.b();

    /* JADX WARN: Code duplicated, block: B:56:0x0144  */
    /* JADX WARN: Code duplicated, block: B:57:0x0155  */
    /* JADX WARN: Code duplicated, block: B:59:0x016b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0188  */
    /* JADX WARN: Code duplicated, block: B:63:0x0190  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:68:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.aliexpress.android.aesearch.srp.share.f
    public final boolean a(@Nullable FragmentActivity fragmentActivity, @NotNull c cVar) {
        String str;
        char c;
        char c2;
        l lVar;
        ISurgeon iSurgeon;
        Bundle bundle;
        JSONObject jSONObject;
        String string;
        String string2;
        String string3;
        ISurgeon iSurgeon2;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1330739792")) {
            return ((Boolean) iSurgeon3.surgeon$dispatch("1330739792", new Object[]{this, fragmentActivity, cVar})).booleanValue();
        }
        if (fragmentActivity == null) {
            return false;
        }
        JSONObject jSONObjectA = cVar.a();
        JSONObject jSONObject2 = jSONObjectA.getJSONObject("trace");
        String strD = cVar.d();
        boolean z = jSONObjectA.getJSONObject("union") != null;
        JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("pdpParams") : null;
        String string4 = jSONObjectA.getString("skuId");
        cy.b bVar = b;
        String strA = bVar.a(jSONObject3, strD, string4, z);
        JSONObject jSONObject4 = jSONObjectA.getJSONObject("descriptionUtLogMap");
        String string5 = jSONObject4 != null ? jSONObject4.getString("query") : null;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1598759436")) {
            iSurgeon4.surgeon$dispatch("1598759436", new Object[]{this, cVar, jSONObject2, string5});
            str = string5;
            bVar = bVar;
            c = 2;
            c2 = 3;
        } else {
            com.aliexpress.android.aesearch.common.floor.product.d dVarF = cVar.f();
            str = string5;
            try {
                String strE = cVar.e();
                long jG1 = dVarF.g1();
                int iB = cVar.b();
                String strD2 = cVar.d();
                int iC = cVar.c();
                String strValueOf = String.valueOf(dVarF.f1());
                String strZ0 = str == null ? dVarF.Z0() : str;
                c = 2;
                try {
                    c2 = 3;
                    try {
                        String strD3 = bVar.d(dVarF.c1(), cVar.a().getString("isGem"));
                        String strG = tg0.e.q().g();
                        String appLanguage = tg0.i.e().getAppLanguage();
                        if (appLanguage == null) {
                            appLanguage = "en_US";
                        }
                        bVar = bVar;
                        str = str;
                        try {
                            JSONObject jSONObjectB = bVar.b(jSONObject2, strE, jG1, iB, strD2, iC, strValueOf, strZ0, strD3, strG, appLanguage, cVar.a().getJSONObject("descriptionUtLogMap"));
                            UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
                            if (defaultTracker != null) {
                                defaultTracker.updateNextPageUtparam(jSONObjectB.toJSONString());
                                lVar = l.a;
                            } else {
                                lVar = null;
                            }
                            Result.constructor-impl(lVar);
                        } catch (Throwable th) {
                            th = th;
                            Result.constructor-impl(kotlin.g.a(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str = str;
                        bVar = bVar;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c2 = 3;
                    Result.constructor-impl(kotlin.g.a(th));
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "699673603")) {
                        Object[] objArr = new Object[4];
                        objArr[0] = this;
                        objArr[1] = cVar;
                        objArr[c] = jSONObject2;
                        objArr[c2] = str;
                        bundle = (Bundle) iSurgeon.surgeon$dispatch("699673603", objArr);
                    } else {
                        bundle = new Bundle();
                        bundle.putString("source", OrderSearchActivity.CLICK_CONTROL_SPM);
                        bundle.putBoolean("turnOnDetailCache", true);
                        if (str != null) {
                            bundle.putString("queryKeywords", str);
                        }
                        bundle.putString("productId", cVar.d());
                        jSONObject = cVar.a().getJSONObject("image");
                        if (jSONObject != null) {
                            string = jSONObject.getString("imgUrl");
                        } else {
                            string = null;
                        }
                        bundle.putString("productDetail_image_url", string);
                        string2 = cVar.a().getString("spm");
                        if (string2 != null) {
                            bundle.putString("spm", string2);
                        }
                        string3 = jSONObject2 != null ? jSONObject2.getString("detailPage") : null;
                        if (bVar.e(string3)) {
                            bundle.putString("detail.trace.page", string3);
                        }
                    }
                    iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "328431702")) {
                        try {
                            Nav.d(fragmentActivity).C(bundle).z(strA);
                            return true;
                        } catch (Exception unused) {
                            return false;
                        }
                    }
                    Object[] objArr2 = new Object[4];
                    objArr2[0] = this;
                    objArr2[1] = fragmentActivity;
                    objArr2[c] = strA;
                    objArr2[c2] = bundle;
                    return ((Boolean) iSurgeon2.surgeon$dispatch("328431702", objArr2)).booleanValue();
                }
            } catch (Throwable th4) {
                th = th4;
                c = 2;
            }
        }
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "699673603")) {
            Object[] objArr3 = new Object[4];
            objArr3[0] = this;
            objArr3[1] = cVar;
            objArr3[c] = jSONObject2;
            objArr3[c2] = str;
            bundle = (Bundle) iSurgeon.surgeon$dispatch("699673603", objArr3);
        } else {
            bundle = new Bundle();
            bundle.putString("source", OrderSearchActivity.CLICK_CONTROL_SPM);
            bundle.putBoolean("turnOnDetailCache", true);
            if (str != null) {
                bundle.putString("queryKeywords", str);
            }
            bundle.putString("productId", cVar.d());
            jSONObject = cVar.a().getJSONObject("image");
            if (jSONObject != null) {
                string = jSONObject.getString("imgUrl");
            } else {
                string = null;
            }
            bundle.putString("productDetail_image_url", string);
            string2 = cVar.a().getString("spm");
            if (string2 != null) {
                bundle.putString("spm", string2);
            }
            string3 = jSONObject2 != null ? jSONObject2.getString("detailPage") : null;
            if (bVar.e(string3)) {
                bundle.putString("detail.trace.page", string3);
            }
        }
        iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "328431702")) {
            Nav.d(fragmentActivity).C(bundle).z(strA);
            return true;
        }
        Object[] objArr4 = new Object[4];
        objArr4[0] = this;
        objArr4[1] = fragmentActivity;
        objArr4[c] = strA;
        objArr4[c2] = bundle;
        return ((Boolean) iSurgeon2.surgeon$dispatch("328431702", objArr4)).booleanValue();
    }
}
