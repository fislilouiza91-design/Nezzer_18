package gp1;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.iap.ac.android.rpc.constant.BodyFields;
import com.lazada.msg.ui.quickandautoreply.AutoReplySettingActivity;
import com.lazada.msg.ui.quickandautoreply.beans.AutoReplyInfo;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements gp1.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public AutoReplySettingActivity a;

    /* JADX INFO: renamed from: gp1.a$a, reason: collision with other inner class name */
    public class C0075a implements IResultListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0075a() {
        }

        public final void onResult(int i, Map<String, Object> map) {
            AutoReplyInfo autoReplyInfo;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "734093327")) {
                iSurgeon.surgeon$dispatch("734093327", new Object[]{this, Integer.valueOf(i), map});
                return;
            }
            if (200 != i || map == null || map.isEmpty()) {
                return;
            }
            String str = (String) map.get("responseData");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("result");
                if (jSONObjectOptJSONObject == null || (autoReplyInfo = (AutoReplyInfo) JSON.parseObject(jSONObjectOptJSONObject.toString(), AutoReplyInfo.class)) == null) {
                    return;
                }
                a.this.a.refreshView(autoReplyInfo);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public class b implements IResultListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void onResult(int i, Map<String, Object> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "745409454")) {
                iSurgeon.surgeon$dispatch("745409454", new Object[]{this, Integer.valueOf(i), map});
                return;
            }
            a aVar = a.this;
            if (200 == i) {
                aVar.a.onSaveSuccess();
            } else {
                aVar.a.onSaveFail();
            }
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1742829547")) {
            iSurgeon.surgeon$dispatch("1742829547", new Object[]{this});
            return;
        }
        try {
            String sellerId = ConfigManager.getInstance().getLoginAdapter().getSellerId("");
            if (TextUtils.isEmpty(sellerId)) {
                return;
            }
            HashMap map = new HashMap();
            String str = (String) ConfigManager.getInstance().getEnvParamsProvider().getRemoteApis().get("chatting_auto_reply_get_api_key");
            if (TextUtils.isEmpty(str)) {
                str = "mtop.global.im.app.seller.autoreply.get";
            }
            map.put("apiName", str);
            map.put("apiVersion", "1.0");
            Boolean bool = Boolean.TRUE;
            map.put("needEcode", bool);
            map.put("needSession", bool);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("groupId", 0);
            jSONObject.put("sellerId", sellerId);
            map.put(BodyFields.REQUEST_DATA, jSONObject.toString());
            ConnectionAdapterManager.instance().getConnection(1).asyncRequest(map, new C0075a());
        } catch (Exception unused) {
        }
    }

    public final void b(AutoReplyInfo autoReplyInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1078436587")) {
            iSurgeon.surgeon$dispatch("1078436587", new Object[]{this, autoReplyInfo});
            return;
        }
        try {
            String sellerId = ConfigManager.getInstance().getLoginAdapter().getSellerId("");
            if (TextUtils.isEmpty(sellerId)) {
                return;
            }
            HashMap map = new HashMap();
            String str = (String) ConfigManager.getInstance().getEnvParamsProvider().getRemoteApis().get("chatting_auto_reply_save_api_key");
            if (TextUtils.isEmpty(str)) {
                str = "mtop.global.im.app.seller.autoreply.save";
            }
            map.put("apiName", str);
            map.put("apiVersion", "1.0");
            Boolean bool = Boolean.TRUE;
            map.put("needEcode", bool);
            map.put("needSession", bool);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("groupId", 0);
            jSONObject.put("sellerId", sellerId);
            jSONObject.put("jsonValue", JSON.toJSONString(autoReplyInfo));
            map.put(BodyFields.REQUEST_DATA, jSONObject.toString());
            ConnectionAdapterManager.instance().getConnection(1).asyncRequest(map, new b());
        } catch (Exception unused) {
        }
    }

    public final void c(AutoReplySettingActivity autoReplySettingActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1082787124")) {
            iSurgeon.surgeon$dispatch("1082787124", new Object[]{this, autoReplySettingActivity});
        } else {
            this.a = autoReplySettingActivity;
        }
    }
}
