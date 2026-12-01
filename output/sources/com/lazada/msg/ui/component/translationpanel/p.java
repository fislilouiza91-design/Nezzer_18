package com.lazada.msg.ui.component.translationpanel;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.message.kit.constant.NetworkConstants;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public interface a {
        void onError();

        void onSuccess();
    }

    public static void a(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-99977558")) {
            iSurgeon.surgeon$dispatch("-99977558", new Object[]{MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, null, null, aVar});
            return;
        }
        if (km1.a.b().e()) {
            aVar.onSuccess();
            return;
        }
        HashMap map = new HashMap();
        String str = (String) androidx.appcompat.graphics.drawable.a.b("translation_update_setting");
        if (TextUtils.isEmpty(str)) {
            str = "mtop.im.use.app.seller.mtopImSettingService.updateTransSetting";
        }
        map.put("apiName", str);
        map.put("apiVersion", "1.0");
        Boolean bool = Boolean.TRUE;
        map.put(NetworkConstants.RequestDataKey.NEED_ECODE_KEY, bool);
        map.put(NetworkConstants.RequestDataKey.NEED_SESSION_KEY, bool);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("translationOn", (Object) MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        jSONObject.put("translationAgreement", (Object) MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        jSONObject.put("translateSourceLanguage", (Object) null);
        jSONObject.put("translateTargetLanguage", (Object) null);
        jSONObject.put(CommonConstant.KEY_ACCESS_TOKEN, (Object) com.lazada.msg.ui.util.e.d());
        jSONObject.put("accessKey", (Object) com.lazada.msg.ui.util.e.e());
        map.put("requestData", jSONObject.toJSONString());
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(map, new o(aVar));
    }
}
