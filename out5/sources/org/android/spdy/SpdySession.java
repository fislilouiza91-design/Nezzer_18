package org.android.spdy;

import android.net.Network;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.q;
import anet.channel.status.NetworkStatusHelper;
import com.google.android.gms.internal.auth.t3;
import com.taobao.message.orm_common.constant.tree.NodeModelKey;
import com.taobao.orange.OConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SpdySession {
    private static final String APPKEY_SPLIT = "_";
    public static final int CUSTOM_FRAME_QUIC_DGRAM_UNRELIABLE_CHANNEL_TYPE = 202;
    public static final int CUSTOM_FRAME_QUIC_RELIABLE_CHANNEL_TYPE = 201;
    private static final int DEFAULE_UNRELIABLECHANNEL_MSS = -1;
    static final int NETWORK_CHANGED = 4;
    private static final int P_CONNECT_FEC_ENABLE = 16;
    private static final int P_CONNECT_QUIC_0RTT_FAST_TIMEOUT = 8;
    private static final int P_CONNECT_QUIC_PTO_OPT_ENABLE = 1;
    private static final int P_CONNECT_RECV_BUFFER_RESIZE_ENABLE = 4;
    private static final int P_REQUEST_LIMIT_SPEED_ENABLE = 2;
    private static final String SCHEME_SPLIT = "://";
    private static final String TAG = "tnetsdk.SpdySession";
    private NetWorkStatusUtil.c NetworkStatusChangeListener;
    private final SpdyAgent agent;
    private final String authority;
    private final String certHost;
    private final AtomicBoolean closed;
    long connectTaskStartTime;
    SessionCustomExtraCb customExtraCb;
    private final String domain;
    private JSONObject extra;
    private int forceCellularType;
    Intenalcb intenalcb;
    AtomicBoolean isAddInterfaceListen;
    boolean isBg;
    private boolean isMultiPathCompensateEnable;
    private boolean isMultiPathParallelAddSpeedEnable;
    private boolean isTunnelProxyClose;
    private final Object lock;
    String mHost;
    SuperviseConnectInfo mSuperviseConnectInfo;
    private int mUsedProtocolMode;
    private int mode;
    int options;
    private final d pptr4sessionNativePtr;
    private int pubkey_seqnum;
    volatile int refcount;
    private String seq;
    SessionCb sessionCallBack;
    private final AtomicBoolean sessionClearedFromSessionMgr;
    private volatile long sessionNativePtr;
    private int sessionParameter;
    private volatile String sessionPoolUniqueKey;
    private NetSparseArray<SpdyStreamContext> spdyStream;
    private int streamcount;
    private String tunnelHost;
    private ArrayList<StrategyInfo> tunnelInfoArrayList;
    int unreliableChannelMss;
    private Object userData;

    public enum QosLevel {
        HIGHEST(1),
        HIGH(2),
        MEDIUM(3),
        NORMAL(4),
        LOW(5),
        LOWEST(6),
        DEFAULT_LEVEL(4);

        private int qosLevel;

        QosLevel(int i) {
            this.qosLevel = i;
        }

        public int getQosLevel() {
            return this.qosLevel;
        }
    }

    public class a {
    }

    public class b implements NetWorkStatusUtil.c {
        public b() {
        }

        @Override // org.android.spdy.NetWorkStatusUtil.c
        public final void a(NetWorkStatusUtil.InterfaceStatus interfaceStatus, boolean z) {
            int iSpdyErrorGetCode;
            SpdySession spdySession = SpdySession.this;
            if (iz1.a.c() && iz1.e.b() && interfaceStatus == NetWorkStatusUtil.InterfaceStatus.ACTIVE_INTERFACE_CELLULAR && z) {
                return;
            }
            int interfaceStatus2 = interfaceStatus.getInterfaceStatus() << 16;
            if (z) {
                interfaceStatus2 |= 1;
            }
            try {
                iSpdyErrorGetCode = spdySession.setOption(4, interfaceStatus2);
            } catch (SpdyErrorException e) {
                iSpdyErrorGetCode = e.SpdyErrorGetCode();
            } catch (Exception unused) {
                iSpdyErrorGetCode = 0;
            }
            spduLog.Tloge(SpdySession.TAG, spdySession.getSessionSeq(), "[onNetworkStatusChanged]", "interface", Integer.valueOf(interfaceStatus.getInterfaceStatus()), "isAvaiable", Boolean.valueOf(z), "changeValue", "0x" + Integer.toHexString(interfaceStatus2), "errcode", Integer.valueOf(iSpdyErrorGetCode));
        }
    }

    public SpdySession(long j, SpdyAgent spdyAgent, String str, String str2, String str3, String str4, SessionCb sessionCb, SessionCustomExtraCb sessionCustomExtraCb, int i, int i2, Object obj, String str5, ArrayList<StrategyInfo> arrayList, boolean z, boolean z2, int i3) {
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        this.closed = atomicBoolean;
        this.sessionClearedFromSessionMgr = new AtomicBoolean(false);
        this.isTunnelProxyClose = false;
        this.isAddInterfaceListen = new AtomicBoolean(false);
        this.mHost = null;
        this.isMultiPathCompensateEnable = false;
        this.isMultiPathParallelAddSpeedEnable = false;
        this.connectTaskStartTime = 0L;
        this.unreliableChannelMss = -1;
        this.options = 0;
        this.isBg = false;
        this.sessionParameter = 0;
        this.extra = null;
        this.customExtraCb = null;
        this.sessionCallBack = null;
        this.pubkey_seqnum = 0;
        this.userData = null;
        this.mode = 0;
        this.tunnelInfoArrayList = null;
        this.lock = new Object();
        this.spdyStream = null;
        this.streamcount = 1;
        this.refcount = 1;
        this.forceCellularType = 0;
        this.mSuperviseConnectInfo = new SuperviseConnectInfo();
        this.NetworkStatusChangeListener = new b();
        this.sessionNativePtr = j;
        d dVar = new d();
        dVar.a = new AtomicLong(1L);
        dVar.b = this;
        this.pptr4sessionNativePtr = dVar;
        dVar.c = new a();
        this.spdyStream = new NetSparseArray<>(5);
        this.intenalcb = new e();
        this.agent = spdyAgent;
        this.authority = str;
        this.domain = str2;
        this.certHost = str4;
        this.sessionCallBack = sessionCb;
        this.customExtraCb = sessionCustomExtraCb;
        this.mode = i;
        this.mUsedProtocolMode = i;
        this.pubkey_seqnum = i2;
        this.userData = obj;
        this.tunnelHost = str5;
        this.tunnelInfoArrayList = arrayList;
        this.mHost = str3;
        this.isMultiPathParallelAddSpeedEnable = z2;
        this.isMultiPathCompensateEnable = z;
        this.options = i3;
        this.connectTaskStartTime = System.currentTimeMillis();
        this.isBg = iz1.a.b();
        atomicBoolean.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native int NotifyNotInvokeAnyMoreN(long j);

    private int closeprivate() {
        synchronized (this.lock) {
            try {
                if (!this.sessionClearedFromSessionMgr.getAndSet(true)) {
                    this.agent.clearSpdySession(this.sessionPoolUniqueKey);
                }
                unRegisterNetworkStatusChangeListener();
                SpdyStreamContext[] allStreamCb = getAllStreamCb();
                if (allStreamCb != null) {
                    for (SpdyStreamContext spdyStreamContext : allStreamCb) {
                        spduLog.Logi(TAG, "[spdyStreamCloseCallback] unfinished stm=", spdyStreamContext.streamId);
                        spdyStreamContext.callBack.spdyStreamCloseCallback(this, spdyStreamContext.streamId, TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS, spdyStreamContext.streamContext, null);
                    }
                }
                this.spdyStream.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        return 0;
    }

    private String getAuthority() {
        return this.authority;
    }

    public static String getHostFromDomain(String str) {
        try {
            int iIndexOf = str.indexOf(APPKEY_SPLIT);
            return iIndexOf > 0 ? str.substring(str.indexOf(SCHEME_SPLIT) + 3, iIndexOf) : str;
        } catch (Throwable unused) {
            return str;
        }
    }

    private StrategyInfo getStrategyInfoBySeq(int i) {
        ArrayList<StrategyInfo> arrayList = this.tunnelInfoArrayList;
        if (arrayList != null && arrayList != Collections.EMPTY_LIST) {
            for (int i2 = 0; i2 < this.tunnelInfoArrayList.size(); i2++) {
                StrategyInfo strategyInfo = this.tunnelInfoArrayList.get(i2);
                if (strategyInfo.getTunnelStrategySeq() == i) {
                    return strategyInfo;
                }
            }
        }
        return null;
    }

    private void putExtra(String str, Object obj) {
        try {
            if (this.extra == null) {
                this.extra = new JSONObject();
            }
            this.extra.put(str, obj);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private native int sendCustomControlFrameN(long j, int i, int i2, int i3, int i4, int i5, int i6, byte[] bArr);

    private native int sendHeadersN(long j, int i, String[] strArr, boolean z);

    private void sessionIsOpen() {
        if (this.closed.get()) {
            throw new SpdyErrorException("session is already closed: -1104", TnetStatusCode.TNET_JNI_ERR_ASYNC_CLOSE);
        }
    }

    private native int setOptionN(long j, int i, int i2);

    private native int streamCloseN(long j, int i, int i2);

    private native int streamSendDataN(long j, int i, byte[] bArr, int i2, int i3, boolean z);

    private native int submitPingN(long j);

    private native int submitRequestN(long j, String str, byte b2, String[] strArr, byte[] bArr, boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7);

    public void checkWifiConsecutiveFailStatus(int i) {
        boolean zIsWifi;
        Network network = NetWorkStatusUtil.a;
        try {
            boolean z = NetworkStatusHelper.a;
            zIsWifi = anet.channel.status.b.c.isWifi();
        } catch (Throwable unused) {
            zIsWifi = false;
        }
        if (zIsWifi) {
            if (i == -2003 || i == -5004 || ((isTunnel() && i == -4993) || i == -2613 || i == -2601 || ((!iz1.a.b() && i == -2603) || (i == -2002 && this.mSuperviseConnectInfo.connRecvSize == 0 && this.connectTaskStartTime > 0 && System.currentTimeMillis() - this.connectTaskStartTime > 3000)))) {
                SpdyAgent.wifiConsecutiveFailCount++;
                spduLog.Tloge(TAG, "[netEnv]", "wifi env connect fail count:" + SpdyAgent.wifiConsecutiveFailCount, "error", Integer.valueOf(i));
            }
        }
    }

    public int cleanUp() {
        spduLog.Logd(TAG, "[SpdySession.cleanUp] - ");
        if (this.closed.getAndSet(true)) {
            return 0;
        }
        this.agent.removeSession(this);
        return closeprivate();
    }

    public void clearAllStreamCb() {
        spduLog.Logd(TAG, "[SpdySession.clearAllStreamCb] - ");
        synchronized (this.lock) {
            this.spdyStream.clear();
        }
    }

    public int closeInternal() {
        if (this.closed.getAndSet(true)) {
            return 0;
        }
        return closeprivate();
    }

    public int closeSession() {
        int iCloseSession;
        d dVar;
        spduLog.Logd(TAG, "[SpdySession.closeSession] - ");
        unRegisterNetworkStatusChangeListener();
        synchronized (this.lock) {
            iCloseSession = 0;
            if (!this.sessionClearedFromSessionMgr.getAndSet(true)) {
                spduLog.Logd(TAG, "[SpdySession.closeSession] - ", this.authority);
                this.agent.clearSpdySession(this.sessionPoolUniqueKey);
                if (this.pptr4sessionNativePtr.a()) {
                    try {
                        try {
                            iCloseSession = this.agent.closeSession(this.sessionNativePtr);
                            dVar = this.pptr4sessionNativePtr;
                        } catch (UnsatisfiedLinkError e) {
                            e.printStackTrace();
                            dVar = this.pptr4sessionNativePtr;
                        }
                        dVar.b();
                    } catch (Throwable th) {
                        this.pptr4sessionNativePtr.b();
                        throw th;
                    }
                } else {
                    iCloseSession = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
                }
            }
        }
        return iCloseSession;
    }

    public SpdyStreamContext[] getAllStreamCb() {
        SpdyStreamContext[] spdyStreamContextArr;
        synchronized (this.lock) {
            try {
                int size = this.spdyStream.size();
                if (size > 0) {
                    spdyStreamContextArr = new SpdyStreamContext[size];
                    this.spdyStream.toArray(spdyStreamContextArr);
                } else {
                    spdyStreamContextArr = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return spdyStreamContextArr;
    }

    public int getConnectFastTimeout(int i) {
        boolean zContains;
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (!iz1.e.Q) {
            return i;
        }
        String str = this.mHost;
        if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = iz1.e.h) == null) {
            zContains = false;
        } else {
            zContains = copyOnWriteArrayList.contains("*") ? true : iz1.e.h.contains(str);
        }
        if (!zContains) {
            return i;
        }
        if (isQUIC()) {
            return (i <= 0 || iz1.e.i < ((long) i)) ? (int) iz1.e.i : i;
        }
        return (i <= 0 || iz1.e.j < ((long) i)) ? (int) iz1.e.j : i;
    }

    public String getConnectInfoOnConnected() {
        StringBuilder sbA = androidx.fragment.app.a.a(64, "mode=");
        sbA.append(this.mode);
        sbA.append(",connectTime=");
        sbA.append(this.mSuperviseConnectInfo.connectTime);
        sbA.append(",handshakeTime=");
        sbA.append(this.mSuperviseConnectInfo.handshakeTime);
        sbA.append(",doHandshakeTime=");
        sbA.append(this.mSuperviseConnectInfo.doHandshakeTime);
        sbA.append(",isForceCellular=");
        sbA.append(this.mSuperviseConnectInfo.isForceCellular);
        if (isQUIC()) {
            sbA.append(",scid=");
            sbA.append(this.mSuperviseConnectInfo.scid);
            sbA.append(",dcid=");
            sbA.append(this.mSuperviseConnectInfo.dcid);
            sbA.append(",ccType=");
            sbA.append(this.mSuperviseConnectInfo.congControlKind);
            sbA.append(",try0RTT=");
            sbA.append(this.mSuperviseConnectInfo.isQuicTry0RTT);
            if (isTunnel()) {
                sbA.append(",isTlClose=");
                sbA.append(this.isTunnelProxyClose);
                sbA.append(",tlType=");
                sbA.append(this.mSuperviseConnectInfo.tunnelType);
                sbA.append(",tlScid=");
                sbA.append(this.mSuperviseConnectInfo.tunnelScid);
                sbA.append(",tlDcid=");
                sbA.append(this.mSuperviseConnectInfo.tunnelDcid);
                sbA.append(",tlConnectTime=");
                sbA.append(this.mSuperviseConnectInfo.tunnelConnectTime);
                if (this.mSuperviseConnectInfo.tunnelInfo != null) {
                    sbA.append(",tlIp=");
                    sbA.append(this.mSuperviseConnectInfo.tunnelInfo.getTunnelStrategyHost());
                    sbA.append(",tlPort=");
                    sbA.append(this.mSuperviseConnectInfo.tunnelInfo.getTunnelStrategyPort());
                    sbA.append(",tlStrategyStatus=");
                    sbA.append(this.mSuperviseConnectInfo.currStrategyStatus);
                }
            }
        }
        return sbA.toString();
    }

    public String getConnectInfoOnDisConnected() {
        StringBuilder sb = new StringBuilder(256);
        sb.append(getConnectInfoOnConnected());
        sb.append(",reusedCnt=");
        sb.append(this.mSuperviseConnectInfo.reused_counter);
        sb.append(",keepAlive=");
        sb.append(this.mSuperviseConnectInfo.keepalive_period_second);
        sb.append(",srtt=");
        sb.append(this.mSuperviseConnectInfo.srtt);
        sb.append(",sendSz=");
        sb.append(this.mSuperviseConnectInfo.connSendSize);
        sb.append(",recvSz=");
        sb.append(this.mSuperviseConnectInfo.connRecvSize);
        sb.append(",recvMax=");
        sb.append(this.mSuperviseConnectInfo.recvPacketMax);
        sb.append(",sendPktCnt=");
        sb.append(this.mSuperviseConnectInfo.sendPacketCount);
        sb.append(",recvPktCnt=");
        sb.append(this.mSuperviseConnectInfo.recvPacketCount);
        sb.append(",connRdIdleTime=");
        sb.append(this.mSuperviseConnectInfo.connLastRdEventIdleTime);
        sb.append(",pubkeyRetry=");
        sb.append(this.mSuperviseConnectInfo.pubkeyRetry);
        sb.append(",sslHsk=");
        sb.append(this.mSuperviseConnectInfo.handshakeStat);
        sb.append(",datagramMss=");
        sb.append(this.unreliableChannelMss);
        if (isQUIC()) {
            sb.append(",retransRate=");
            sb.append(this.mSuperviseConnectInfo.retransmissionRate);
            sb.append(",tlpCnt=");
            sb.append(this.mSuperviseConnectInfo.tlpCount);
            sb.append(",rtoCnt=");
            sb.append(this.mSuperviseConnectInfo.rtoCount);
            sb.append(",sendCnt=");
            sb.append(this.mSuperviseConnectInfo.sendCount);
            sb.append(",recvCnt=");
            sb.append(this.mSuperviseConnectInfo.recvCount);
            sb.append(",lossRate=");
            sb.append(this.mSuperviseConnectInfo.lossRate);
            sb.append(",xqc0RttStatus=");
            sb.append(this.mSuperviseConnectInfo.xqc0RttStatus);
            sb.append(",firstStreamDataLatency=");
            sb.append(this.mSuperviseConnectInfo.firstStreamDataLatency);
            sb.append(",xqcRebindingCount=");
            sb.append(this.mSuperviseConnectInfo.xqcRebindingCount);
            sb.append(",xqcRebindingValid");
            sb.append(this.mSuperviseConnectInfo.xqcRebindingValid);
            sb.append(",bgForbiddenTime=");
            sb.append(this.mSuperviseConnectInfo.bgForbiddenTime);
            if (isMultiPathMode()) {
                sb.append(",multiNetStatus=");
                sb.append(this.mSuperviseConnectInfo.multiNetStatus);
                sb.append(",mpquicStatus=");
                sb.append(this.mSuperviseConnectInfo.mpquicStatus);
                sb.append(",defaultPathRecvWeight=");
                sb.append(this.mSuperviseConnectInfo.defaultPathRecvWeight);
                sb.append(",defaultPathSendWeight=");
                sb.append(this.mSuperviseConnectInfo.defaultPathSendWeight);
                sb.append(",mpquicPathInfo=");
                sb.append(this.mSuperviseConnectInfo.mpquicPathInfo);
            }
            if (isTunnel()) {
                sb.append(",tl0RTTStatus=");
                sb.append(this.mSuperviseConnectInfo.tunnel0RTTStatus);
                sb.append(",tlRetryTimes=");
                sb.append(this.mSuperviseConnectInfo.tunnelRetryTimes);
                sb.append(",tlDegraded=");
                sb.append(this.mSuperviseConnectInfo.tunnelDegraded);
                sb.append(",tlErrorCode=");
                sb.append(this.mSuperviseConnectInfo.tunnelErrorCode);
            }
        }
        sb.append(",");
        sb.append(getExternStat());
        return sb.toString();
    }

    public int getConnectTryForceCellular(boolean z) {
        boolean zContains;
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        boolean zIsWifi = false;
        try {
            if (z) {
                this.forceCellularType = 2;
            } else {
                String str = this.mHost;
                ArrayList arrayList = iz1.e.a;
                if (TextUtils.isEmpty(str) || (copyOnWriteArrayList = iz1.e.e) == null) {
                    zContains = false;
                } else {
                    zContains = copyOnWriteArrayList.contains("*") ? true : iz1.e.e.contains(str);
                }
                if (!zContains || SpdyAgent.wifiConsecutiveFailCount < 2) {
                    return 0;
                }
                this.forceCellularType = 1;
            }
            if (iz1.e.d && this.isMultiPathCompensateEnable) {
                Network network = NetWorkStatusUtil.a;
                try {
                    boolean z2 = NetworkStatusHelper.a;
                    zIsWifi = anet.channel.status.b.c.isWifi();
                } catch (Throwable unused) {
                }
                if (!zIsWifi || NetWorkStatusUtil.a == null) {
                    this.forceCellularType = -2;
                } else if (iz1.a.c() && iz1.e.b()) {
                    this.forceCellularType = -3;
                }
            } else {
                this.forceCellularType = -1;
            }
        } catch (Exception unused2) {
        }
        return this.forceCellularType;
    }

    public String getDomain() {
        return this.domain;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v3 */
    public String getExternStat() {
        putExtra("qcStat", Integer.valueOf(SoInstallMgrSdk.loadQuicStat));
        boolean z = NetWorkStatusUtil.c;
        ?? r0 = z;
        if (NetWorkStatusUtil.b != null) {
            r0 = (z ? 1 : 0) | 2;
        }
        int i = r0;
        if (NetWorkStatusUtil.a != null) {
            i = (r0 == true ? 1 : 0) | 4;
        }
        putExtra("net", Integer.valueOf(i));
        putExtra("mpNetEnv", NetWorkStatusUtil.a());
        JSONObject jSONObject = this.extra;
        return jSONObject != null ? jSONObject.toString() : "null";
    }

    public int getMode() {
        return this.mode;
    }

    public int getRefCount() {
        return this.refcount;
    }

    public int getSessionParameter() {
        return this.sessionParameter;
    }

    public String getSessionPoolUniqueKey() {
        return this.sessionPoolUniqueKey;
    }

    public String getSessionSeq() {
        if (TextUtils.isEmpty(this.seq)) {
            this.seq = Integer.toHexString(hashCode());
        }
        return this.seq;
    }

    public SpdyStreamContext getSpdyStream(int i) {
        SpdyStreamContext spdyStreamContext;
        if (i <= 0) {
            return null;
        }
        synchronized (this.lock) {
            spdyStreamContext = this.spdyStream.get(i);
        }
        return spdyStreamContext;
    }

    public byte[] getTunnelInfoBytes() {
        ArrayList<StrategyInfo> arrayList = this.tunnelInfoArrayList;
        if (arrayList == null || arrayList == Collections.EMPTY_LIST || arrayList.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.tunnelInfoArrayList.size(); i++) {
            sb.append(this.tunnelInfoArrayList.get(i).infoToString());
            sb.append("/");
        }
        return sb.toString().getBytes();
    }

    public int getUsedProtocolMode() {
        return this.mUsedProtocolMode;
    }

    public Object getUserData() {
        return this.userData;
    }

    public void increRefCount() {
        this.refcount++;
    }

    public boolean isForceUseCellular() {
        return this.mSuperviseConnectInfo.isForceCellular > 0;
    }

    public boolean isHTTP3() {
        return (this.mode & 256) != 0;
    }

    public boolean isMultiPathMode() {
        return ((this.mode & 2048) == 0 && (this.mUsedProtocolMode & 2048) == 0) ? false : true;
    }

    public boolean isQUIC() {
        return isHTTP3() || (this.mode & 4) != 0;
    }

    public boolean isQuicTry0RTT() {
        return this.mSuperviseConnectInfo.isQuicTry0RTT == 1;
    }

    public boolean isTunnel() {
        return (this.mode & 512) != 0;
    }

    public boolean isTunnelProxyClose() {
        return this.isTunnelProxyClose;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01d9  */
    public void preProcessProtocol(byte[] bArr, String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        CopyOnWriteArrayList<String> copyOnWriteArrayList2;
        CopyOnWriteArrayList<String> copyOnWriteArrayList3;
        boolean zContains;
        CopyOnWriteArrayList<String> copyOnWriteArrayList4;
        CopyOnWriteArrayList<String> copyOnWriteArrayList5;
        CopyOnWriteArrayList<String> copyOnWriteArrayList6;
        int i = this.mode;
        boolean zContains2 = false;
        if ((i & 256) != 0 || (i & 4) != 0) {
            if (!iz1.e.x || !SoInstallMgrSdk.loadQuicSucc) {
                spduLog.Tloge(TAG, null, "QUIC so load fail", "loadStat", Integer.valueOf(SoInstallMgrSdk.loadQuicStat));
                throw new SpdyErrorException("QUIC load fail", TnetStatusCode.TNET_JNI_ERR_LOAD_SO_FAIL);
            }
            String str2 = Build.BRAND;
            if (((AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU.equalsIgnoreCase(str2) || AgooConstants.MESSAGE_SYSTEM_SOURCE_XIAOMI.equalsIgnoreCase(str2) || "cmcc".equalsIgnoreCase(str2)) && Build.VERSION.SDK_INT == 22) || (("samsung".equalsIgnoreCase(str2) && "sm-a7160".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT == 31) || (("samsung".equalsIgnoreCase(str2) && "sm-g998b".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT == 28) || (("samsung".equalsIgnoreCase(str2) && "sm-g9880".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT == 28) || (("samsung".equalsIgnoreCase(str2) && "sm-n960n".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT == 28) || ("asus".equalsIgnoreCase(str2) && "asus_z01qd".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT == 28)))))) {
                throw new SpdyErrorException("platform not support", TnetStatusCode.TNET_JNI_ERR_NOT_SUPPORT_API);
            }
            int i2 = this.mode;
            if ((i2 & 4) != 0 && (i2 & 16) == 0) {
                throw new SpdyErrorException("QUIC should with custom", TnetStatusCode.TNET_JNI_ERR_PROTOCOL_NOT_SUPPORT);
            }
            if (this.certHost == null) {
                throw new SpdyErrorException("certHost is null", TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
            }
            StringBuilder sb = new StringBuilder(64);
            boolean z = this.isMultiPathCompensateEnable || this.isMultiPathParallelAddSpeedEnable;
            Network network = NetWorkStatusUtil.a;
            boolean z2 = iz1.e.d && (!t3.e() || iz1.e.c(t3.b()));
            boolean z3 = iz1.e.M;
            boolean zContains3 = str.contains(":");
            sb.append("userOpen=");
            sb.append(z);
            sb.append(",netSpt=");
            sb.append(z2);
            sb.append(",isIpv6=");
            sb.append(zContains3);
            sb.append(",allowV6=");
            sb.append(z3);
            if (z2 && z && (!zContains3 || z3)) {
                boolean z4 = iz1.e.V;
                boolean z5 = iz1.e.U;
                String str3 = this.mHost;
                if (TextUtils.isEmpty(str3) || (copyOnWriteArrayList4 = iz1.e.t) == null) {
                    zContains = false;
                } else {
                    zContains = copyOnWriteArrayList4.contains("*") ? true : iz1.e.t.contains(str3);
                }
                sb.append(",amdcDis=");
                sb.append(z4);
                sb.append(",compenAB=");
                sb.append(z5);
                sb.append(",compenList=");
                sb.append(zContains);
                if (z4 || !iz1.e.z) {
                    this.mUsedProtocolMode &= -2049;
                    spduLog.Tloge(TAG, getSessionSeq(), "amdc multipath disable", "ab", Boolean.valueOf(z4), OConstant.ORANGE, Boolean.valueOf(iz1.e.z));
                }
                if (z5 && zContains) {
                    this.mUsedProtocolMode |= 2048;
                }
            } else {
                this.mUsedProtocolMode &= -2049;
            }
            sb.append(",path=");
            sb.append((this.mUsedProtocolMode & 2048) != 0 ? 1 : 0);
            putExtra("mpEnv", sb.toString());
            int i3 = this.mUsedProtocolMode;
            int i4 = i3 & 512;
            if ((i4 != 0 && bArr == null) || (i4 == 0 && bArr != null)) {
                this.mUsedProtocolMode = i3 & (-513);
                setTunnelProxyClose(true);
                SuperviseConnectInfo superviseConnectInfo = this.mSuperviseConnectInfo;
                superviseConnectInfo.tunnelDegraded = 1;
                superviseConnectInfo.tunnelErrorCode = TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM;
            }
            if (!iz1.e.k || iz1.e.R) {
                this.mUsedProtocolMode &= -513;
                setTunnelProxyClose(true);
                SuperviseConnectInfo superviseConnectInfo2 = this.mSuperviseConnectInfo;
                superviseConnectInfo2.tunnelDegraded = 1;
                superviseConnectInfo2.tunnelErrorCode = -4990;
            } else {
                int i5 = this.mUsedProtocolMode;
                if ((i5 & 512) != 0 && (i5 & 2048) != 0) {
                    this.mUsedProtocolMode &= -513;
                    setTunnelProxyClose(true);
                    SuperviseConnectInfo superviseConnectInfo3 = this.mSuperviseConnectInfo;
                    superviseConnectInfo3.tunnelDegraded = 1;
                    superviseConnectInfo3.tunnelErrorCode = -4990;
                }
            }
            String str4 = this.mHost;
            if (((TextUtils.isEmpty(str4) || (copyOnWriteArrayList3 = iz1.e.I) == null) ? false : copyOnWriteArrayList3.contains(str4)) && iz1.e.Y) {
                this.sessionParameter |= 16;
            }
            putExtra("fec", Integer.valueOf((this.sessionParameter & 16) != 0 ? 1 : 0));
            if ((this.mUsedProtocolMode & 2048) != 0) {
                registerNetworkStatusChangeListener();
            }
            String str5 = this.mHost;
            if ((TextUtils.isEmpty(str5) || (copyOnWriteArrayList2 = iz1.e.G) == null) ? false : copyOnWriteArrayList2.contains(str5)) {
                this.sessionParameter |= 8;
            }
            String str6 = this.mHost;
            if ((TextUtils.isEmpty(str6) || (copyOnWriteArrayList = iz1.e.J) == null) ? false : copyOnWriteArrayList.contains(str6)) {
                this.sessionParameter |= 1;
            }
        }
        String str7 = this.mHost;
        ArrayList arrayList = iz1.e.a;
        if ((TextUtils.isEmpty(str7) || (copyOnWriteArrayList6 = iz1.e.A) == null) ? false : copyOnWriteArrayList6.contains(str7)) {
            this.sessionParameter |= 2;
        }
        String str8 = this.mHost;
        if (!TextUtils.isEmpty(str8) && (copyOnWriteArrayList5 = iz1.e.D) != null) {
            zContains2 = copyOnWriteArrayList5.contains(str8);
        }
        if (zContains2) {
            this.sessionParameter |= 4;
        }
    }

    public int putSpdyStreamCtx(SpdyStreamContext spdyStreamContext) {
        int i;
        synchronized (this.lock) {
            i = this.streamcount;
            this.streamcount = i + 1;
            this.spdyStream.put(i, spdyStreamContext);
        }
        return i;
    }

    public void registerNetworkStatusChangeListener() {
        if (this.isAddInterfaceListen.getAndSet(true)) {
            return;
        }
        try {
            NetWorkStatusUtil.i.add(this.NetworkStatusChangeListener);
        } catch (Throwable unused) {
        }
    }

    public void releasePptr() {
        d dVar = this.pptr4sessionNativePtr;
        AtomicLong atomicLong = dVar.a;
        atomicLong.incrementAndGet();
        if (atomicLong.compareAndSet(2L, 3L)) {
            if (dVar.c != null) {
                SpdySession spdySession = dVar.b;
                spdySession.NotifyNotInvokeAnyMoreN(spdySession.sessionNativePtr);
                spdySession.setSessionNativePtr(0L);
            }
            dVar.b = null;
        }
    }

    public void removeSpdyStream(int i) {
        if (i > 0) {
            synchronized (this.lock) {
                this.spdyStream.remove(i);
            }
        }
    }

    public int sendCustomControlFrame(int i, int i2, int i3, int i4, byte[] bArr) throws SpdyErrorException {
        return sendCustomControlFrame(SpdyProtocol.DataChannel.ReliableChannel, QosLevel.DEFAULT_LEVEL, i, i2, i3, i4, bArr);
    }

    public void setMode(int i) {
        this.mode = i;
    }

    public int setOption(int i, int i2) throws SpdyErrorException {
        int optionN;
        sessionIsOpen();
        if (this.pptr4sessionNativePtr.a()) {
            optionN = setOptionN(this.sessionNativePtr, i, i2);
            this.pptr4sessionNativePtr.b();
        } else {
            optionN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (optionN == 0) {
            return optionN;
        }
        throw new SpdyErrorException(androidx.appcompat.view.menu.c.a(optionN, "setOption error: "), optionN);
    }

    public void setSessionNativePtr(long j) {
        this.sessionNativePtr = j;
    }

    public void setSessionPoolUniqueKey(String str) {
        this.sessionPoolUniqueKey = str;
    }

    public void setSuperviseConnectInfoOnConnectedCB(SuperviseConnectInfo superviseConnectInfo) {
        StrategyInfo strategyInfoBySeq;
        if (superviseConnectInfo == null) {
            return;
        }
        SuperviseConnectInfo superviseConnectInfo2 = this.mSuperviseConnectInfo;
        superviseConnectInfo2.connectTime = superviseConnectInfo.connectTime;
        superviseConnectInfo2.retryTimes = superviseConnectInfo.retryTimes;
        superviseConnectInfo2.timeout = superviseConnectInfo.timeout;
        superviseConnectInfo2.handshakeTime = superviseConnectInfo.handshakeTime;
        superviseConnectInfo2.doHandshakeTime = superviseConnectInfo.doHandshakeTime;
        superviseConnectInfo2.sessionTicketReused = superviseConnectInfo.sessionTicketReused;
        int i = superviseConnectInfo.isForceCellular;
        if ((i > 0 && this.forceCellularType > 0) || (i == 0 && this.forceCellularType < 0)) {
            superviseConnectInfo.isForceCellular = this.forceCellularType;
        }
        superviseConnectInfo2.isForceCellular = superviseConnectInfo.isForceCellular;
        if (isQUIC()) {
            SuperviseConnectInfo superviseConnectInfo3 = this.mSuperviseConnectInfo;
            superviseConnectInfo3.scid = superviseConnectInfo.scid;
            superviseConnectInfo3.dcid = superviseConnectInfo.dcid;
            superviseConnectInfo3.congControlKind = superviseConnectInfo.congControlKind;
            superviseConnectInfo3.isQuicTry0RTT = superviseConnectInfo.isQuicTry0RTT;
            if (isTunnel()) {
                SuperviseConnectInfo superviseConnectInfo4 = this.mSuperviseConnectInfo;
                superviseConnectInfo4.currStrategySeq = superviseConnectInfo.currStrategySeq;
                superviseConnectInfo4.currStrategyStatus = superviseConnectInfo.currStrategyStatus;
                superviseConnectInfo4.tunnelScid = superviseConnectInfo.tunnelScid;
                superviseConnectInfo4.tunnelDcid = superviseConnectInfo.tunnelDcid;
                superviseConnectInfo4.tunnelConnectTime = superviseConnectInfo.tunnelConnectTime;
                superviseConnectInfo4.tunnelType = superviseConnectInfo.tunnelType;
                try {
                    if (this.isTunnelProxyClose) {
                        ArrayList<StrategyInfo> arrayList = this.tunnelInfoArrayList;
                        strategyInfoBySeq = (arrayList == null || arrayList == Collections.EMPTY_LIST) ? null : arrayList.get(0);
                    } else {
                        strategyInfoBySeq = getStrategyInfoBySeq(superviseConnectInfo.currStrategySeq);
                        if (strategyInfoBySeq != null) {
                            strategyInfoBySeq.setStrategyStatus(superviseConnectInfo.currStrategyStatus);
                        }
                    }
                    SuperviseConnectInfo superviseConnectInfo5 = this.mSuperviseConnectInfo;
                    superviseConnectInfo.tunnelInfo = strategyInfoBySeq;
                    superviseConnectInfo5.tunnelInfo = strategyInfoBySeq;
                } catch (Exception unused) {
                }
            }
        }
    }

    public void setSuperviseConnectInfoOnDisconnectedCB(SuperviseConnectInfo superviseConnectInfo) {
        if (superviseConnectInfo == null) {
            return;
        }
        SuperviseConnectInfo superviseConnectInfo2 = this.mSuperviseConnectInfo;
        superviseConnectInfo2.reused_counter = superviseConnectInfo.reused_counter;
        superviseConnectInfo2.keepalive_period_second = superviseConnectInfo.keepalive_period_second;
        superviseConnectInfo2.timeout = superviseConnectInfo.timeout;
        superviseConnectInfo2.handshakeTime = superviseConnectInfo.handshakeTime;
        superviseConnectInfo2.doHandshakeTime = superviseConnectInfo.doHandshakeTime;
        superviseConnectInfo2.sessionTicketReused = superviseConnectInfo.sessionTicketReused;
        superviseConnectInfo2.srtt = superviseConnectInfo.srtt;
        superviseConnectInfo2.connRecvSize = superviseConnectInfo.connRecvSize;
        superviseConnectInfo2.connSendSize = superviseConnectInfo.connSendSize;
        superviseConnectInfo2.recvPacketCount = superviseConnectInfo.recvPacketCount;
        superviseConnectInfo2.sendPacketCount = superviseConnectInfo.sendPacketCount;
        superviseConnectInfo2.recvPacketMax = superviseConnectInfo.recvPacketMax;
        superviseConnectInfo2.connLastRdEventIdleTime = superviseConnectInfo.connLastRdEventIdleTime;
        superviseConnectInfo2.pubkeyRetry = superviseConnectInfo.pubkeyRetry;
        superviseConnectInfo2.handshakeStat = superviseConnectInfo.handshakeStat;
        if (isQUIC()) {
            SuperviseConnectInfo superviseConnectInfo3 = this.mSuperviseConnectInfo;
            superviseConnectInfo3.retransmissionRate = superviseConnectInfo.retransmissionRate;
            superviseConnectInfo3.lossRate = superviseConnectInfo.lossRate;
            superviseConnectInfo3.tlpCount = superviseConnectInfo.tlpCount;
            superviseConnectInfo3.rtoCount = superviseConnectInfo.rtoCount;
            superviseConnectInfo3.sendCount = superviseConnectInfo.sendCount;
            superviseConnectInfo3.recvCount = superviseConnectInfo.recvCount;
            superviseConnectInfo3.xqc0RttStatus = superviseConnectInfo.xqc0RttStatus;
            superviseConnectInfo3.firstStreamDataLatency = superviseConnectInfo.firstStreamDataLatency;
            superviseConnectInfo3.multiNetStatus = superviseConnectInfo.multiNetStatus;
            superviseConnectInfo3.xqcRebindingCount = superviseConnectInfo.xqcRebindingCount;
            superviseConnectInfo3.xqcRebindingValid = superviseConnectInfo.xqcRebindingValid;
            superviseConnectInfo3.bgForbiddenTime = superviseConnectInfo.bgForbiddenTime;
            if (isMultiPathMode()) {
                SuperviseConnectInfo superviseConnectInfo4 = this.mSuperviseConnectInfo;
                superviseConnectInfo4.mpquicStatus = superviseConnectInfo.mpquicStatus;
                superviseConnectInfo4.defaultPathRecvWeight = superviseConnectInfo.defaultPathRecvWeight;
                superviseConnectInfo4.defaultPathSendWeight = superviseConnectInfo.defaultPathSendWeight;
                superviseConnectInfo4.mpquicPathInfo = superviseConnectInfo.mpquicPathInfo;
            }
            if (isTunnel()) {
                SuperviseConnectInfo superviseConnectInfo5 = this.mSuperviseConnectInfo;
                superviseConnectInfo5.tunnel0RTTStatus = superviseConnectInfo.tunnel0RTTStatus;
                if (superviseConnectInfo5.tunnelErrorCode == -1) {
                    superviseConnectInfo5.tunnelErrorCode = superviseConnectInfo.tunnelErrorCode;
                }
                if (superviseConnectInfo5.tunnelDegraded == -1) {
                    superviseConnectInfo5.tunnelDegraded = superviseConnectInfo.tunnelDegraded;
                }
                superviseConnectInfo5.tunnelRetryTimes = superviseConnectInfo.tunnelRetryTimes;
            }
        }
    }

    public void setTunnelProxyClose(boolean z) {
        this.isTunnelProxyClose = z;
    }

    public int streamReset(long j, int i) throws SpdyErrorException {
        int iStreamCloseN;
        sessionIsOpen();
        spduLog.Logd(TAG, "[SpdySession.streamReset] - ");
        if (this.pptr4sessionNativePtr.a()) {
            iStreamCloseN = streamCloseN(this.sessionNativePtr, (int) j, i);
            this.pptr4sessionNativePtr.b();
        } else {
            iStreamCloseN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (iStreamCloseN == 0) {
            return iStreamCloseN;
        }
        throw new SpdyErrorException(androidx.appcompat.view.menu.c.a(iStreamCloseN, "streamReset error: "), iStreamCloseN);
    }

    @Deprecated
    public int submitBioPing() throws SpdyErrorException {
        sessionIsOpen();
        throw new SpdyErrorException("submitBioPing deprecated: -1", -1);
    }

    public int submitPing() throws SpdyErrorException {
        int iSubmitPingN;
        sessionIsOpen();
        if (this.pptr4sessionNativePtr.a()) {
            iSubmitPingN = submitPingN(this.sessionNativePtr);
            this.pptr4sessionNativePtr.b();
        } else {
            iSubmitPingN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (iSubmitPingN == 0) {
            return iSubmitPingN;
        }
        throw new SpdyErrorException(androidx.appcompat.view.menu.c.a(iSubmitPingN, "submitPing error: "), iSubmitPingN);
    }

    public int submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Spdycb spdycb) throws SpdyErrorException {
        int iSubmitRequestN;
        if (spdyRequest == null || obj == null || spdyRequest.getUrl() == null) {
            throw new SpdyErrorException("submitRequest error: -1102", TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
        }
        sessionIsOpen();
        byte[] bArrDataproviderToByteArray = SpdyAgent.dataproviderToByteArray(spdyRequest, spdyDataProvider);
        if (bArrDataproviderToByteArray != null && bArrDataproviderToByteArray.length <= 0) {
            bArrDataproviderToByteArray = null;
        }
        byte[] bArr = bArrDataproviderToByteArray;
        boolean z = spdyDataProvider != null ? spdyDataProvider.finished : true;
        SpdyStreamContext spdyStreamContext = new SpdyStreamContext(obj, spdycb);
        int iPutSpdyStreamCtx = putSpdyStreamCtx(spdyStreamContext);
        String[] strArrMapToByteArray = SpdyAgent.mapToByteArray(spdyRequest.getHeaders());
        spdyRequest.optimizeRequestTimeout();
        if (this.pptr4sessionNativePtr.a()) {
            iSubmitRequestN = submitRequestN(this.sessionNativePtr, spdyRequest.getUrlPath(), (byte) spdyRequest.getPriority(), strArrMapToByteArray, bArr, z, iPutSpdyStreamCtx, spdyRequest.getRequestTimeoutMs(), spdyRequest.getRequestRdTimeoutMs(), spdyRequest.getBodyRdTimeoutMs(), spdyRequest.getRequestRecvRateBps(), spdyRequest.getRequestFecSize(), spdyRequest.getRequestFecUpSize());
            this.pptr4sessionNativePtr.b();
        } else {
            iSubmitRequestN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (iSubmitRequestN >= 0) {
            spdyStreamContext.streamId = iSubmitRequestN;
            return iSubmitRequestN;
        }
        removeSpdyStream(iPutSpdyStreamCtx);
        throw new SpdyErrorException(androidx.appcompat.view.menu.c.a(iSubmitRequestN, "submitRequest error: "), iSubmitRequestN);
    }

    public void unRegisterNetworkStatusChangeListener() {
        if (this.isAddInterfaceListen.getAndSet(false)) {
            try {
                NetWorkStatusUtil.i.remove(this.NetworkStatusChangeListener);
            } catch (Throwable unused) {
            }
        }
    }

    public int sendCustomControlFrame(SpdyProtocol.DataChannel dataChannel, QosLevel qosLevel, int i, int i2, int i3, int i4, byte[] bArr) throws SpdyErrorException {
        SpdyProtocol.DataChannel dataChannel2;
        int iSendCustomControlFrameN;
        int i5;
        byte[] bArr2 = bArr;
        sessionIsOpen();
        if (bArr2 != null && bArr2.length <= 0) {
            bArr2 = null;
        }
        byte[] bArr3 = bArr2;
        int i6 = this.mode;
        if ((i6 & 256) == 0 || (i6 & 16) == 0) {
            dataChannel2 = dataChannel;
        } else {
            dataChannel2 = dataChannel;
            boolean z = dataChannel2 == SpdyProtocol.DataChannel.UnreliableChannel && i4 > (i5 = this.unreliableChannelMss) && i5 != -1;
            spduLog.Tloge(TAG, getSessionSeq(), "[accs2][sendCustomFrame]", NodeModelKey.DATA_ID, Integer.valueOf(i), "channel", Integer.valueOf(dataChannel2.getDataChannelInt()), "qos", Integer.valueOf(qosLevel.getQosLevel()), "len", Integer.valueOf(i4), "mss", Integer.valueOf(this.unreliableChannelMss), "type", Integer.valueOf(i2), "drop", Boolean.valueOf(z));
            if (z) {
                StringBuilder sbA = q.a(i4, "length ", " exceeds Mss:");
                sbA.append(this.unreliableChannelMss);
                throw new SpdyErrorException(sbA.toString(), TnetStatusCode.EASY_SPDY_FRAME_TOO_LARGE);
            }
        }
        spduLog.Logi("tnet-jni", "[sendCustomControlFrame] - type: ", i2);
        if (this.pptr4sessionNativePtr.a()) {
            iSendCustomControlFrameN = sendCustomControlFrameN(this.sessionNativePtr, dataChannel2.getDataChannelInt(), qosLevel.getQosLevel(), i, i2, i3, i4, bArr3);
            this.pptr4sessionNativePtr.b();
        } else {
            iSendCustomControlFrameN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (iSendCustomControlFrameN == 0) {
            return iSendCustomControlFrameN;
        }
        throw new SpdyErrorException(androidx.appcompat.view.menu.c.a(iSendCustomControlFrameN, "sendCustomControlFrame error: "), iSendCustomControlFrameN);
    }
}
