package com.aliexpress.android.aeaicart.usecase.combineorder;

import androidx.credentials.d1;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.aeaicart.types.combineorder.CombineOrderInfo;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import iu.c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.ranges.h;
import kv1.a;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CombineOrderUseCase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final CombineOrderUseCase a = new CombineOrderUseCase();

    public static final CombineOrderInfo a(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1061615384")) {
            return (CombineOrderInfo) iSurgeon.surgeon$dispatch("-1061615384", new Object[]{a, jSONObject});
        }
        CombineOrderInfo combineOrderInfo = new CombineOrderInfo();
        combineOrderInfo.activityId = jSONObject.getString("activityId");
        combineOrderInfo.toolCode = jSONObject.getString("toolCode");
        combineOrderInfo.text = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
        combineOrderInfo.actionText = jSONObject.getString("actionText");
        combineOrderInfo.actionUrl = jSONObject.getString("actionUrl");
        combineOrderInfo.reqTrigger = jSONObject.getString("reqTrigger");
        JSONObject jSONObject2 = jSONObject.getJSONObject("countDown");
        if (jSONObject2 != null) {
            CombineOrderInfo.CountDown countDown = new CombineOrderInfo.CountDown();
            countDown.status = jSONObject2.getString(INoCaptchaComponent.status);
            countDown.endTimeMix = jSONObject2.getLong("endTimeMix");
            countDown.noticeText = jSONObject2.getString("noticeText");
            combineOrderInfo.countDown = countDown;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("progressInfo");
        if (jSONObject3 != null) {
            CombineOrderInfo.ProgressInfo progressInfo = new CombineOrderInfo.ProgressInfo();
            progressInfo.progress = jSONObject3.getString("progress");
            progressInfo.startColor = jSONObject3.getString("startColor");
            progressInfo.endColor = jSONObject3.getString("endColor");
            progressInfo.points = jSONObject3.getString("points");
            combineOrderInfo.progressInfo = progressInfo;
        }
        combineOrderInfo.progressRing = jSONObject.get("progressRing");
        return combineOrderInfo;
    }

    @JvmStatic
    public static final float b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2037712140")) {
            return ((Float) iSurgeon.surgeon$dispatch("2037712140", new Object[]{str})).floatValue();
        }
        float f = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        if (str == null || str.length() == 0) {
            return CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
        }
        try {
            f = Float.parseFloat(str);
        } catch (Exception unused) {
        }
        return h.a(f, 100.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.aliexpress.android.aeaicart.usecase.combineorder.CombineOrderUseCase$queryCombineOrder$1] */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.aliexpress.android.aeaicart.usecase.combineorder.CombineOrderUseCase$queryCombineOrder$2] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @JvmStatic
    public static final void c(@NotNull String str, @Nullable String str2, @NotNull final p<? super CombineOrderInfo, ? super String, l> pVar, @Nullable final a<l> aVar) {
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1317730333")) {
            iSurgeon.surgeon$dispatch("-1317730333", new Object[]{str, str2, pVar, aVar});
            return;
        }
        i.f(str, "bizScene");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-761213233")) {
            map = (Map) iSurgeon2.surgeon$dispatch("-761213233", new Object[]{a, str, str2});
        } else {
            LinkedHashMap linkedHashMapC = d1.c("shopcartFrom", "mobile_app_android2");
            String strG = e.q().g();
            if (strG == null) {
                strG = InitSecurityBridge.BLANK_STRING;
            }
            linkedHashMapC.put("shipToCountry", strG);
            linkedHashMapC.put("progressScenario", str);
            if (str2 != null && str2.length() != 0) {
                linkedHashMapC.put("promotionIds", str2);
            }
            map = linkedHashMapC;
        }
        c.a.i(map, new p<JSONObject, Map<String, ? extends Object>, l>() { // from class: com.aliexpress.android.aeaicart.usecase.combineorder.CombineOrderUseCase$queryCombineOrder$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((JSONObject) obj, (Map<String, ? extends Object>) obj2);
                return l.a;
            }

            public final void invoke(@NotNull JSONObject jSONObject, @NotNull Map<String, ? extends Object> map2) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1873928083")) {
                    iSurgeon3.surgeon$dispatch("-1873928083", new Object[]{this, jSONObject, map2});
                    return;
                }
                i.f(jSONObject, "result");
                i.f(map2, "<anonymous parameter 1>");
                try {
                    CombineOrderInfo combineOrderInfoA = CombineOrderUseCase.a(jSONObject);
                    pVar.invoke(combineOrderInfoA, combineOrderInfoA.reqTrigger);
                } catch (Exception unused) {
                    a<l> aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.invoke();
                    }
                }
            }
        }, new kv1.l<Exception, l>() { // from class: com.aliexpress.android.aeaicart.usecase.combineorder.CombineOrderUseCase$queryCombineOrder$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Exception) obj);
                return l.a;
            }

            public final void invoke(@NotNull Exception exc) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1949594543")) {
                    iSurgeon3.surgeon$dispatch("1949594543", new Object[]{this, exc});
                    return;
                }
                i.f(exc, "it");
                a<l> aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.invoke();
                }
            }
        });
    }
}
