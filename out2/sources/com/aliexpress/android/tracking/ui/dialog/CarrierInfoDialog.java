package com.aliexpress.android.tracking.ui.dialog;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CarrierInfoDialog extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.tracking.ui.dialog.c
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-98985212")) {
            iSurgeon.surgeon$dispatch("-98985212", new Object[]{this});
            return;
        }
        i().removeAllViews();
        try {
            s(j());
            r(j());
            t(j());
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void r(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "989719895")) {
            iSurgeon.surgeon$dispatch("989719895", new Object[]{this, jSONObject});
            return;
        }
        CarrierInfoDialogItemView carrierInfoDialogItemView = new CarrierInfoDialogItemView(h(), null, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArrayN = n(jSONObject, "cpEmailList");
            if (jSONArrayN != null) {
                int size = jSONArrayN.size();
                for (int i = 0; i < size; i++) {
                    CarrierInfoDialogItemView.a aVar = new CarrierInfoDialogItemView.a();
                    Object obj = jSONArrayN.get(i);
                    aVar.f(obj != null ? obj.toString() : null);
                    arrayList.add(aVar);
                }
            }
            if (arrayList.size() > 0) {
                carrierInfoDialogItemView.setData(o(jSONObject, "emailIcon"), arrayList, false);
                i().addView(carrierInfoDialogItemView);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.aliexpress.android.tracking.ui.dialog.CarrierInfoDialog$addTelInfo$btnAction$1] */
    public final void s(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1073462419")) {
            iSurgeon.surgeon$dispatch("-1073462419", new Object[]{this, jSONObject});
            return;
        }
        CarrierInfoDialogItemView carrierInfoDialogItemView = new CarrierInfoDialogItemView(h(), null, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        try {
            String strO = o(jSONObject, "copyDesc");
            final String strO2 = o(jSONObject, "copySuccessDesc");
            ?? r6 = new kv1.l<String, l>() { // from class: com.aliexpress.android.tracking.ui.dialog.CarrierInfoDialog$addTelInfo$btnAction$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return l.a;
                }

                public final void invoke(@Nullable String str) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "781300008")) {
                        iSurgeon2.surgeon$dispatch("781300008", new Object[]{this, str});
                    } else {
                        this.this$0.f(str, strO2);
                    }
                }
            };
            JSONArray jSONArrayN = n(jSONObject, "cpContactPhoneList");
            if (jSONArrayN != null) {
                int size = jSONArrayN.size();
                for (int i = 0; i < size; i++) {
                    CarrierInfoDialogItemView.a aVar = new CarrierInfoDialogItemView.a();
                    Object obj = jSONArrayN.get(i);
                    aVar.f(obj != null ? obj.toString() : null);
                    aVar.d(strO);
                    aVar.e(r6);
                    arrayList.add(aVar);
                }
            }
            if (arrayList.size() > 0) {
                carrierInfoDialogItemView.setData(o(jSONObject, "phoneIcon"), arrayList, true);
                i().addView(carrierInfoDialogItemView);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void t(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-242818650")) {
            iSurgeon.surgeon$dispatch("-242818650", new Object[]{this, jSONObject});
            return;
        }
        CarrierInfoDialogItemView carrierInfoDialogItemView = new CarrierInfoDialogItemView(h(), null, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        CarrierInfoDialogItemView.a aVar = new CarrierInfoDialogItemView.a();
        try {
            aVar.f(o(jSONObject, "cpWebSiteUrl"));
            arrayList.add(aVar);
            if (arrayList.size() > 0) {
                carrierInfoDialogItemView.setData(o(jSONObject, "websiteIcon"), arrayList, false);
                i().addView(carrierInfoDialogItemView);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
