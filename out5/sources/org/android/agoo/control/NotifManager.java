package org.android.agoo.control;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import androidx.appcompat.widget.k;
import com.lazada.msg.ui.component.translationpanel.i;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.init.Launcher_InitPush;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.message.orm_common.constant.tree.NodeModelKey;
import com.taobao.wireless.security.sdk.nocaptcha.INoCaptchaComponent;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.android.agoo.common.MsgDO;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NotifManager {
    private static final String ACK_MESSAGE = "accs.ackMessage";
    private static final int EVENT_ID = 66001;
    private static final String TAG = "NotifManager";
    private static Context mContext;
    public static String tokenReportDataId;

    private byte[] convertMsgToBytes(MsgDO msgDO) throws UnsupportedEncodingException {
        HashMap mapB = k.b("api", "agooReport");
        mapB.put("id", msgDO.msgIds + "@" + msgDO.messageSource);
        mapB.put("ext", msgDO.extData);
        mapB.put("status", msgDO.msgStatus);
        if (!TextUtils.isEmpty(msgDO.errorCode)) {
            mapB.put("ec", msgDO.errorCode);
        }
        if (!TextUtils.isEmpty(msgDO.type)) {
            mapB.put("type", msgDO.type);
        }
        if (!TextUtils.isEmpty(msgDO.fromPkg)) {
            mapB.put("fromPkg", msgDO.fromPkg);
        }
        if (!TextUtils.isEmpty(msgDO.fromAppkey)) {
            mapB.put(AgooConstants.MESSAGE_FROM_APPKEY, msgDO.fromAppkey);
        }
        if (!TextUtils.isEmpty(msgDO.notifyEnable)) {
            mapB.put("notifyEnable", msgDO.notifyEnable);
        }
        if (!TextUtils.isEmpty(msgDO.extData)) {
            mapB.put("ext", msgDO.extData);
        }
        mapB.put("isStartProc", Boolean.toString(msgDO.isStartProc));
        mapB.put("triggerType", String.valueOf(msgDO.triggerType));
        mapB.put("appkey", Config.getAgooAppKey(mContext));
        mapB.put("utdid", AdapterUtilityImpl.getDeviceId(mContext));
        mapB.put("evokeAppStatus", String.valueOf(msgDO.evokeAppStatus));
        mapB.put("lastActiveTime", String.valueOf(msgDO.lastActiveTime));
        mapB.put("isGlobalClick", String.valueOf(msgDO.isGlobalClick));
        if (OrangeAdapter.isRegIdSwitchEnableAndValid(mContext)) {
            mapB.put("regId", OrangeAdapter.getRegId(mContext));
        }
        return new JSONObject(mapB).toString().getBytes("UTF-8");
    }

    public static String getServiceId(Context context, String str) {
        return OrangeAdapter.isRegIdSwitchEnableAndValid(context) ? "AgooDeviceCommand" : str;
    }

    private String getVersion(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "null";
            }
            String str2 = mContext.getPackageManager().getPackageInfo(str, 0).versionName;
            ALog.d(TAG, "getVersion###版本号为 : " + str2, new Object[0]);
            return str2;
        } catch (Throwable unused) {
            return "null";
        }
    }

    private boolean isAppInstalled(String str) {
        PackageInfo packageInfo;
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            packageInfo = mContext.getPackageManager().getPackageInfo(str, 0);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        if (packageInfo == null) {
            return false;
        }
        ALog.i(TAG, "isAppInstalled true..", new Object[0]);
        return true;
    }

    private void reportMethod(MsgDO msgDO, TaoBaseService.ExtraInfo extraInfo) {
        try {
            if (msgDO == null) {
                ALog.e(TAG, "reportMethod msg null", new Object[0]);
                return;
            }
            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest((String) null, AgooConstants.AGOO_SERVICE_AGOOACK, convertMsgToBytes(msgDO), (String) null, (String) null, (URL) null, (String) null);
            accsRequest.setTag(msgDO.msgIds);
            Context context = mContext;
            String strSendPushResponse = ACCSManager.getAccsInstance(context, Config.getAgooAppKey(context), Config.getAccsConfigTag(mContext)).sendPushResponse(mContext, accsRequest, extraInfo);
            if (ALog.isPrintLog(ALog.Level.E)) {
                ALog.e(TAG, AgooConstants.MESSAGE_REPORT, new Object[]{NodeModelKey.DATA_ID, strSendPushResponse, "status", msgDO.msgStatus, "errorcode", msgDO.errorCode});
            }
        } catch (Throwable th) {
            AppMonitorAdapter.commitCount(AgooConstants.MESSAGE_SOURCE_ACCS, "error", th.toString(), 0.0d);
        }
    }

    public void doUninstall(String str, boolean z) {
        try {
            HashMap map = new HashMap();
            map.put("pack", str);
            map.put("appkey", Config.getAgooAppKey(mContext));
            map.put("utdid", AdapterUtilityImpl.getDeviceId(mContext));
            if (OrangeAdapter.isRegIdSwitchEnableAndValid(mContext)) {
                map.put("cmd", "uninstallReport");
                map.put("regId", OrangeAdapter.getRegId(mContext));
            }
            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest((String) null, getServiceId(mContext, "agooKick"), new JSONObject(map).toString().getBytes("UTF-8"), (String) null, (String) null, (URL) null, (String) null);
            Context context = mContext;
            ACCSManager.getAccsInstance(context, Config.getAgooAppKey(context), Config.getAccsConfigTag(mContext)).sendPushResponse(mContext, accsRequest, new TaoBaseService.ExtraInfo());
        } catch (Throwable th) {
            ALog.e(TAG, "[doUninstall] is error", th, new Object[0]);
        }
    }

    public void handlerACKMessage(MsgDO msgDO, TaoBaseService.ExtraInfo extraInfo) {
        if (msgDO == null) {
            return;
        }
        if (TextUtils.isEmpty(msgDO.msgIds) && TextUtils.isEmpty(msgDO.removePacks) && TextUtils.isEmpty(msgDO.errorCode)) {
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ACK_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "handlerACKMessageRetuen", "msgids=" + msgDO.msgIds + ",removePacks=" + msgDO.removePacks + ",errorCode=" + msgDO.errorCode);
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("api", AgooConstants.AGOO_SERVICE_AGOOACK);
            map.put("id", msgDO.msgIds + "@" + msgDO.messageSource);
            if (!TextUtils.isEmpty(msgDO.removePacks)) {
                map.put("del_pack", msgDO.removePacks);
            }
            if (!TextUtils.isEmpty(msgDO.errorCode)) {
                map.put("ec", msgDO.errorCode);
            }
            if (!TextUtils.isEmpty(msgDO.type)) {
                map.put("type", msgDO.type);
            }
            if (!TextUtils.isEmpty(msgDO.extData)) {
                map.put("ext", msgDO.extData);
            }
            map.put("appkey", Config.getAgooAppKey(mContext));
            map.put("utdid", AdapterUtilityImpl.getDeviceId(mContext));
            if (OrangeAdapter.isRegIdSwitchEnableAndValid(mContext)) {
                map.put("regId", OrangeAdapter.getRegId(mContext));
            }
            byte[] bytes = new JSONObject(map).toString().getBytes("UTF-8");
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ACK_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "handlerACKMessageSendData", msgDO.msgIds);
            AppMonitorAdapter.commitCount(AgooConstants.MESSAGE_SOURCE_ACCS, "agoo_ack", "handlerACKMessage", 0.0d);
            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest((String) null, AgooConstants.AGOO_SERVICE_AGOOACK, bytes, (String) null, (String) null, (URL) null, (String) null);
            accsRequest.setTag(msgDO.msgIds);
            Context context = mContext;
            ALog.i(TAG, "handlerACKMessage,endRequest,dataId=" + ACCSManager.getAccsInstance(context, Config.getAgooAppKey(context), Config.getAccsConfigTag(mContext)).sendPushResponse(mContext, accsRequest, extraInfo), new Object[0]);
        } catch (Throwable th) {
            if (ALog.isPrintLog(ALog.Level.E)) {
                ALog.e(TAG, "handlerACKMessage Throwable,msgIds=" + msgDO.msgIds + ",type=" + msgDO.type + ",e=" + th.toString(), new Object[0]);
            }
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ACK_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "handlerACKMessageExceptionFailed", th.toString());
        }
    }

    public void init(Context context) {
        mContext = context;
    }

    public void pingApp(String str, String str2, String str3, int i) {
    }

    public void report(MsgDO msgDO, TaoBaseService.ExtraInfo extraInfo) {
        if (TextUtils.isEmpty(msgDO.reportStr)) {
            return;
        }
        try {
            if (Integer.parseInt(msgDO.reportStr) >= -1) {
                reportMethod(msgDO, extraInfo);
                if (msgDO.isFromCache) {
                    return;
                }
                AppMonitorAdapter.commitCount(AgooConstants.MESSAGE_SOURCE_ACCS, "agoo_ack", msgDO.msgStatus, 0.0d);
            }
        } catch (Throwable th) {
            ALog.e(TAG, "[report] is error", th, new Object[0]);
        }
    }

    public void reportNotifyMessage(MsgDO msgDO) {
        if (msgDO != null) {
            try {
                AppMonitorAdapter.commitCount(AgooConstants.MESSAGE_SOURCE_ACCS, "agoo_report_id", msgDO.msgIds, 0.0d);
                ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest((String) null, AgooConstants.AGOO_SERVICE_AGOOACK, convertMsgToBytes(msgDO), (String) null, (String) null, (URL) null, (String) null);
                Context context = mContext;
                ACCSManager.getAccsInstance(context, Config.getAgooAppKey(context), Config.getAccsConfigTag(mContext)).sendPushResponse(mContext, accsRequest, (TaoBaseService.ExtraInfo) null);
                if (ALog.isPrintLog(ALog.Level.E)) {
                    ALog.e(TAG, "reportNotifyMessage", new Object[]{NodeModelKey.DATA_ID, accsRequest.dataId, "status", msgDO.msgStatus});
                }
                AppMonitorAdapter.commitCount(AgooConstants.MESSAGE_SOURCE_ACCS, "agoo_click", msgDO.msgStatus, 0.0d);
                AppMonitorAdapter.commitCount(AgooConstants.MESSAGE_SOURCE_ACCS, "agoo_ack", msgDO.msgStatus, 0.0d);
            } catch (Throwable th) {
                ALog.e(TAG, "[reportNotifyMessage] is error", th, new Object[0]);
                AppMonitorAdapter.commitCount(AgooConstants.MESSAGE_SOURCE_ACCS, "error", th.toString(), 0.0d);
            }
        }
    }

    public void reportThirdPushToken(String str, String str2, boolean z) {
        reportThirdPushToken(str, str2, null, z);
    }

    public void reportThirdPushToken(final String str, final String str2, final String str3, final boolean z) {
        if (TextUtils.isEmpty(str)) {
            ALog.i(TAG, "reportThirdPushToken thirdId is empty", new Object[0]);
            return;
        }
        ALog.e(TAG, "start reportThirdPushToken", new Object[]{"thirdId", str});
        Launcher_InitPush.manuMonitor.isTokenEmpty = false;
        ThreadPoolExecutorFactory.schedule(new Runnable() { // from class: org.android.agoo.control.NotifManager.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    HashMap map = new HashMap();
                    map.put("thirdTokenType", str2);
                    map.put(INoCaptchaComponent.token, str);
                    if ("MI_TOKEN".equals(str2)) {
                        try {
                            String str4 = (String) Class.forName("com.xiaomi.mipush.sdk.MiPushClient").getMethod("getAppRegion", Context.class).invoke(null, NotifManager.mContext);
                            if (!TextUtils.isEmpty(str4)) {
                                map.put("region", str4);
                            }
                        } catch (Exception e) {
                            ALog.e(NotifManager.TAG, "get xiaomi region error", e, new Object[0]);
                        }
                    }
                    map.put("appkey", Config.getAgooAppKey(NotifManager.mContext));
                    map.put("utdid", AdapterUtilityImpl.getDeviceId(NotifManager.mContext));
                    if (!TextUtils.isEmpty(str3)) {
                        map.put("vendorSdkVersion", str3);
                    }
                    NotifManager.report(map, str, str2, z);
                } catch (Throwable th) {
                    UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "reportThirdPushToken", AdapterUtilityImpl.getDeviceId(NotifManager.mContext), th.toString());
                    if (ALog.isPrintLog(ALog.Level.E)) {
                        ALog.e(NotifManager.TAG, "[report] is error", th, new Object[0]);
                    }
                }
            }
        }, 10L, TimeUnit.SECONDS);
        try {
            Intent intent = new Intent();
            intent.setAction(AgooConstants.ACTION_THIRD_PUSH_TOKEN);
            intent.putExtra(AgooConstants.AGOO_PARAM_THIRD_BRAND_TYPE, str2);
            intent.putExtra(AgooConstants.AGOO_PARAM_THIRD_PUSH_TOKEN, str);
            mContext.sendBroadcast(intent);
        } catch (Exception e) {
            ALog.e(TAG, "[report] send push token broadcast error", e, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void report(Map<String, Object> map, String str, String str2, boolean z) throws UnsupportedEncodingException {
        boolean zIsRegIdSwitchEnableAndValid = OrangeAdapter.isRegIdSwitchEnableAndValid(mContext);
        String regId = OrangeAdapter.getRegId(mContext);
        if (zIsRegIdSwitchEnableAndValid) {
            map.put("cmd", "thirdTokenReport");
            map.put("regId", regId);
        }
        ALog.d(TAG, AgooConstants.MESSAGE_REPORT, new Object[]{"utdid", AdapterUtilityImpl.getDeviceId(mContext), "thirdId", str, "type", str2, "regId", regId});
        ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest((String) null, getServiceId(mContext, "agooTokenReport"), new JSONObject(map).toString().getBytes("UTF-8"), (String) null, (String) null, (URL) null, (String) null);
        Context context = mContext;
        IACCSManager accsInstance = ACCSManager.getAccsInstance(context, Config.getAgooAppKey(context), Config.getAccsConfigTag(mContext));
        if (z) {
            tokenReportDataId = accsInstance.sendData(mContext, accsRequest);
        } else {
            tokenReportDataId = accsInstance.sendPushResponse(mContext, accsRequest, new TaoBaseService.ExtraInfo());
        }
        if (ALog.isPrintLog(ALog.Level.D)) {
            StringBuilder sb = new StringBuilder("reportThirdPushToken,dataId=");
            i.b(sb, tokenReportDataId, ",thirdId=", str, ",type=");
            sb.append(str2);
            ALog.i(TAG, sb.toString(), new Object[0]);
        }
    }

    public void reportThirdPushToken(String str, String str2) {
        reportThirdPushToken(str, str2, true);
    }
}
