package com.aliexpress.android.aeaicart.service;

import android.os.Bundle;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.CouponPriceDialog;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kb0.a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/android/aeaicart/service/AEWVCartCouponPrice;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", "priceExplanationPop", "Lkotlin/l;", "openCouponPriceDialog", "(Lcom/alibaba/fastjson/JSONObject;)V", InitSecurityBridge.BLANK_STRING, "action", "params", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", InitSecurityBridge.BLANK_STRING, "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AEWVCartCouponPrice extends WVApiPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private final void openCouponPriceDialog(JSONObject priceExplanationPop) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2145931032")) {
            iSurgeon.surgeon$dispatch("2145931032", new Object[]{this, priceExplanationPop});
            return;
        }
        if (priceExplanationPop == null) {
            return;
        }
        AppCompatActivity appCompatActivityF = a.c().f();
        AppCompatActivity appCompatActivity = appCompatActivityF instanceof AppCompatActivity ? appCompatActivityF : null;
        FragmentManager supportFragmentManager = appCompatActivity != null ? appCompatActivity.getSupportFragmentManager() : null;
        if (supportFragmentManager != null) {
            CouponPriceDialog couponPriceDialog = new CouponPriceDialog();
            Bundle bundle = new Bundle();
            bundle.putString("priceExplanationPop", priceExplanationPop.toJSONString());
            couponPriceDialog.setArguments(bundle);
            couponPriceDialog.show(supportFragmentManager, "CouponPriceDialog" + priceExplanationPop.hashCode());
        }
    }

    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "653044473")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("653044473", new Object[]{this, action, params, callback})).booleanValue();
        }
        if (!"openDialog".equals(action)) {
            return false;
        }
        try {
            obj = Result.constructor-impl(JSON.parseObject(params));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        openCouponPriceDialog(jSONObject != null ? jSONObject.getJSONObject("priceExplanationPop") : null);
        if (callback != null) {
            callback.success();
        }
        return true;
    }
}
