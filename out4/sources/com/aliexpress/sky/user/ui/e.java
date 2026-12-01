package com.aliexpress.sky.user.ui;

import android.os.Handler;
import android.util.Base64;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PasskeyRegisterRequestBean;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.app.BaseActivity;
import com.aliexpress.sky.user.util.c0;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.LinkedHashMap;
import kotlin.text.w;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements m61.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyCreatePasskeyActivity a;

    public e(SkyCreatePasskeyActivity skyCreatePasskeyActivity) {
        this.a = skyCreatePasskeyActivity;
    }

    public static void c(SkyCreatePasskeyActivity skyCreatePasskeyActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-75928273")) {
            iSurgeon.surgeon$dispatch("-75928273", new Object[]{skyCreatePasskeyActivity});
        } else {
            if (skyCreatePasskeyActivity.isFinishing() || skyCreatePasskeyActivity.isDestroyed()) {
                return;
            }
            skyCreatePasskeyActivity.finish();
        }
    }

    @Override // m61.e
    public final void a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-921432513")) {
            iSurgeon.surgeon$dispatch("-921432513", new Object[]{this, str});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        BaseActivity baseActivity = this.a;
        linkedHashMap.put("page", baseActivity.getPage());
        linkedHashMap.put("errorCode", "10004");
        linkedHashMap.put("errorMsg", String.valueOf(str));
        c0.o(baseActivity.getPage(), "CreatePasskey_Failed", linkedHashMap);
        if (baseActivity.isFinishing() || baseActivity.isDestroyed()) {
            return;
        }
        baseActivity.y();
    }

    @Override // m61.e
    public final void b(@Nullable androidx.credentials.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1581479839")) {
            iSurgeon.surgeon$dispatch("1581479839", new Object[]{this, cVar});
            return;
        }
        BaseActivity baseActivity = this.a;
        if (baseActivity.isFinishing() || baseActivity.isDestroyed()) {
            return;
        }
        if (!ql.a.e().l()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("page", baseActivity.getPage());
            linkedHashMap.put("errorCode", "10000");
            linkedHashMap.put("errorMsg", "CreatePasskey_Failed_NoLoginStatus");
            c0.o(baseActivity.getPage(), "CreatePasskey_Failed", linkedHashMap);
            AEApp aEApp = com.aidc.immortal.a.a;
            ToastUtil.b(aEApp, 0, aEApp.getString(2131886172));
            Handler sMainHandler = baseActivity.getSMainHandler();
            if (sMainHandler != null) {
                sMainHandler.postDelayed(new com.aliexpress.android.order.ui.b(baseActivity, 2), 2000L);
                return;
            }
            return;
        }
        if (cVar != null) {
            baseActivity.setMPasskeyCreateNativeResponse(cVar);
            String string = cVar.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON");
            if (string != null && !w.E(string)) {
                try {
                    JSONObject object = JSON.parseObject(string);
                    String string2 = object.getString(ProtocolConst.KEY_ID);
                    byte[] bArrDecode = Base64.decode(object.getJSONObject("response").getString("clientDataJSON"), 0);
                    kotlin.jvm.internal.i.e(bArrDecode, "decode(resultJsonObject.…taJSON\"), Base64.DEFAULT)");
                    String str = new String(bArrDecode, kotlin.text.d.b);
                    String string3 = object.getJSONObject("response").getString("attestationObject");
                    if (!w.E(str) && string3 != null && !w.E(string3)) {
                        LoginInfo loginInfo = baseActivity.getLoginInfo();
                        String strValueOf = String.valueOf(loginInfo != null ? Long.valueOf(loginInfo.memberSeq) : null);
                        ReloginConfig reloginConfig = baseActivity.getReloginConfig();
                        baseActivity.setMPasskeyRegisterRequestBean(new PasskeyRegisterRequestBean(strValueOf, reloginConfig != null ? reloginConfig.accountName : null, string2, str, string3));
                        SkyCreatePasskeyActivity.access$registerPasskey(baseActivity);
                    }
                    AEApp aEApp2 = com.aidc.immortal.a.a;
                    ToastUtil.b(aEApp2, 0, aEApp2.getString(2131886171));
                    c0.o(baseActivity.getPage(), "SettingPasskey_Failed", null);
                    baseActivity.y();
                    return;
                } catch (Exception e) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("page", baseActivity.getPage());
                    linkedHashMap2.put("errorCode", "10002");
                    linkedHashMap2.put("errorMsg", String.valueOf(e.getMessage()));
                    c0.o(baseActivity.getPage(), "CreatePasskey_Failed", linkedHashMap2);
                    AEApp aEApp3 = com.aidc.immortal.a.a;
                    ToastUtil.b(aEApp3, 0, aEApp3.getString(2131886171));
                }
            }
        } else {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("page", baseActivity.getPage());
            linkedHashMap3.put("errorCode", "10003");
            linkedHashMap3.put("errorMsg", "CreatePasskey_Failed_NoLoginStatus");
            c0.o(baseActivity.getPage(), "CreatePasskey_Failed", linkedHashMap3);
            AEApp aEApp4 = com.aidc.immortal.a.a;
            ToastUtil.b(aEApp4, 0, aEApp4.getString(2131886171));
        }
        baseActivity.y();
    }
}
