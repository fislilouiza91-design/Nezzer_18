package com.aliexpress.android.moduleaisku.util;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.l2;
import com.aliexpress.module.shopcart.service.pojo.AddToShopcartResult;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    public final void a(@Nullable FragmentActivity fragmentActivity, @NotNull AddToShopcartResult addToShopcartResult, @Nullable String str, boolean z, @Nullable String str2, @Nullable JSONObject jSONObject, @Nullable l2 l2Var) {
        Object obj;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-822780364")) {
            iSurgeon.surgeon$dispatch("-822780364", new Object[]{this, fragmentActivity, addToShopcartResult, str, Boolean.valueOf(z), str2, jSONObject, Boolean.TRUE, l2Var});
            return;
        }
        kotlin.jvm.internal.i.f(addToShopcartResult, "addProductToShopcartResult");
        if (fragmentActivity == null || fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return;
        }
        if (!TextUtils.equals(str, "mergeorder")) {
            l2Var.a();
        }
        try {
            if (TextUtils.equals(str, "mergeorder")) {
                String str3 = addToShopcartResult.shopcartId;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-457286026")) {
                    iSurgeon2.surgeon$dispatch("-457286026", new Object[]{a, str3});
                } else {
                    EventCenter.b().d(EventBean.build(EventType.build("ShopCartEvent", 102), str3));
                }
            }
            t tVar = t.a;
            String string = null;
            if (tVar.d(jSONObject)) {
                if (jSONObject != null && (jSONObject2 = jSONObject.getJSONObject("itemInfo")) != null) {
                    string = jSONObject2.getString("itemId");
                }
                EventCenter.b().d(EventBean.build(EventType.build("updateSKUFromCollectCard" + string, 2199)));
            } else {
                if (tVar.a(jSONObject != null ? jSONObject.getString("bottomBarType") : null)) {
                    if (jSONObject != null) {
                        string = jSONObject2.getString("itemId");
                    }
                    EventCenter.b().d(EventBean.build(EventType.build("updateSKUFromCollectCard" + string, 2199)));
                }
            }
            yg0.a.a(fragmentActivity, "ADD_SHOPCART_SUCCESS");
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.toString();
        }
    }
}
