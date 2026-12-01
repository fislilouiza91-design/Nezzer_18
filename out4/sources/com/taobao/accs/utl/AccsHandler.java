package com.taobao.accs.utl;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.ut.monitor.NetPerformanceMonitor;
import com.taobao.aranger.exception.IPCException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AccsHandler {
    public static final String TAG = "AccsHandler";
    private static Handler handler = new Handler(Looper.getMainLooper());

    private static void exeCallback(String str, Runnable runnable) {
        if (Constants.IMPAAS.equals(str) || GlobalClientInfo.AGOO_SERVICE_ID.equals(str)) {
            ThreadPoolExecutorFactory.executeCallback(runnable);
        } else {
            handler.post(runnable);
        }
    }

    private static Map<TaoBaseService.ExtHeaderType, String> getExtHeader(Map<Integer, String> map) {
        HashMap map2 = null;
        if (map == null) {
            return null;
        }
        try {
            HashMap map3 = new HashMap();
            try {
                for (TaoBaseService.ExtHeaderType extHeaderType : TaoBaseService.ExtHeaderType.values()) {
                    String str = map.get(Integer.valueOf(extHeaderType.ordinal()));
                    if (!TextUtils.isEmpty(str)) {
                        map3.put(extHeaderType, str);
                    }
                }
                return map3;
            } catch (Exception e) {
                e = e;
                map2 = map3;
                ALog.e(TAG, "getExtHeader", e, new Object[0]);
                return map2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static TaoBaseService.ExtraInfo getExtraInfo(Intent intent) {
        TaoBaseService.ExtraInfo extraInfo = new TaoBaseService.ExtraInfo();
        try {
            HashMap map = (HashMap) intent.getSerializableExtra(TaoBaseService.ExtraInfo.EXT_HEADER);
            Map<TaoBaseService.ExtHeaderType, String> extHeader = getExtHeader(map);
            String stringExtra = intent.getStringExtra("packageName");
            String stringExtra2 = intent.getStringExtra("host");
            extraInfo.connType = intent.getIntExtra(Constants.KEY_CONN_TYPE, 0);
            extraInfo.extHeader = extHeader;
            extraInfo.oriExtHeader = map;
            extraInfo.fromPackage = stringExtra;
            extraInfo.fromHost = stringExtra2;
            return extraInfo;
        } catch (Throwable th) {
            ALog.e(TAG, "getExtraInfo", th, new Object[0]);
            return extraInfo;
        }
    }

    public static NetPerformanceMonitor getPref(Intent intent) {
        try {
            intent.getExtras().setClassLoader(NetPerformanceMonitor.class.getClassLoader());
            return (NetPerformanceMonitor) intent.getExtras().getSerializable(Constants.KEY_MONIROT);
        } catch (Exception e) {
            ALog.e(TAG, "get NetPerformanceMonitor Error:", e, new Object[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isPrintLog(String str) {
        return ALog.isPrintLog(ALog.Level.D) || Constants.IMPAAS.equals(str);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00b2 A[Catch: Exception -> 0x0072, all -> 0x0293, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0102  */
    /* JADX WARN: Code duplicated, block: B:24:0x0105  */
    /* JADX WARN: Code duplicated, block: B:26:0x010b  */
    /* JADX WARN: Code duplicated, block: B:28:0x010f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0113  */
    /* JADX WARN: Code duplicated, block: B:32:0x0117 A[Catch: Exception -> 0x0072, all -> 0x0293, TRY_ENTER, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0121 A[Catch: Exception -> 0x0072, all -> 0x0293, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0146 A[Catch: Exception -> 0x0072, all -> 0x0293, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:36:0x016d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x016f A[Catch: Exception -> 0x0072, all -> 0x0293, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0179 A[Catch: Exception -> 0x0072, all -> 0x0293, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0189 A[Catch: Exception -> 0x0072, all -> 0x0293, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0196 A[Catch: Exception -> 0x0072, all -> 0x0293, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:43:0x019c A[Catch: Exception -> 0x0072, all -> 0x0293, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:46:0x01be A[Catch: Exception -> 0x0072, all -> 0x0293, TRY_LEAVE, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0216 A[Catch: Exception -> 0x0072, all -> 0x0293, TRY_LEAVE, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:57:0x022f A[Catch: Exception -> 0x022c, all -> 0x0293, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0247 A[Catch: Exception -> 0x022c, all -> 0x0293, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0259 A[Catch: Exception -> 0x022c, all -> 0x0293, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0266 A[Catch: Exception -> 0x022c, all -> 0x0293, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0276 A[Catch: Exception -> 0x022c, all -> 0x0293, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0286 A[Catch: Exception -> 0x022c, all -> 0x0293, TRY_LEAVE, TryCatch #0 {, blocks: (B:8:0x003d, B:10:0x0067, B:16:0x007b, B:19:0x00b2, B:32:0x0117, B:33:0x0121, B:34:0x0146, B:37:0x016f, B:38:0x0179, B:39:0x0189, B:41:0x0196, B:43:0x019c, B:44:0x01b8, B:46:0x01be, B:47:0x01d7, B:51:0x01f0, B:50:0x01e6, B:52:0x0216, B:54:0x0227, B:57:0x022f, B:59:0x0247, B:60:0x0259, B:61:0x0266, B:62:0x0276, B:63:0x0286), top: B:71:0x003d }] */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x00b2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x0121, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x019c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x01be, please report this as an issue */
    public static int onReceiveData(Context context, final Intent intent, final AccsDataListener accsDataListener) {
        final String stringExtra;
        final byte[] byteArrayExtra;
        boolean booleanExtra;
        final TaoBaseService.ExtraInfo extraInfo;
        boolean booleanExtra2;
        final String stringExtra2;
        final String stringExtra3;
        final boolean booleanExtra3;
        final boolean booleanExtra4;
        String str = "commandId=";
        if (accsDataListener == null || context == null) {
            ALog.e(TAG, "onReceiveData listener or context null", new Object[0]);
            return 2;
        }
        if (intent != null) {
            try {
                final int intExtra = intent.getIntExtra(Constants.KEY_COMMAND, -1);
                final int intExtra2 = intent.getIntExtra("errorCode", 0);
                final String stringExtra4 = intent.getStringExtra(Constants.KEY_USER_ID);
                stringExtra = intent.getStringExtra(Constants.KEY_DATA_ID);
                final String stringExtra5 = intent.getStringExtra(Constants.KEY_SERVICE_ID);
                if (ALog.isPrintLog(ALog.Level.I) || Constants.IMPAAS.equals(stringExtra5)) {
                    ALog.e(TAG, "onReceiveData", Constants.KEY_DATA_ID, stringExtra, Constants.KEY_SERVICE_ID, stringExtra5, Constants.KEY_COMMAND, Integer.valueOf(intExtra), "className", accsDataListener.getClass().getName());
                    try {
                        if (intExtra > 0) {
                            UTMini.getInstance().commitEvent(66001, "MsgToBuss5", "commandId=" + intExtra, "serviceId=" + stringExtra5 + " dataId=" + stringExtra, Integer.valueOf(Constants.SDK_VERSION_CODE));
                            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_TO_BUSS, "3commandId=" + intExtra + "serviceId=" + stringExtra5, 0.0d);
                            if (intExtra != 5) {
                                stringExtra = "1";
                                str = BaseMonitor.ALARM_POINT_REQ_ERROR;
                                exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            accsDataListener.onBind(stringExtra5, intExtra2, AccsHandler.getExtraInfo(intent));
                                        } catch (IPCException e) {
                                            ALog.e(AccsHandler.TAG, "onReceiveData onBind", e, new Object[0]);
                                        }
                                    }
                                });
                            } else if (intExtra != 6) {
                                stringExtra = "1";
                                str = BaseMonitor.ALARM_POINT_REQ_ERROR;
                                exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            accsDataListener.onUnbind(stringExtra5, intExtra2, AccsHandler.getExtraInfo(intent));
                                        } catch (IPCException e) {
                                            ALog.e(AccsHandler.TAG, "onReceiveData onUnbind", e, new Object[0]);
                                        }
                                    }
                                });
                            } else if (intExtra != 100) {
                                stringExtra = "1";
                                str = BaseMonitor.ALARM_POINT_REQ_ERROR;
                                if (TextUtils.equals(Constants.SEND_TYPE_RES, intent.getStringExtra(Constants.KEY_SEND_TYPE))) {
                                    final byte[] byteArrayExtra2 = intent.getByteArrayExtra("data");
                                    exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.4
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            try {
                                                if (AccsHandler.isPrintLog(stringExtra5)) {
                                                    ALog.e(AccsHandler.TAG, "onResponse start dataId:" + stringExtra + " serviceId:" + stringExtra5, new Object[0]);
                                                }
                                                accsDataListener.onResponse(stringExtra5, stringExtra, intExtra2, byteArrayExtra2, AccsHandler.getExtraInfo(intent));
                                                if (AccsHandler.isPrintLog(stringExtra5)) {
                                                    ALog.e(AccsHandler.TAG, "onResponse end dataId:" + stringExtra, new Object[0]);
                                                }
                                            } catch (IPCException e) {
                                                ALog.e(AccsHandler.TAG, "onReceiveData onResponse", e, new Object[0]);
                                            }
                                        }
                                    });
                                } else {
                                    exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.5
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            try {
                                                if (AccsHandler.isPrintLog(stringExtra5)) {
                                                    ALog.e(AccsHandler.TAG, "onSendData start dataId:" + stringExtra + " serviceId:" + stringExtra5, new Object[0]);
                                                }
                                                accsDataListener.onSendData(stringExtra5, stringExtra, intExtra2, AccsHandler.getExtraInfo(intent));
                                                if (AccsHandler.isPrintLog(stringExtra5)) {
                                                    ALog.e(AccsHandler.TAG, "onSendData end dataId:" + stringExtra, new Object[0]);
                                                }
                                            } catch (IPCException e) {
                                                ALog.e(AccsHandler.TAG, "onReceiveData onSendData", e, new Object[0]);
                                            }
                                        }
                                    });
                                }
                            } else if (intExtra != 101) {
                                byteArrayExtra = intent.getByteArrayExtra("data");
                                booleanExtra = intent.getBooleanExtra(Constants.KEY_NEED_BUSINESS_ACK, false);
                                if (byteArrayExtra != null) {
                                    if (isPrintLog(stringExtra5)) {
                                        ALog.e(TAG, "onReceiveData COMMAND_RECEIVE_DATA onData dataId:" + stringExtra + " serviceId:" + stringExtra5, new Object[0]);
                                    }
                                    extraInfo = getExtraInfo(intent);
                                    if (booleanExtra) {
                                        ALog.i(TAG, "onReceiveData try to send biz ack dataId " + stringExtra, new Object[0]);
                                        sendBusinessAck(context, intent, stringExtra, extraInfo.oriExtHeader);
                                    }
                                    try {
                                        intent.getExtras().setClassLoader(NetPerformanceMonitor.class.getClassLoader());
                                    } catch (Exception e) {
                                        ALog.e(TAG, "get NetPerformanceMonitor Error:", e, new Object[0]);
                                    }
                                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_TO_BUSS_SUCCESS, "1commandId=101serviceId=" + stringExtra5, 0.0d);
                                    exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.3
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            try {
                                                if (AccsHandler.isPrintLog(stringExtra5)) {
                                                    ALog.e(AccsHandler.TAG, "onData start", Constants.KEY_DATA_ID, stringExtra, Constants.KEY_SERVICE_ID, stringExtra5, Constants.KEY_COMMAND, Integer.valueOf(intExtra), "className", accsDataListener.getClass().getName());
                                                }
                                                accsDataListener.onData(stringExtra5, stringExtra4, stringExtra, byteArrayExtra, extraInfo);
                                                if (AccsHandler.isPrintLog(stringExtra5)) {
                                                    ALog.e(AccsHandler.TAG, "onData end", Constants.KEY_DATA_ID, stringExtra);
                                                }
                                            } catch (IPCException e2) {
                                                ALog.e(AccsHandler.TAG, "onReceiveData onData", e2, new Object[0]);
                                            }
                                        }
                                    });
                                } else {
                                    ALog.e(TAG, "onReceiveData COMMAND_RECEIVE_DATA msg null", new Object[0]);
                                    stringExtra = "1";
                                    str = BaseMonitor.ALARM_POINT_REQ_ERROR;
                                    AppMonitorAdapter.commitAlarmFail("accs", str, stringExtra5, stringExtra, "COMMAND_RECEIVE_DATA msg null");
                                }
                            } else if (intExtra != 103) {
                                booleanExtra2 = intent.getBooleanExtra(Constants.KEY_CONNECT_AVAILABLE, false);
                                stringExtra2 = intent.getStringExtra("host");
                                stringExtra3 = intent.getStringExtra(Constants.KEY_ERROR_DETAIL);
                                booleanExtra3 = intent.getBooleanExtra(Constants.KEY_TYPE_INAPP, false);
                                booleanExtra4 = intent.getBooleanExtra(Constants.KEY_CENTER_HOST, false);
                                if (!TextUtils.isEmpty(stringExtra2)) {
                                    if (booleanExtra2) {
                                        exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.7
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                try {
                                                    accsDataListener.onConnected(new TaoBaseService.ConnectInfo(stringExtra2, booleanExtra3, booleanExtra4));
                                                } catch (IPCException e2) {
                                                    ALog.e(AccsHandler.TAG, "onReceiveData onConnected", e2, new Object[0]);
                                                }
                                            }
                                        });
                                    } else {
                                        exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.8
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                try {
                                                    accsDataListener.onDisconnected(new TaoBaseService.ConnectInfo(stringExtra2, booleanExtra3, booleanExtra4, intExtra2, stringExtra3));
                                                } catch (IPCException e2) {
                                                    ALog.e(AccsHandler.TAG, "onReceiveData onDisconnected", e2, new Object[0]);
                                                }
                                            }
                                        });
                                    }
                                }
                            } else if (intExtra != 104) {
                                ALog.w(TAG, "onReceiveData command not handled", new Object[0]);
                            } else {
                                final boolean booleanExtra5 = intent.getBooleanExtra(Constants.KEY_ANTI_BRUSH_RET, false);
                                ALog.e(TAG, "onReceiveData anti brush result:" + booleanExtra5, new Object[0]);
                                exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.6
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            accsDataListener.onAntiBrush(booleanExtra5, null);
                                        } catch (IPCException e2) {
                                            ALog.e(AccsHandler.TAG, "onReceiveData onAntiBrush", e2, new Object[0]);
                                        }
                                    }
                                });
                            }
                        } else {
                            stringExtra = "1";
                            str = BaseMonitor.ALARM_POINT_REQ_ERROR;
                            ALog.w(TAG, "onReceiveData command not handled", new Object[0]);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        AppMonitorAdapter.commitAlarmFail("accs", str, "", stringExtra, "callback error" + e.toString());
                        ALog.e(TAG, "onReceiveData", e, new Object[0]);
                    }
                } else if (intExtra > 0) {
                    UTMini.getInstance().commitEvent(66001, "MsgToBuss5", "commandId=" + intExtra, "serviceId=" + stringExtra5 + " dataId=" + stringExtra, Integer.valueOf(Constants.SDK_VERSION_CODE));
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_TO_BUSS, "3commandId=" + intExtra + "serviceId=" + stringExtra5, 0.0d);
                    if (intExtra != 5) {
                        stringExtra = "1";
                        str = BaseMonitor.ALARM_POINT_REQ_ERROR;
                        exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    accsDataListener.onBind(stringExtra5, intExtra2, AccsHandler.getExtraInfo(intent));
                                } catch (IPCException e3) {
                                    ALog.e(AccsHandler.TAG, "onReceiveData onBind", e3, new Object[0]);
                                }
                            }
                        });
                    } else if (intExtra != 6) {
                        stringExtra = "1";
                        str = BaseMonitor.ALARM_POINT_REQ_ERROR;
                        exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    accsDataListener.onUnbind(stringExtra5, intExtra2, AccsHandler.getExtraInfo(intent));
                                } catch (IPCException e3) {
                                    ALog.e(AccsHandler.TAG, "onReceiveData onUnbind", e3, new Object[0]);
                                }
                            }
                        });
                    } else if (intExtra != 100) {
                        stringExtra = "1";
                        str = BaseMonitor.ALARM_POINT_REQ_ERROR;
                        if (TextUtils.equals(Constants.SEND_TYPE_RES, intent.getStringExtra(Constants.KEY_SEND_TYPE))) {
                            final byte[] byteArrayExtra3 = intent.getByteArrayExtra("data");
                            exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        if (AccsHandler.isPrintLog(stringExtra5)) {
                                            ALog.e(AccsHandler.TAG, "onResponse start dataId:" + stringExtra + " serviceId:" + stringExtra5, new Object[0]);
                                        }
                                        accsDataListener.onResponse(stringExtra5, stringExtra, intExtra2, byteArrayExtra3, AccsHandler.getExtraInfo(intent));
                                        if (AccsHandler.isPrintLog(stringExtra5)) {
                                            ALog.e(AccsHandler.TAG, "onResponse end dataId:" + stringExtra, new Object[0]);
                                        }
                                    } catch (IPCException e3) {
                                        ALog.e(AccsHandler.TAG, "onReceiveData onResponse", e3, new Object[0]);
                                    }
                                }
                            });
                        } else {
                            exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.5
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        if (AccsHandler.isPrintLog(stringExtra5)) {
                                            ALog.e(AccsHandler.TAG, "onSendData start dataId:" + stringExtra + " serviceId:" + stringExtra5, new Object[0]);
                                        }
                                        accsDataListener.onSendData(stringExtra5, stringExtra, intExtra2, AccsHandler.getExtraInfo(intent));
                                        if (AccsHandler.isPrintLog(stringExtra5)) {
                                            ALog.e(AccsHandler.TAG, "onSendData end dataId:" + stringExtra, new Object[0]);
                                        }
                                    } catch (IPCException e3) {
                                        ALog.e(AccsHandler.TAG, "onReceiveData onSendData", e3, new Object[0]);
                                    }
                                }
                            });
                        }
                    } else if (intExtra != 101) {
                        byteArrayExtra = intent.getByteArrayExtra("data");
                        booleanExtra = intent.getBooleanExtra(Constants.KEY_NEED_BUSINESS_ACK, false);
                        if (byteArrayExtra != null) {
                            if (isPrintLog(stringExtra5)) {
                                ALog.e(TAG, "onReceiveData COMMAND_RECEIVE_DATA onData dataId:" + stringExtra + " serviceId:" + stringExtra5, new Object[0]);
                            }
                            extraInfo = getExtraInfo(intent);
                            if (booleanExtra) {
                                ALog.i(TAG, "onReceiveData try to send biz ack dataId " + stringExtra, new Object[0]);
                                sendBusinessAck(context, intent, stringExtra, extraInfo.oriExtHeader);
                            }
                            intent.getExtras().setClassLoader(NetPerformanceMonitor.class.getClassLoader());
                            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_TO_BUSS_SUCCESS, "1commandId=101serviceId=" + stringExtra5, 0.0d);
                            exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        if (AccsHandler.isPrintLog(stringExtra5)) {
                                            ALog.e(AccsHandler.TAG, "onData start", Constants.KEY_DATA_ID, stringExtra, Constants.KEY_SERVICE_ID, stringExtra5, Constants.KEY_COMMAND, Integer.valueOf(intExtra), "className", accsDataListener.getClass().getName());
                                        }
                                        accsDataListener.onData(stringExtra5, stringExtra4, stringExtra, byteArrayExtra, extraInfo);
                                        if (AccsHandler.isPrintLog(stringExtra5)) {
                                            ALog.e(AccsHandler.TAG, "onData end", Constants.KEY_DATA_ID, stringExtra);
                                        }
                                    } catch (IPCException e3) {
                                        ALog.e(AccsHandler.TAG, "onReceiveData onData", e3, new Object[0]);
                                    }
                                }
                            });
                        } else {
                            ALog.e(TAG, "onReceiveData COMMAND_RECEIVE_DATA msg null", new Object[0]);
                            stringExtra = "1";
                            str = BaseMonitor.ALARM_POINT_REQ_ERROR;
                            AppMonitorAdapter.commitAlarmFail("accs", str, stringExtra5, stringExtra, "COMMAND_RECEIVE_DATA msg null");
                        }
                    } else if (intExtra != 103) {
                        booleanExtra2 = intent.getBooleanExtra(Constants.KEY_CONNECT_AVAILABLE, false);
                        stringExtra2 = intent.getStringExtra("host");
                        stringExtra3 = intent.getStringExtra(Constants.KEY_ERROR_DETAIL);
                        booleanExtra3 = intent.getBooleanExtra(Constants.KEY_TYPE_INAPP, false);
                        booleanExtra4 = intent.getBooleanExtra(Constants.KEY_CENTER_HOST, false);
                        if (!TextUtils.isEmpty(stringExtra2)) {
                            if (booleanExtra2) {
                                exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.7
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            accsDataListener.onConnected(new TaoBaseService.ConnectInfo(stringExtra2, booleanExtra3, booleanExtra4));
                                        } catch (IPCException e3) {
                                            ALog.e(AccsHandler.TAG, "onReceiveData onConnected", e3, new Object[0]);
                                        }
                                    }
                                });
                            } else {
                                exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.8
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            accsDataListener.onDisconnected(new TaoBaseService.ConnectInfo(stringExtra2, booleanExtra3, booleanExtra4, intExtra2, stringExtra3));
                                        } catch (IPCException e3) {
                                            ALog.e(AccsHandler.TAG, "onReceiveData onDisconnected", e3, new Object[0]);
                                        }
                                    }
                                });
                            }
                        }
                    } else if (intExtra != 104) {
                        ALog.w(TAG, "onReceiveData command not handled", new Object[0]);
                    } else {
                        final boolean booleanExtra6 = intent.getBooleanExtra(Constants.KEY_ANTI_BRUSH_RET, false);
                        ALog.e(TAG, "onReceiveData anti brush result:" + booleanExtra6, new Object[0]);
                        exeCallback(stringExtra5, new Runnable() { // from class: com.taobao.accs.utl.AccsHandler.6
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    accsDataListener.onAntiBrush(booleanExtra6, null);
                                } catch (IPCException e3) {
                                    ALog.e(AccsHandler.TAG, "onReceiveData onAntiBrush", e3, new Object[0]);
                                }
                            }
                        });
                    }
                } else {
                    stringExtra = "1";
                    str = BaseMonitor.ALARM_POINT_REQ_ERROR;
                    ALog.w(TAG, "onReceiveData command not handled", new Object[0]);
                }
            } catch (Exception e3) {
                e = e3;
                stringExtra = "1";
                str = BaseMonitor.ALARM_POINT_REQ_ERROR;
            }
        }
        return 2;
    }

    private static void sendBusinessAck(Context context, Intent intent, String str, Map<Integer, String> map) {
        try {
            ALog.i(TAG, "sendBusinessAck", Constants.KEY_DATA_ID, str);
            if (intent != null) {
                String stringExtra = intent.getStringExtra("host");
                String stringExtra2 = intent.getStringExtra("source");
                String stringExtra3 = intent.getStringExtra(Constants.KEY_TARGET);
                String stringExtra4 = intent.getStringExtra("appKey");
                String stringExtra5 = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
                short shortExtra = intent.getShortExtra(Constants.KEY_FLAGS, (short) 0);
                IACCSManager accsInstance = ACCSManager.getAccsInstance(context, stringExtra4, stringExtra5);
                if (accsInstance == null) {
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_BUSINESS_ACK_FAIL, "no acsmgr", 0.0d);
                } else {
                    accsInstance.sendBusinessAck(stringExtra3, stringExtra2, str, shortExtra, stringExtra, map);
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_BUSINESS_ACK_SUCC, "", 0.0d);
                }
            }
        } catch (Throwable th) {
            ALog.e(TAG, "sendBusinessAck", th, new Object[0]);
            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_BUSINESS_ACK_FAIL, th.toString(), 0.0d);
        }
    }
}
