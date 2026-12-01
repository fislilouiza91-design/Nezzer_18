package com.taobao.agoo.control.data;

import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AliasDO extends BaseDO {
    public static final String JSON_CMD_REMOVEALIAS = "removeAlias";
    public static final String JSON_CMD_REMOVEALLALIAS = "unbindAllAlias";
    public static final String JSON_CMD_SETALIAS = "setAlias";
    public static final String JSON_PUSH_USER_TOKEN = "pushAliasToken";
    private static final String TAG = "AliasDO";
    public String alias;
    public String appKey;
    public String deviceId;
    public String pushAliasToken;

    public static byte[] buildRemoveAllAlias(String str, String str2) {
        AliasDO aliasDO = new AliasDO();
        aliasDO.appKey = str;
        aliasDO.deviceId = str2;
        aliasDO.cmd = JSON_CMD_REMOVEALLALIAS;
        return aliasDO.buildData();
    }

    public static byte[] buildremoveAlias(String str, String str2, String str3) {
        AliasDO aliasDO = new AliasDO();
        aliasDO.appKey = str;
        aliasDO.deviceId = str2;
        aliasDO.pushAliasToken = str3;
        aliasDO.cmd = JSON_CMD_REMOVEALIAS;
        return aliasDO.buildData();
    }

    public static byte[] buildremoveAliasByName(String str, String str2, String str3) {
        AliasDO aliasDO = new AliasDO();
        aliasDO.appKey = str;
        aliasDO.deviceId = str2;
        aliasDO.alias = str3;
        aliasDO.cmd = JSON_CMD_REMOVEALIAS;
        return aliasDO.buildData();
    }

    public static byte[] buildsetAlias(String str, String str2, String str3) {
        AliasDO aliasDO = new AliasDO();
        aliasDO.appKey = str;
        aliasDO.deviceId = str2;
        aliasDO.alias = str3;
        aliasDO.cmd = JSON_CMD_SETALIAS;
        return aliasDO.buildData();
    }

    @Override // com.taobao.agoo.control.data.BaseDO
    public byte[] buildData() {
        try {
            JsonUtility.JsonObjectBuilder jsonObjectBuilderPut = new JsonUtility.JsonObjectBuilder().put(BaseDO.JSON_CMD, this.cmd).put("appKey", this.appKey).put(BaseDO.JSON_DEVICE_ID, this.deviceId).put("alias", this.alias).put(JSON_PUSH_USER_TOKEN, this.pushAliasToken);
            if (OrangeAdapter.isRegIdSwitchEnableAndValid(GlobalClientInfo.getContext())) {
                jsonObjectBuilderPut.put("regId", OrangeAdapter.getRegId(GlobalClientInfo.getContext()));
                jsonObjectBuilderPut.put("utdid", UtilityImpl.getDeviceId(GlobalClientInfo.getContext()));
            }
            String string = jsonObjectBuilderPut.build().toString();
            ALog.i(TAG, "buildData", "data", string);
            return string.getBytes("utf-8");
        } catch (Throwable th) {
            ALog.e(TAG, "buildData", th, new Object[0]);
            return null;
        }
    }
}
