package org.android.agoo.control;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.orange.OConstant;
import d8.b;
import java.util.ArrayList;
import javax.crypto.spec.SecretKeySpec;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.android.agoo.common.EncryptUtil;
import org.android.agoo.common.MsgDO;
import org.android.agoo.message.MessageService;
import org.android.agoo.service.SendMessage;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AgooFactory {
    private static final String DEAL_MESSAGE = "accs.msgRecevie";
    private static final String TAG = "AgooFactory";
    private static Context mContext;
    protected NotifManager notifyManager = null;
    private MessageService messageService = null;

    public class MessageConnection implements ServiceConnection {
        private Intent intent;
        private String messageId;
        private ServiceConnection sc = this;
        private SendMessage sendMessage;

        public MessageConnection(String str, Intent intent) {
            this.messageId = str;
            this.intent = intent;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ALog.d(AgooFactory.TAG, "MessageConnection conneted:" + componentName, new Object[0]);
            this.sendMessage = SendMessage.Stub.asInterface(iBinder);
            ALog.d(AgooFactory.TAG, "onConnected current tid:" + Thread.currentThread().getId(), new Object[0]);
            ALog.d(AgooFactory.TAG, "MessageConnection sent:" + this.intent, new Object[0]);
            if (this.sendMessage != null) {
                ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.control.AgooFactory.MessageConnection.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MessageConnection messageConnection;
                        Context context;
                        MessageConnection messageConnection2;
                        ServiceConnection serviceConnection;
                        try {
                            ALog.d(AgooFactory.TAG, "onConnected running tid:" + Thread.currentThread().getId(), new Object[0]);
                            MessageConnection.this.sendMessage.doSend(MessageConnection.this.intent);
                            ALog.d(AgooFactory.TAG, "send finish. close this connection", new Object[0]);
                        } catch (RemoteException e) {
                            ALog.e(AgooFactory.TAG, "send error", e, new Object[0]);
                            ALog.d(AgooFactory.TAG, "send finish. close this connection", new Object[0]);
                        } finally {
                            ALog.d(AgooFactory.TAG, "send finish. close this connection", new Object[0]);
                            MessageConnection.this.sendMessage = null;
                            AgooFactory.mContext.unbindService(MessageConnection.this.sc);
                        }
                    }
                });
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            ALog.d(AgooFactory.TAG, "MessageConnection disConnected", new Object[0]);
        }
    }

    public class SendMessageRunnable implements Runnable {
        private Intent intent;
        private String pack;

        public SendMessageRunnable(String str, Intent intent) {
            this.pack = str;
            this.intent = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ALog.d(AgooFactory.TAG, "running tid:" + Thread.currentThread().getId() + ",pack=" + this.pack, new Object[0]);
                AgooFactory.mContext.sendBroadcast(this.intent);
                StringBuilder sb = new StringBuilder("SendMessageRunnable for accs,pack=");
                sb.append(this.pack);
                ALog.d(AgooFactory.TAG, sb.toString(), new Object[0]);
                try {
                    this.intent.setPackage(this.pack);
                    this.intent.setAction(AgooConstants.INTENT_FROM_AGOO_MESSAGE);
                    IntentDispatch.dispatchIntent(AgooFactory.mContext, this.intent);
                } catch (Throwable unused) {
                }
                Intent intent = new Intent(AgooConstants.BINDER_MSGRECEIVER_ACTION);
                intent.setPackage(this.pack);
                ALog.d(AgooFactory.TAG, "this message pack:" + this.pack, new Object[0]);
                ALog.d(AgooFactory.TAG, "start to service...", new Object[0]);
                boolean zBindService = AgooFactory.mContext.bindService(intent, AgooFactory.this.new MessageConnection(this.intent.getStringExtra("id"), this.intent), 17);
                ALog.d(AgooFactory.TAG, "start service ret:" + zBindService, new Object[0]);
                if (zBindService) {
                    return;
                }
                ALog.d(AgooFactory.TAG, "SendMessageRunnable is error", new Object[0]);
            } catch (Throwable th) {
                ALog.e(AgooFactory.TAG, "SendMessageRunnable is error,e=" + th.toString(), new Object[0]);
            }
        }
    }

    private static final boolean checkPackage(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfo(str, 0) != null;
        } catch (Throwable unused) {
        }
    }

    private static Bundle getFlag(long j, MsgDO msgDO) {
        Bundle bundle = new Bundle();
        try {
            char[] charArray = Long.toBinaryString(j).toCharArray();
            if (charArray != null && 8 <= charArray.length) {
                if (8 <= charArray.length) {
                    StringBuilder sb = new StringBuilder("");
                    sb.append(Integer.parseInt("" + charArray[1] + charArray[2] + charArray[3] + charArray[4], 2));
                    bundle.putString(AgooConstants.MESSAGE_ENCRYPTED, sb.toString());
                    if (charArray[6] == '1') {
                        bundle.putString(AgooConstants.MESSAGE_REPORT, "1");
                        msgDO.reportStr = "1";
                    }
                    if (charArray[7] == '1') {
                        bundle.putString(AgooConstants.MESSAGE_NOTIFICATION, "1");
                    }
                }
                if (9 <= charArray.length && charArray[8] == '1') {
                    bundle.putString(AgooConstants.MESSAGE_HAS_TEST, "1");
                }
                if (10 <= charArray.length && charArray[9] == '1') {
                    bundle.putString(AgooConstants.MESSAGE_DUPLICATE, "1");
                }
                if (11 <= charArray.length && charArray[10] == '1') {
                    bundle.putInt(AgooConstants.MESSAGE_POPUP, 1);
                }
            }
        } catch (Throwable unused) {
        }
        return bundle;
    }

    public static String parseEncryptedMsg(String str) {
        byte[] bArrHexStringToByteArray;
        try {
            String agooAppKey = Config.getAgooAppKey(mContext);
            String utdid = UtilityImpl.utdidChanged("ACCS_SDK", mContext) ? UtilityImpl.getUtdid("ACCS_SDK", mContext) : AdapterUtilityImpl.getDeviceId(mContext);
            if (TextUtils.isEmpty(utdid)) {
                utdid = AdapterUtilityImpl.getDeviceId(mContext);
            }
            if (AdapterGlobalClientInfo.mSecurityType != 2) {
                SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(mContext);
                if (securityGuardManager != null) {
                    ALog.d(TAG, "SecurityGuardManager not null!", new Object[0]);
                    ISecureSignatureComponent secureSignatureComp = securityGuardManager.getSecureSignatureComp();
                    SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
                    securityGuardParamContext.appKey = agooAppKey;
                    securityGuardParamContext.paramMap.put("INPUT", agooAppKey + utdid);
                    securityGuardParamContext.requestType = 3;
                    bArrHexStringToByteArray = EncryptUtil.hexStringToByteArray(secureSignatureComp.signRequest(securityGuardParamContext, AdapterGlobalClientInfo.mAuthCode));
                } else {
                    ALog.e(TAG, "SecurityGuardManager is null", new Object[0]);
                    bArrHexStringToByteArray = null;
                }
            } else if (TextUtils.isEmpty(AdapterUtilityImpl.mAgooAppSecret)) {
                ALog.e(TAG, "getAppsign secret null", new Object[0]);
                bArrHexStringToByteArray = null;
            } else {
                bArrHexStringToByteArray = EncryptUtil.hmacSha1(AdapterUtilityImpl.mAgooAppSecret.getBytes(OConstant.UTF_8), (agooAppKey + utdid).getBytes(OConstant.UTF_8));
            }
            if (bArrHexStringToByteArray != null && bArrHexStringToByteArray.length > 0) {
                return new String(EncryptUtil.aesDecrypt(Base64.decode(str, 8), new SecretKeySpec(EncryptUtil.md5(bArrHexStringToByteArray), "AES"), EncryptUtil.md5(agooAppKey.getBytes(OConstant.UTF_8))), OConstant.UTF_8);
            }
            ALog.e(TAG, "aesDecrypt key is null!", new Object[0]);
            return null;
        } catch (Throwable th) {
            ALog.e(TAG, "parseEncryptedMsg failure: ", th, new Object[0]);
            return null;
        }
    }

    private void sendMsgByBindService(String str, Intent intent) {
        try {
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.d(TAG, "onHandleMessage current tid:" + Thread.currentThread().getId(), new Object[0]);
            }
            ThreadPoolExecutorFactory.execute(new SendMessageRunnable(str, intent));
        } catch (Throwable th) {
            ALog.e(TAG, "sendMsgByBindService error >>", th, new Object[0]);
        }
    }

    private void sendMsgToBussiness(Context context, String str, Bundle bundle, boolean z, String str2, TaoBaseService.ExtraInfo extraInfo) {
        AccsClientConfig configByTag;
        Intent intent = new Intent();
        intent.setAction(AgooConstants.INTENT_FROM_AGOO_MESSAGE);
        intent.setPackage(str);
        intent.putExtras(bundle);
        intent.putExtra("type", "common-push");
        intent.putExtra(AgooConstants.MESSAGE_SOURCE, str2);
        intent.addFlags(32);
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable(AgooConstants.MESSAGE_ACCS_EXTRA, extraInfo);
            intent.putExtra(AgooConstants.MESSAGE_AGOO_BUNDLE, bundle2);
            configByTag = AccsClientConfig.getConfigByTag("default");
        } catch (Throwable th) {
            ALog.e(TAG, "sendMsgToBussiness", th, new Object[0]);
            configByTag = null;
        }
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.i(TAG, "sendMsgToBussiness intent:" + bundle.toString() + ",utdid=" + AdapterUtilityImpl.getDeviceId(context) + ",pack=" + str + ",agooFlag=" + z, new Object[0]);
        }
        if (!z) {
            intent.setClassName(str, AdapterGlobalClientInfo.getAgooCustomServiceName(str));
            IntentDispatch.dispatchIntent(context, intent);
            return;
        }
        UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, DEAL_MESSAGE, AdapterUtilityImpl.getDeviceId(context), "agooMsg", AgooConstants.ACK_PACK_ERROR);
        if (configByTag == null || !configByTag.isPullUpEnable()) {
            return;
        }
        sendMsgByBindService(str, intent);
    }

    public void init(Context context, NotifManager notifManager, MessageService messageService) {
        mContext = context.getApplicationContext();
        this.notifyManager = notifManager;
        if (notifManager == null) {
            this.notifyManager = new NotifManager();
        }
        this.notifyManager.init(mContext);
        this.messageService = messageService;
        if (messageService == null) {
            this.messageService = new MessageService();
        }
        this.messageService.init(mContext);
    }

    public Bundle msgReceiverPreHandler(byte[] bArr, String str, TaoBaseService.ExtraInfo extraInfo, boolean z) {
        Bundle bundle;
        int i;
        int i2;
        int i3;
        boolean z2;
        StringBuilder sb;
        String str2;
        AgooFactory agooFactory = this;
        String str3 = str;
        String str4 = "ext";
        Bundle bundle2 = null;
        try {
            if (bArr != null) {
                try {
                    if (bArr.length > 0) {
                        String str5 = new String(bArr, OConstant.UTF_8);
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.i(TAG, "msgRecevie,message--->[" + str5 + "],utdid=" + AdapterUtilityImpl.getDeviceId(mContext), new Object[0]);
                        }
                        if (TextUtils.isEmpty(str5)) {
                            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, DEAL_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "message==null");
                            ALog.i(TAG, "handleMessage message==null,utdid=" + AdapterUtilityImpl.getDeviceId(mContext), new Object[0]);
                            return null;
                        }
                        JSONArray jSONArray = new JSONArray(str5);
                        int length = jSONArray.length();
                        StringBuilder sb2 = new StringBuilder();
                        StringBuilder sb3 = new StringBuilder();
                        Bundle bundle3 = null;
                        String str6 = null;
                        int i4 = 0;
                        while (i4 < length) {
                            bundle3 = new Bundle();
                            bundle = bundle2;
                            JSONObject jSONObject = jSONArray.getJSONObject(i4);
                            if (jSONObject == null) {
                                sb = sb3;
                                i2 = i4;
                                i = length;
                                str2 = str5;
                            } else {
                                MsgDO msgDO = new MsgDO();
                                String string = jSONObject.getString("p");
                                String str7 = str6;
                                String string2 = jSONObject.getString("i");
                                i = length;
                                String string3 = jSONObject.getString("b");
                                String str8 = str5;
                                i2 = i4;
                                long j = jSONObject.getLong("f");
                                String string4 = !jSONObject.isNull(str4) ? jSONObject.getString(str4) : str7;
                                int i5 = i - 1;
                                msgDO.msgIds = string2;
                                msgDO.extData = string4;
                                msgDO.removePacks = string;
                                msgDO.messageSource = str3;
                                if (TextUtils.isEmpty(string3)) {
                                    msgDO.errorCode = AgooConstants.ACK_BODY_NULL;
                                    agooFactory.notifyManager.handlerACKMessage(msgDO, extraInfo);
                                } else if (TextUtils.isEmpty(string)) {
                                    msgDO.errorCode = AgooConstants.ACK_PACK_NULL;
                                    agooFactory.notifyManager.handlerACKMessage(msgDO, extraInfo);
                                } else {
                                    if (j == -1) {
                                        msgDO.errorCode = AgooConstants.ACK_FLAG_NULL;
                                        agooFactory.notifyManager.handlerACKMessage(msgDO, extraInfo);
                                    } else {
                                        if (checkPackage(mContext, string)) {
                                            i3 = i2;
                                            Bundle flag = getFlag(j, msgDO);
                                            String string5 = flag.getString(AgooConstants.MESSAGE_ENCRYPTED);
                                            if (!mContext.getPackageName().equals(string)) {
                                                z2 = true;
                                            } else if (TextUtils.equals(string5, Integer.toString(4))) {
                                                z2 = false;
                                            } else {
                                                ALog.e(TAG, "msgRecevie msg encrypted flag not exist, cannot prase!!!", new Object[0]);
                                                UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, DEAL_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "encrypted!=4", AgooConstants.ACK_PACK_ERROR);
                                                msgDO.errorCode = AgooConstants.REPORT_NOT_ENCRYPT;
                                                agooFactory.notifyManager.handlerACKMessage(msgDO, extraInfo);
                                            }
                                            bundle3.putAll(flag);
                                            try {
                                                String string6 = jSONObject.getString("t");
                                                if (!TextUtils.isEmpty(string6)) {
                                                    bundle3.putString("time", string6);
                                                }
                                            } catch (Throwable unused) {
                                                if (ALog.isPrintLog(ALog.Level.I)) {
                                                    ALog.i(TAG, "agoo msg has no time", new Object[0]);
                                                }
                                            }
                                            sb = sb3;
                                            try {
                                                bundle3.putLong(AgooConstants.MESSAGE_TRACE, System.currentTimeMillis());
                                                bundle3.putString("id", string2);
                                                bundle3.putString("body", string3);
                                                bundle3.putString("source", string);
                                                bundle3.putString(AgooConstants.MESSAGE_FROM_APPKEY, Config.getAgooAppKey(mContext));
                                                bundle3.putString(AgooConstants.MESSAGE_EXT, string4);
                                                str2 = str8;
                                                bundle3.putString(AgooConstants.MESSAGE_ORI, str2);
                                                if (z) {
                                                    agooFactory = this;
                                                    boolean z3 = z2;
                                                    i2 = i3;
                                                    bundle3 = bundle3;
                                                    str3 = str;
                                                    agooFactory.sendMsgToBussiness(mContext, string, bundle3, z3, str3, extraInfo);
                                                } else {
                                                    agooFactory = this;
                                                    i2 = i3;
                                                    bundle3 = bundle3;
                                                    str3 = str;
                                                    bundle3.putString("type", "common-push");
                                                    bundle3.putString(AgooConstants.MESSAGE_SOURCE, str3);
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        } else {
                                            ALog.d(TAG, "msgRecevie checkpackage is del,pack=" + string, new Object[0]);
                                            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, DEAL_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "deletePack", string);
                                            sb3.append(string);
                                            sb2.append(string2);
                                            i3 = i2;
                                            if (i3 < i5) {
                                                sb3.append(",");
                                                sb2.append(",");
                                            }
                                        }
                                        sb = sb3;
                                        i2 = i3;
                                        str2 = str8;
                                        bundle3 = bundle3;
                                        str3 = str;
                                    }
                                    str6 = string4;
                                }
                                sb = sb3;
                                str2 = str8;
                                bundle3 = bundle3;
                                str6 = string4;
                            }
                            i4 = i2 + 1;
                            jSONArray = jSONArray;
                            str5 = str2;
                            sb3 = sb;
                            bundle2 = bundle;
                            length = i;
                            str4 = str4;
                        }
                        StringBuilder sb4 = sb3;
                        if (sb4.length() > 0) {
                            MsgDO msgDO2 = new MsgDO();
                            msgDO2.msgIds = sb2.toString();
                            msgDO2.removePacks = sb4.toString();
                            msgDO2.errorCode = AgooConstants.ACK_REMOVE_PACKAGE;
                            msgDO2.messageSource = str3;
                            agooFactory.notifyManager.handlerACKMessage(msgDO2, extraInfo);
                        }
                        return bundle3;
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.e(TAG, b.a("msgRecevie is error,e=", th), new Object[0]);
                        }
                        return bundle;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bundle = null;
                }
            }
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, DEAL_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "data==null");
            ALog.i(TAG, "handleMessage data==null,utdid=" + AdapterUtilityImpl.getDeviceId(mContext), new Object[0]);
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void msgRecevie(byte[] bArr, String str) {
        msgRecevie(bArr, str, null);
    }

    public void reportCacheMsg() {
        try {
            ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.control.AgooFactory.3
                @Override // java.lang.Runnable
                public void run() {
                    ArrayList<MsgDO> unReportMsg = AgooFactory.this.messageService.getUnReportMsg();
                    if (unReportMsg == null || unReportMsg.size() <= 0) {
                        return;
                    }
                    ALog.e(AgooFactory.TAG, "reportCacheMsg", new Object[]{"size", Integer.valueOf(unReportMsg.size())});
                    for (MsgDO msgDO : unReportMsg) {
                        if (msgDO != null) {
                            msgDO.isFromCache = true;
                            msgDO.triggerType = OrangeAdapter.getADaemonTriggerType(AgooFactory.mContext);
                            AgooFactory.this.notifyManager.report(msgDO, null);
                        }
                    }
                }
            });
        } catch (Throwable th) {
            ALog.e(TAG, "reportCacheMsg fail:" + th.toString(), new Object[0]);
        }
    }

    public void saveMsg(byte[] bArr) {
        saveMsg(bArr, null);
    }

    public void updateMsg(final byte[] bArr, final boolean z) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.control.AgooFactory.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String str = new String(bArr, OConstant.UTF_8);
                    if (TextUtils.isEmpty(str)) {
                        AppMonitorAdapter.commitCount(AgooConstants.MESSAGE_SOURCE_ACCS, "agoo_fail_ack", "msg==null", 0.0d);
                        return;
                    }
                    ALog.i(AgooFactory.TAG, "message = ".concat(str), new Object[0]);
                    JSONObject jSONObject = new JSONObject(str);
                    String string = jSONObject.getString("api");
                    String string2 = jSONObject.getString("id");
                    String string3 = TextUtils.equals(string, "agooReport") ? jSONObject.getString("status") : null;
                    if (TextUtils.equals(string, AgooConstants.AGOO_SERVICE_AGOOACK)) {
                        AppMonitorAdapter.commitCount(AgooConstants.MESSAGE_SOURCE_ACCS, "agoo_success_ack", "handlerACKMessage", 0.0d);
                    }
                    if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.i(AgooFactory.TAG, "updateMsg data begin,api=" + string + ",id=" + string2 + ",status=" + string3 + ",reportTimes=" + Config.getReportCacheMsg(AgooFactory.mContext), new Object[0]);
                        }
                        if (TextUtils.equals(string, "agooReport")) {
                            if (TextUtils.equals(string3, MessageService.MSG_ACCS_READY_REPORT) && z) {
                                AgooFactory.this.messageService.updateAccsMessage(string2, "1");
                            } else if ((TextUtils.equals(string3, MessageService.MSG_ACCS_NOTIFY_CLICK) || TextUtils.equals(string3, MessageService.MSG_ACCS_NOTIFY_DISMISS)) && z) {
                                AgooFactory.this.messageService.updateAccsMessage(string2, MessageService.MSG_DB_COMPLETE);
                            }
                            AppMonitorAdapter.commitCount(AgooConstants.MESSAGE_SOURCE_ACCS, "agoo_success_ack", string3, 0.0d);
                            return;
                        }
                        return;
                    }
                    AppMonitorAdapter.commitCount(AgooConstants.MESSAGE_SOURCE_ACCS, "agoo_fail_ack", "json key null", 0.0d);
                } catch (Throwable th) {
                    ALog.e(AgooFactory.TAG, b.a("updateMsg get data error,e=", th), new Object[0]);
                    AppMonitorAdapter.commitCount(AgooConstants.MESSAGE_SOURCE_ACCS, "agoo_fail_ack", "json exception", 0.0d);
                }
            }
        });
    }

    public void updateMsgStatus(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.i(TAG, "updateNotifyMsg begin,messageId=" + str + ",status=" + str2 + ",reportTimes=" + Config.getReportCacheMsg(mContext), new Object[0]);
                }
                if (TextUtils.equals(str2, MessageService.MSG_ACCS_NOTIFY_CLICK)) {
                    this.messageService.updateAccsMessage(str, "2");
                } else if (TextUtils.equals(str2, MessageService.MSG_ACCS_NOTIFY_DISMISS)) {
                    this.messageService.updateAccsMessage(str, MessageService.MSG_DB_NOTIFY_DISMISS);
                }
            }
        } catch (Throwable th) {
            ALog.e(TAG, "updateNotifyMsg e=" + th.toString(), new Object[0]);
        }
    }

    public void updateNotifyMsg(final String str, final String str2) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.control.AgooFactory.5
            @Override // java.lang.Runnable
            public void run() {
                AgooFactory.this.updateMsgStatus(str, str2);
            }
        });
    }

    public void msgRecevie(final byte[] bArr, final String str, final TaoBaseService.ExtraInfo extraInfo) {
        try {
            if (ALog.isPrintLog(ALog.Level.I)) {
                ALog.i(TAG, "into--[AgooFactory,msgRecevie]:messageSource=" + str, new Object[0]);
            }
            ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.control.AgooFactory.2
                @Override // java.lang.Runnable
                public void run() {
                    AgooFactory.this.msgReceiverPreHandler(bArr, str, extraInfo, true);
                }
            });
        } catch (Throwable th) {
            ALog.e(TAG, "serviceImpl init task fail:" + th.toString(), new Object[0]);
        }
    }

    public void saveMsg(final byte[] bArr, final String str) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.control.AgooFactory.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String str2 = new String(bArr, OConstant.UTF_8);
                    JSONArray jSONArray = new JSONArray(str2);
                    int length = jSONArray.length();
                    if (length == 1) {
                        String string = null;
                        String string2 = null;
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            if (jSONObject != null) {
                                string = jSONObject.getString("i");
                                string2 = jSONObject.getString("p");
                            }
                        }
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.i(AgooFactory.TAG, "saveMsg msgId:" + string + ",message=" + str2 + ",currentPack=" + string2 + ",reportTimes=" + Config.getReportCacheMsg(AgooFactory.mContext), new Object[0]);
                        }
                        if (TextUtils.isEmpty(string2) || !TextUtils.equals(string2, AgooFactory.mContext.getPackageName())) {
                            return;
                        }
                        if (TextUtils.isEmpty(str)) {
                            AgooFactory.this.messageService.addAccsMessage(string, str2, "0");
                        } else {
                            AgooFactory.this.messageService.addAccsMessage(string, str2, str);
                        }
                    }
                } catch (Throwable th) {
                    ALog.e(AgooFactory.TAG, "saveMsg fail:" + th.toString(), new Object[0]);
                }
            }
        });
    }
}
