package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.appcompat.view.menu.c;
import com.aliexpress.framework.pojo.b;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.IAgooAppReceiver;
import com.taobao.accs.IAppReceiver;
import com.taobao.accs.IAppReceiverV1;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AccsHandler;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.aranger.exception.IPCException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.Config;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MsgDistribute {
    private static final String KEY_ROUTING_ACK = "routingAck";
    private static final String KEY_ROUTING_MSG = "routingMsg";
    private static final long MIN_SPACE = 5242880;
    private static final String TAG = "MsgDistribute";
    private static volatile MsgDistribute instance;
    private static Set<String> mRoutingDataIds;

    public static void distribMessage(final Context context, final Intent intent) {
        try {
            String stringExtra = intent.getStringExtra(Constants.KEY_DATA_ID);
            String stringExtra2 = intent.getStringExtra(Constants.KEY_SERVICE_ID);
            if (ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(stringExtra2)) {
                ALog.e(TAG, "distribMessage", Constants.KEY_DATA_ID, stringExtra);
            }
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.data.MsgDistribute.1
                @Override // java.lang.Runnable
                public void run() {
                    MsgDistribute.getInstance().distribute(context, intent);
                }
            });
        } catch (Throwable th) {
            ALog.e(TAG, "distribMessage", th, new Object[0]);
            UTMini.getInstance().commitEvent(66001, "MsgToBuss8", "distribMessage" + th.toString(), Integer.valueOf(Constants.SDK_VERSION_CODE));
        }
    }

    public static MsgDistribute getInstance() {
        if (instance == null) {
            synchronized (MsgDistribute.class) {
                try {
                    if (instance == null) {
                        instance = new MsgDistribute();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0159 A[Catch: IPCException -> 0x014c, TryCatch #6 {IPCException -> 0x014c, blocks: (B:65:0x0124, B:80:0x0151, B:82:0x0159, B:83:0x015d, B:75:0x0146), top: B:107:0x0124 }] */
    private void handleControlMsg(Context context, Intent intent, String str, String str2, int i, String str3, String str4, String str5, IAppReceiver iAppReceiver, int i2) {
        String str6;
        String string;
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.d(TAG, "handleControlMsg", Constants.KEY_CONFIG_TAG, str, Constants.KEY_DATA_ID, str5, Constants.KEY_SERVICE_ID, str4, Constants.KEY_COMMAND, Integer.valueOf(i), "errorCode", Integer.valueOf(i2), "appReceiver", iAppReceiver == null ? null : iAppReceiver.getClass().getName());
        }
        if (iAppReceiver != null) {
            if (i == 1) {
                try {
                    if (iAppReceiver instanceof IAppReceiverV1) {
                        ((IAppReceiverV1) iAppReceiver).onBindApp(i2, Config.getDeviceToken(context));
                    } else {
                        iAppReceiver.onBindApp(i2);
                    }
                } catch (IPCException e) {
                    ALog.e(TAG, "handleControlMsg onBindApp", e, new Object[0]);
                }
            } else if (i == 2) {
                if (i2 == 200) {
                    UtilityImpl.disableService(context);
                }
                try {
                    iAppReceiver.onUnbindApp(i2);
                } catch (IPCException e2) {
                    ALog.e(TAG, "handleControlMsg onUnbindApp", e2, new Object[0]);
                }
            } else if (i == 3) {
                try {
                    iAppReceiver.onBindUser(str3, i2);
                } catch (IPCException e3) {
                    ALog.e(TAG, "handleControlMsg onBindUser", e3, new Object[0]);
                }
            } else if (i == 4) {
                try {
                    iAppReceiver.onUnbindUser(i2);
                } catch (IPCException e4) {
                    ALog.e(TAG, "handleControlMsg onUnbindUser", e4, new Object[0]);
                }
            } else if (i != 100) {
                if (i == 101 && TextUtils.isEmpty(str4)) {
                    ALog.d(TAG, "handleControlMsg serviceId isEmpty", new Object[0]);
                    byte[] byteArrayExtra = intent.getByteArrayExtra("data");
                    if (byteArrayExtra != null) {
                        try {
                            iAppReceiver.onData(str3, str5, byteArrayExtra);
                        } catch (IPCException e5) {
                            ALog.e(TAG, "handleControlMsg onData", e5, new Object[0]);
                        }
                    }
                }
            } else if (TextUtils.isEmpty(str4)) {
                try {
                    iAppReceiver.onSendData(str5, i2);
                } catch (IPCException e6) {
                    ALog.e(TAG, "handleControlMsg onSendData", e6, new Object[0]);
                }
            }
        }
        if (i != 1 || GlobalClientInfo.mAgooAppReceiver == null || str2 == null || !str2.equals(Config.getAgooAppKey(context))) {
            if (iAppReceiver != null || i == 100 || i == 104 || i == 103) {
                return;
            }
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str4, "1", "appReceiver null return");
            UTMini uTMini = UTMini.getInstance();
            String strA = c.a(i, "commandId=");
            StringBuilder sbD = b.d(i2, "serviceId=", str4, " errorCode=", " dataId=");
            sbD.append(str5);
            uTMini.commitEvent(66001, "MsgToBuss7", strA, sbD.toString(), Integer.valueOf(Constants.SDK_VERSION_CODE));
            return;
        }
        ALog.d(TAG, "handleControlMsg agoo receiver onBindApp", new Object[0]);
        try {
            if (intent.getByteArrayExtra("data") != null) {
                try {
                    str6 = null;
                    try {
                        string = JsonUtility.getString(new JSONObject(new String(intent.getByteArrayExtra("data"))), "deviceToken", null);
                    } catch (Throwable th) {
                        th = th;
                        ALog.e(TAG, "handleControlMsg onBindApp", th, new Object[0]);
                        string = str6;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str6 = null;
                }
                IAgooAppReceiver iAgooAppReceiver = GlobalClientInfo.mAgooAppReceiver;
                if (OrangeAdapter.isRegIdSwitchEnableAndValid(context)) {
                    string = Config.getDeviceToken(context);
                }
                iAgooAppReceiver.onBindApp(i2, string);
            }
            str6 = null;
            string = str6;
            IAgooAppReceiver iAgooAppReceiver2 = GlobalClientInfo.mAgooAppReceiver;
            if (OrangeAdapter.isRegIdSwitchEnableAndValid(context)) {
                string = Config.getDeviceToken(context);
            }
            iAgooAppReceiver2.onBindApp(i2, string);
        } catch (IPCException e7) {
            ALog.e(TAG, "handleControlMsg onBindApp", e7, new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0096  */
    private boolean handleRoutingMsg(Context context, final Intent intent, final String str, final String str2, String str3) {
        AccsClientConfig configByTag = !TextUtils.isEmpty(str3) ? AccsClientConfig.getConfigByTag(str3) : null;
        if (context.getPackageName().equals(intent.getPackage())) {
            return false;
        }
        if (configByTag != null) {
            try {
                if (configByTag.isPullUpEnable()) {
                    ALog.e(TAG, "start MsgDistributeService", "receive pkg", context.getPackageName(), "target pkg", intent.getPackage(), Constants.KEY_SERVICE_ID, str2);
                    intent.setClassName(intent.getPackage(), AdapterUtilityImpl.msgService);
                    intent.putExtra(KEY_ROUTING_MSG, true);
                    intent.putExtra("packageName", context.getPackageName());
                    IntentDispatch.dispatchIntent(context, intent);
                    if (mRoutingDataIds == null) {
                        mRoutingDataIds = new HashSet();
                    }
                    mRoutingDataIds.add(str);
                    try {
                        ThreadPoolExecutorFactory.schedule(new Runnable() { // from class: com.taobao.accs.data.MsgDistribute.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (MsgDistribute.mRoutingDataIds == null || !MsgDistribute.mRoutingDataIds.contains(str)) {
                                    return;
                                }
                                ALog.e(MsgDistribute.TAG, "routing msg time out, try election", Constants.KEY_DATA_ID, str, Constants.KEY_SERVICE_ID, str2);
                                MsgDistribute.mRoutingDataIds.remove(str);
                                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_MSG_ROUTING_RATE, "", "timeout", "pkg:" + intent.getPackage());
                            }
                        }, 10L, TimeUnit.SECONDS);
                    } catch (Throwable th) {
                        th = th;
                        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_MSG_ROUTING_RATE, "", "exception", th.toString());
                        ALog.e(TAG, "routing msg error, try election", th, Constants.KEY_SERVICE_ID, str2, Constants.KEY_DATA_ID, str);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return true;
    }

    private boolean handleRoutingMsgAck(Context context, Intent intent, String str, String str2) {
        boolean z;
        boolean booleanExtra = intent.getBooleanExtra(KEY_ROUTING_ACK, false);
        boolean booleanExtra2 = intent.getBooleanExtra(KEY_ROUTING_MSG, false);
        if (booleanExtra) {
            ALog.e(TAG, "recieve routiong ack", Constants.KEY_DATA_ID, str, Constants.KEY_SERVICE_ID, str2);
            Set<String> set = mRoutingDataIds;
            if (set != null) {
                set.remove(str);
            }
            AppMonitorAdapter.commitAlarmSuccess("accs", BaseMonitor.ALARM_MSG_ROUTING_RATE, "");
            z = true;
        } else {
            z = false;
        }
        if (booleanExtra2) {
            try {
                String stringExtra = intent.getStringExtra("packageName");
                ALog.e(TAG, "send routiong ack", Constants.KEY_DATA_ID, str, "to pkg", stringExtra, Constants.KEY_SERVICE_ID, str2);
                Intent intent2 = new Intent(Constants.ACTION_COMMAND);
                intent2.putExtra(Constants.KEY_COMMAND, 106);
                intent2.setClassName(stringExtra, AdapterUtilityImpl.channelService);
                intent2.putExtra(KEY_ROUTING_ACK, true);
                intent2.putExtra("packageName", stringExtra);
                intent2.putExtra(Constants.KEY_DATA_ID, str);
                IntentDispatch.dispatchIntent(context, intent2);
                return z;
            } catch (Throwable th) {
                ALog.e(TAG, "send routing ack", th, Constants.KEY_SERVICE_ID, str2);
            }
        }
        return z;
    }

    public boolean checkSpace(int i, String str, String str2) {
        if (i != 100 && !GlobalClientInfo.AGOO_SERVICE_ID.equals(str)) {
            long usableSpace = UtilityImpl.getUsableSpace();
            if (usableSpace != -1 && usableSpace <= MIN_SPACE) {
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "space low");
                ALog.e(TAG, "user space low, don't distribute", "size", Long.valueOf(usableSpace), Constants.KEY_SERVICE_ID, str);
                return true;
            }
        }
        return false;
    }

    public void distribute(Context context, Intent intent) {
        int intExtra;
        char c;
        String str;
        int i;
        String str2 = "accs";
        System.currentTimeMillis();
        String str3 = Constants.KEY_DATA_ID;
        String stringExtra = intent.getStringExtra(Constants.KEY_DATA_ID);
        String str4 = Constants.KEY_SERVICE_ID;
        String stringExtra2 = intent.getStringExtra(Constants.KEY_SERVICE_ID);
        String action = intent.getAction();
        boolean zIsEmpty = TextUtils.isEmpty(action);
        Integer numValueOf = Integer.valueOf(Constants.SDK_VERSION_CODE);
        if (zIsEmpty) {
            ALog.e(TAG, "action null", new Object[0]);
            UTMini.getInstance().commitEvent(66001, "MsgToBuss9", "action null", numValueOf);
            return;
        }
        try {
            if (!TextUtils.equals(action, Constants.ACTION_RECEIVE)) {
                str2 = "accs";
                str3 = Constants.KEY_DATA_ID;
                str4 = Constants.KEY_SERVICE_ID;
                try {
                    ALog.e(TAG, "distribMessage action error", new Object[0]);
                    UTMini.getInstance().commitEvent(66001, "MsgToBuss10", action, numValueOf);
                    return;
                } catch (Throwable th) {
                    th = th;
                    intExtra = 0;
                    ALog.e(TAG, "distribMessage", th, str3, stringExtra, str4, stringExtra2);
                    AppMonitorAdapter.commitAlarmFail(str2, BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra2, "1", "distribute error " + intExtra + UtilityImpl.getStackMsg(th));
                }
            }
            try {
                intExtra = intent.getIntExtra(Constants.KEY_COMMAND, -1);
                try {
                    String stringExtra3 = intent.getStringExtra(Constants.KEY_USER_ID);
                    int intExtra2 = intent.getIntExtra("errorCode", 0);
                    String stringExtra4 = intent.getStringExtra("appKey");
                    String stringExtra5 = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
                    if (intent.getPackage() == null) {
                        c = 0;
                        try {
                            intent.setPackage(context.getPackageName());
                        } catch (Throwable th2) {
                            th = th2;
                            str2 = "accs";
                            str3 = Constants.KEY_DATA_ID;
                            str4 = Constants.KEY_SERVICE_ID;
                            stringExtra = stringExtra;
                            stringExtra2 = stringExtra2;
                        }
                    } else {
                        c = 0;
                    }
                    try {
                        if ("accs".equals(stringExtra2) || Constants.IMPAAS.equals(stringExtra2)) {
                            str = stringExtra5;
                            try {
                                Object[] objArr = new Object[4];
                                objArr[c] = "appkey";
                                objArr[1] = stringExtra4;
                                objArr[2] = "config";
                                objArr[3] = str;
                                ALog.e(TAG, "distribute start", objArr);
                            } catch (Throwable th3) {
                                th = th3;
                                str2 = "accs";
                                str3 = Constants.KEY_DATA_ID;
                                str4 = Constants.KEY_SERVICE_ID;
                                stringExtra = stringExtra;
                                stringExtra2 = stringExtra2;
                                i = intExtra;
                            }
                        } else {
                            str = stringExtra5;
                            Object[] objArr2 = new Object[4];
                            objArr2[c] = "appkey";
                            objArr2[1] = stringExtra4;
                            objArr2[2] = "config";
                            objArr2[3] = str;
                            ALog.d(TAG, "distribute start", objArr2);
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (handleRoutingMsgAck(context, intent, stringExtra, stringExtra2)) {
                            return;
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        if (intExtra < 0) {
                            Object[] objArr3 = new Object[2];
                            objArr3[c] = Constants.KEY_SERVICE_ID;
                            objArr3[1] = stringExtra2;
                            ALog.e(TAG, "command error:" + intExtra, objArr3);
                            return;
                        }
                        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                        long jCurrentTimeMillis5 = System.currentTimeMillis();
                        if (checkSpace(intExtra, stringExtra2, stringExtra)) {
                            return;
                        }
                        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis5;
                        long jCurrentTimeMillis7 = System.currentTimeMillis();
                        String str5 = str;
                        if (handleRoutingMsg(context, intent, stringExtra, stringExtra2, str5)) {
                            return;
                        }
                        long jCurrentTimeMillis8 = System.currentTimeMillis() - jCurrentTimeMillis7;
                        long jCurrentTimeMillis9 = System.currentTimeMillis();
                        Map<String, IAppReceiver> appReceiver = GlobalClientInfo.getInstance(context).getAppReceiver();
                        IAppReceiver iAppReceiver = null;
                        if (!TextUtils.isEmpty(str5) && appReceiver != null) {
                            iAppReceiver = appReceiver.get(str5);
                        }
                        IAppReceiver iAppReceiver2 = iAppReceiver;
                        try {
                            boolean zHandleMsgInChannelProcess = handleMsgInChannelProcess(context, stringExtra2, stringExtra, intent, iAppReceiver2);
                            stringExtra2 = stringExtra2;
                            if (zHandleMsgInChannelProcess) {
                                return;
                            }
                            long jCurrentTimeMillis10 = System.currentTimeMillis() - jCurrentTimeMillis9;
                            long jCurrentTimeMillis11 = System.currentTimeMillis();
                            stringExtra2 = stringExtra2;
                            str3 = Constants.KEY_DATA_ID;
                            str4 = Constants.KEY_SERVICE_ID;
                            stringExtra = stringExtra;
                            str2 = "accs";
                            try {
                                handleControlMsg(context, intent, str5, stringExtra4, intExtra, stringExtra3, stringExtra2, stringExtra, iAppReceiver2, intExtra2);
                                i = intExtra;
                                try {
                                    long jCurrentTimeMillis12 = System.currentTimeMillis() - jCurrentTimeMillis11;
                                    if (TextUtils.isEmpty(stringExtra2)) {
                                        stringExtra2 = stringExtra2;
                                        stringExtra = stringExtra;
                                        try {
                                            handBroadCastMsg(context, appReceiver, intent, i, intExtra2);
                                            return;
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    } else {
                                        if (ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(stringExtra2)) {
                                            Integer numValueOf2 = Integer.valueOf(i);
                                            Long lValueOf = Long.valueOf(jCurrentTimeMillis2);
                                            Long lValueOf2 = Long.valueOf(jCurrentTimeMillis4);
                                            Long lValueOf3 = Long.valueOf(jCurrentTimeMillis6);
                                            Long lValueOf4 = Long.valueOf(jCurrentTimeMillis8);
                                            Long lValueOf5 = Long.valueOf(jCurrentTimeMillis10);
                                            Long lValueOf6 = Long.valueOf(jCurrentTimeMillis12);
                                            Object[] objArr4 = new Object[18];
                                            objArr4[c] = str3;
                                            objArr4[1] = stringExtra;
                                            objArr4[2] = str4;
                                            objArr4[3] = stringExtra2;
                                            objArr4[4] = Constants.KEY_COMMAND;
                                            objArr4[5] = numValueOf2;
                                            objArr4[6] = "t1";
                                            objArr4[7] = lValueOf;
                                            objArr4[8] = "t2";
                                            objArr4[9] = lValueOf2;
                                            objArr4[10] = "t3";
                                            objArr4[11] = lValueOf3;
                                            objArr4[12] = "t4";
                                            objArr4[13] = lValueOf4;
                                            objArr4[14] = "t5";
                                            objArr4[15] = lValueOf5;
                                            objArr4[16] = "t6";
                                            objArr4[17] = lValueOf6;
                                            ALog.e(TAG, "handleBusinessMsg start", objArr4);
                                        }
                                        try {
                                            handleBusinessMsg(context, iAppReceiver2, intent, stringExtra2, stringExtra, i, intExtra2);
                                            return;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            stringExtra2 = stringExtra2;
                                            stringExtra = stringExtra;
                                            i = i;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    stringExtra2 = stringExtra2;
                                    stringExtra = stringExtra;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                i = intExtra;
                            }
                            intExtra = i;
                        } catch (Throwable th8) {
                            th = th8;
                            str2 = "accs";
                            str3 = Constants.KEY_DATA_ID;
                            str4 = Constants.KEY_SERVICE_ID;
                            stringExtra2 = stringExtra2;
                            stringExtra = stringExtra;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        stringExtra = stringExtra;
                        stringExtra2 = stringExtra2;
                    }
                } catch (Throwable th10) {
                    th = th10;
                }
            } catch (Throwable th11) {
                th = th11;
                intExtra = 0;
            }
            ALog.e(TAG, "distribMessage", th, str3, stringExtra, str4, stringExtra2);
            AppMonitorAdapter.commitAlarmFail(str2, BaseMonitor.ALARM_POINT_REQ_ERROR, stringExtra2, "1", "distribute error " + intExtra + UtilityImpl.getStackMsg(th));
        } catch (Throwable th12) {
            th = th12;
        }
    }

    public String getChannelService(Context context) {
        return AdapterUtilityImpl.channelService;
    }

    public String getMsgDistributeService(Context context) {
        return AdapterUtilityImpl.msgService;
    }

    public void handBroadCastMsg(Context context, Map<String, IAppReceiver> map, Intent intent, int i, int i2) {
        TaoBaseService.ConnectInfo connectInfo;
        ALog.e(TAG, "handBroadCastMsg", Constants.KEY_COMMAND, Integer.valueOf(i));
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry<String, IAppReceiver> entry : map.entrySet()) {
                Map<String, String> allService = GlobalClientInfo.getInstance(context).getAllService(entry.getKey());
                if (allService == null) {
                    try {
                        allService = entry.getValue().getAllServices();
                    } catch (IPCException e) {
                        ALog.e(TAG, "handBroadCastMsg getAllServices", e, new Object[0]);
                    }
                }
                if (allService != null) {
                    map2.putAll(allService);
                }
            }
        }
        if (i != 103) {
            if (i != 104) {
                ALog.w(TAG, "handBroadCastMsg not handled command", new Object[0]);
                return;
            }
            for (String str : map2.keySet()) {
                String service = (String) map2.get(str);
                if (TextUtils.isEmpty(service)) {
                    service = GlobalClientInfo.getInstance(context).getService(str);
                }
                if (!TextUtils.isEmpty(service)) {
                    intent.setClassName(context, service);
                    IntentDispatch.dispatchIntent(context, intent);
                }
            }
            return;
        }
        for (String str2 : map2.keySet()) {
            if ("accs".equals(str2) || "windvane".equals(str2) || "motu-remote".equals(str2)) {
                String service2 = (String) map2.get(str2);
                if (TextUtils.isEmpty(service2)) {
                    service2 = GlobalClientInfo.getInstance(context).getService(str2);
                }
                if (!TextUtils.isEmpty(service2)) {
                    intent.setClassName(context, service2);
                    IntentDispatch.dispatchIntent(context, intent);
                }
            }
        }
        boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_CONNECT_AVAILABLE, false);
        String stringExtra = intent.getStringExtra("host");
        String stringExtra2 = intent.getStringExtra(Constants.KEY_ERROR_DETAIL);
        boolean booleanExtra2 = intent.getBooleanExtra(Constants.KEY_TYPE_INAPP, false);
        boolean booleanExtra3 = intent.getBooleanExtra(Constants.KEY_CENTER_HOST, false);
        if (TextUtils.isEmpty(stringExtra)) {
            connectInfo = null;
        } else {
            connectInfo = booleanExtra ? new TaoBaseService.ConnectInfo(stringExtra, booleanExtra2, booleanExtra3) : new TaoBaseService.ConnectInfo(stringExtra, booleanExtra2, booleanExtra3, i2, stringExtra2);
            connectInfo.connected = booleanExtra;
        }
        if (connectInfo == null) {
            ALog.e(TAG, "handBroadCastMsg connect info null, host empty", new Object[0]);
            return;
        }
        ALog.d(TAG, "handBroadCastMsg ACTION_CONNECT_INFO", connectInfo);
        Intent intent2 = new Intent(Constants.ACTION_CONNECT_INFO);
        intent2.setPackage(context.getPackageName());
        intent2.putExtra(Constants.KEY_CONNECT_INFO, connectInfo);
        context.sendBroadcast(intent2);
    }

    public void handleBusinessMsg(Context context, IAppReceiver iAppReceiver, Intent intent, String str, String str2, int i, int i2) {
        if (ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(str)) {
            ALog.e(TAG, "handleBusinessMsg start", Constants.KEY_DATA_ID, str2, Constants.KEY_SERVICE_ID, str, Constants.KEY_COMMAND, Integer.valueOf(i));
        }
        String service = GlobalClientInfo.getInstance(context).getService(intent.getStringExtra(Constants.KEY_CONFIG_TAG), str);
        if (TextUtils.isEmpty(service) && iAppReceiver != null) {
            try {
                service = iAppReceiver.getService(str);
            } catch (IPCException e) {
                ALog.e(TAG, "handleBusinessMsg onBindApp", e, new Object[0]);
            }
        }
        if (TextUtils.isEmpty(service)) {
            service = GlobalClientInfo.getInstance(context).getService(str);
        }
        if (TextUtils.isEmpty(service)) {
            AccsDataListener listener = GlobalClientInfo.getInstance(context).getListener(str);
            if (listener != null) {
                if (ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(str)) {
                    ALog.e(TAG, "handleBusinessMsg getListener not null", new Object[0]);
                }
                AccsHandler.onReceiveData(context, intent, listener);
            } else {
                ALog.e(TAG, "handleBusinessMsg getListener also null", new Object[0]);
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "service is null");
            }
        } else {
            if (ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(str)) {
                ALog.e(TAG, "handleBusinessMsg to start service", "className", service);
            }
            intent.setClassName(context, service);
            IntentDispatch.dispatchIntent(context, intent);
        }
        UTMini uTMini = UTMini.getInstance();
        String strA = c.a(i, "commandId=");
        StringBuilder sbD = b.d(i2, "serviceId=", str, " errorCode=", " dataId=");
        sbD.append(str2);
        uTMini.commitEvent(66001, "MsgToBuss", strA, sbD.toString(), Integer.valueOf(Constants.SDK_VERSION_CODE));
        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_TO_BUSS, "2commandId=" + i + "serviceId=" + str, 0.0d);
    }

    public boolean handleMsgInChannelProcess(Context context, String str, String str2, Intent intent, IAppReceiver iAppReceiver) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String service = GlobalClientInfo.getInstance(context).getService(intent.getStringExtra(Constants.KEY_CONFIG_TAG), str);
                if (TextUtils.isEmpty(service) && iAppReceiver != null) {
                    service = iAppReceiver.getService(str);
                }
                if (TextUtils.isEmpty(service)) {
                    service = GlobalClientInfo.getInstance(context).getService(str);
                }
                if (TextUtils.isEmpty(service) && !UtilityImpl.isMainProcess(context)) {
                    if ("accs".equals(str) || Constants.IMPAAS.equals(str)) {
                        ALog.e(TAG, "start MsgDistributeService", Constants.KEY_DATA_ID, str2);
                    } else {
                        ALog.i(TAG, "start MsgDistributeService", Constants.KEY_DATA_ID, str2);
                    }
                    intent.setClassName(intent.getPackage(), getMsgDistributeService(context));
                    IntentDispatch.dispatchIntent(context, intent);
                    return true;
                }
            }
        } catch (Throwable th) {
            ALog.e(TAG, "handleMsgInChannelProcess", th, new Object[0]);
        }
        return false;
    }
}
