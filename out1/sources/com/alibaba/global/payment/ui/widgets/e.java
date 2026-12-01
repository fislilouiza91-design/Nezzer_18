package com.alibaba.global.payment.ui.widgets;

import android.view.KeyEvent;
import androidx.p001activity.result.ActivityResult;
import com.alibaba.fastjson.JSON;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class e implements CardCvvLayout.e, androidx.p001activity.result.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f12333a;

    public /* synthetic */ e(KeyEvent.Callback callback) {
        this.f12333a = callback;
    }

    @Override // com.alibaba.global.payment.ui.widgets.CardCvvLayout.e
    public void a(String str) {
        AddCardView.b((AddCardView) this.f12333a, str);
    }

    @Override // androidx.p001activity.result.a
    public void c(Object obj) {
        ActivityResult activityResult = (ActivityResult) obj;
        String str = SkyShellActivity.OBJECT_TAG;
        SkyShellActivity skyShellActivity = this.f12333a;
        try {
            if (skyShellActivity.y == null) {
                return;
            }
            String strC = com.google.android.gms.auth.api.identity.a.a(skyShellActivity).c(activityResult.getData());
            HashMap map = new HashMap();
            map.put("phoneNumber", strC);
            com.aliexpress.sky.user.util.c0.f("AutoGetPhoneNumberSuccess", map);
            String[] strArrA = com.aliexpress.sky.user.manager.b0.e().a(strC);
            if (strArrA == null) {
                HashMap map2 = new HashMap();
                map.put("bizCode", "AutoGetPhoneNumber");
                map.put("sceneCode", "apartPhoneNumber");
                map.put("message", "AutoGetPhoneNumberAreaCodeNoMatched");
                aj1.j.d("AutoGetPhoneNumber", "AEUGBizParamsErrorEvent", map2);
                AEApp aEApp = com.aidc.immortal.a.f6247a;
                ToastUtil.b(aEApp, 0, aEApp.getString(2131891104));
                return;
            }
            String str2 = strArrA[0];
            String str3 = strArrA[1];
            String str4 = strArrA[2];
            HashMap map3 = new HashMap();
            map3.put("countryCode", str2);
            map3.put("phonePrefixCode", str3);
            map3.put("phoneNumberCleaned", str4);
            HashMap map4 = new HashMap();
            map4.put("bizCode", "AutoGetPhoneNumber");
            map4.put("sceneCode", "apartPhoneNumber");
            map4.put("params", JSON.toJSONString(map3));
            aj1.j.d("AutoGetPhoneNumber", "AEUGBizTriggerEvent", map4);
            skyShellActivity.y.a(str2, str3, str4);
        } catch (Exception e10) {
            aj1.j.d("AutoGetPhoneNumber", "AEUGBizParamsErrorEvent", android.taobao.windvane.jsbridge.c.a("bizCode", "AutoGetPhoneNumber", "sceneCode", "getPhoneNumberResult"));
            dm.j.a("AutoGetPhoneNumberFailed", e10);
        }
    }
}
