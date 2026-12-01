package vj;

import android.R;
import android.content.Context;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.payment.sdk.biz.ddc.PaymentWebViewUtils;
import com.alibaba.global.payment.sdk.util.p;
import com.alibaba.global.payment.ui.viewmodel.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import mtopsdk.mtop.domain.MtopResponse;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f16702a = new LinkedHashMap();

    /* JADX WARN: Code duplicated, block: B:44:0x00f8  */
    public static void a(Context context, b bVar, String str, String str2, com.alibaba.global.payment.sdk.request.c cVar) {
        Object obj;
        String string;
        String string2;
        String string3;
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-534409138")) {
            iSurgeon.surgeon$dispatch("-534409138", new Object[]{context, bVar, str, str2, cVar});
            return;
        }
        i.f(context, "$context");
        i.f(bVar, "this$0");
        View viewFindViewById = ((FragmentActivity) context).findViewById(R.id.content);
        boolean z10 = cVar instanceof com.alibaba.global.payment.sdk.request.c.b;
        LinkedHashMap linkedHashMap = bVar.f16702a;
        if (z10 && (viewFindViewById instanceof ViewGroup)) {
            MtopResponse mtopResponse = (MtopResponse) ((com.alibaba.global.payment.sdk.request.c.b) cVar).c();
            ViewGroup viewGroup = (ViewGroup) viewFindViewById;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "184181213")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("184181213", new Object[]{bVar, mtopResponse, viewGroup})).booleanValue();
            } else if (mtopResponse != null) {
                try {
                    JSONObject dataJsonObject = mtopResponse.getDataJsonObject();
                    if (dataJsonObject != null) {
                        JSONObject jSONObject = dataJsonObject.getJSONObject("result");
                        if (i.a(jSONObject != null ? jSONObject.getString("resultCode") : null, "SUCCESS")) {
                            JSONObject jSONObject2 = dataJsonObject.getJSONObject("actionForm");
                            if (jSONObject2 != null && (string = jSONObject2.getString(WVPluginManager.KEY_METHOD)) != null && (string2 = jSONObject2.getString("parameters")) != null && (string3 = jSONObject2.getString("redirectUrl")) != null) {
                                p.e("DDCAuthenticationLoadWebView", null);
                                PaymentWebViewUtils paymentWebViewUtils = PaymentWebViewUtils.f11038a;
                                Context context2 = viewGroup.getContext();
                                i.e(context2, "webViewContainer.context");
                                WebView webViewA = paymentWebViewUtils.a(context2);
                                webViewA.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
                                viewGroup.addView(webViewA);
                                webViewA.setVisibility(4);
                                paymentWebViewUtils.b(webViewA, string, string3, JSON.parseObject(string2));
                                zBooleanValue = true;
                            }
                        } else {
                            p.e("DDCAuthenticationFAIL", null);
                        }
                    }
                    obj = Result.constructor-impl(l.a);
                } catch (Throwable th2) {
                    obj = Result.constructor-impl(g.a(th2));
                }
                if (Result.exceptionOrNull-impl(obj) != null) {
                    p.e("loadDDCWebViewOnFailure", null);
                }
            } else {
                obj = Result.constructor-impl(l.a);
                if (Result.exceptionOrNull-impl(obj) != null) {
                    p.e("loadDDCWebViewOnFailure", null);
                }
            }
            if (zBooleanValue) {
                linkedHashMap.put(str, new c(str2, true));
                return;
            }
        }
        linkedHashMap.remove(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ab, code lost:
    
        if (r9.containsKey(r6) != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(@org.jetbrains.annotations.NotNull final android.content.Context r23, @org.jetbrains.annotations.Nullable com.alibaba.fastjson.JSONObject r24) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vj.b.b(android.content.Context, com.alibaba.fastjson.JSONObject):void");
    }

    public final boolean c(@NotNull o oVar) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-76096656")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-76096656", new Object[]{this, oVar})).booleanValue();
        }
        com.alibaba.fastjson.JSONObject fields = oVar.getData().getFields();
        c cVar = (fields == null || (string = fields.getString("identityValue")) == null) ? null : (c) this.f16702a.get(string);
        if (cVar == null || !cVar.a()) {
            return false;
        }
        oVar.getData().writeFields("authenticationRequestId", cVar.b());
        return true;
    }
}
