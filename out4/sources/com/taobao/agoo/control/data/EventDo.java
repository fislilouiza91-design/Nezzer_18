package com.taobao.agoo.control.data;

import android.content.Context;
import com.ta.utdid2.device.UTDevice;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class EventDo {
    private static final String TAG = "EventDo";

    public static byte[] buildEventData(Context context, int i, long j) {
        byte[] bytes = null;
        try {
            JSONObject jSONObjectBuild = new JsonUtility.JsonObjectBuilder().put(ProtocolConst.KEY_ID, Integer.valueOf(i)).put("utdid", UTDevice.getUtdid(context)).put("appKey", AccsClientConfig.getConfigByTag("default").getAppKey()).put("regId", OrangeAdapter.isRegIdSwitchEnableAndValid(context) ? OrangeAdapter.getRegId(context) : "").put("aaid", UtilityImpl.getAaid(context)).put("happenTime", Long.valueOf(j)).put("type", "device").build();
            bytes = jSONObjectBuild.toString().getBytes("utf-8");
            ALog.i(TAG, "buildEventData", "data", jSONObjectBuild.toString());
            return bytes;
        } catch (Throwable th) {
            ALog.e(TAG, "buildEventData", th, new Object[0]);
            return bytes;
        }
    }
}
