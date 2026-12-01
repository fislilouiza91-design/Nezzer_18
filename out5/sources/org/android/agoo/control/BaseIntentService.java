package org.android.agoo.control;

import ag0.i;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.message.sync.statis.ReachClientUtils;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.android.agoo.common.MsgDO;
import org.android.agoo.intent.IntentUtil;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseIntentService extends Service {
    private static final String TAG = "BaseIntentService";
    private static boolean isBinded = false;
    private static final String msgStatus = "4";
    private AgooFactory agooFactory;
    private MessageService messageService;
    private NotifManager notifyManager;
    private Context mContext = null;
    private Messenger messenger = new Messenger(new Handler() { // from class: org.android.agoo.control.BaseIntentService.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message != null) {
                ALog.i(BaseIntentService.TAG, "handleMessage on receive msg", new Object[]{ReachClientUtils.KEY_TYPE_MSG, message.toString()});
                final Intent intent = (Intent) message.getData().getParcelable("intent");
                if (intent != null) {
                    ALog.i(BaseIntentService.TAG, "handleMessage get intent success", new Object[]{"intent", intent.toString()});
                    ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.control.BaseIntentService.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BaseIntentService.this.onHandleIntent(intent);
                        }
                    });
                }
            }
        }
    });

    private final String getTrace(Context context, long j) {
        String str = TextUtils.isEmpty(null) ? "unknow" : null;
        String str2 = TextUtils.isEmpty(null) ? "unknow" : null;
        StringBuffer stringBuffer = new StringBuffer("appkey|");
        stringBuffer.append(j);
        stringBuffer.append("|");
        stringBuffer.append(System.currentTimeMillis());
        stringBuffer.append("|");
        stringBuffer.append(str);
        stringBuffer.append("|");
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02e2 A[Catch: all -> 0x02f8, TryCatch #13 {all -> 0x02f8, blocks: (B:101:0x02d6, B:103:0x02e2, B:105:0x02e8), top: B:150:0x02d6 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0196 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4 A[Catch: all -> 0x011a, TryCatch #16 {all -> 0x011a, blocks: (B:34:0x00cc, B:36:0x00d4, B:39:0x0121, B:41:0x0152, B:43:0x015c, B:45:0x016e, B:51:0x0190, B:55:0x01a9, B:54:0x019f, B:47:0x017b, B:33:0x00b7), top: B:156:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0152 A[Catch: all -> 0x011a, TryCatch #16 {all -> 0x011a, blocks: (B:34:0x00cc, B:36:0x00d4, B:39:0x0121, B:41:0x0152, B:43:0x015c, B:45:0x016e, B:51:0x0190, B:55:0x01a9, B:54:0x019f, B:47:0x017b, B:33:0x00b7), top: B:156:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x015c A[Catch: all -> 0x011a, TryCatch #16 {all -> 0x011a, blocks: (B:34:0x00cc, B:36:0x00d4, B:39:0x0121, B:41:0x0152, B:43:0x015c, B:45:0x016e, B:51:0x0190, B:55:0x01a9, B:54:0x019f, B:47:0x017b, B:33:0x00b7), top: B:156:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x016e A[Catch: all -> 0x011a, TryCatch #16 {all -> 0x011a, blocks: (B:34:0x00cc, B:36:0x00d4, B:39:0x0121, B:41:0x0152, B:43:0x015c, B:45:0x016e, B:51:0x0190, B:55:0x01a9, B:54:0x019f, B:47:0x017b, B:33:0x00b7), top: B:156:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0179  */
    /* JADX WARN: Code duplicated, block: B:47:0x017b A[Catch: all -> 0x011a, TRY_LEAVE, TryCatch #16 {all -> 0x011a, blocks: (B:34:0x00cc, B:36:0x00d4, B:39:0x0121, B:41:0x0152, B:43:0x015c, B:45:0x016e, B:51:0x0190, B:55:0x01a9, B:54:0x019f, B:47:0x017b, B:33:0x00b7), top: B:156:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x018e  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a9 A[Catch: all -> 0x011a, TRY_LEAVE, TryCatch #16 {all -> 0x011a, blocks: (B:34:0x00cc, B:36:0x00d4, B:39:0x0121, B:41:0x0152, B:43:0x015c, B:45:0x016e, B:51:0x0190, B:55:0x01a9, B:54:0x019f, B:47:0x017b, B:33:0x00b7), top: B:156:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0219 A[Catch: all -> 0x0242, TryCatch #1 {all -> 0x0242, blocks: (B:69:0x0211, B:71:0x0219, B:73:0x0221, B:76:0x0245, B:77:0x024e, B:79:0x0256, B:110:0x0305, B:111:0x0339, B:115:0x0350, B:114:0x0348, B:94:0x02a8, B:96:0x02b0, B:68:0x01f9), top: B:128:0x01f9, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0221 A[Catch: all -> 0x0242, TryCatch #1 {all -> 0x0242, blocks: (B:69:0x0211, B:71:0x0219, B:73:0x0221, B:76:0x0245, B:77:0x024e, B:79:0x0256, B:110:0x0305, B:111:0x0339, B:115:0x0350, B:114:0x0348, B:94:0x02a8, B:96:0x02b0, B:68:0x01f9), top: B:128:0x01f9, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x024e A[Catch: all -> 0x0242, TryCatch #1 {all -> 0x0242, blocks: (B:69:0x0211, B:71:0x0219, B:73:0x0221, B:76:0x0245, B:77:0x024e, B:79:0x0256, B:110:0x0305, B:111:0x0339, B:115:0x0350, B:114:0x0348, B:94:0x02a8, B:96:0x02b0, B:68:0x01f9), top: B:128:0x01f9, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0256 A[Catch: all -> 0x0242, TRY_LEAVE, TryCatch #1 {all -> 0x0242, blocks: (B:69:0x0211, B:71:0x0219, B:73:0x0221, B:76:0x0245, B:77:0x024e, B:79:0x0256, B:110:0x0305, B:111:0x0339, B:115:0x0350, B:114:0x0348, B:94:0x02a8, B:96:0x02b0, B:68:0x01f9), top: B:128:0x01f9, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0283  */
    /* JADX WARN: Code duplicated, block: B:85:0x028b A[Catch: all -> 0x02a0, TryCatch #0 {all -> 0x02a0, blocks: (B:83:0x0285, B:85:0x028b, B:87:0x0297), top: B:126:0x0285 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x02a2  */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x0221, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x0256, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private final void handleRemoteMessage(Context context, Intent intent) {
        String str;
        String str2;
        String str3;
        Context context2;
        TaoBaseService.ExtraInfo extraInfo;
        String stringExtra;
        String str4;
        String stringExtra2;
        MsgDO msgDO;
        String str5;
        String str6;
        CharSequence charSequence;
        int i;
        String stringExtra3;
        String stringExtra4;
        String encryptedMsg;
        String str7 = AgooConstants.MESSAGE_FROM_APPKEY;
        try {
            String stringExtra5 = intent.getStringExtra("id");
            String stringExtra6 = intent.getStringExtra("body");
            String stringExtra7 = intent.getStringExtra("type");
            String stringExtra8 = intent.getStringExtra(AgooConstants.MESSAGE_SOURCE);
            String stringExtra9 = intent.getStringExtra(AgooConstants.MESSAGE_REPORT);
            String stringExtra10 = intent.getStringExtra(AgooConstants.MESSAGE_ENCRYPTED);
            String stringExtra11 = intent.getStringExtra(AgooConstants.MESSAGE_EXT);
            try {
                String stringExtra12 = intent.getStringExtra(AgooConstants.MESSAGE_ORI);
                try {
                    str3 = "messageId=";
                    context2 = context;
                    try {
                        getTrace(context2, intent.getLongExtra(AgooConstants.MESSAGE_TRACE, -1L));
                        Bundle bundleExtra = intent.getBundleExtra(AgooConstants.MESSAGE_AGOO_BUNDLE);
                        extraInfo = bundleExtra != null ? (TaoBaseService.ExtraInfo) bundleExtra.getSerializable(AgooConstants.MESSAGE_ACCS_EXTRA) : null;
                        try {
                            stringExtra = intent.getStringExtra("source");
                            try {
                                if (TextUtils.isEmpty(stringExtra)) {
                                    stringExtra = "oldsdk";
                                }
                                stringExtra2 = intent.getStringExtra(AgooConstants.MESSAGE_FROM_APPKEY);
                                str7 = AgooConstants.MESSAGE_FROM_APPKEY;
                                str4 = TAG;
                            } catch (Throwable th) {
                                th = th;
                                str7 = AgooConstants.MESSAGE_FROM_APPKEY;
                                try {
                                    str4 = TAG;
                                    ALog.e(str4, "_trace,t=" + th, new Object[0]);
                                    stringExtra2 = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    str = "agoo_arrive";
                                    str2 = AgooConstants.MESSAGE_SOURCE_ACCS;
                                    AppMonitorAdapter.commitCount(str2, str, "arrive_exception" + th.toString(), 0.0d);
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            stringExtra = null;
                            str4 = TAG;
                            ALog.e(str4, "_trace,t=" + th, new Object[0]);
                            stringExtra2 = null;
                            if (ALog.isPrintLog(ALog.Level.I)) {
                                ALog.i(str4, "handleRemoteMessage", new Object[]{"message", stringExtra6, "source", stringExtra8, "msgId", stringExtra5, "utdid", AdapterUtilityImpl.getDeviceId(context2), "fromPkg", stringExtra, str7, stringExtra2});
                            }
                            msgDO = new MsgDO();
                            msgDO.msgIds = stringExtra5;
                            msgDO.extData = stringExtra11;
                            msgDO.messageSource = stringExtra8;
                            msgDO.msgStatus = "4";
                            msgDO.reportStr = stringExtra9;
                            msgDO.fromPkg = stringExtra;
                            msgDO.fromAppkey = stringExtra2;
                            msgDO.isStartProc = AdapterGlobalClientInfo.isFirstStartProc();
                            msgDO.notifyEnable = AdapterUtilityImpl.isNotificationEnabled(this.mContext);
                            msgDO.triggerType = OrangeAdapter.getADaemonTriggerType(this.mContext);
                            if (TextUtils.isEmpty(stringExtra6)) {
                                str5 = stringExtra6;
                            } else {
                                if (!Integer.toString(4).equals(stringExtra10)) {
                                    ALog.e(str4, "msg encrypted flag not exist~~", new Object[0]);
                                    try {
                                        msgDO.errorCode = AgooConstants.REPORT_NOT_ENCRYPT;
                                        this.notifyManager.report(msgDO, extraInfo);
                                        return;
                                    } catch (Throwable unused) {
                                        return;
                                    }
                                }
                                ALog.i(str4, "message is encrypted, attemp to decrypt msg", new Object[0]);
                                encryptedMsg = AgooFactory.parseEncryptedMsg(stringExtra6);
                                if (TextUtils.isEmpty(encryptedMsg)) {
                                    msgDO.errorCode = AgooConstants.REPORT_ENCRYPT_FAIL;
                                    this.notifyManager.handlerACKMessage(msgDO, extraInfo);
                                    return;
                                }
                                str5 = encryptedMsg;
                            }
                            if (TextUtils.isEmpty(str5)) {
                                try {
                                    msgDO.errorCode = AgooConstants.REPORT_MESSAGE_NULL;
                                    this.notifyManager.report(msgDO, extraInfo);
                                } catch (Throwable unused2) {
                                }
                                ALog.e(str4, "handleMessage--->[null]", new Object[0]);
                                return;
                            }
                            intent.putExtra("body", str5);
                            try {
                                this.notifyManager.report(msgDO, extraInfo);
                                this.messageService.addAccsMessage(stringExtra5, stringExtra12, "0");
                                str6 = str3;
                                try {
                                    UTMini.getInstance().commitEvent(19999, "Page_Push", "agoo_arrive_id", (Object) null, (Object) null, new String[]{null, str6 + msgDO.msgIds});
                                    str = "agoo_arrive";
                                    str2 = AgooConstants.MESSAGE_SOURCE_ACCS;
                                    try {
                                        AppMonitorAdapter.commitCount(str2, str, "arrive", 0.0d);
                                    } catch (Throwable th4) {
                                        th = th4;
                                        try {
                                            ALog.e(str4, "report message Throwable--->t=" + th.toString(), new Object[0]);
                                        } catch (Throwable th5) {
                                            th = th5;
                                            AppMonitorAdapter.commitCount(str2, str, "arrive_exception" + th.toString(), 0.0d);
                                            return;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    str = "agoo_arrive";
                                    str2 = AgooConstants.MESSAGE_SOURCE_ACCS;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                str = "agoo_arrive";
                                str2 = AgooConstants.MESSAGE_SOURCE_ACCS;
                                str6 = str3;
                            }
                            if (this.messageService.hasMessageDuplicate(stringExtra5)) {
                                if (ALog.isPrintLog(ALog.Level.I)) {
                                    ALog.i(str4, "handleRemoteMessage hasMessageDuplicate,messageId=" + stringExtra5 + ",utdid=" + AdapterUtilityImpl.getDeviceId(context2), new Object[0]);
                                }
                                AppMonitorAdapter.commitCount(str2, str, "arrive_dup", 0.0d);
                                return;
                            }
                            if (ALog.isPrintLog(ALog.Level.I)) {
                                ALog.i(str4, "handleMessage--->[" + str5 + "],[" + stringExtra8 + "]", new Object[0]);
                            }
                            try {
                                stringExtra4 = intent.getStringExtra(AgooConstants.MESSAGE_DUPLICATE);
                                if (TextUtils.isEmpty(stringExtra4)) {
                                    charSequence = "1";
                                } else {
                                    charSequence = "1";
                                    try {
                                        if (TextUtils.equals(stringExtra4, charSequence)) {
                                            AppMonitorAdapter.commitCount(str2, str, "arrive_dupbody", 0.0d);
                                            return;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        if (ALog.isPrintLog(ALog.Level.E)) {
                                            ALog.e(str4, "hasMessageDuplicate message,e=" + th.toString(), new Object[0]);
                                        }
                                    }
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                charSequence = "1";
                            }
                            try {
                                i = Integer.parseInt(intent.getStringExtra(AgooConstants.MESSAGE_NOTIFICATION));
                            } catch (Throwable unused3) {
                                i = -1;
                            }
                            String name = "";
                            try {
                                stringExtra3 = intent.getStringExtra(AgooConstants.MESSAGE_HAS_TEST);
                                try {
                                    if (TextUtils.isEmpty(stringExtra3)) {
                                    }
                                    stringExtra3 = stringExtra7;
                                    name = getClass().getName();
                                } catch (Throwable unused4) {
                                }
                            } catch (Throwable unused5) {
                                stringExtra3 = stringExtra7;
                            }
                            this.messageService.addMessage(stringExtra5, str5, stringExtra3, i);
                            UTMini.getInstance().commitEvent(19999, "Page_Push", "agoo_arrive_real_id", (Object) null, (Object) null, new String[]{null, str6 + msgDO.msgIds});
                            AppMonitorAdapter.commitCount(str2, str, "arrive_real_".concat(name), 0.0d);
                            try {
                                intent.getExtras().setClassLoader(NetPerformanceMonitor.class.getClassLoader());
                            } catch (Exception e) {
                                ALog.e(str4, "get NetPerformanceMonitor Error:", e, new Object[0]);
                            }
                            onMessage(context, intent);
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        extraInfo = null;
                        stringExtra = null;
                        str4 = TAG;
                        ALog.e(str4, "_trace,t=" + th, new Object[0]);
                        stringExtra2 = null;
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.i(str4, "handleRemoteMessage", new Object[]{"message", stringExtra6, "source", stringExtra8, "msgId", stringExtra5, "utdid", AdapterUtilityImpl.getDeviceId(context2), "fromPkg", stringExtra, str7, stringExtra2});
                        }
                        msgDO = new MsgDO();
                        msgDO.msgIds = stringExtra5;
                        msgDO.extData = stringExtra11;
                        msgDO.messageSource = stringExtra8;
                        msgDO.msgStatus = "4";
                        msgDO.reportStr = stringExtra9;
                        msgDO.fromPkg = stringExtra;
                        msgDO.fromAppkey = stringExtra2;
                        msgDO.isStartProc = AdapterGlobalClientInfo.isFirstStartProc();
                        msgDO.notifyEnable = AdapterUtilityImpl.isNotificationEnabled(this.mContext);
                        msgDO.triggerType = OrangeAdapter.getADaemonTriggerType(this.mContext);
                        if (TextUtils.isEmpty(stringExtra6)) {
                            str5 = stringExtra6;
                        } else if (!Integer.toString(4).equals(stringExtra10)) {
                            ALog.e(str4, "msg encrypted flag not exist~~", new Object[0]);
                            msgDO.errorCode = AgooConstants.REPORT_NOT_ENCRYPT;
                            this.notifyManager.report(msgDO, extraInfo);
                            return;
                        } else {
                            ALog.i(str4, "message is encrypted, attemp to decrypt msg", new Object[0]);
                            encryptedMsg = AgooFactory.parseEncryptedMsg(stringExtra6);
                            if (TextUtils.isEmpty(encryptedMsg)) {
                                msgDO.errorCode = AgooConstants.REPORT_ENCRYPT_FAIL;
                                this.notifyManager.handlerACKMessage(msgDO, extraInfo);
                                return;
                            }
                            str5 = encryptedMsg;
                        }
                        if (TextUtils.isEmpty(str5)) {
                            msgDO.errorCode = AgooConstants.REPORT_MESSAGE_NULL;
                            this.notifyManager.report(msgDO, extraInfo);
                            ALog.e(str4, "handleMessage--->[null]", new Object[0]);
                            return;
                        }
                        intent.putExtra("body", str5);
                        this.notifyManager.report(msgDO, extraInfo);
                        this.messageService.addAccsMessage(stringExtra5, stringExtra12, "0");
                        str6 = str3;
                        UTMini.getInstance().commitEvent(19999, "Page_Push", "agoo_arrive_id", (Object) null, (Object) null, new String[]{null, str6 + msgDO.msgIds});
                        str = "agoo_arrive";
                        str2 = AgooConstants.MESSAGE_SOURCE_ACCS;
                        AppMonitorAdapter.commitCount(str2, str, "arrive", 0.0d);
                        if (this.messageService.hasMessageDuplicate(stringExtra5)) {
                            if (ALog.isPrintLog(ALog.Level.I)) {
                                ALog.i(str4, "handleRemoteMessage hasMessageDuplicate,messageId=" + stringExtra5 + ",utdid=" + AdapterUtilityImpl.getDeviceId(context2), new Object[0]);
                            }
                            AppMonitorAdapter.commitCount(str2, str, "arrive_dup", 0.0d);
                            return;
                        }
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.i(str4, "handleMessage--->[" + str5 + "],[" + stringExtra8 + "]", new Object[0]);
                        }
                        stringExtra4 = intent.getStringExtra(AgooConstants.MESSAGE_DUPLICATE);
                        if (TextUtils.isEmpty(stringExtra4)) {
                            charSequence = "1";
                            if (TextUtils.equals(stringExtra4, charSequence)) {
                                AppMonitorAdapter.commitCount(str2, str, "arrive_dupbody", 0.0d);
                                return;
                            }
                        } else {
                            charSequence = "1";
                        }
                        i = Integer.parseInt(intent.getStringExtra(AgooConstants.MESSAGE_NOTIFICATION));
                        String name2 = "";
                        stringExtra3 = intent.getStringExtra(AgooConstants.MESSAGE_HAS_TEST);
                        if (TextUtils.isEmpty(stringExtra3)) {
                        }
                        stringExtra3 = stringExtra7;
                        name2 = getClass().getName();
                        this.messageService.addMessage(stringExtra5, str5, stringExtra3, i);
                        UTMini.getInstance().commitEvent(19999, "Page_Push", "agoo_arrive_real_id", (Object) null, (Object) null, new String[]{null, str6 + msgDO.msgIds});
                        AppMonitorAdapter.commitCount(str2, str, "arrive_real_".concat(name2), 0.0d);
                        intent.getExtras().setClassLoader(NetPerformanceMonitor.class.getClassLoader());
                        onMessage(context, intent);
                    }
                } catch (Throwable th11) {
                    th = th11;
                    str3 = "messageId=";
                    context2 = context;
                }
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.i(str4, "handleRemoteMessage", new Object[]{"message", stringExtra6, "source", stringExtra8, "msgId", stringExtra5, "utdid", AdapterUtilityImpl.getDeviceId(context2), "fromPkg", stringExtra, str7, stringExtra2});
                }
                msgDO = new MsgDO();
                msgDO.msgIds = stringExtra5;
                msgDO.extData = stringExtra11;
                msgDO.messageSource = stringExtra8;
                msgDO.msgStatus = "4";
                msgDO.reportStr = stringExtra9;
                msgDO.fromPkg = stringExtra;
                msgDO.fromAppkey = stringExtra2;
                msgDO.isStartProc = AdapterGlobalClientInfo.isFirstStartProc();
                msgDO.notifyEnable = AdapterUtilityImpl.isNotificationEnabled(this.mContext);
                msgDO.triggerType = OrangeAdapter.getADaemonTriggerType(this.mContext);
                if (TextUtils.isEmpty(stringExtra6)) {
                    str5 = stringExtra6;
                } else if (!Integer.toString(4).equals(stringExtra10)) {
                    ALog.e(str4, "msg encrypted flag not exist~~", new Object[0]);
                    msgDO.errorCode = AgooConstants.REPORT_NOT_ENCRYPT;
                    this.notifyManager.report(msgDO, extraInfo);
                    return;
                } else {
                    ALog.i(str4, "message is encrypted, attemp to decrypt msg", new Object[0]);
                    encryptedMsg = AgooFactory.parseEncryptedMsg(stringExtra6);
                    if (TextUtils.isEmpty(encryptedMsg)) {
                        msgDO.errorCode = AgooConstants.REPORT_ENCRYPT_FAIL;
                        this.notifyManager.handlerACKMessage(msgDO, extraInfo);
                        return;
                    }
                    str5 = encryptedMsg;
                }
                if (TextUtils.isEmpty(str5)) {
                    msgDO.errorCode = AgooConstants.REPORT_MESSAGE_NULL;
                    this.notifyManager.report(msgDO, extraInfo);
                    ALog.e(str4, "handleMessage--->[null]", new Object[0]);
                    return;
                }
                intent.putExtra("body", str5);
                this.notifyManager.report(msgDO, extraInfo);
                this.messageService.addAccsMessage(stringExtra5, stringExtra12, "0");
                str6 = str3;
                UTMini.getInstance().commitEvent(19999, "Page_Push", "agoo_arrive_id", (Object) null, (Object) null, new String[]{null, str6 + msgDO.msgIds});
                str = "agoo_arrive";
                str2 = AgooConstants.MESSAGE_SOURCE_ACCS;
                AppMonitorAdapter.commitCount(str2, str, "arrive", 0.0d);
                if (this.messageService.hasMessageDuplicate(stringExtra5)) {
                    if (ALog.isPrintLog(ALog.Level.I)) {
                        ALog.i(str4, "handleRemoteMessage hasMessageDuplicate,messageId=" + stringExtra5 + ",utdid=" + AdapterUtilityImpl.getDeviceId(context2), new Object[0]);
                    }
                    AppMonitorAdapter.commitCount(str2, str, "arrive_dup", 0.0d);
                    return;
                }
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.i(str4, "handleMessage--->[" + str5 + "],[" + stringExtra8 + "]", new Object[0]);
                }
                stringExtra4 = intent.getStringExtra(AgooConstants.MESSAGE_DUPLICATE);
                if (TextUtils.isEmpty(stringExtra4)) {
                    charSequence = "1";
                    if (TextUtils.equals(stringExtra4, charSequence) && this.messageService.hasMessageDuplicate(stringExtra5, str5.hashCode())) {
                        AppMonitorAdapter.commitCount(str2, str, "arrive_dupbody", 0.0d);
                        return;
                    }
                } else {
                    charSequence = "1";
                }
                i = Integer.parseInt(intent.getStringExtra(AgooConstants.MESSAGE_NOTIFICATION));
                String name3 = "";
                stringExtra3 = intent.getStringExtra(AgooConstants.MESSAGE_HAS_TEST);
                if (TextUtils.isEmpty(stringExtra3) && TextUtils.equals(stringExtra3, charSequence)) {
                    this.messageService.addMessage(stringExtra5, str5, stringExtra7, i);
                    AppMonitorAdapter.commitCount(str2, str, "arrive_test", 0.0d);
                    return;
                } else {
                    stringExtra3 = stringExtra7;
                    name3 = getClass().getName();
                }
                this.messageService.addMessage(stringExtra5, str5, stringExtra3, i);
                UTMini.getInstance().commitEvent(19999, "Page_Push", "agoo_arrive_real_id", (Object) null, (Object) null, new String[]{null, str6 + msgDO.msgIds});
                AppMonitorAdapter.commitCount(str2, str, "arrive_real_".concat(name3), 0.0d);
                intent.getExtras().setClassLoader(NetPerformanceMonitor.class.getClassLoader());
                onMessage(context, intent);
            } catch (Throwable th12) {
                th = th12;
                str2 = AgooConstants.MESSAGE_SOURCE_ACCS;
                str = "agoo_arrive";
            }
        } catch (Throwable th13) {
            th = th13;
            str = "agoo_arrive";
            str2 = AgooConstants.MESSAGE_SOURCE_ACCS;
        }
    }

    private final void handleRemovePackage(Context context, Intent intent) {
        if (intent == null || context == null) {
            return;
        }
        Uri data = intent.getData();
        String schemeSpecificPart = data != null ? data.getSchemeSpecificPart() : null;
        if (TextUtils.isEmpty(schemeSpecificPart)) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.d(TAG, "handleRemovePackage---->[replacing:" + booleanExtra + "],uninstallPack=" + schemeSpecificPart, new Object[0]);
        }
        if (booleanExtra) {
            return;
        }
        this.notifyManager.doUninstall(schemeSpecificPart, booleanExtra);
    }

    public static final void runIntentInService(Context context, Intent intent, String str) {
        try {
            intent.setClassName(context, str);
            context.startService(intent);
        } catch (Throwable th) {
            ALog.w(TAG, "runIntentInService", th, new Object[0]);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (!isBinded) {
            isBinded = true;
            getApplicationContext().bindService(new Intent(getApplication(), getClass()), new ServiceConnection() { // from class: org.android.agoo.control.BaseIntentService.2
                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                }
            }, 1);
        }
        return this.messenger.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.control.BaseIntentService.3
            @Override // java.lang.Runnable
            public void run() {
                AdapterGlobalClientInfo.mStartServiceTimes.incrementAndGet();
                BaseIntentService.this.notifyManager = new NotifManager();
                BaseIntentService.this.notifyManager.init(BaseIntentService.this.getApplicationContext());
                BaseIntentService.this.messageService = new MessageService();
                BaseIntentService.this.messageService.init(BaseIntentService.this.getApplicationContext());
                BaseIntentService.this.agooFactory = new AgooFactory();
                BaseIntentService.this.agooFactory.init(BaseIntentService.this.getApplicationContext(), BaseIntentService.this.notifyManager, BaseIntentService.this.messageService);
            }
        });
    }

    public abstract void onError(Context context, String str);

    public void onHandleIntent(Intent intent) {
        this.mContext = getApplicationContext();
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        String agooCommand = IntentUtil.getAgooCommand(this.mContext);
        String thirdPushCommand = IntentUtil.getThirdPushCommand(this.mContext);
        StringBuilder sbC = i.c("onHandleIntent,action=", action, ",agooCommand=", agooCommand, ",mipushCommand=");
        sbC.append(thirdPushCommand);
        ALog.i(TAG, sbC.toString(), new Object[0]);
        try {
            if (TextUtils.equals(action, agooCommand)) {
                String stringExtra = intent.getStringExtra("command");
                ALog.d(TAG, "actionCommand --->[" + stringExtra + "]", new Object[0]);
                if (TextUtils.equals(stringExtra, AgooConstants.AGOO_COMMAND_MESSAGE_READED) || TextUtils.equals(stringExtra, AgooConstants.AGOO_COMMAND_MESSAGE_DELETED)) {
                    onUserCommand(this.mContext, intent);
                }
            } else if (TextUtils.equals(action, thirdPushCommand)) {
                String stringExtra2 = intent.getStringExtra("command");
                String stringExtra3 = intent.getStringExtra(AgooConstants.THIRD_PUSH_ID);
                if (TextUtils.equals(stringExtra2, AgooConstants.AGOO_COMMAND_MIPUSHID_REPORT)) {
                    this.notifyManager.reportThirdPushToken(stringExtra3, "MI_TOKEN", false);
                } else if (TextUtils.equals(stringExtra2, AgooConstants.AGOO_COMMAND_HUAWEIPUSHID_REPORT)) {
                    ALog.d(TAG, "HW_TOKEN report begin..regid=" + stringExtra3, new Object[0]);
                    this.notifyManager.reportThirdPushToken(stringExtra3, "HW_TOKEN", false);
                } else if (TextUtils.equals(stringExtra2, AgooConstants.AGOO_COMMAND_GCMIPUSHID_REPORT)) {
                    ALog.i(TAG, "GCM_TOKEN report begin..regid=" + stringExtra3, new Object[0]);
                    this.notifyManager.reportThirdPushToken(stringExtra3, "gcm", false);
                } else if (TextUtils.equals(stringExtra2, AgooConstants.AGOO_COMMAND_HONORPUSHID_REPORT)) {
                    ALog.i(TAG, "HONOR_TOKEN report begin..regid=" + stringExtra3, new Object[0]);
                    this.notifyManager.reportThirdPushToken(stringExtra3, "HONOR_TOKEN", false);
                }
            } else if (action.equals(AgooConstants.INTENT_FROM_AGOO_MESSAGE)) {
                handleRemoteMessage(this.mContext, intent);
            } else if ("android.intent.action.PACKAGE_REMOVED".equals(action)) {
                handleRemovePackage(this.mContext, intent);
            } else if (TextUtils.equals(action, AgooConstants.INTENT_FROM_AGOO_REPORT) || TextUtils.equals(action, "android.net.conn.CONNECTIVITY_CHANGE") || TextUtils.equals(action, "android.intent.action.BOOT_COMPLETED") || TextUtils.equals(action, "android.intent.action.PACKAGE_ADDED") || TextUtils.equals(action, "android.intent.action.PACKAGE_REPLACED") || TextUtils.equals(action, "android.intent.action.USER_PRESENT") || TextUtils.equals(action, "android.intent.action.ACTION_POWER_CONNECTED") || TextUtils.equals(action, "android.intent.action.ACTION_POWER_DISCONNECTED")) {
                try {
                    ALog.i(TAG, "is report cache msg,Config.isReportCacheMsg(mContext)=" + Config.isReportCacheMsg(this.mContext), new Object[0]);
                    if (Config.isReportCacheMsg(this.mContext) && AdapterUtilityImpl.isNetworkConnected(this.mContext)) {
                        Config.clearReportTimes(this.mContext);
                        this.agooFactory.reportCacheMsg();
                        this.messageService.deleteCacheMessage();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (ALog.isPrintLog(ALog.Level.I)) {
                        ALog.i(TAG, "is clear all msg=" + Config.isClearTime(this.mContext, jCurrentTimeMillis), new Object[0]);
                    }
                    if (Config.isClearTime(this.mContext, jCurrentTimeMillis)) {
                        Config.setClearTimes(this.mContext, jCurrentTimeMillis);
                        this.messageService.deleteCacheMessage();
                    }
                } catch (Throwable th) {
                    ALog.e(TAG, "reportCacheMsg", th, new Object[0]);
                }
            }
        } catch (Throwable th2) {
            try {
                if (ALog.isPrintLog(ALog.Level.E)) {
                    ALog.e(TAG, "onHandleIntent deal error", th2, new Object[0]);
                }
            } finally {
                AdapterGlobalClientInfo.mStartServiceTimes.incrementAndGet();
            }
        }
    }

    public abstract void onMessage(Context context, Intent intent);

    public abstract void onRegistered(Context context, String str);

    @Override // android.app.Service
    public int onStartCommand(final Intent intent, int i, int i2) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.agoo.control.BaseIntentService.4
            @Override // java.lang.Runnable
            public void run() {
                BaseIntentService.this.onHandleIntent(intent);
            }
        });
        return 2;
    }

    public void onUserCommand(Context context, Intent intent) {
    }
}
