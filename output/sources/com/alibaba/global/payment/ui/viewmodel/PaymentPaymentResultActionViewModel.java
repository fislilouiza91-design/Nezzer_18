package com.alibaba.global.payment.ui.viewmodel;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.p004lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.framework.common.ContainerUtils;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.net.URLEncoder;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PaymentPaymentResultActionViewModel extends hk.n implements com.alibaba.global.payment.sdk.viewmodel.x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c0 f13815g = new c0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.p004lifecycle.e0<com.alibaba.arch.lifecycle.b<com.alibaba.global.payment.sdk.viewmodel.y<hk.a>>> f13816f;

    /* JADX INFO: renamed from: com.alibaba.global.payment.ui.viewmodel.PaymentPaymentResultActionViewModel$1, reason: invalid class name */
    public class AnonymousClass1 extends TypeReference<Map<String, String>> {
    }

    /* JADX INFO: renamed from: com.alibaba.global.payment.ui.viewmodel.PaymentPaymentResultActionViewModel$2, reason: invalid class name */
    public class AnonymousClass2 extends TypeReference<Map<String, String>> {
    }

    public enum RedirectType {
        GET("GET"),
        POST("POST");

        private String value;

        RedirectType(String str) {
            this.value = str;
        }

        public static RedirectType parse(String str) {
            RedirectType redirectType = POST;
            return TextUtils.equals(redirectType.value, str) ? redirectType : GET;
        }
    }

    public final String d1() {
        Map map;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1173217940")) {
            return (String) iSurgeon.surgeon$dispatch("1173217940", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        JSONObject jSONObject = InstrumentAPI.support(iSurgeon2, "1126696687") ? (JSONObject) iSurgeon2.surgeon$dispatch("1126696687", new Object[]{this}) : a1().containsKey("redirectParams") ? a1().getJSONObject("redirectParams") : null;
        StringBuilder sb2 = new StringBuilder();
        if (jSONObject != null && (map = (Map) JSON.parseObject(jSONObject.toJSONString(), new AnonymousClass2(), new Feature[0])) != null) {
            int size = map.size();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String strEncode = (String) entry.getValue();
                try {
                    strEncode = URLEncoder.encode(strEncode, "UTF-8");
                } catch (Exception unused) {
                }
                sb2.append(str);
                sb2.append("=");
                sb2.append(strEncode);
                if (i12 < size - 1) {
                    sb2.append(ContainerUtils.FIELD_DELIMITER);
                }
                i12++;
            }
        }
        return sb2.toString();
    }

    public final String e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "149276914")) {
            return (String) iSurgeon.surgeon$dispatch("149276914", new Object[]{this});
        }
        if (a1().containsKey("actionCode")) {
            return a1().getString("actionCode");
        }
        return null;
    }

    public final String f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2057381257")) {
            return (String) iSurgeon.surgeon$dispatch("-2057381257", new Object[]{this});
        }
        if (a1().containsKey("channelCode")) {
            return a1().getString("channelCode");
        }
        return null;
    }

    public final Long g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-39106292")) {
            return (Long) iSurgeon.surgeon$dispatch("-39106292", new Object[]{this});
        }
        if (a1().containsKey("delayTime")) {
            return a1().getLong("delayTime");
        }
        return null;
    }

    public final String h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386422483")) {
            return (String) iSurgeon.surgeon$dispatch("-1386422483", new Object[]{this});
        }
        if (a1().containsKey("pmntId")) {
            return a1().getString("pmntId");
        }
        return null;
    }

    public final boolean i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "245753844")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("245753844", new Object[]{this})).booleanValue();
        }
        return a1().containsKey("redirectOutside") && a1().getString("redirectOutside") != null && a1().getString("redirectOutside").equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    public final Map<String, String> j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038189548")) {
            return (Map) iSurgeon.surgeon$dispatch("-2038189548", new Object[]{this});
        }
        if (a1().getString("redirectParams") == null) {
            return null;
        }
        try {
            return (Map) JSON.parseObject(a1().getString("redirectParams"), new AnonymousClass1(), new Feature[0]);
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public final String m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-978935707")) {
            return (String) iSurgeon.surgeon$dispatch("-978935707", new Object[]{this});
        }
        if (a1().containsKey("redirectType")) {
            return a1().getString("redirectType");
        }
        return null;
    }

    public final String n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "724196698")) {
            return (String) iSurgeon.surgeon$dispatch("724196698", new Object[]{this});
        }
        if (a1().containsKey("redirectUrl")) {
            return a1().getString("redirectUrl");
        }
        return null;
    }

    public final String o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202328295")) {
            return (String) iSurgeon.surgeon$dispatch("-202328295", new Object[]{this});
        }
        if (a1().containsKey("redirectWebType")) {
            return a1().getString("redirectWebType");
        }
        return null;
    }

    public final void p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-929656233")) {
        } else if (a1().containsKey("surveyInfo")) {
            a1().getString("surveyInfo");
        }
    }

    @Nullable
    public final String q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-396322431") ? (String) iSurgeon.surgeon$dispatch("-396322431", new Object[]{this}) : a1().getString("toastContent");
    }

    public final boolean r1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1427747590")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1427747590", new Object[]{this})).booleanValue();
        }
        return a1().containsKey("queryInBackground") && a1().getString("queryInBackground") != null && a1().getString("queryInBackground").equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    public final boolean s1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "873008961")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("873008961", new Object[]{this})).booleanValue();
        }
        if (a1().containsKey("isRiskChallenge")) {
            return a1().getBooleanValue("isRiskChallenge");
        }
        return false;
    }

    public final void t1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1775276574")) {
            iSurgeon.surgeon$dispatch("1775276574", new Object[]{this});
            return;
        }
        com.alibaba.global.payment.sdk.viewmodel.y yVar = new com.alibaba.global.payment.sdk.viewmodel.y();
        yVar.f13330a = this;
        yVar.c(r1());
        this.f13816f.j(new com.alibaba.arch.lifecycle.b<>(yVar));
    }

    public final boolean u1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "616883532") ? ((Boolean) iSurgeon.surgeon$dispatch("616883532", new Object[]{this})).booleanValue() : a1().getBooleanValue("useAppWebView");
    }

    @Override // com.alibaba.global.payment.sdk.viewmodel.x
    @NonNull
    public final LiveData<com.alibaba.arch.lifecycle.b<com.alibaba.global.payment.sdk.viewmodel.y<hk.a>>> w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "442021941") ? (LiveData) iSurgeon.surgeon$dispatch("442021941", new Object[]{this}) : this.f13816f;
    }
}
