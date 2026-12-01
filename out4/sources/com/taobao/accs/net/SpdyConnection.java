package com.taobao.accs.net;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.view.menu.c;
import androidx.credentials.e;
import anet.channel.g;
import anet.channel.strategy.d;
import com.alibaba.fastjson.serializer.b;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.alipay.android.phone.mobilesdk.socketcraft.monitor.MonitorItemConstants;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.connection.ConnectionServiceManager;
import com.taobao.accs.data.Message;
import com.taobao.accs.data.MessageHandler;
import com.taobao.accs.ut.monitor.SessionMonitor;
import com.taobao.accs.ut.monitor.TrafficsMonitor;
import com.taobao.accs.ut.statistics.MonitorStatistic;
import com.taobao.accs.ut.statistics.ReceiveMsgStat;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.LoadSoFailUtil;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.accs.utl.Utils;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.net.URL;
import java.net.URLEncoder;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.android.spdy.AccsSSLCallback;
import org.android.spdy.RequestPriority;
import org.android.spdy.SessionCb;
import org.android.spdy.SessionInfo;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyByteArray;
import org.android.spdy.SpdyDataProvider;
import org.android.spdy.SpdyRequest;
import org.android.spdy.SpdySession;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.android.spdy.Spdycb;
import org.android.spdy.SuperviseConnectInfo;
import org.android.spdy.SuperviseData;
import y2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SpdyConnection extends BaseConnection implements Spdycb, SessionCb {
    private static final int ACCS_CONN_TIMEOUT = 120000;
    private static final int CONN_TIMEOUT = 40000;
    private static final int DEFAULT_RETRY_TIME = 5000;
    private static final String HTTP_STATUS = ":status";
    private static final int MAX_RETRY_TIMES = 4;
    protected static final int MAX_TIMEOUT_DATA = 3;
    private static final int REQ_TIMEOUT = 80000;
    private static final String TAG = "SilenceConn_";
    public static String channelAuthRegId = null;
    private static final long nanoToMs = 1000000;
    private long lastPingTime;
    private long lastPingTimeNano;
    private SpdyAgent mAgent;
    private boolean mCanUserProxy;
    private Object mConnLock;
    private long mConnStartTime;
    private long mConnStartTimeNano;
    protected ScheduledFuture<?> mConnTimoutFuture;
    private String mFinalUrl;
    private HttpDnsProvider mHttpDnsProvider;
    protected String mIp;
    private boolean mLastConnectFail;
    private LinkedList<Message> mMessageList;
    private MonitorStatistic mMonitorInfo;
    protected int mPort;
    private String mProxy;
    protected String mProxyIp;
    protected int mProxyPort;
    private boolean mRunning;
    private SpdySession mSession;
    private String mSessionId;
    private SessionMonitor mStatistic;
    private int mStatus;
    private NetworkThread mThread;
    private String mUrl;
    private int sessionConnectInterval;
    private String testUrl;

    public class NetworkThread extends Thread {
        private final String TAG;
        public int failTimes;
        long lastConnectTime;

        public NetworkThread(String str) {
            super(str);
            this.TAG = getName();
            this.failTimes = 0;
        }

        private void tryConnect(boolean z) {
            if (SpdyConnection.this.mStatus == 1) {
                if (SpdyConnection.this.mStatus != 1 || System.currentTimeMillis() - this.lastConnectTime <= 5000) {
                    return;
                }
                this.failTimes = 0;
                return;
            }
            ALog.d(SpdyConnection.this.getTag(), "tryConnect", "force", Boolean.valueOf(z));
            if (!UtilityImpl.isNetworkConnected(SpdyConnection.this.mContext)) {
                ALog.e(this.TAG, "Network not available", new Object[0]);
                return;
            }
            if (z) {
                this.failTimes = 0;
            }
            ALog.i(this.TAG, "tryConnect", "force", Boolean.valueOf(z), "failTimes", Integer.valueOf(this.failTimes));
            if (SpdyConnection.this.mStatus != 1 && this.failTimes >= 4) {
                SpdyConnection.this.mCanUserProxy = true;
                ALog.e(this.TAG, "tryConnect fail", "maxTimes", 4);
                return;
            }
            if (SpdyConnection.this.mStatus != 1) {
                if (SpdyConnection.this.mConnectionType == 1 && this.failTimes == 0) {
                    ALog.i(this.TAG, "tryConnect in app, no sleep", new Object[0]);
                } else {
                    ALog.i(this.TAG, "tryConnect, need sleep", new Object[0]);
                    if (OrangeAdapter.isSpdyConnectSleepEnable() || UtilityImpl.isForeground(SpdyConnection.this.mContext)) {
                        try {
                            Thread.sleep(5000L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
                SpdyConnection.this.mProxy = "";
                if (this.failTimes == 3) {
                    SpdyConnection.this.mHttpDnsProvider.forceUpdateStrategy(SpdyConnection.this.getChannelHost());
                }
                SpdyConnection.this.connect(null);
                SpdyConnection.this.mStatistic.setRetryTimes(this.failTimes);
                if (SpdyConnection.this.mStatus == 1) {
                    this.lastConnectTime = System.currentTimeMillis();
                    return;
                }
                this.failTimes++;
                ALog.e(this.TAG, "try connect fail, ready for reconnect", new Object[0]);
                tryConnect(false);
            }
        }

        /* JADX WARN: Code duplicated, block: B:149:0x040b A[Catch: all -> 0x0418, TryCatch #17 {all -> 0x0418, blocks: (B:147:0x03fe, B:149:0x040b, B:152:0x041b, B:153:0x0421, B:173:0x047a, B:174:0x047b, B:175:0x048b, B:181:0x049a, B:154:0x0422, B:156:0x042f, B:158:0x043d, B:160:0x0441, B:162:0x0447, B:167:0x0452, B:168:0x0462, B:169:0x0464, B:170:0x0476, B:176:0x048c, B:177:0x0495), top: B:260:0x03fe, inners: #13, #16 }] */
        /* JADX WARN: Code duplicated, block: B:156:0x042f A[Catch: all -> 0x0450, TryCatch #13 {all -> 0x0450, blocks: (B:154:0x0422, B:156:0x042f, B:158:0x043d, B:160:0x0441, B:162:0x0447, B:167:0x0452, B:168:0x0462, B:169:0x0464, B:170:0x0476), top: B:253:0x0422, outer: #17 }] */
        /* JADX WARN: Code duplicated, block: B:158:0x043d A[Catch: all -> 0x0450, TryCatch #13 {all -> 0x0450, blocks: (B:154:0x0422, B:156:0x042f, B:158:0x043d, B:160:0x0441, B:162:0x0447, B:167:0x0452, B:168:0x0462, B:169:0x0464, B:170:0x0476), top: B:253:0x0422, outer: #17 }] */
        /* JADX WARN: Code duplicated, block: B:174:0x047b A[Catch: all -> 0x0418, TryCatch #17 {all -> 0x0418, blocks: (B:147:0x03fe, B:149:0x040b, B:152:0x041b, B:153:0x0421, B:173:0x047a, B:174:0x047b, B:175:0x048b, B:181:0x049a, B:154:0x0422, B:156:0x042f, B:158:0x043d, B:160:0x0441, B:162:0x0447, B:167:0x0452, B:168:0x0462, B:169:0x0464, B:170:0x0476, B:176:0x048c, B:177:0x0495), top: B:260:0x03fe, inners: #13, #16 }] */
        /* JADX WARN: Code duplicated, block: B:253:0x0422 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:258:0x048c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:260:0x03fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:282:0x0462 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Message message;
            boolean z;
            Integer num;
            int size;
            Message message2;
            Integer num2;
            Integer num3;
            char c = 3;
            int i = 4;
            ALog.i(this.TAG, "NetworkThread run", new Object[0]);
            this.failTimes = 0;
            Message message3 = null;
            while (SpdyConnection.this.mRunning) {
                ALog.d(this.TAG, "ready to get message", new Object[0]);
                synchronized (SpdyConnection.this.mMessageList) {
                    if (SpdyConnection.this.mMessageList.size() == 0) {
                        try {
                            ALog.d(this.TAG, "no message, wait", new Object[0]);
                            SpdyConnection.this.mMessageList.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    ALog.d(this.TAG, "try get message", new Object[0]);
                    if (SpdyConnection.this.mMessageList.size() != 0) {
                        message3 = (Message) SpdyConnection.this.mMessageList.getFirst();
                        if (message3.getNetPermanceMonitor() != null) {
                            message3.getNetPermanceMonitor().onTakeFromQueue();
                        }
                    }
                    message = message3;
                }
                if (!SpdyConnection.this.mRunning) {
                    break;
                }
                if (message != null) {
                    ALog.d(this.TAG, "sendMessage not null", new Object[0]);
                    try {
                        int type = message.getType();
                        String str = this.TAG;
                        String strName = Message.MsgType.name(type);
                        Integer numValueOf = Integer.valueOf(SpdyConnection.this.mStatus);
                        try {
                            Object[] objArr = new Object[i];
                            objArr[0] = "type";
                            objArr[1] = strName;
                            objArr[2] = CommonConstant.KEY_STATUS;
                            objArr[c] = numValueOf;
                            ALog.i(str, "sendMessage", objArr);
                            if (type == 2) {
                                try {
                                    if (SpdyConnection.this.mConnectionType == 1) {
                                        ALog.d(this.TAG, "sendMessage INAPP ping, skip", new Object[0]);
                                        try {
                                            ALog.d(this.TAG, "send succ, remove it", new Object[0]);
                                            synchronized (SpdyConnection.this.mMessageList) {
                                                try {
                                                    SpdyConnection.this.mMessageList.remove(message);
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            ALog.e(this.TAG, " run finally error", th2, new Object[0]);
                                        }
                                    } else {
                                        if (System.currentTimeMillis() - SpdyConnection.this.lastPingTime >= (HeartbeatManager.getInstance(SpdyConnection.this.mContext).getInterval() - 1) * 1000 || message.force) {
                                            String str2 = this.TAG;
                                            Boolean boolValueOf = Boolean.valueOf(message.force);
                                            Long lValueOf = Long.valueOf(System.currentTimeMillis() - SpdyConnection.this.lastPingTime);
                                            Object[] objArr2 = new Object[i];
                                            objArr2[0] = "force";
                                            objArr2[1] = boolValueOf;
                                            objArr2[2] = "last ping";
                                            objArr2[c] = lValueOf;
                                            ALog.d(str2, "sendMessage", objArr2);
                                            tryConnect(true);
                                            if (SpdyConnection.this.mSession == null || SpdyConnection.this.mStatus != 1) {
                                                z = false;
                                            } else if (System.currentTimeMillis() - SpdyConnection.this.lastPingTime >= (HeartbeatManager.getInstance(SpdyConnection.this.mContext).getInterval() - 1) * 1000) {
                                                ALog.i(this.TAG, "sendMessage onSendPing", new Object[0]);
                                                SpdyConnection.this.mMessageHandler.onSendPing();
                                                SpdyConnection.this.mSession.submitPing();
                                                SpdyConnection.this.mStatistic.onSendPing();
                                                SpdyConnection.this.lastPingTime = System.currentTimeMillis();
                                                SpdyConnection.this.lastPingTimeNano = System.nanoTime();
                                                SpdyConnection.this.setPingTimeOut();
                                            }
                                        } else {
                                            tryConnect(false);
                                        }
                                        z = true;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    z = true;
                                    try {
                                        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, message.serviceId, "1", SpdyConnection.this.mConnectionType + th.toString());
                                        th.printStackTrace();
                                        ALog.e(this.TAG, "service connection run", th, new Object[0]);
                                        if (z) {
                                            ALog.d(this.TAG, "send succ, remove it", new Object[0]);
                                            synchronized (SpdyConnection.this.mMessageList) {
                                                SpdyConnection.this.mMessageList.remove(message);
                                            }
                                        } else {
                                            try {
                                                SpdyConnection.this.close();
                                                if (SpdyConnection.this.mStatistic != null) {
                                                    SpdyConnection.this.mStatistic.setCloseReason("send fail");
                                                }
                                                synchronized (SpdyConnection.this.mMessageList) {
                                                    try {
                                                        while (size >= 0) {
                                                            message2 = (Message) SpdyConnection.this.mMessageList.get(size);
                                                            if (message2 == null) {
                                                            }
                                                        }
                                                        ALog.e(this.TAG, "network disconnected, wait", new Object[0]);
                                                        SpdyConnection.this.mMessageList.wait();
                                                    } catch (Throwable th4) {
                                                        throw th4;
                                                    }
                                                }
                                            } catch (Throwable th5) {
                                                ALog.e(this.TAG, " run finally error", th5, new Object[0]);
                                            }
                                        }
                                        message3 = message;
                                        c = 3;
                                        i = 4;
                                    } catch (Throwable th6) {
                                        try {
                                            if (z) {
                                                ALog.d(this.TAG, "send succ, remove it", new Object[0]);
                                                synchronized (SpdyConnection.this.mMessageList) {
                                                    SpdyConnection.this.mMessageList.remove(message);
                                                    throw th6;
                                                }
                                            }
                                            SpdyConnection.this.close();
                                            if (SpdyConnection.this.mStatistic != null) {
                                                SpdyConnection.this.mStatistic.setCloseReason("send fail");
                                            }
                                            synchronized (SpdyConnection.this.mMessageList) {
                                                try {
                                                    for (int size2 = SpdyConnection.this.mMessageList.size() - 1; size2 >= 0; size2--) {
                                                        Message message4 = (Message) SpdyConnection.this.mMessageList.get(size2);
                                                        if (message4 != null && (num = message4.command) != null && (num.intValue() == 100 || message4.command.intValue() == 201)) {
                                                            SpdyConnection.this.mMessageHandler.onResult(message4, -1);
                                                            SpdyConnection.this.mMessageList.remove(size2);
                                                        }
                                                    }
                                                    ALog.e(this.TAG, "network disconnected, wait", new Object[0]);
                                                    SpdyConnection.this.mMessageList.wait();
                                                    throw th6;
                                                } catch (Throwable th7) {
                                                    throw th7;
                                                }
                                            }
                                        } catch (Throwable th8) {
                                            ALog.e(this.TAG, " run finally error", th8, new Object[0]);
                                            throw th6;
                                        }
                                        ALog.e(this.TAG, " run finally error", th8, new Object[0]);
                                        throw th6;
                                    }
                                }
                            } else {
                                if (type == 1) {
                                    tryConnect(true);
                                    if (SpdyConnection.this.mStatus != 1 || SpdyConnection.this.mSession == null) {
                                        z = false;
                                    } else {
                                        SpdyConnection spdyConnection = SpdyConnection.this;
                                        byte[] bArrBuild = message.build(spdyConnection.mContext, spdyConnection.mConnectionType);
                                        message.setSendTime(System.currentTimeMillis());
                                        if (bArrBuild.length <= 49152 || message.command.intValue() == 102) {
                                            int id = message.isAck ? -message.getMsgId().getId() : message.getMsgId().getId();
                                            SpdyConnection.this.mSession.sendCustomControlFrame(id, 200, 0, bArrBuild.length, bArrBuild);
                                            try {
                                                try {
                                                    ALog.e(this.TAG, "send data", "length", Integer.valueOf(bArrBuild.length), Constants.KEY_DATA_ID, message.getDataId(), "utdid", SpdyConnection.this.mUtdid);
                                                    SpdyConnection.this.mMessageHandler.onSend(message);
                                                    if (message.isAck) {
                                                        ALog.e(this.TAG, "sendCFrame end ack", Constants.KEY_DATA_ID, Integer.valueOf(id));
                                                        SpdyConnection.this.mAckMessage.put(Integer.valueOf(id), message);
                                                    }
                                                    if (message.getNetPermanceMonitor() != null) {
                                                        message.getNetPermanceMonitor().onSendData();
                                                    }
                                                    SpdyConnection.this.setTimeOut(message.getDataId(), SpdyConnection.this.mConfig.isQuickReconnect(), message.timeout);
                                                    SpdyConnection.this.mMessageHandler.addTrafficsInfo(new TrafficsMonitor.TrafficInfo(message.serviceId, g.m(), SpdyConnection.this.getChannelHost(), bArrBuild.length));
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    z = true;
                                                    AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, message.serviceId, "1", SpdyConnection.this.mConnectionType + th.toString());
                                                    th.printStackTrace();
                                                    ALog.e(this.TAG, "service connection run", th, new Object[0]);
                                                    if (z) {
                                                        SpdyConnection.this.close();
                                                        if (SpdyConnection.this.mStatistic != null) {
                                                            SpdyConnection.this.mStatistic.setCloseReason("send fail");
                                                        }
                                                        synchronized (SpdyConnection.this.mMessageList) {
                                                            for (size = SpdyConnection.this.mMessageList.size() - 1; size >= 0; size--) {
                                                                message2 = (Message) SpdyConnection.this.mMessageList.get(size);
                                                                if (message2 == null && (num2 = message2.command) != null && (num2.intValue() == 100 || message2.command.intValue() == 201)) {
                                                                    SpdyConnection.this.mMessageHandler.onResult(message2, -1);
                                                                    SpdyConnection.this.mMessageList.remove(size);
                                                                }
                                                            }
                                                            ALog.e(this.TAG, "network disconnected, wait", new Object[0]);
                                                            SpdyConnection.this.mMessageList.wait();
                                                        }
                                                    } else {
                                                        ALog.d(this.TAG, "send succ, remove it", new Object[0]);
                                                        synchronized (SpdyConnection.this.mMessageList) {
                                                            SpdyConnection.this.mMessageList.remove(message);
                                                        }
                                                    }
                                                    message3 = message;
                                                    c = 3;
                                                    i = 4;
                                                }
                                            } catch (Throwable th10) {
                                                th = th10;
                                                z = true;
                                                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, message.serviceId, "1", SpdyConnection.this.mConnectionType + th.toString());
                                                th.printStackTrace();
                                                ALog.e(this.TAG, "service connection run", th, new Object[0]);
                                                if (z) {
                                                    SpdyConnection.this.close();
                                                    if (SpdyConnection.this.mStatistic != null) {
                                                        SpdyConnection.this.mStatistic.setCloseReason("send fail");
                                                    }
                                                    synchronized (SpdyConnection.this.mMessageList) {
                                                        while (size >= 0) {
                                                            message2 = (Message) SpdyConnection.this.mMessageList.get(size);
                                                            if (message2 == null) {
                                                            }
                                                        }
                                                        ALog.e(this.TAG, "network disconnected, wait", new Object[0]);
                                                        SpdyConnection.this.mMessageList.wait();
                                                    }
                                                } else {
                                                    ALog.d(this.TAG, "send succ, remove it", new Object[0]);
                                                    synchronized (SpdyConnection.this.mMessageList) {
                                                        SpdyConnection.this.mMessageList.remove(message);
                                                    }
                                                }
                                                message3 = message;
                                                c = 3;
                                                i = 4;
                                            }
                                        } else {
                                            SpdyConnection.this.mMessageHandler.onResult(message, -4);
                                        }
                                    }
                                } else {
                                    tryConnect(false);
                                    ALog.e(this.TAG, "skip msg", "type", Integer.valueOf(type));
                                }
                                z = true;
                            }
                            try {
                                SpdyConnection.this.setHeartbeat(true);
                                if (z) {
                                    ALog.d(this.TAG, "send succ, remove it", new Object[0]);
                                    synchronized (SpdyConnection.this.mMessageList) {
                                        SpdyConnection.this.mMessageList.remove(message);
                                    }
                                } else {
                                    try {
                                        SpdyConnection.this.close();
                                        if (SpdyConnection.this.mStatistic != null) {
                                            SpdyConnection.this.mStatistic.setCloseReason("send fail");
                                        }
                                        synchronized (SpdyConnection.this.mMessageList) {
                                            try {
                                                for (int size3 = SpdyConnection.this.mMessageList.size() - 1; size3 >= 0; size3--) {
                                                    Message message5 = (Message) SpdyConnection.this.mMessageList.get(size3);
                                                    if (message5 != null && (num3 = message5.command) != null && (num3.intValue() == 100 || message5.command.intValue() == 201)) {
                                                        SpdyConnection.this.mMessageHandler.onResult(message5, -1);
                                                        SpdyConnection.this.mMessageList.remove(size3);
                                                    }
                                                }
                                                ALog.e(this.TAG, "network disconnected, wait", new Object[0]);
                                                SpdyConnection.this.mMessageList.wait();
                                            } catch (Throwable th11) {
                                                throw th11;
                                            }
                                        }
                                    } catch (Throwable th12) {
                                        ALog.e(this.TAG, " run finally error", th12, new Object[0]);
                                    }
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, message.serviceId, "1", SpdyConnection.this.mConnectionType + th.toString());
                                th.printStackTrace();
                                ALog.e(this.TAG, "service connection run", th, new Object[0]);
                                if (z) {
                                    SpdyConnection.this.close();
                                    if (SpdyConnection.this.mStatistic != null) {
                                        SpdyConnection.this.mStatistic.setCloseReason("send fail");
                                    }
                                    synchronized (SpdyConnection.this.mMessageList) {
                                        while (size >= 0) {
                                            message2 = (Message) SpdyConnection.this.mMessageList.get(size);
                                            if (message2 == null) {
                                            }
                                        }
                                        ALog.e(this.TAG, "network disconnected, wait", new Object[0]);
                                        SpdyConnection.this.mMessageList.wait();
                                    }
                                } else {
                                    ALog.d(this.TAG, "send succ, remove it", new Object[0]);
                                    synchronized (SpdyConnection.this.mMessageList) {
                                        SpdyConnection.this.mMessageList.remove(message);
                                    }
                                }
                            }
                        } catch (Throwable th14) {
                            th = th14;
                        }
                    } catch (Throwable th15) {
                        th = th15;
                    }
                }
                message3 = message;
                c = 3;
                i = 4;
            }
            SpdyConnection.this.close();
        }
    }

    public SpdyConnection(Context context, int i, String str) {
        super(context, i, str);
        this.mStatus = 3;
        this.mMessageList = new LinkedList<>();
        this.mRunning = true;
        this.mAgent = null;
        this.mSession = null;
        this.mConnLock = new Object();
        this.sessionConnectInterval = -1;
        this.testUrl = null;
        this.mCanUserProxy = false;
        this.mProxy = "";
        this.mLastConnectFail = false;
        this.mHttpDnsProvider = new HttpDnsProvider(getChannelHost());
        initClient();
    }

    private void auth() {
        if (this.mSession == null) {
            notifyStatus(3);
            return;
        }
        try {
            String strEncode = URLEncoder.encode(UtilityImpl.getDeviceId(this.mContext));
            String appsign = UtilityImpl.getAppsign(this.mContext, getAppkey(), this.mConfig.getAppSecret(), UtilityImpl.getDeviceId(this.mContext), this.mConfigTag, !isSecurityOff() ? 1 : 0);
            String strBuildAuthUrl = buildAuthUrl(this.mUrl);
            channelAuthRegId = OrangeAdapter.getRegId(this.mContext);
            ALog.e(getTag(), BaseMonitor.ALARM_POINT_AUTH, "url", strBuildAuthUrl);
            this.mFinalUrl = strBuildAuthUrl;
            if (!checkParam(strEncode, getAppkey(), appsign)) {
                ALog.e(getTag(), "auth param error!", new Object[0]);
                onAuthFail(-6);
            } else {
                new URL(strBuildAuthUrl);
                SpdyRequest spdyRequest = new SpdyRequest(new URL(strBuildAuthUrl), "GET", RequestPriority.DEFAULT_PRIORITY, REQ_TIMEOUT, 40000);
                spdyRequest.setDomain(getChannelHost());
                this.mSession.submitRequest(spdyRequest, new SpdyDataProvider((byte[]) null), getChannelHost(), this);
            }
        } catch (Throwable th) {
            ALog.e(getTag(), "auth exception ", th, new Object[0]);
            onAuthFail(-7);
        }
    }

    private boolean checkParam(String str, String str2, String str3) {
        int i = 1;
        if (Utils.getMode(this.mContext) == 2 || (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3))) {
            return true;
        }
        notifyStatus(3);
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                i = 2;
            } else if (TextUtils.isEmpty(str3)) {
                i = 3;
            }
        }
        this.mStatistic.setFailReason(i);
        this.mStatistic.onConnectStop();
        String str4 = this.mConnectionType == 0 ? "service" : "inapp";
        NetworkThread networkThread = this.mThread;
        int i2 = networkThread != null ? networkThread.failTimes : 0;
        UTMini.getInstance().commitEvent(66001, "DISCONNECT ".concat(str4), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(Constants.SDK_VERSION_CODE), this.mFinalUrl, this.mProxy);
        AppMonitorAdapter.commitAlarmFail("accs", "connect", c.a(i2, "retrytimes:"), i + "", "");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRepeatControlCommand(Message message) {
        if (message.command == null || this.mMessageList.size() == 0) {
            return;
        }
        for (int size = this.mMessageList.size() - 1; size >= 0; size--) {
            Message message2 = this.mMessageList.get(size);
            if (message2 != null && message2.command != null && message2.getPackageName().equals(message.getPackageName())) {
                switch (message.command.intValue()) {
                    case 1:
                    case 2:
                        if (message2.command.intValue() == 1 || message2.command.intValue() == 2) {
                            this.mMessageList.remove(size);
                        }
                        break;
                    case 3:
                    case 4:
                        if (message2.command.intValue() == 3 || message2.command.intValue() == 4) {
                            this.mMessageList.remove(size);
                        }
                        break;
                    case 5:
                    case 6:
                        if (message2.command.intValue() == 5 || message2.command.intValue() == 6) {
                            this.mMessageList.remove(size);
                        }
                        break;
                }
                ALog.d(getTag(), "clearRepeatControlCommand message:" + message2.command + "/" + message2.getPackageName(), new Object[0]);
            }
        }
        MessageHandler messageHandler = this.mMessageHandler;
        if (messageHandler != null) {
            messageHandler.cancelControlMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connect(String str) {
        char c;
        SessionInfo sessionInfo;
        int i = this.mStatus;
        if (i == 2 || i == 1) {
            return;
        }
        if (this.mHttpDnsProvider == null) {
            this.mHttpDnsProvider = new HttpDnsProvider(getChannelHost());
        }
        List<d> availableStrategy = this.mHttpDnsProvider.getAvailableStrategy(getChannelHost());
        if (availableStrategy == null || availableStrategy.size() <= 0) {
            c = 3;
            if (str != null) {
                this.mIp = str;
            } else {
                this.mIp = getChannelHost();
            }
            this.mPort = System.currentTimeMillis() % 2 == 0 ? 80 : 443;
            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_DNS, "localdns", 0.0d);
            ALog.i(getTag(), "connect get ip from amdc fail!!", new Object[0]);
        } else {
            for (d dVar : availableStrategy) {
                if (dVar != null) {
                    ALog.e(getTag(), "connect", "ip", dVar.getIp(), "port", Integer.valueOf(dVar.getPort()));
                }
            }
            c = 3;
            if (this.mLastConnectFail) {
                this.mHttpDnsProvider.updateStrategyPos();
                this.mLastConnectFail = false;
            }
            d strategy = this.mHttpDnsProvider.getStrategy();
            this.mIp = strategy == null ? getChannelHost() : strategy.getIp();
            this.mPort = strategy != null ? strategy.getPort() : 443;
            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_DNS, "httpdns", 0.0d);
            ALog.e(getTag(), "connect from amdc succ", "ip", this.mIp, "port", Integer.valueOf(this.mPort), "originPos", Integer.valueOf(this.mHttpDnsProvider.getStrategyPos()));
        }
        StringBuilder sb = new StringBuilder("https://");
        sb.append(this.mIp);
        sb.append(com.taobao.analysis.v3.Constants.Symbol.COLON);
        this.mUrl = b.c(this.mPort, "/accs/", sb);
        ALog.e(getTag(), "connect", MonitorItemConstants.KEY_URL, this.mUrl);
        this.mSessionId = String.valueOf(System.currentTimeMillis());
        if (this.mStatistic != null) {
            a.a.commitStat(this.mStatistic);
        }
        SessionMonitor sessionMonitor = new SessionMonitor();
        this.mStatistic = sessionMonitor;
        sessionMonitor.setConnectType(this.mConnectionType == 0 ? "service" : "inapp");
        if (this.mAgent != null) {
            try {
                this.mConnStartTime = System.currentTimeMillis();
                this.mConnStartTimeNano = System.nanoTime();
                this.mProxyIp = UtilityImpl.getProxyHost(this.mContext);
                this.mProxyPort = UtilityImpl.getProxyPort(this.mContext);
                this.lastPingTime = System.currentTimeMillis();
                this.mStatistic.onStartConnect();
                notifyStatus(2);
                synchronized (this.mConnLock) {
                    try {
                        try {
                            try {
                                if (TextUtils.isEmpty(this.mProxyIp) || this.mProxyPort < 0 || !this.mCanUserProxy) {
                                    ALog.e(getTag(), "connect normal", new Object[0]);
                                    sessionInfo = new SessionInfo(this.mIp, this.mPort, getChannelHost() + "_" + this.mAppkey, (String) null, 0, this.mSessionId, this, 4226);
                                    this.mProxy = "";
                                } else {
                                    String tag = getTag();
                                    String str2 = this.mProxyIp;
                                    Integer numValueOf = Integer.valueOf(this.mProxyPort);
                                    Object[] objArr = new Object[4];
                                    objArr[0] = "proxy";
                                    objArr[1] = str2;
                                    objArr[2] = "port";
                                    objArr[c] = numValueOf;
                                    ALog.e(tag, "connect", objArr);
                                    sessionInfo = new SessionInfo(this.mIp, this.mPort, getChannelHost() + "_" + this.mAppkey, this.mProxyIp, this.mProxyPort, this.mSessionId, this, 4226);
                                    this.mProxy = this.mProxyIp + com.taobao.analysis.v3.Constants.Symbol.COLON + this.mProxyPort;
                                }
                                sessionInfo.setPubKeySeqNum(getPublicKeyType());
                                sessionInfo.setConnectionTimeoutMs(40000);
                                this.mSession = this.mAgent.createSession(sessionInfo);
                                this.mStatistic.connection_stop_date = 0L;
                                this.mConnLock.wait();
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            this.mCanUserProxy = false;
                        }
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    private int getPublicKeyType() {
        boolean zIsSecurityOff = isSecurityOff();
        if (AccsClientConfig.mEnv == 2) {
            return 0;
        }
        int channelPubKey = this.mConfig.getChannelPubKey();
        if (channelPubKey <= 0) {
            return zIsSecurityOff ? 4 : 3;
        }
        ALog.i(getTag(), "getPublicKeyType use custom pub key", "pubKey", Integer.valueOf(channelPubKey));
        return channelPubKey;
    }

    private void initClient() {
        try {
            SpdyAgent.enableDebug = true;
            this.mAgent = SpdyAgent.getInstance(this.mContext, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
            if (!SpdyAgent.checkLoadSucc()) {
                ALog.e(getTag(), "initClient", new Object[0]);
                this.mAgent = null;
                LoadSoFailUtil.loadSoFail();
            } else {
                LoadSoFailUtil.loadSoSuccess();
                if (isSecurityOff()) {
                    return;
                }
                this.mAgent.setAccsSslCallback(new AccsSSLCallback() { // from class: com.taobao.accs.net.SpdyConnection.4
                    public byte[] getSSLPublicKey(int i, byte[] bArr) {
                        SpdyConnection spdyConnection = SpdyConnection.this;
                        return UtilityImpl.staticBinarySafeDecryptNoB64(spdyConnection.mContext, spdyConnection.mConfigTag, spdyConnection.mAppkey, bArr);
                    }
                });
            }
        } catch (Throwable th) {
            ALog.e(getTag(), "initClient", th, new Object[0]);
        }
    }

    private synchronized void notifyStatus(int i) {
        ALog.e(getTag(), "notifyStatus start", CommonConstant.KEY_STATUS, getStatus(i));
        if (i == this.mStatus) {
            ALog.i(getTag(), "ignore notifyStatus", new Object[0]);
            return;
        }
        this.mStatus = i;
        if (i == 1) {
            HeartbeatManager.getInstance(this.mContext).resetLevel();
            setHeartbeat(true);
            ScheduledFuture<?> scheduledFuture = this.mConnTimoutFuture;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            synchronized (this.mConnLock) {
                try {
                    this.mConnLock.notifyAll();
                } catch (Exception unused) {
                }
            }
            synchronized (this.mMessageList) {
                try {
                    this.mMessageList.notifyAll();
                } catch (Exception unused2) {
                }
            }
            ALog.i(getTag(), "notifyStatus end", CommonConstant.KEY_STATUS, getStatus(i));
        }
        if (i == 2) {
            ScheduledFuture<?> scheduledFuture2 = this.mConnTimoutFuture;
            if (scheduledFuture2 != null) {
                scheduledFuture2.cancel(true);
            }
            final String str = this.mSessionId;
            ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.net.SpdyConnection.3
                @Override // java.lang.Runnable
                public void run() {
                    String str2 = str;
                    if (str2 != null && str2.equals(SpdyConnection.this.mSessionId) && SpdyConnection.this.mStatus == 2) {
                        SpdyConnection.this.mCanUserProxy = false;
                        SpdyConnection.this.mLastConnectFail = true;
                        SpdyConnection.this.close();
                        SpdyConnection.this.mStatistic.setCloseReason("conn timeout");
                    }
                }
            }, 120000L, TimeUnit.MILLISECONDS);
        } else if (i == 3) {
            setHeartbeat(true);
            HeartbeatManager.getInstance(this.mContext).onNetworkFail();
            synchronized (this.mConnLock) {
                try {
                    this.mConnLock.notifyAll();
                } catch (Exception unused3) {
                }
            }
            this.mMessageHandler.onNetworkFail(-10);
            ping(false, true);
        }
        ALog.i(getTag(), "notifyStatus end", CommonConstant.KEY_STATUS, getStatus(i));
    }

    private void onAuthFail(int i) {
        this.mConnToken = null;
        close();
        NetworkThread networkThread = this.mThread;
        int i2 = networkThread != null ? networkThread.failTimes : 0;
        this.mStatistic.setCloseReason("code not 200 is" + i);
        this.mLastConnectFail = true;
        UTMini.getInstance().commitEvent(66001, "CONNECTED NO 200 ".concat(this.mConnectionType == 0 ? "service" : "inapp"), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(Constants.SDK_VERSION_CODE), this.mFinalUrl, this.mProxy);
        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_AUTH, "", i + "", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setHeartbeat(boolean z) {
        if (this.mConnectionType == 1) {
            return;
        }
        this.lastPingTime = System.currentTimeMillis();
        this.lastPingTimeNano = System.nanoTime();
        HeartbeatManager.getInstance(this.mContext).set();
    }

    public void bioPingRecvCallback(SpdySession spdySession, int i) {
        ALog.w(getTag(), c.a(i, "bioPingRecvCallback uniId:"), new Object[0]);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public boolean cancel(String str) {
        boolean z;
        String str2;
        synchronized (this.mMessageList) {
            try {
                z = true;
                for (int size = this.mMessageList.size() - 1; size >= 0; size--) {
                    Message message = this.mMessageList.get(size);
                    if (message != null && message.getType() == 1 && (str2 = message.cunstomDataId) != null && str2.equals(str)) {
                        this.mMessageList.remove(size);
                    }
                }
                z = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void close() {
        ALog.e(getTag(), " force close!", new Object[0]);
        try {
            this.mSession.closeSession();
            this.mStatistic.setCloseType(1);
        } catch (Exception unused) {
        }
        notifyStatus(3);
    }

    public String getChannelHost() {
        String channelHost = this.mConfig.getChannelHost();
        ALog.i(getTag(), "getChannelHost", "host", channelHost);
        return channelHost == null ? "" : channelHost;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public int getChannelState() {
        return this.mStatus;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public String getHost(String str) {
        return "https://" + this.mConfig.getChannelHost();
    }

    @Override // com.taobao.accs.net.BaseConnection
    public int getMaxTimeOutData() {
        return 3;
    }

    public byte[] getSSLMeta(SpdySession spdySession) {
        return UtilityImpl.SecurityGuardGetSslTicket2(this.mContext, this.mConfigTag, this.mAppkey, spdySession.getDomain());
    }

    @Override // com.taobao.accs.net.BaseConnection
    public String getTag() {
        return TAG + this.mConfigTag;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void initAwcn(Context context) {
        if (this.mAwcnInited) {
            return;
        }
        super.initAwcn(context);
        g.r(false);
        this.mAwcnInited = true;
        ALog.i(getTag(), "init awcn success!", new Object[0]);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public boolean isAlive() {
        return this.mRunning;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public boolean isKeepAlive() {
        return false;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void notifyNetWorkChange(String str) {
        this.mCanUserProxy = false;
        this.mTimeoutMsgNum = 0;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void onTimeOut(String str, boolean z, String str2) {
        try {
            notifyStatus(4);
            close();
            this.mStatistic.setCloseReason(str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void ping(boolean z, boolean z2) {
        ALog.d(getTag(), androidx.work.impl.utils.d.a("try ping, force:", z), new Object[0]);
        if (this.mConnectionType == 1) {
            ALog.d(getTag(), "INAPP, skip", new Object[0]);
            return;
        }
        Message messageBuildPing = Message.BuildPing(z, (int) (z2 ? Math.random() * 10.0d * 1000.0d : 0.0d));
        int pingTimeout = this.mConfig.getPingTimeout();
        if (pingTimeout > 0) {
            messageBuildPing.timeout = pingTimeout;
        }
        send(messageBuildPing, z);
    }

    public int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        return UtilityImpl.SecurityGuardPutSslTicket2(this.mContext, this.mConfigTag, this.mAppkey, spdySession.getDomain(), bArr);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void reConnect() {
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void sendMessage(final Message message, final boolean z) {
        if (!this.mRunning || message == null) {
            ALog.e(getTag(), "not running or msg null! " + this.mRunning, new Object[0]);
            return;
        }
        try {
            if (ThreadPoolExecutorFactory.getScheduledExecutor().getQueue().size() > 1000) {
                throw new RejectedExecutionException("accs");
            }
            ScheduledFuture<?> scheduledFutureSchedule = ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.net.SpdyConnection.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (SpdyConnection.this.mMessageList) {
                        try {
                            SpdyConnection.this.clearRepeatControlCommand(message);
                            if (SpdyConnection.this.mMessageList.size() == 0) {
                                SpdyConnection.this.mMessageList.add(message);
                            } else {
                                Message message2 = (Message) SpdyConnection.this.mMessageList.getFirst();
                                if (message.getType() == 1 || message.getType() == 0) {
                                    SpdyConnection.this.mMessageList.addLast(message);
                                    if (message2.getType() == 2) {
                                        SpdyConnection.this.mMessageList.removeFirst();
                                    }
                                } else if (message.getType() != 2 || message2.getType() != 2) {
                                    SpdyConnection.this.mMessageList.addLast(message);
                                } else if (!message2.force && message.force) {
                                    SpdyConnection.this.mMessageList.removeFirst();
                                    SpdyConnection.this.mMessageList.addFirst(message);
                                }
                            }
                            if (z || SpdyConnection.this.mStatus == 3) {
                                try {
                                    SpdyConnection.this.mMessageList.notifyAll();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, message.delyTime, TimeUnit.MILLISECONDS);
            if (message.getType() == 1 && message.cunstomDataId != null) {
                if (message.isControlFrame()) {
                    cancel(message.cunstomDataId);
                }
                this.mMessageHandler.reqTasks.put(message.cunstomDataId, scheduledFutureSchedule);
            }
            if (message.getNetPermanceMonitor() != null) {
                message.getNetPermanceMonitor().setConnType(this.mConnectionType);
                message.getNetPermanceMonitor().onEnterQueueData();
            }
        } catch (RejectedExecutionException unused) {
            this.mMessageHandler.onResult(message, ErrorCode.MESSAGE_QUEUE_FULL);
            ALog.e(getTag(), "send queue full count:" + ThreadPoolExecutorFactory.getScheduledExecutor().getQueue().size(), new Object[0]);
        } catch (Throwable th) {
            this.mMessageHandler.onResult(message, -8);
            ALog.e(getTag(), "send error", th, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void shutdown() {
        super.shutdown();
        this.mRunning = false;
        ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.net.SpdyConnection.2
            @Override // java.lang.Runnable
            public void run() {
                SpdyConnection.this.close();
                if (SpdyConnection.this.mStatistic != null) {
                    SpdyConnection.this.mStatistic.setCloseReason("shut down");
                }
                synchronized (SpdyConnection.this.mMessageList) {
                    try {
                        SpdyConnection.this.mMessageList.notifyAll();
                    } catch (Exception unused) {
                    }
                }
            }
        });
        ALog.e(getTag(), "shut down", new Object[0]);
    }

    public void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i, int i2) {
        reSendAck(i);
    }

    public void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i, int i2, int i3, int i4, byte[] bArr) {
        setHeartbeat(true);
        ALog.e(getTag(), "onFrame", "type", Integer.valueOf(i2), "len", Integer.valueOf(bArr.length));
        StringBuilder sb = new StringBuilder();
        if (ALog.isPrintLog(ALog.Level.D) && bArr.length < 512) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (byte b : bArr) {
                sb.append(Integer.toHexString(b & Draft_75.END_OF_FRAME));
                sb.append(" ");
            }
            ALog.d(getTag(), ((Object) sb) + " log time:" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        }
        if (i2 == 200) {
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                this.mMessageHandler.onMessage(bArr);
                ReceiveMsgStat receiveMsgStat = this.mMessageHandler.getReceiveMsgStat();
                if (receiveMsgStat != null) {
                    receiveMsgStat.receiveDate = String.valueOf(jCurrentTimeMillis2);
                    receiveMsgStat.messageType = this.mConnectionType == 0 ? "service" : "inapp";
                    receiveMsgStat.commitUT();
                }
            } catch (Throwable th) {
                ALog.e(getTag(), "onDataReceive ", th, new Object[0]);
                UTMini.getInstance().commitEvent(66001, "SERVICE_DATA_RECEIVE", UtilityImpl.getStackMsg(th));
            }
            ALog.d(getTag(), "try handle msg", new Object[0]);
            cancelPingTimeOut();
        } else {
            ALog.e(getTag(), "drop frame", "len", Integer.valueOf(bArr.length));
        }
        ALog.d(getTag(), "spdyCustomControlFrameRecvCallback", new Object[0]);
    }

    public void spdyDataChunkRecvCB(SpdySession spdySession, boolean z, long j, SpdyByteArray spdyByteArray, Object obj) {
        ALog.d(getTag(), "spdyDataChunkRecvCB", new Object[0]);
    }

    public void spdyDataRecvCallback(SpdySession spdySession, boolean z, long j, int i, Object obj) {
        ALog.d(getTag(), "spdyDataRecvCallback", new Object[0]);
    }

    public void spdyDataSendCallback(SpdySession spdySession, boolean z, long j, int i, Object obj) {
        ALog.d(getTag(), "spdyDataSendCallback", new Object[0]);
    }

    public void spdyOnStreamResponse(SpdySession spdySession, long j, Map<String, List<String>> map, Object obj) {
        this.lastPingTime = System.currentTimeMillis();
        this.lastPingTimeNano = System.nanoTime();
        try {
            Map<String, String> header = UtilityImpl.getHeader(map);
            ALog.d(TAG, "spdyOnStreamResponse", ProtocolConst.VAL_POSITION_HEADER, map);
            int i = Integer.parseInt(header.get(HTTP_STATUS));
            ALog.e(getTag(), "spdyOnStreamResponse", "httpStatusCode", Integer.valueOf(i));
            if (i == 200) {
                notifyStatus(1);
                String str = header.get("x-at");
                if (!TextUtils.isEmpty(str)) {
                    this.mConnToken = str;
                }
                SessionMonitor sessionMonitor = this.mStatistic;
                sessionMonitor.auth_time = sessionMonitor.connection_stop_date > 0 ? System.currentTimeMillis() - this.mStatistic.connection_stop_date : 0L;
                UTMini.getInstance().commitEvent(66001, "CONNECTED 200 ".concat(this.mConnectionType == 0 ? "service" : "inapp"), this.mFinalUrl, this.mProxy, Integer.valueOf(Constants.SDK_VERSION_CODE), ConnectionServiceManager.TYPE_NONE);
                AppMonitorAdapter.commitAlarmSuccess("accs", BaseMonitor.ALARM_POINT_AUTH, "");
            } else {
                onAuthFail(i);
            }
        } catch (Exception e) {
            ALog.e(getTag(), e.toString(), new Object[0]);
            close();
            this.mStatistic.setCloseReason("exception");
        }
        ALog.d(getTag(), "spdyOnStreamResponse", new Object[0]);
    }

    public void spdyPingRecvCallback(SpdySession spdySession, long j, Object obj) {
        ALog.d(getTag(), e.b(j, "spdyPingRecvCallback uniId:"), new Object[0]);
        if (j < 0) {
            return;
        }
        this.mMessageHandler.onRcvPing();
        HeartbeatManager.getInstance(this.mContext).onHeartbeatSucc();
        HeartbeatManager.getInstance(this.mContext).set();
        this.mStatistic.onPingCBReceive();
        if (this.mStatistic.ping_rec_times % 2 == 0) {
            UtilityImpl.setServiceTime(this.mContext, Constants.SP_KEY_SERVICE_END, System.currentTimeMillis());
        }
    }

    public void spdyRequestRecvCallback(SpdySession spdySession, long j, Object obj) {
        ALog.d(getTag(), "spdyRequestRecvCallback", new Object[0]);
    }

    public void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i) {
        ALog.e(getTag(), "spdySessionCloseCallback", "errorCode", Integer.valueOf(i));
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e) {
                ALog.e(getTag(), a8.a.a("session cleanUp has exception: ", e), new Object[0]);
            }
        }
        notifyStatus(3);
        this.mStatistic.onCloseConnect();
        if (this.mStatistic.getConCloseDate() > 0 && this.mStatistic.getConStopDate() > 0) {
            this.mStatistic.getConCloseDate();
            this.mStatistic.getConStopDate();
        }
        this.mStatistic.setCloseReason(this.mStatistic.getCloseReason() + "tnet error:" + i);
        if (superviseConnectInfo != null) {
            this.mStatistic.live_time = superviseConnectInfo.keepalive_period_second;
        }
        a.a.commitStat(this.mStatistic);
        for (Message message : this.mMessageHandler.getUnhandledMessages()) {
            if (message.getNetPermanceMonitor() != null) {
                message.getNetPermanceMonitor().setRet(false);
                message.getNetPermanceMonitor().setFailReason("session close");
                a.a.commitStat(message.getNetPermanceMonitor());
            }
        }
        String str = this.mConnectionType == 0 ? "service" : "inapp";
        ALog.d(getTag(), "spdySessionCloseCallback, conKeepTime:" + this.mStatistic.live_time + " connectType:" + str, new Object[0]);
        UTMini.getInstance().commitEvent(66001, "DISCONNECT CLOSE ".concat(str), Integer.valueOf(i), Long.valueOf(this.mStatistic.live_time), Integer.valueOf(Constants.SDK_VERSION_CODE), this.mFinalUrl, this.mProxy);
    }

    public void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        this.sessionConnectInterval = superviseConnectInfo.connectTime;
        int i = superviseConnectInfo.handshakeTime;
        ALog.e(getTag(), "spdySessionConnectCB", "sessionConnectInterval", Integer.valueOf(this.sessionConnectInterval), "sslTime", Integer.valueOf(i), "reuse", Integer.valueOf(superviseConnectInfo.sessionTicketReused));
        auth();
        this.mStatistic.setRet(true);
        this.mStatistic.onConnectStop();
        SessionMonitor sessionMonitor = this.mStatistic;
        sessionMonitor.tcp_time = this.sessionConnectInterval;
        sessionMonitor.ssl_time = i;
        String str = this.mConnectionType == 0 ? "service" : "inapp";
        UTMini uTMini = UTMini.getInstance();
        StringBuilder sbA = androidx.appcompat.view.a.a("CONNECTED ", str, " ");
        sbA.append(superviseConnectInfo.sessionTicketReused);
        uTMini.commitEvent(66001, sbA.toString(), String.valueOf(this.sessionConnectInterval), String.valueOf(i), Integer.valueOf(Constants.SDK_VERSION_CODE), String.valueOf(superviseConnectInfo.sessionTicketReused), this.mFinalUrl, this.mProxy);
        AppMonitorAdapter.commitAlarmSuccess("accs", "connect", "");
    }

    public void spdySessionFailedError(SpdySession spdySession, int i, Object obj) {
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e) {
                ALog.e(getTag(), a8.a.a("session cleanUp has exception: ", e), new Object[0]);
            }
        }
        NetworkThread networkThread = this.mThread;
        int i2 = networkThread != null ? networkThread.failTimes : 0;
        ALog.e(getTag(), "spdySessionFailedError", "retryTimes", Integer.valueOf(i2), "errorId", Integer.valueOf(i));
        this.mCanUserProxy = false;
        this.mLastConnectFail = true;
        notifyStatus(3);
        this.mStatistic.setFailReason(i);
        this.mStatistic.onConnectStop();
        UTMini.getInstance().commitEvent(66001, "DISCONNECT ".concat(this.mConnectionType == 0 ? "service" : "inapp"), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(Constants.SDK_VERSION_CODE), this.mFinalUrl, this.mProxy);
        AppMonitorAdapter.commitAlarmFail("accs", "connect", c.a(i2, "retrytimes:"), i + "", "");
    }

    public void spdyStreamCloseCallback(SpdySession spdySession, long j, int i, Object obj, SuperviseData superviseData) {
        ALog.d(getTag(), "spdyStreamCloseCallback", new Object[0]);
        if (i != 0) {
            ALog.e(getTag(), "spdyStreamCloseCallback", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, Integer.valueOf(i));
            onAuthFail(i);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void start() {
        this.mRunning = true;
        ALog.d(getTag(), Constants.KEY_START, new Object[0]);
        initAwcn(this.mContext);
        if (this.mThread == null) {
            ALog.i(getTag(), "start thread", new Object[0]);
            NetworkThread networkThread = new NetworkThread("NetworkThread_" + this.mConfigTag);
            this.mThread = networkThread;
            networkThread.setPriority(2);
            this.mThread.start();
        }
        ping(false, false);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public MonitorStatistic updateMonitorInfo() {
        if (this.mMonitorInfo == null) {
            this.mMonitorInfo = new MonitorStatistic();
        }
        MonitorStatistic monitorStatistic = this.mMonitorInfo;
        monitorStatistic.connType = this.mConnectionType;
        monitorStatistic.messageNum = this.mMessageList.size();
        this.mMonitorInfo.networkAvailable = UtilityImpl.isNetworkConnected(this.mContext);
        MonitorStatistic monitorStatistic2 = this.mMonitorInfo;
        monitorStatistic2.proxy = this.mProxy;
        monitorStatistic2.status = this.mStatus;
        SessionMonitor sessionMonitor = this.mStatistic;
        monitorStatistic2.tcpConnected = sessionMonitor != null && sessionMonitor.getRet();
        this.mMonitorInfo.threadIsalive = isAlive();
        MonitorStatistic monitorStatistic3 = this.mMonitorInfo;
        MessageHandler messageHandler = this.mMessageHandler;
        monitorStatistic3.unHandleMessageNum = messageHandler != null ? messageHandler.getUnhandledCount() : 0;
        MonitorStatistic monitorStatistic4 = this.mMonitorInfo;
        monitorStatistic4.url = this.mFinalUrl;
        return monitorStatistic4;
    }
}
