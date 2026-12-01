package com.aliexpress.android.aeaicart.usecase;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventMode;
import com.aliexpress.android.aeaicart.types.manage.CapacityLimitDialogData;
import com.aliexpress.android.aeaicart.ui.dialog.DXCartOutOfLimitDialogFragment;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.LinkedHashMap;
import kotlin.Result;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CapacityLimitDialogUseCase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(LinkedHashMap linkedHashMap, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1713251476")) {
            iSurgeon.surgeon$dispatch("1713251476", new Object[]{linkedHashMap, view});
        } else {
            wu.d.a.i("capacityExceeded_Close", "Page_Cart", "a1z65.cart.Page_Cart_capacityExceeded_Close", linkedHashMap);
        }
    }

    public final void b(JSONObject jSONObject) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-937167422")) {
            iSurgeon.surgeon$dispatch("-937167422", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject != null) {
            try {
                string = jSONObject.getString("operationType");
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        } else {
            string = null;
        }
        xm.a aVar = new xm.a();
        aVar.a = "AEDefaultCartDataDidUpdate";
        JSONObject jSONObject2 = new JSONObject();
        Boolean bool = Boolean.FALSE;
        jSONObject2.put("result", bool);
        if (string != null && kotlin.text.t.t(string, "ISLAND_ASYNC_ADD", false)) {
            jSONObject2.put("trigger", "ADD");
        }
        aVar.b = jSONObject2;
        vm.e.a().e(aVar, EventMode.BROADCAST);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("result", bool);
        if (string != null && kotlin.text.t.t(string, "ISLAND_ASYNC_ADD", false)) {
            linkedHashMap.put("trigger", "ADD");
        }
        ju.a.a.a(linkedHashMap, "AEDefaultCartDataDidUpdate");
        Result.constructor-impl(kotlin.l.a);
    }

    @Nullable
    public final CapacityLimitDialogData c(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2066787507")) {
            return (CapacityLimitDialogData) iSurgeon.surgeon$dispatch("-2066787507", new Object[]{this, jSONObject});
        }
        if (jSONObject != null) {
            try {
                jSONObject2 = jSONObject.getJSONObject("cartAddFailedOperationResp");
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            jSONObject2 = null;
        }
        if (jSONObject2 == null) {
            return null;
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("commentaryPopupDTO");
        CapacityLimitDialogData capacityLimitDialogData = new CapacityLimitDialogData();
        capacityLimitDialogData.title = jSONObject3 != null ? jSONObject3.getString("title") : null;
        capacityLimitDialogData.contentText = jSONObject3 != null ? jSONObject3.getString("contentText") : null;
        capacityLimitDialogData.buttonText = jSONObject3 != null ? jSONObject3.getString("buttonText") : null;
        capacityLimitDialogData.buttonColor = jSONObject3 != null ? jSONObject3.getString("buttonColor") : null;
        capacityLimitDialogData.actionUrl = jSONObject3 != null ? jSONObject3.getString("actionUrl") : null;
        capacityLimitDialogData.commentaryPopupDTO = jSONObject3;
        capacityLimitDialogData.reasonType = jSONObject2.getString("reasonType");
        JSONObject jSONObject4 = jSONObject2.getJSONObject("dxTemplateDTO");
        if (jSONObject4 != null) {
            capacityLimitDialogData.dxTemplateUrl = jSONObject4.getString("templateUrl");
            capacityLimitDialogData.dxTemplateVersion = jSONObject4.getLongValue("templateVersion");
            capacityLimitDialogData.dxTemplateName = jSONObject4.getString("templateName");
            capacityLimitDialogData.dxTemplateType = jSONObject4.getString("templateType");
        }
        obj = Result.constructor-impl(capacityLimitDialogData);
        return (CapacityLimitDialogData) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final void d(@Nullable final JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable CapacityLimitDialogData capacityLimitDialogData, @Nullable final b61.b bVar) {
        FragmentManager supportFragmentManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1976818293")) {
            iSurgeon.surgeon$dispatch("-1976818293", new Object[]{this, jSONObject, jSONObject2, capacityLimitDialogData, bVar});
            return;
        }
        if (capacityLimitDialogData.isShowErrorDialogV2()) {
            AppCompatActivity appCompatActivityF = kb0.a.c().f();
            AppCompatActivity appCompatActivity = appCompatActivityF instanceof AppCompatActivity ? appCompatActivityF : null;
            if (appCompatActivity == null || (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) == null) {
                return;
            }
            final DXCartOutOfLimitDialogFragment dXCartOutOfLimitDialogFragmentA = DXCartOutOfLimitDialogFragment.q.a(capacityLimitDialogData.commentaryPopupDTO, capacityLimitDialogData.dxTemplateUrl, capacityLimitDialogData.dxTemplateVersion, capacityLimitDialogData.dxTemplateName);
            dXCartOutOfLimitDialogFragmentA.J2(jSONObject2);
            dXCartOutOfLimitDialogFragmentA.K2(bVar);
            dXCartOutOfLimitDialogFragmentA.M2(jSONObject);
            dXCartOutOfLimitDialogFragmentA.L2(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CapacityLimitDialogUseCase$showErrorDialog$1$dialog$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m129invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m129invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1790574139")) {
                        iSurgeon2.surgeon$dispatch("1790574139", new Object[]{this});
                        return;
                    }
                    if (dXCartOutOfLimitDialogFragmentA.I2()) {
                        return;
                    }
                    BusinessResult businessResult = new BusinessResult(1);
                    businessResult.mResultCode = 1;
                    String strH2 = dXCartOutOfLimitDialogFragmentA.H2();
                    AeResultException aeResultException = null;
                    if (strH2 != null && (!kotlin.text.w.E(strH2))) {
                        aeResultException = new AeResultException(dXCartOutOfLimitDialogFragmentA.H2(), null, null);
                    }
                    businessResult.setData(aeResultException);
                    b61.b bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.onBusinessResult(businessResult);
                    }
                    this.b(jSONObject);
                }
            });
            dXCartOutOfLimitDialogFragmentA.show(supportFragmentManager, "DXCartOutOfLimitDialogFragment");
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-43782462")) {
            iSurgeon2.surgeon$dispatch("-43782462", new Object[]{this, capacityLimitDialogData});
        } else {
            try {
                Activity activityF = kb0.a.c().f();
                if (activityF != null && !activityF.isDestroyed() && !activityF.isFinishing()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("operationType", "GO_TO_CART");
                    wu.d.a.g("Page_Cart", "Page_Cart_capacityExceeded", "a1z65.cart.Page_Cart_capacityExceeded", linkedHashMap);
                    ou.f fVarK = ou.f.k(new ou.f(activityF).o(capacityLimitDialogData.title), capacityLimitDialogData.contentText);
                    ou.f fVarI = fVarK.i(true);
                    String string = capacityLimitDialogData.buttonText;
                    if (string == null) {
                        string = activityF.getString(2131888178);
                    }
                    fVarI.l(kotlin.collections.q.b(new ou.f.a(string, capacityLimitDialogData.buttonColor, 4)), new d(linkedHashMap, capacityLimitDialogData, activityF, fVarK)).j(new com.alibaba.global.payment.ui.viewholder2.j(linkedHashMap, 2)).p();
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        BusinessResult businessResult = new BusinessResult(1);
        businessResult.mResultCode = 1;
        businessResult.setData(new AeResultException("ADD-CART-ERROR-BUSINESS-ERROR", null, null));
        if (bVar != null) {
            bVar.onBusinessResult(businessResult);
        }
        b(jSONObject);
    }
}
