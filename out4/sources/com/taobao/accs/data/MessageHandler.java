package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import anet.channel.g;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.antibrush.AntiBrush;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.flowcontrol.FlowControl;
import com.taobao.accs.net.BaseConnection;
import com.taobao.accs.net.InAppConnection;
import com.taobao.accs.ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.ut.monitor.TrafficsMonitor;
import com.taobao.accs.ut.statistics.BindAppStatistic;
import com.taobao.accs.ut.statistics.BindUserStatistic;
import com.taobao.accs.ut.statistics.ReceiveMsgStat;
import com.taobao.accs.ut.statistics.SendAckStatistic;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.MessageStreamReader;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.GZIPInputStream;
import org.android.agoo.common.Config;
import org.json.JSONArray;
import org.json.JSONObject;
import y2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessageHandler {
    private static final int MESSAGE_ID_CACHE_SIZE = 50;
    private String TAG;
    public AntiBrush mAntiBrush;
    public int mConnectType;
    private BaseConnection mConnection;
    private Context mContext;
    public FlowControl mFlowControl;
    private Message mLastSendMessage;
    private ReceiveMsgStat mReceiveMsgStat;
    protected TrafficsMonitor mTrafficMonitor;
    private ConcurrentMap<Message.Id, Message> unHandleMessage = new ConcurrentHashMap();
    public ConcurrentMap<String, ScheduledFuture<?>> reqTasks = new ConcurrentHashMap();
    private boolean unRevPing = false;
    public String mAccsDeviceToken = "";
    public String mDeviceToken = "";
    private LinkedHashMap<String, String> handledMessageId = new LinkedHashMap<String, String>() { // from class: com.taobao.accs.data.MessageHandler.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, String> entry) {
            return size() > 50;
        }
    };
    private Map<String, AssembleMessage> assembleMessageMap = new HashMap();
    private Runnable mRestoreTrafficsRunnable = new Runnable() { // from class: com.taobao.accs.data.MessageHandler.3
        @Override // java.lang.Runnable
        public void run() {
            TrafficsMonitor trafficsMonitor = MessageHandler.this.mTrafficMonitor;
            if (trafficsMonitor != null) {
                trafficsMonitor.restoreTraffics();
            }
        }
    };

    public MessageHandler(Context context, BaseConnection baseConnection) {
        String str;
        this.TAG = "MsgRecv_";
        this.mContext = context;
        this.mConnection = baseConnection;
        this.mTrafficMonitor = new TrafficsMonitor(context);
        this.mFlowControl = new FlowControl(this.mContext);
        this.mAntiBrush = new AntiBrush(this.mContext);
        if (baseConnection == null) {
            str = this.TAG;
        } else {
            str = this.TAG + baseConnection.mConfigTag;
        }
        this.TAG = str;
        restoreMessageId();
        restoreTraffics();
    }

    private Intent buildBaseReceiveIntent(Message message) {
        Intent intent = new Intent(Constants.ACTION_RECEIVE);
        intent.setPackage(message.packageName);
        intent.putExtra(Constants.KEY_COMMAND, message.command);
        intent.putExtra(Constants.KEY_SERVICE_ID, message.serviceId);
        intent.putExtra(Constants.KEY_USER_ID, message.userinfo);
        Integer num = message.command;
        if (num != null && num.intValue() == 100) {
            intent.putExtra(Constants.KEY_DATA_ID, message.cunstomDataId);
        }
        return intent;
    }

    private byte[] gzipInputStream(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[Message.FLAG_REQ_BIT2];
            while (true) {
                int i = gZIPInputStream.read(bArr);
                if (i <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
                try {
                    gZIPInputStream.close();
                    byteArrayOutputStream.close();
                } catch (Exception unused) {
                }
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            ALog.e(this.TAG, "uncompress data error " + e.toString(), new Object[0]);
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", this.mConnectType + " uncompress data error " + e.toString());
            return null;
        } finally {
            gZIPInputStream.close();
            byteArrayOutputStream.close();
        }
    }

    private void handleControlMessage(Message message, byte[] bArr, byte[] bArr2, String str) {
        byte[] bArr3;
        char c;
        JSONObject jSONObject;
        int i = -8;
        try {
            bArr3 = bArr;
            try {
                JSONObject jSONObject2 = new JSONObject(new String(bArr3));
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.d(this.TAG, "handleControlMessage parse", "json", jSONObject2.toString());
                }
                i = message.command.intValue() == 100 ? 200 : jSONObject2.getInt("code");
                try {
                    if (i == 200) {
                        int iIntValue = message.command.intValue();
                        if (iIntValue == 1) {
                            UtilityImpl.saveUtdid(Constants.SP_FILE_NAME, this.mContext);
                            try {
                                this.mConnection.getClientManager().onAppBind(this.mContext.getPackageName());
                                JSONObject jSONObject3 = jSONObject2.getJSONObject("data");
                                this.mAccsDeviceToken = JsonUtility.getString(jSONObject3, Constants.KEY_ACCS_TOKEN, null);
                                this.mDeviceToken = JsonUtility.getString(jSONObject3, "deviceToken", null);
                                String string = JsonUtility.getString(jSONObject3, "regId", null);
                                if (!TextUtils.isEmpty(this.mDeviceToken)) {
                                    Config.setDeviceToken(this.mContext, this.mDeviceToken);
                                }
                                if (!TextUtils.isEmpty(string) && !string.equals(OrangeAdapter.getRegId(this.mContext))) {
                                    this.mConnection.getClientManager().clearClients();
                                    OrangeAdapter.clearRegId(this.mContext);
                                }
                                if (jSONObject3 != null) {
                                    JSONArray jSONArray = jSONObject3.getJSONArray(Constants.KEY_PACKAGE_NAMES);
                                    if (jSONArray != null) {
                                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                            String string2 = jSONArray.getString(i2);
                                            if (UtilityImpl.packageExist(this.mContext, string2)) {
                                                this.mConnection.getClientManager().onAppBind(message.packageName);
                                                c = 0;
                                            } else {
                                                c = 0;
                                                ALog.d(this.TAG, "unbind app", "pkg", string2);
                                                BaseConnection baseConnection = this.mConnection;
                                                baseConnection.send(Message.buildUnbindApp(baseConnection.getHost(null), string2), true);
                                            }
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                                String str2 = this.TAG;
                                                Object[] objArr = new Object[1];
                                                objArr[c] = th;
                                                ALog.i(str2, "no token/invalid app", objArr);
                                                onResult(message, i, null, bArr3, null);
                                                addTrafficsInfo(new TrafficsMonitor.TrafficInfo(message.serviceId, g.m(), str, bArr2.length));
                                            }
                                        }
                                        c = 0;
                                        if (jSONObject3.has(Constants.KEY_EVENT_COLLECT_CONTROL) && (jSONObject = jSONObject3.getJSONObject(Constants.KEY_EVENT_COLLECT_CONTROL)) != null) {
                                            OrangeAdapter.saveConfigToSP(this.mContext, Constants.KEY_EVENT_COLLECT_SWITCH, jSONObject.getBoolean(Constants.KEY_EVENT_COLLECT_SWITCH));
                                            OrangeAdapter.saveEventCollectStrategy(this.mContext, jSONObject.toString());
                                        }
                                    } else {
                                        c = 0;
                                        if (jSONObject3.has(Constants.KEY_EVENT_COLLECT_CONTROL)) {
                                            OrangeAdapter.saveConfigToSP(this.mContext, Constants.KEY_EVENT_COLLECT_SWITCH, jSONObject.getBoolean(Constants.KEY_EVENT_COLLECT_SWITCH));
                                            OrangeAdapter.saveEventCollectStrategy(this.mContext, jSONObject.toString());
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                c = 0;
                            }
                        } else if (iIntValue == 2) {
                            this.mConnection.getClientManager().onAppUnbind(message.packageName);
                        } else if (iIntValue == 3) {
                            this.mConnection.getClientManager().onUserBind(message.packageName, message.userinfo);
                        } else if (iIntValue == 4) {
                            this.mConnection.getClientManager().onUserUnBind(message.packageName, message.userinfo);
                        } else if (iIntValue == 100 && (this.mConnection instanceof InAppConnection) && "4|sal|accs-iot".equals(message.target)) {
                            ((InAppConnection) this.mConnection).onReceiveAccsHeartbeatResp(jSONObject2);
                        }
                        onResult(message, i, null, bArr3, null);
                        addTrafficsInfo(new TrafficsMonitor.TrafficInfo(message.serviceId, g.m(), str, bArr2.length));
                    }
                    if (message.command.intValue() == 3 && i == 300) {
                        this.mConnection.getClientManager().onAppUnbind(message.packageName);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    ALog.e(this.TAG, "handleControlMessage", th, new Object[0]);
                    AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "handleControlMessage", "", this.mConnectType + th.toString());
                }
            } catch (Throwable th4) {
                th = th4;
                ALog.e(this.TAG, "handleControlMessage", th, new Object[0]);
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "handleControlMessage", "", this.mConnectType + th.toString());
                onResult(message, i, null, bArr3, null);
                addTrafficsInfo(new TrafficsMonitor.TrafficInfo(message.serviceId, g.m(), str, bArr2.length));
            }
        } catch (Throwable th5) {
            th = th5;
            bArr3 = bArr;
        }
        onResult(message, i, null, bArr3, null);
        addTrafficsInfo(new TrafficsMonitor.TrafficInfo(message.serviceId, g.m(), str, bArr2.length));
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20441. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    private void handleMessage(int r59, byte[] r60, java.lang.String r61, int r62, int r63, long r64) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2044
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.data.MessageHandler.handleMessage(int, byte[], java.lang.String, int, int, long):void");
    }

    private boolean isDuplicateMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.handledMessageId.containsKey(str);
    }

    private boolean isNetWorkError(int i) {
        return i == -1 || i == -9 || i == -18 || i == -10 || i == -11;
    }

    private void monitorPerf(Message message, int i, boolean z) {
        boolean z2;
        try {
            NetPerformanceMonitor netPermanceMonitor = message.getNetPermanceMonitor();
            if (netPermanceMonitor == null) {
                return;
            }
            URL url = message.host;
            String string = url == null ? null : url.toString();
            if (i == 200) {
                if (message.retryTimes > 0) {
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "succ", 0.0d);
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "succ_" + message.retryTimes, 0.0d);
                } else {
                    AppMonitorAdapter.commitAlarmSuccess("accs", BaseMonitor.ALARM_POINT_REQUEST, string);
                }
                z2 = true;
            } else {
                if (message.retryTimes > 0) {
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "fail＿" + i, 0.0d);
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "fail", 0.0d);
                } else if (i != -13) {
                    AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQUEST, string, UtilityImpl.int2String(i), this.mConnectType + message.serviceId + message.timeout);
                }
                netPermanceMonitor.setFailReason(i);
                z2 = false;
            }
            netPermanceMonitor.setRet(z2);
            if (z) {
                if (message.isCancel) {
                    netPermanceMonitor.setRet(false);
                    netPermanceMonitor.setFailReason("msg cancel");
                }
                a.a.commitStat(netPermanceMonitor);
            }
        } catch (Throwable th) {
            ALog.e(this.TAG, "monitorPerf", th, new Object[0]);
        }
    }

    private Map<Integer, String> parseExtHeader(MessageStreamReader messageStreamReader) {
        HashMap map = null;
        if (messageStreamReader == null) {
            return null;
        }
        try {
            int i = messageStreamReader.readShort();
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.d(this.TAG, "extHeaderLen:" + i, new Object[0]);
            }
            int i2 = 0;
            while (i2 < i) {
                int i3 = messageStreamReader.readShort();
                int i4 = (64512 & i3) >> 10;
                int i5 = i3 & Message.EXT_HEADER_VALUE_MAX_LEN;
                String string = messageStreamReader.readString(i5);
                i2 = i2 + 2 + i5;
                if (map == null) {
                    map = new HashMap();
                }
                map.put(Integer.valueOf(i4), string);
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.d(this.TAG, "", "extHeaderType", Integer.valueOf(i4), "value", string);
                }
            }
            return map;
        } catch (Exception e) {
            ALog.e(this.TAG, "parseExtHeader", e, new Object[0]);
            return map;
        }
    }

    private byte[] putBurstMessage(String str, Map<Integer, String> map, byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    int i = Integer.parseInt(map.get(17));
                    int i2 = Integer.parseInt(map.get(16));
                    if (i2 <= 1) {
                        throw new RuntimeException("burstNums <= 1");
                    }
                    if (i < 0 || i >= i2) {
                        throw new RuntimeException("burstNums:" + i2 + " burstIndex:" + i);
                    }
                    String str2 = map.get(18);
                    long j = 0;
                    try {
                        String str3 = map.get(15);
                        if (!TextUtils.isEmpty(str3)) {
                            j = Long.parseLong(str3);
                        }
                    } catch (Throwable th) {
                        ALog.w(this.TAG, "putBurstMessage", th, new Object[0]);
                    }
                    AssembleMessage assembleMessage = this.assembleMessageMap.get(str);
                    if (assembleMessage == null) {
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.i(this.TAG, "putBurstMessage", Constants.KEY_DATA_ID, str, "burstLength", Integer.valueOf(i2));
                        }
                        assembleMessage = new AssembleMessage(str, i2, str2);
                        assembleMessage.setTimeOut(j);
                        this.assembleMessageMap.put(str, assembleMessage);
                    }
                    return assembleMessage.putBurst(i, i2, bArr);
                }
            } catch (Throwable th2) {
                ALog.w(this.TAG, "putBurstMessage", th2, new Object[0]);
                return null;
            }
        }
        throw new RuntimeException("burstLength == 0");
    }

    private void putBusinessAckInfoToIntent(Intent intent, String str, String str2, short s) {
        if (intent != null) {
            if (!TextUtils.isEmpty(str)) {
                intent.putExtra("source", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                intent.putExtra(Constants.KEY_TARGET, str2);
            }
            intent.putExtra(Constants.KEY_FLAGS, s);
        }
    }

    private void putExtHeaderToIntent(Map<Integer, String> map, Intent intent) {
        if (map == null || intent == null) {
            return;
        }
        intent.putExtra(TaoBaseService.ExtraInfo.EXT_HEADER, (HashMap) map);
    }

    private void recordMessageId(String str) {
        if (TextUtils.isEmpty(str) || this.handledMessageId.containsKey(str)) {
            return;
        }
        this.handledMessageId.put(str, str);
        saveMessageId();
    }

    private void restoreMessageId() {
        try {
            File file = new File(this.mContext.getDir("accs", 0), "message" + this.mConnection.getAppkey());
            if (!file.exists()) {
                ALog.d(this.TAG, "message file not exist", new Object[0]);
                return;
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return;
                }
                this.handledMessageId.put(line, line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveMessageId() {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.mContext.getDir("accs", 0), "message" + this.mConnection.getAppkey()));
            fileWriter.write("");
            Iterator<String> it = this.handledMessageId.keySet().iterator();
            while (it.hasNext()) {
                fileWriter.append((CharSequence) it.next()).append((CharSequence) "\r\n");
            }
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void utStat(Message message, int i) {
        if (message == null) {
            return;
        }
        String deviceId = UtilityImpl.getDeviceId(this.mContext);
        String str = System.currentTimeMillis() + "";
        boolean z = i == 200;
        int iIntValue = message.command.intValue();
        if (iIntValue == 1) {
            BindAppStatistic bindAppStatistic = new BindAppStatistic();
            bindAppStatistic.deviceId = deviceId;
            bindAppStatistic.time = str;
            bindAppStatistic.ret = z;
            bindAppStatistic.setFailReason(i);
            bindAppStatistic.commitUT();
            return;
        }
        if (iIntValue != 3) {
            return;
        }
        BindUserStatistic bindUserStatistic = new BindUserStatistic();
        bindUserStatistic.deviceId = deviceId;
        bindUserStatistic.time = str;
        bindUserStatistic.ret = z;
        bindUserStatistic.userId = message.userinfo;
        bindUserStatistic.setFailReason(i);
        bindUserStatistic.commitUT();
    }

    private void utStatSendAck(String str, String str2) {
        SendAckStatistic sendAckStatistic = new SendAckStatistic();
        sendAckStatistic.deviceId = UtilityImpl.getDeviceId(this.mContext);
        sendAckStatistic.dataId = str;
        sendAckStatistic.sendTime = "" + System.currentTimeMillis();
        sendAckStatistic.failReason = "";
        sendAckStatistic.serviceId = str2;
        sendAckStatistic.sessionId = "";
        sendAckStatistic.commitUT();
    }

    public void addTrafficsInfo(final TrafficsMonitor.TrafficInfo trafficInfo) {
        try {
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.data.MessageHandler.2
                @Override // java.lang.Runnable
                public void run() {
                    TrafficsMonitor trafficsMonitor = MessageHandler.this.mTrafficMonitor;
                    if (trafficsMonitor != null) {
                        trafficsMonitor.addTrafficInfo(trafficInfo);
                    }
                }
            });
        } catch (Throwable th) {
            ALog.e(this.TAG, "addTrafficsInfo", th, new Object[0]);
        }
    }

    public void cancelControlMessage(Message message) {
        if (this.unHandleMessage.keySet().size() > 0) {
            Iterator<Message.Id> it = this.unHandleMessage.keySet().iterator();
            while (it.hasNext()) {
                Message message2 = this.unHandleMessage.get(it.next());
                if (message2 != null && message2.command != null && message2.getPackageName().equals(message.getPackageName())) {
                    switch (message.command.intValue()) {
                        case 1:
                        case 2:
                            if (message2.command.intValue() == 1 || message2.command.intValue() == 2) {
                                message2.isCancel = true;
                            }
                            break;
                        case 3:
                        case 4:
                            if (message2.command.intValue() == 3 || message2.command.intValue() == 4) {
                                message2.isCancel = true;
                            }
                            break;
                        case 5:
                        case 6:
                            if (message2.command.intValue() == 5 || message2.command.intValue() == 6) {
                                message2.isCancel = true;
                            }
                            break;
                    }
                }
                if (message2 != null && message2.isCancel) {
                    ALog.e(this.TAG, "cancelControlMessage", Constants.KEY_COMMAND, message2.command);
                }
            }
        }
    }

    public ReceiveMsgStat getReceiveMsgStat() {
        return this.mReceiveMsgStat;
    }

    public int getUnhandledCount() {
        return this.unHandleMessage.size();
    }

    public Message getUnhandledMessage(String str) {
        return this.unHandleMessage.get(new Message.Id(0, str));
    }

    public Set<Message.Id> getUnhandledMessageIds() {
        return this.unHandleMessage.keySet();
    }

    public Collection<Message> getUnhandledMessages() {
        return this.unHandleMessage.values();
    }

    public boolean getUnrcvPing() {
        return this.unRevPing;
    }

    public void onMessage(byte[] bArr) throws IOException {
        onMessage(bArr, null);
    }

    public void onNetworkFail(int i) {
        this.unRevPing = false;
        Message.Id[] idArr = (Message.Id[]) this.unHandleMessage.keySet().toArray(new Message.Id[0]);
        if (idArr.length > 0) {
            ALog.d(this.TAG, "onNetworkFail", new Object[0]);
            for (Message.Id id : idArr) {
                Message messageRemove = this.unHandleMessage.remove(id);
                if (messageRemove != null) {
                    onResult(messageRemove, i);
                }
            }
        }
    }

    public void onRcvPing() {
        ALog.d(this.TAG, "onRcvPing", new Object[0]);
        synchronized (MessageHandler.class) {
            this.unRevPing = false;
        }
    }

    public void onResult(Message message, int i) {
        onResult(message, i, null, null, null);
    }

    public void onSend(Message message) {
        String str;
        Message message2 = this.mLastSendMessage;
        if (message2 != null && (str = message.cunstomDataId) != null && message.serviceId != null && message2.cunstomDataId.equals(str) && this.mLastSendMessage.serviceId.equals(message.serviceId)) {
            UTMini.getInstance().commitEvent(66001, "SEND_REPEAT", message.serviceId, message.cunstomDataId, Long.valueOf(Thread.currentThread().getId()));
        }
        if (message.getType() == -1 || message.getType() == 2 || message.isAck) {
            return;
        }
        this.unHandleMessage.put(message.getMsgId(), message);
    }

    public void onSendPing() {
        ALog.d(this.TAG, "onSendPing", new Object[0]);
        synchronized (MessageHandler.class) {
            this.unRevPing = true;
        }
    }

    public Message removeUnhandledMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.unHandleMessage.remove(new Message.Id(0, str));
    }

    public void restoreTraffics() {
        try {
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(this.mRestoreTrafficsRunnable);
        } catch (Throwable th) {
            ALog.e(this.TAG, "restoreTraffics", th, new Object[0]);
        }
    }

    public void setReceiveMsgStat(ReceiveMsgStat receiveMsgStat) {
        this.mReceiveMsgStat = receiveMsgStat;
    }

    public void onMessage(byte[] bArr, String str) throws IOException {
        onMessage(bArr, str, 0L);
    }

    public void onResult(Message message, int i, Map<Integer, String> map) {
        onResult(message, i, null, null, map);
    }

    public void onMessage(byte[] bArr, String str, long j) throws IOException {
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.i(this.TAG, "onMessage", "host", str);
        }
        MessageStreamReader messageStreamReader = new MessageStreamReader(bArr);
        try {
            int i = messageStreamReader.readByte();
            int i2 = (i & 240) >> 4;
            ALog.Level level = ALog.Level.D;
            if (ALog.isPrintLog(level)) {
                ALog.d(this.TAG, "version:" + i2, new Object[0]);
            }
            int i3 = i & 15;
            if (ALog.isPrintLog(level)) {
                ALog.d(this.TAG, "compress:" + i3, new Object[0]);
            }
            int i4 = messageStreamReader.readByte();
            int i5 = messageStreamReader.readShort();
            if (ALog.isPrintLog(level)) {
                ALog.d(this.TAG, "totalLen:" + i5, new Object[0]);
            }
            int i6 = 0;
            while (i6 < i5) {
                int i7 = messageStreamReader.readShort();
                int i8 = i6 + 2;
                if (i7 > 0) {
                    byte[] bArr2 = new byte[i7];
                    messageStreamReader.read(bArr2);
                    if (ALog.isPrintLog(ALog.Level.D)) {
                        ALog.d(this.TAG, "buf len:" + i7, new Object[0]);
                    }
                    int i9 = i8 + i7;
                    int i10 = i3;
                    handleMessage(i10, bArr2, str, i2, i4, j);
                    i3 = i10;
                    i6 = i9;
                } else {
                    throw new IOException("data format error");
                }
            }
            messageStreamReader.close();
        } catch (Throwable th) {
            try {
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", this.mConnectType + th.toString());
                ALog.e(this.TAG, "", th, new Object[0]);
            } finally {
                messageStreamReader.close();
            }
        }
    }

    public void onResult(Message message, int i, Message.ReqType reqType, byte[] bArr, Map<Integer, String> map) {
        if (message.command != null && message.getType() >= 0 && message.getType() != 2) {
            String str = message.cunstomDataId;
            if (str != null) {
                this.reqTasks.remove(str);
            }
            Message.ReqType reqType2 = null;
            if (this.mAntiBrush.checkAntiBrush(message.host, map)) {
                i = ErrorCode.SERVIER_ANTI_BRUSH;
                reqType = null;
                bArr = null;
                map = null;
            }
            int iUpdateFlowCtrlInfo = this.mFlowControl.updateFlowCtrlInfo(map, message.serviceId);
            if (iUpdateFlowCtrlInfo != 0) {
                if (iUpdateFlowCtrlInfo == 2) {
                    i = ErrorCode.SERVIER_HIGH_LIMIT;
                } else {
                    i = iUpdateFlowCtrlInfo == 3 ? ErrorCode.SERVIER_HIGH_LIMIT_BRUSH : ErrorCode.SERVIER_LOW_LIMIT;
                }
                bArr = null;
                map = null;
            } else {
                reqType2 = reqType;
            }
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.d(this.TAG, "onResult", Constants.KEY_COMMAND, message.command, "erorcode", Integer.valueOf(i));
            }
            if (message.command.intValue() == 102) {
                return;
            }
            if (!message.isCancel) {
                if (isNetWorkError(i) && message.command.intValue() != 100 && message.retryTimes <= Message.CONTROL_MAX_RETRY_TIMES) {
                    message.startSendTime = System.currentTimeMillis();
                    int i2 = message.retryTimes + 1;
                    message.retryTimes = i2;
                    ALog.d(this.TAG, "onResult", "retryTimes", Integer.valueOf(i2));
                    this.mConnection.send(message, true);
                    monitorPerf(message, i, true);
                } else {
                    monitorPerf(message, i, true);
                    Intent intentBuildBaseReceiveIntent = buildBaseReceiveIntent(message);
                    intentBuildBaseReceiveIntent.putExtra("errorCode", i);
                    Message.ReqType reqTypeValueOf = Message.ReqType.valueOf(3 & (message.flags >> 13));
                    if (reqType2 == Message.ReqType.RES || reqTypeValueOf == Message.ReqType.REQ) {
                        intentBuildBaseReceiveIntent.putExtra(Constants.KEY_SEND_TYPE, Constants.SEND_TYPE_RES);
                    }
                    if (i == 200) {
                        intentBuildBaseReceiveIntent.putExtra("data", bArr);
                    }
                    intentBuildBaseReceiveIntent.putExtra("appKey", this.mConnection.mAppkey);
                    intentBuildBaseReceiveIntent.putExtra(Constants.KEY_CONFIG_TAG, this.mConnection.mConfigTag);
                    putExtHeaderToIntent(map, intentBuildBaseReceiveIntent);
                    MsgDistribute.getInstance().distribute(this.mContext, intentBuildBaseReceiveIntent);
                    if (!TextUtils.isEmpty(message.serviceId)) {
                        UTMini.getInstance().commitEvent(66001, "MsgToBuss0", "commandId=" + message.command, "serviceId=" + message.serviceId + " errorCode=" + i + " dataId=" + message.dataId, Integer.valueOf(Constants.SDK_VERSION_CODE));
                        StringBuilder sb = new StringBuilder("1commandId=");
                        sb.append(message.command);
                        sb.append("serviceId=");
                        sb.append(message.serviceId);
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_TO_BUSS, sb.toString(), 0.0d);
                    }
                }
            } else {
                ALog.e(this.TAG, "onResult message is cancel", Constants.KEY_COMMAND, message.command);
                monitorPerf(message, i, true);
            }
            utStat(message, i);
            return;
        }
        ALog.d(this.TAG, "onError, skip ping/ack", new Object[0]);
    }
}
