package com.taobao.agoo.control.data;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.RomInfoCollecter;
import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RegisterDO extends BaseDO {
    public static final String JSON_CMD_REGISTER = "register";
    private static final String TAG = "RegisterDO";
    public String appKey;
    public String appVersion;
    public String c0;
    public String c1;
    public String c2;
    public String c3;
    public String c4;
    public String c5;
    public String c6;
    public String notifyEnable;
    public String packageName;
    public String romInfo;
    public String sdkVersion = String.valueOf(Constants.SDK_VERSION_CODE);
    public String ttid;
    public String utdid;

    public static byte[] buildRegister(Context context, String str, String str2) {
        RegisterDO registerDO;
        try {
            String deviceId = UtilityImpl.getDeviceId(context);
            String packageName = context.getPackageName();
            String str3 = GlobalClientInfo.getInstance(context).getPackageInfo().versionName;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(deviceId) && !TextUtils.isEmpty(str3)) {
                registerDO = new RegisterDO();
                try {
                    registerDO.cmd = JSON_CMD_REGISTER;
                    registerDO.appKey = str;
                    registerDO.utdid = deviceId;
                    registerDO.appVersion = str3;
                    registerDO.ttid = str2;
                    registerDO.packageName = packageName;
                    registerDO.c0 = Build.BRAND;
                    registerDO.c1 = Build.MODEL;
                    String strIsNotificationEnabled = AdapterUtilityImpl.isNotificationEnabled(context);
                    registerDO.notifyEnable = strIsNotificationEnabled;
                    UtilityImpl.saveNotificationState(context, Constants.SP_CHANNEL_FILE_NAME, strIsNotificationEnabled);
                    registerDO.romInfo = RomInfoCollecter.getCollecter().collect();
                    return registerDO.buildData();
                } catch (Throwable th) {
                    th = th;
                    try {
                        ALog.w(TAG, "buildRegister", th.getMessage());
                        if (registerDO != null) {
                            return registerDO.buildData();
                        }
                        return null;
                    } catch (Throwable th2) {
                        if (registerDO != null) {
                            registerDO.buildData();
                        }
                        throw th2;
                    }
                }
            }
            ALog.e(TAG, "buildRegister param null", "appKey", str, "utdid", deviceId, "appVersion", str3);
            return null;
        } catch (Throwable th3) {
            th = th3;
            registerDO = null;
        }
    }

    @Override // com.taobao.agoo.control.data.BaseDO
    public byte[] buildData() {
        try {
            String string = new JsonUtility.JsonObjectBuilder().put(BaseDO.JSON_CMD, this.cmd).put("appKey", this.appKey).put("utdid", this.utdid).put("appVersion", this.appVersion).put(Constants.KEY_SDK_VERSION, this.sdkVersion).put(Constants.KEY_TTID, this.ttid).put("packageName", this.packageName).put("notifyEnable", this.notifyEnable).put("romInfo", this.romInfo).put("c0", this.c0).put("c1", this.c1).put("c2", this.c2).put("c3", this.c3).put("c4", this.c4).put("c5", this.c5).put("c6", this.c6).build().toString();
            ALog.i(TAG, "buildData", "data", string);
            return string.getBytes("utf-8");
        } catch (Throwable th) {
            ALog.e(TAG, "buildData", th, new Object[0]);
            return null;
        }
    }
}
