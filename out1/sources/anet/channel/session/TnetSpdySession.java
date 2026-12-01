package anet.channel.session;

import android.content.Context;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import anet.channel.SessionCenter;
import anet.channel.entity.ConnType;
import anet.channel.entity.DataChannel$Definition;
import anet.channel.entity.DataQoS$Definition;
import anet.channel.entity.ENV;
import anet.channel.statist.CustomFrameStat;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.statist.SessionMonitor;
import anet.channel.statist.SessionStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.ProxyStrategy;
import anet.channel.strategy.n;
import anet.channel.util.ALog;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d3.o;
import java.io.ByteArrayOutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.spdy.AccsSSLCallback;
import org.android.spdy.RequestPriority;
import org.android.spdy.SessionCb;
import org.android.spdy.SessionExtraCb;
import org.android.spdy.SessionInfo;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyByteArray;
import org.android.spdy.SpdyDataProvider;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdyProtocol;
import org.android.spdy.SpdyRequest;
import org.android.spdy.SpdySession;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.android.spdy.StrategyInfo;
import org.android.spdy.SuperviseConnectInfo;
import org.android.spdy.SuperviseData;
import org.json.JSONObject;
import u3.q;
import u3.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TnetSpdySession extends anet.channel.k implements SessionCb, SessionExtraCb {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String SSL_TIKET_KEY2 = "accs_ssl_key2_";
    private static final String TAG = "awcn.TnetSpdySession";
    private static final String TUNNEL_0RTT_STATUS = "0RTTStatus";
    private static final String TUNNEL_CID = "cid";
    private static final String TUNNEL_CONNECT_TIME = "connectTime";
    private static final String TUNNEL_DEGRADED = "degraded";
    private static final String TUNNEL_ERROR_CODE = "errorCode";
    private static final String TUNNEL_IP = "ip";
    private static final String TUNNEL_LOSS_RATE = "lossRate";
    private static final String TUNNEL_PORT = "port";
    private static final String TUNNEL_RETRANSMISSION_RATE = "retransmissionRate";
    private static final String TUNNEL_RETRY_TIMES = "retryTimes";
    private static final String TUNNEL_SRTT = "srtt";
    private static final String TUNNEL_TYPE = "tunnelType";
    protected anet.channel.h auth;
    protected anet.channel.d dataFrameCb;
    private AtomicBoolean eagainStatus;
    protected h3.d heartbeat;
    protected m3.a iSecurity;
    private boolean isAccs;
    private boolean isMPQuic;
    private boolean isQuicTry0RTT;
    private volatile boolean isRequestSuccess;
    private boolean isTunnel;
    private long lastReceiveDataTime;
    protected SpdyAgent mAgent;
    protected String mAppkey;
    protected long mConnectedTime;
    protected volatile boolean mHasUnrevPing;
    protected long mLastPingTime;
    private SpdySession mReuseSpdySession;
    protected SpdySession mSession;
    private int requestErrorCount;
    protected int tnetPublicKey;
    private JSONObject tunnelInfo;
    private List<g> waitingFrameDataList;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f3884a;

        public a(g gVar) {
            this.f3884a = gVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-832086930")) {
                iSurgeon.surgeon$dispatch("-832086930", new Object[]{this});
                return;
            }
            synchronized (TnetSpdySession.this.waitingFrameDataList) {
                try {
                    Iterator it = TnetSpdySession.this.waitingFrameDataList.iterator();
                    while (it.hasNext()) {
                        if (this.f3884a.equals((g) it.next())) {
                            ALog.e(TnetSpdySession.TAG, "[addWaitingFrameData]frame in waiting list.", TnetSpdySession.this.mSeq, new Object[0]);
                            return;
                        }
                    }
                    TnetSpdySession.this.waitingFrameDataList.add(this.f3884a);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1655425903")) {
                iSurgeon.surgeon$dispatch("1655425903", new Object[]{this});
                return;
            }
            synchronized (TnetSpdySession.this.waitingFrameDataList) {
                try {
                    Iterator it = TnetSpdySession.this.waitingFrameDataList.iterator();
                    while (it.hasNext()) {
                        g gVar = (g) it.next();
                        if (TnetSpdySession.this.eagainStatus.get()) {
                            return;
                        }
                        TnetSpdySession.this.sendCustomFrame(gVar.f3898a, gVar.f3899b, gVar.f3900c, gVar.f3901d, gVar.f3902e);
                        it.remove();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-152028560")) {
                iSurgeon.surgeon$dispatch("-152028560", new Object[]{this});
                return;
            }
            if (TnetSpdySession.this.mHasUnrevPing) {
                TnetSpdySession tnetSpdySession = TnetSpdySession.this;
                ALog.e(TnetSpdySession.TAG, "send msg time out!", tnetSpdySession.mSeq, "pingUnRcv:", Boolean.valueOf(tnetSpdySession.mHasUnrevPing));
                try {
                    TnetSpdySession.this.handleCallbacks(2048, null);
                    TnetSpdySession tnetSpdySession2 = TnetSpdySession.this;
                    if (tnetSpdySession2.isStandby) {
                        return;
                    }
                    anet.channel.strategy.b bVar = new anet.channel.strategy.b();
                    bVar.f4029a = false;
                    bVar.f4030b = tnetSpdySession2.isAccs;
                    n.a().n(((anet.channel.k) TnetSpdySession.this).mRealHost, ((anet.channel.k) TnetSpdySession.this).mConnStrategy, bVar);
                    TnetSpdySession.this.close(true, "ping time out");
                } catch (Exception unused) {
                }
            }
        }
    }

    public class d implements anet.channel.h.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        public final void a(int i10, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1282810948")) {
                iSurgeon.surgeon$dispatch("1282810948", new Object[]{this, Integer.valueOf(i10), str});
                return;
            }
            TnetSpdySession tnetSpdySession = TnetSpdySession.this;
            tnetSpdySession.notifyStatus(5, null);
            SessionStatistic sessionStatistic = tnetSpdySession.mSessionStat;
            if (sessionStatistic != null) {
                sessionStatistic.errorCode = i10;
            }
            tnetSpdySession.close("Accs_Auth_Fail:" + i10);
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1055528000")) {
                iSurgeon.surgeon$dispatch("-1055528000", new Object[]{this});
                return;
            }
            TnetSpdySession tnetSpdySession = TnetSpdySession.this;
            SessionStatistic sessionStatistic = tnetSpdySession.mSessionStat;
            sessionStatistic.ret = 1;
            ALog.c(TnetSpdySession.TAG, "spdyOnStreamResponse", tnetSpdySession.mSeq, "authTime", Long.valueOf(sessionStatistic.authTime));
            if (tnetSpdySession.mConnectedTime > 0) {
                tnetSpdySession.mSessionStat.authTime = System.currentTimeMillis() - tnetSpdySession.mConnectedTime;
            }
            tnetSpdySession.notifyStatus(4, null);
            tnetSpdySession.mLastPingTime = System.currentTimeMillis();
            h3.d dVar = tnetSpdySession.heartbeat;
            if (dVar != null) {
                dVar.start(tnetSpdySession);
            }
        }
    }

    public class e implements AccsSSLCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        public final byte[] getSSLPublicKey(int i10, byte[] bArr) {
            byte[] bArrF;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1202951568")) {
                return (byte[]) iSurgeon.surgeon$dispatch("-1202951568", new Object[]{this, Integer.valueOf(i10), bArr});
            }
            try {
                TnetSpdySession tnetSpdySession = TnetSpdySession.this;
                bArrF = tnetSpdySession.iSecurity.f(((anet.channel.k) tnetSpdySession).mContext, bArr);
                if (bArrF == null) {
                    return bArrF;
                }
                try {
                    ALog.f("getSSLPublicKey", null, "decrypt", new String(bArrF));
                    return bArrF;
                } catch (Throwable th2) {
                    th = th2;
                    ALog.d(TnetSpdySession.TAG, "getSSLPublicKey", null, th, new Object[0]);
                    return bArrF;
                }
            } catch (Throwable th3) {
                th = th3;
                bArrF = null;
            }
        }
    }

    public class f extends anet.channel.session.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l3.c f3890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final anet.channel.j f3891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3892c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f3893d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ByteArrayOutputStream f3894e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f3895f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f3896g = 0;

        public f(l3.c cVar, anet.channel.j jVar) {
            this.f3890a = cVar;
            this.f3891b = jVar;
        }

        public final void spdyDataChunkRecvCB(SpdySession spdySession, boolean z10, long j10, SpdyByteArray spdyByteArray, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1218356527")) {
                iSurgeon.surgeon$dispatch("-1218356527", new Object[]{this, spdySession, Boolean.valueOf(z10), Long.valueOf(j10), spdyByteArray, obj});
                return;
            }
            TnetSpdySession.this.lastReceiveDataTime = System.currentTimeMillis();
            ALog.c(TnetSpdySession.TAG, "spdyDataChunkRecvCB", this.f3890a.f14523l, "len", Integer.valueOf(spdyByteArray.getDataLength()), "fin", Boolean.valueOf(z10));
            this.f3893d += (long) spdyByteArray.getDataLength();
            this.f3890a.f14529r.recDataSize += (long) spdyByteArray.getDataLength();
            this.f3890a.f14529r.lastRecvDataTime = System.currentTimeMillis() - this.f3890a.f14529r.sendStart;
            h3.d dVar = TnetSpdySession.this.heartbeat;
            if (dVar != null) {
                dVar.reSchedule();
            }
            if (anet.channel.b.W() && ("zstd".equalsIgnoreCase(this.f3895f) || "gzip".equalsIgnoreCase(this.f3895f))) {
                if (this.f3894e == null) {
                    this.f3894e = new ByteArrayOutputStream((int) (this.f3890a.f14529r.contentLength <= 0 ? PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID : this.f3890a.f14529r.contentLength * 2));
                }
                try {
                    this.f3894e.write(spdyByteArray.getByteArray(), 0, spdyByteArray.getDataLength());
                    spdyByteArray.recycle();
                    if (z10) {
                        this.f3890a.f14529r.bodyDeflatedRefer = 0;
                        byte[] bArrA = anet.channel.session.d.a(this.f3895f, this.f3894e.toByteArray());
                        this.f3894e = null;
                        this.f3896g += bArrA.length;
                        a3.b bVar = a3.b.a.f21a;
                        int length = bArrA.length;
                        a3.a aVarA = bVar.a(length);
                        System.arraycopy(bArrA, 0, aVarA.f14a, 0, length);
                        aVarA.f16c = length;
                        this.f3890a.f14529r.bodyDeflatedRet = 1;
                        this.f3891b.onDataReceive(aVarA, z10);
                    }
                } catch (Exception unused) {
                    RequestStatistic requestStatistic = this.f3890a.f14529r;
                    requestStatistic.bodyDeflatedRet = 0;
                    this.f3891b.onFinish(-100, "spdyDataChunkRecvCB error", requestStatistic);
                    ALog.f(TnetSpdySession.TAG, "spdyDataChunkRecvCB write error", null, new Object[0]);
                }
            } else {
                a3.b bVar2 = a3.b.a.f21a;
                byte[] byteArray = spdyByteArray.getByteArray();
                int dataLength = spdyByteArray.getDataLength();
                a3.a aVarA2 = bVar2.a(dataLength);
                System.arraycopy(byteArray, 0, aVarA2.f14a, 0, dataLength);
                aVarA2.f16c = dataLength;
                spdyByteArray.recycle();
                RequestStatistic requestStatistic2 = this.f3890a.f14529r;
                requestStatistic2.bodyDeflatedRefer = 1;
                requestStatistic2.bodyDeflatedRet = 1;
                this.f3891b.onDataReceive(aVarA2, z10);
            }
            TnetSpdySession.this.handleCallbacks(32, null);
        }

        public final void spdyOnStreamResponse(SpdySession spdySession, long j10, Map<String, List<String>> map, Object obj) {
            int i10;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1155432714")) {
                iSurgeon.surgeon$dispatch("-1155432714", new Object[]{this, spdySession, Long.valueOf(j10), map, obj});
                return;
            }
            TnetSpdySession.this.lastReceiveDataTime = System.currentTimeMillis();
            this.f3890a.f14529r.firstDataTime = System.currentTimeMillis() - this.f3890a.f14529r.sendStart;
            try {
                List<String> list = map.get(":status");
                i10 = (list == null || list.isEmpty()) ? 0 : Integer.parseInt(list.get(0));
            } catch (NumberFormatException unused) {
            }
            this.f3892c = i10;
            TnetSpdySession.this.requestErrorCount = 0;
            ALog.f(TnetSpdySession.TAG, CodeInputView.EMPTY_TEXT, this.f3890a.f14523l, "statusCode", Integer.valueOf(this.f3892c));
            ALog.f(TnetSpdySession.TAG, CodeInputView.EMPTY_TEXT, this.f3890a.f14523l, "response headers", map);
            String strC = u3.h.c("Content-Encoding", map);
            this.f3895f = strC;
            this.f3890a.f14529r.contentEncoding = strC;
            this.f3890a.f14529r.contentLength = u3.h.e(map);
            String str = this.f3895f;
            if (str != null && (str.equalsIgnoreCase("zstd") || this.f3895f.equalsIgnoreCase("gzip"))) {
                u3.h.h("Content-Encoding", map);
                u3.h.h("Content-Length", map);
            }
            anet.channel.j jVar = this.f3891b;
            if (jVar != null) {
                jVar.onResponseCode(this.f3892c, u3.h.b(map));
            }
            TnetSpdySession.this.handleCallbacks(16, null);
            this.f3890a.f14529r.contentType = u3.h.c("Content-Type", map);
            this.f3890a.f14529r.serverRT = u3.h.g(map);
            this.f3890a.f14529r.eagleEyeId = u3.h.c("eagleeye-traceid", map);
            this.f3890a.f14529r.isHitCache = u3.h.d(map);
            if (anet.channel.b.Q0()) {
                this.f3890a.f14529r.phaseTime = u3.h.f(map);
            }
            TnetSpdySession.this.handleResponseCode(this.f3890a, this.f3892c);
            TnetSpdySession.this.handleResponseHeaders(this.f3890a, map);
            h3.d dVar = TnetSpdySession.this.heartbeat;
            if (dVar != null) {
                dVar.reSchedule();
            }
        }

        /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:79:0x0382 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:80:0x0384  */
        /* JADX WARN: Code duplicated, block: B:82:0x038a  */
        /* JADX WARN: Code duplicated, block: B:85:0x0399  */
        /* JADX WARN: Code duplicated, block: B:86:0x03cf  */
        /* JADX WARN: Code duplicated, block: B:93:0x03df  */
        /* JADX WARN: Code duplicated, block: B:96:0x03ee  */
        /* JADX WARN: Instruction removed from duplicated block: B:85:0x0399, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:96:0x03ee, please report this as an issue */
        public final void spdyStreamCloseCallback(SpdySession spdySession, long j10, int i10, Object obj, SuperviseData superviseData) {
            char c10;
            char c11;
            char c12;
            String strB;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1963244544")) {
                iSurgeon.surgeon$dispatch("1963244544", new Object[]{this, spdySession, Long.valueOf(j10), Integer.valueOf(i10), obj, superviseData});
                return;
            }
            ALog.c(TnetSpdySession.TAG, "spdyStreamCloseCallback", this.f3890a.f14523l, "streamId", Long.valueOf(j10), TnetSpdySession.TUNNEL_ERROR_CODE, Integer.valueOf(i10));
            if (i10 != 0) {
                this.f3892c = -304;
                this.f3890a.f14529r.netErrorCode = i10;
                c10 = 2;
                strB = q.b(u3.g.a(-304), ":", String.valueOf(i10));
                if (i10 != -2005) {
                    c11 = 0;
                    ExceptionStatistic exceptionStatistic = new ExceptionStatistic(-300, strB, this.f3890a.f14529r, null);
                    exceptionStatistic.netErrorCode = i10;
                    y2.a.f17057a.commitStat(exceptionStatistic);
                } else {
                    c11 = 0;
                }
                String str = this.f3890a.f14523l;
                String str2 = TnetSpdySession.this.mSeq;
                Integer numValueOf = Integer.valueOf(i10);
                c12 = 3;
                String str3 = this.f3890a.f14513b.f16360f;
                Object[] objArr = new Object[6];
                objArr[c11] = "session";
                objArr[1] = str2;
                objArr[2] = "status code";
                objArr[3] = numValueOf;
                objArr[4] = "URL";
                objArr[5] = str3;
                ALog.e(TnetSpdySession.TAG, "spdyStreamCloseCallback error", str, objArr);
            } else {
                c10 = 2;
                c11 = 0;
                c12 = 3;
                this.f3890a.f14529r.netErrorCode = this.f3892c;
                strB = "SUCCESS";
            }
            RequestStatistic requestStatistic = this.f3890a.f14529r;
            if (requestStatistic.bodyDeflatedRefer == 0) {
                requestStatistic.bodyDeflatedType = anet.channel.session.d.b(this.f3895f);
            }
            this.f3890a.f14529r.tnetErrorCode = i10;
            if (ConnType.f3828f.equals(((anet.channel.k) TnetSpdySession.this).mConnInfo.a()) && anet.channel.b.k0()) {
                this.f3890a.f14529r.h2CdnImplType = 1;
            }
            int i11 = this.f3892c;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon2, "38146496")) {
                try {
                    this.f3890a.f14529r.rspEnd = System.currentTimeMillis();
                    try {
                        g3.a.f13434b.a(this.f3890a.f14529r.span, "netRspRecvEnd", null);
                        if (!this.f3890a.f14529r.isDone.get()) {
                            RequestStatistic requestStatistic2 = this.f3890a.f14529r;
                            requestStatistic2.sessionCloseReason = TnetSpdySession.this.mSessionStat.closeReason;
                            if (i11 > 0) {
                                requestStatistic2.ret = 1;
                                TnetSpdySession.this.isRequestSuccess = true;
                            }
                            this.f3890a.f14529r.statusCode = i11;
                            this.f3890a.f14529r.msg = strB;
                            if (superviseData != null) {
                                RequestStatistic requestStatistic3 = this.f3890a.f14529r;
                                if (requestStatistic3.bodyDeflatedRefer == 1) {
                                    requestStatistic3.bodyDeflatedType = superviseData.bodyDeflatedType;
                                }
                                requestStatistic3.streamId = superviseData.streamId;
                                requestStatistic3.rspEnd = superviseData.responseEnd;
                                this.f3890a.f14529r.sendBeforeTime = superviseData.sendStart - superviseData.requestStart;
                                RequestStatistic requestStatistic4 = this.f3890a.f14529r;
                                requestStatistic4.sendDataTime = superviseData.sendEnd - requestStatistic4.sendStart;
                                this.f3890a.f14529r.firstDataTime = superviseData.responseStart - superviseData.sendEnd;
                                this.f3890a.f14529r.recDataTime = superviseData.responseEnd - superviseData.responseStart;
                                this.f3890a.f14529r.sendDataSize = superviseData.bodySize + superviseData.compressSize;
                                this.f3890a.f14529r.recDataSize = this.f3893d + ((long) superviseData.recvUncompressSize);
                                this.f3890a.f14529r.reqHeadInflateSize = superviseData.uncompressSize;
                                this.f3890a.f14529r.reqHeadDeflateSize = superviseData.compressSize;
                                this.f3890a.f14529r.reqBodyInflateSize = superviseData.bodySize;
                                this.f3890a.f14529r.reqBodyDeflateSize = superviseData.bodySize;
                                this.f3890a.f14529r.rspHeadDeflateSize = superviseData.recvCompressSize;
                                this.f3890a.f14529r.rspHeadInflateSize = superviseData.recvUncompressSize;
                                RequestStatistic requestStatistic5 = this.f3890a.f14529r;
                                if (requestStatistic5.bodyDeflatedRefer == 0 && requestStatistic5.bodyDeflatedType == 3) {
                                    requestStatistic5.rspBodyDeflateSize = this.f3893d;
                                    this.f3890a.f14529r.rspBodyInflateSize = this.f3896g;
                                } else {
                                    requestStatistic5.rspBodyDeflateSize = superviseData.recvBodySize;
                                    this.f3890a.f14529r.rspBodyInflateSize = this.f3893d;
                                }
                                if (this.f3890a.f14529r.contentLength == 0) {
                                    this.f3890a.f14529r.contentLength = superviseData.originContentLength;
                                }
                                TnetSpdySession tnetSpdySession = TnetSpdySession.this;
                                SessionStatistic sessionStatistic = tnetSpdySession.mSessionStat;
                                sessionStatistic.recvSizeCount += (long) (superviseData.recvBodySize + superviseData.recvCompressSize);
                                sessionStatistic.sendSizeCount += (long) (superviseData.bodySize + superviseData.compressSize);
                                if (((anet.channel.k) tnetSpdySession).mConnType.b() && TnetSpdySession.this.isTunnel) {
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put(TnetSpdySession.TUNNEL_0RTT_STATUS, superviseData.tunnel0RTTStatus);
                                        jSONObject.put(TnetSpdySession.TUNNEL_DEGRADED, superviseData.tunnelDegraded);
                                        jSONObject.put(TnetSpdySession.TUNNEL_ERROR_CODE, superviseData.tunnelErrorCode);
                                        jSONObject.put(TnetSpdySession.TUNNEL_RETRY_TIMES, superviseData.tunnelRetryTimes);
                                        jSONObject.put(TnetSpdySession.TUNNEL_TYPE, superviseData.tunnelType);
                                        if (TnetSpdySession.this.tunnelInfo != null) {
                                            jSONObject.put(TnetSpdySession.TUNNEL_IP, TnetSpdySession.this.tunnelInfo.get(TnetSpdySession.TUNNEL_IP));
                                            jSONObject.put("cid", TnetSpdySession.this.tunnelInfo.get("cid"));
                                        }
                                        this.f3890a.f14529r.tunnelInfo = jSONObject.toString();
                                    } catch (Exception e10) {
                                        ALog.d(TnetSpdySession.TAG, "[Tunnel Info Error]", TnetSpdySession.this.mSeq, e10, new Object[0]);
                                    }
                                }
                                if (((anet.channel.k) TnetSpdySession.this).mConnType.b()) {
                                    TnetSpdySession tnetSpdySession2 = TnetSpdySession.this;
                                    int i12 = superviseData.reqMultipathStatus;
                                    tnetSpdySession2.isMPQuic = i12 == 1 || i12 == 2;
                                    this.f3890a.f14529r.isMPQuic = TnetSpdySession.this.isMPQuic;
                                    RequestStatistic requestStatistic6 = this.f3890a.f14529r;
                                    requestStatistic6.mpquicStatus = superviseData.reqMultipathStatus;
                                    requestStatistic6.mpquicSendWeight = superviseData.defaultPathSendWeight;
                                    requestStatistic6.mpquicRecvWeight = superviseData.defaultPathRecvWeight;
                                    requestStatistic6.congControlKind = superviseData.quicCCType;
                                    requestStatistic6.lossCount = superviseData.connLossCount;
                                    RequestStatistic requestStatistic7 = this.f3890a.f14529r;
                                    requestStatistic7.tnetGabBucketId = superviseData.gabBucketNumber;
                                    try {
                                        requestStatistic7.threadCount = superviseData.threadCount;
                                    } catch (Throwable unused) {
                                    }
                                    if (TnetSpdySession.this.isMPQuic && anet.channel.g.m()) {
                                        ALog.e(TnetSpdySession.TAG, "[setStatisticData]mpquic use in background.", TnetSpdySession.this.mSeq, new Object[0]);
                                    }
                                }
                                String str4 = this.f3890a.f14523l;
                                String strSuperviseDataToString = superviseData.superviseDataToString();
                                TnetSpdySession tnetSpdySession3 = TnetSpdySession.this;
                                ALog.e(TnetSpdySession.TAG, "[setStatisticData]", str4, "tnetStat", strSuperviseDataToString, "session", tnetSpdySession3.mSeq, TnetSpdySession.TUNNEL_IP, ((anet.channel.k) tnetSpdySession3).mIp);
                            }
                        }
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                }
                this.f3891b.onFinish(this.f3892c, strB, this.f3890a.f14529r);
                if (!anet.channel.b.b1()) {
                    if (i10 == -2004) {
                        if (!TnetSpdySession.this.mHasUnrevPing) {
                            TnetSpdySession.this.ping(true);
                        }
                        if (TnetSpdySession.access$1204(TnetSpdySession.this) >= 2) {
                            anet.channel.strategy.b bVar = new anet.channel.strategy.b();
                            bVar.f4029a = false;
                            bVar.f4030b = TnetSpdySession.this.isAccs;
                            n.a().n(((anet.channel.k) TnetSpdySession.this).mRealHost, ((anet.channel.k) TnetSpdySession.this).mConnStrategy, bVar);
                            TnetSpdySession.this.close(true, "session_timeout_close_" + i10);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i10 != -2004 || i10 == -5004 || i10 == -3516) {
                    if (!TnetSpdySession.this.mHasUnrevPing) {
                        TnetSpdySession.this.ping(true);
                    }
                    if (TnetSpdySession.access$1204(TnetSpdySession.this) >= 2) {
                        anet.channel.strategy.b bVar2 = new anet.channel.strategy.b();
                        bVar2.f4029a = false;
                        bVar2.f4030b = TnetSpdySession.this.isAccs;
                        n.a().n(((anet.channel.k) TnetSpdySession.this).mRealHost, ((anet.channel.k) TnetSpdySession.this).mConnStrategy, bVar2);
                        TnetSpdySession.this.close(true, "session_timeout_close_" + i10);
                        ALog.e(TnetSpdySession.TAG, "session timeout and close", TnetSpdySession.this.mSeq, TnetSpdySession.TUNNEL_ERROR_CODE, Integer.valueOf(i10), "session", TnetSpdySession.this);
                    }
                }
                return;
            }
            Integer numValueOf2 = Integer.valueOf(i11);
            Object[] objArr2 = new Object[4];
            objArr2[c11] = this;
            objArr2[1] = superviseData;
            objArr2[c10] = numValueOf2;
            objArr2[c12] = strB;
            iSurgeon2.surgeon$dispatch("38146496", objArr2);
            this.f3891b.onFinish(this.f3892c, strB, this.f3890a.f14529r);
            if (!anet.channel.b.b1()) {
                if (i10 == -2004) {
                    if (!TnetSpdySession.this.mHasUnrevPing) {
                        TnetSpdySession.this.ping(true);
                    }
                    if (TnetSpdySession.access$1204(TnetSpdySession.this) >= 2) {
                        anet.channel.strategy.b bVar3 = new anet.channel.strategy.b();
                        bVar3.f4029a = false;
                        bVar3.f4030b = TnetSpdySession.this.isAccs;
                        n.a().n(((anet.channel.k) TnetSpdySession.this).mRealHost, ((anet.channel.k) TnetSpdySession.this).mConnStrategy, bVar3);
                        TnetSpdySession.this.close(true, "session_timeout_close_" + i10);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i10 != -2004) {
            }
            if (!TnetSpdySession.this.mHasUnrevPing) {
                TnetSpdySession.this.ping(true);
            }
            if (TnetSpdySession.access$1204(TnetSpdySession.this) >= 2) {
                anet.channel.strategy.b bVar4 = new anet.channel.strategy.b();
                bVar4.f4029a = false;
                bVar4.f4030b = TnetSpdySession.this.isAccs;
                n.a().n(((anet.channel.k) TnetSpdySession.this).mRealHost, ((anet.channel.k) TnetSpdySession.this).mConnStrategy, bVar4);
                TnetSpdySession.this.close(true, "session_timeout_close_" + i10);
                ALog.e(TnetSpdySession.TAG, "session timeout and close", TnetSpdySession.this.mSeq, TnetSpdySession.TUNNEL_ERROR_CODE, Integer.valueOf(i10), "session", TnetSpdySession.this);
            }
        }
    }

    public static class g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f3899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3900c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @DataChannel$Definition
        public final int f3901d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @DataQoS$Definition
        public final int f3902e;

        public g(int i10, byte[] bArr, int i11, @DataChannel$Definition int i12, @DataQoS$Definition int i13) {
            this.f3898a = i10;
            this.f3899b = bArr;
            this.f3900c = i11;
            this.f3901d = i12;
            this.f3902e = i13;
        }

        public final boolean equals(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1963519779")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1963519779", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f3898a == gVar.f3898a && this.f3900c == gVar.f3900c && this.f3901d == gVar.f3901d && this.f3902e == gVar.f3902e && Arrays.equals(this.f3899b, gVar.f3899b);
        }
    }

    public TnetSpdySession(Context context, e3.a aVar) {
        super(context, aVar);
        this.mHasUnrevPing = false;
        this.mConnectedTime = 0L;
        this.requestErrorCount = 0;
        this.tnetPublicKey = -1;
        this.dataFrameCb = null;
        this.heartbeat = null;
        this.auth = null;
        this.mAppkey = null;
        this.iSecurity = null;
        this.isAccs = false;
        this.isRequestSuccess = false;
        this.isTunnel = false;
        this.isMPQuic = false;
        this.waitingFrameDataList = new ArrayList();
        this.eagainStatus = new AtomicBoolean(false);
        this.lastReceiveDataTime = 0L;
    }

    public static /* synthetic */ int access$1204(TnetSpdySession tnetSpdySession) {
        int i10 = tnetSpdySession.requestErrorCount + 1;
        tnetSpdySession.requestErrorCount = i10;
        return i10;
    }

    private void addWaitingFrameData(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1871775285")) {
            iSurgeon.surgeon$dispatch("1871775285", new Object[]{this, gVar});
        } else {
            t3.b.f(1, new a(gVar));
        }
    }

    private void flushWaitingFrameData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1132904386")) {
            iSurgeon.surgeon$dispatch("-1132904386", new Object[]{this});
        } else {
            t3.b.f(1, new b());
        }
    }

    private void initSpdyAgent() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1664987671")) {
            iSurgeon.surgeon$dispatch("-1664987671", new Object[]{this});
            return;
        }
        SpdyAgent.enableDebug = false;
        try {
            iz1.e.b = anet.channel.g.l();
        } catch (Throwable unused) {
        }
        this.mAgent = SpdyAgent.getInstance(this.mContext, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        m3.a aVar = this.iSecurity;
        if (aVar != null && !aVar.b()) {
            this.mAgent.setAccsSslCallback(new e());
        }
        if (anet.channel.b.n1()) {
            return;
        }
        try {
            this.mAgent.getClass().getDeclaredMethod("disableHeaderCache", new Class[0]).invoke(this.mAgent, new Object[0]);
            ALog.f(TAG, "tnet disableHeaderCache", null, new Object[0]);
        } catch (Exception e10) {
            ALog.d(TAG, "tnet disableHeaderCache", null, e10, new Object[0]);
        }
    }

    private void onDataFrameException(int i10, int i11, boolean z10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1348078059")) {
            iSurgeon.surgeon$dispatch("1348078059", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10), str});
            return;
        }
        anet.channel.d dVar = this.dataFrameCb;
        if (dVar != null) {
            dVar.onException(i10, i11, z10, str);
        }
    }

    public void auth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1053048234")) {
            iSurgeon.surgeon$dispatch("-1053048234", new Object[]{this});
            return;
        }
        anet.channel.h hVar = this.auth;
        if (hVar != null) {
            hVar.auth(this, new d());
            return;
        }
        notifyStatus(4, null);
        this.mSessionStat.ret = 1;
        h3.d dVar = this.heartbeat;
        if (dVar != null) {
            dVar.start(this);
        }
    }

    public void bioPingRecvCallback(SpdySession spdySession, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "286056927")) {
            iSurgeon.surgeon$dispatch("286056927", new Object[]{this, spdySession, Integer.valueOf(i10)});
        }
    }

    @Override // anet.channel.k
    public void close() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1377125908")) {
            iSurgeon.surgeon$dispatch("1377125908", new Object[]{this});
        } else {
            close((String) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0270  */
    /* JADX WARN: Code duplicated, block: B:117:0x0272 A[Catch: all -> 0x023e, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0283 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x0286  */
    /* JADX WARN: Code duplicated, block: B:136:0x02c1 A[Catch: all -> 0x023e, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x02d6 A[Catch: all -> 0x023e, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x02db A[Catch: all -> 0x023e, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x02e1 A[Catch: all -> 0x023e, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:151:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:152:0x02f3 A[Catch: all -> 0x023e, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:155:0x02fd A[Catch: all -> 0x023e, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0308 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x030a  */
    /* JADX WARN: Code duplicated, block: B:159:0x030d  */
    /* JADX WARN: Code duplicated, block: B:160:0x0310 A[Catch: all -> 0x023e, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x031a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x031c  */
    /* JADX WARN: Code duplicated, block: B:164:0x031e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0320 A[Catch: all -> 0x023e, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x032a  */
    /* JADX WARN: Code duplicated, block: B:168:0x032c  */
    /* JADX WARN: Code duplicated, block: B:170:0x0333 A[Catch: all -> 0x023e, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0337 A[Catch: all -> 0x023e, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x033a A[Catch: all -> 0x023e, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0347 A[Catch: all -> 0x023e, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x034d A[Catch: all -> 0x023e, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x0389 A[Catch: all -> 0x023e, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x03a1 A[Catch: all -> 0x023e, TRY_LEAVE, TryCatch #9 {all -> 0x023e, blocks: (B:101:0x0212, B:103:0x0225, B:105:0x0229, B:107:0x0231, B:114:0x0241, B:118:0x0276, B:121:0x027e, B:126:0x0287, B:131:0x0293, B:133:0x029b, B:134:0x02b5, B:136:0x02c1, B:139:0x02cb, B:142:0x02d2, B:144:0x02d6, B:175:0x033f, B:177:0x0347, B:179:0x034d, B:181:0x0352, B:183:0x0358, B:190:0x036e, B:191:0x0378, B:193:0x0389, B:194:0x03a1, B:145:0x02db, B:147:0x02e1, B:149:0x02e7, B:169:0x032d, B:152:0x02f3, B:155:0x02fd, B:160:0x0310, B:165:0x0320, B:170:0x0333, B:172:0x0337, B:174:0x033c, B:173:0x033a, B:117:0x0272, B:184:0x035b, B:186:0x0361, B:188:0x0367), top: B:226:0x0212, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x015b  */
    @Override // anet.channel.k
    public void connect() {
        String str;
        e3.b bVar;
        int i10;
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        ArrayList arrayList;
        char c15;
        SessionInfo sessionInfo;
        int iD;
        Integer num;
        int iIntValue;
        int i11;
        String str2;
        SpdySession spdySessionCreateSession;
        int iR;
        ConnType connType;
        int i12;
        ConnType connType2;
        m3.a aVar;
        boolean zB;
        int i13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1906959394")) {
            iSurgeon.surgeon$dispatch("1906959394", new Object[]{this});
            return;
        }
        if (this.mStatus == 1 || this.mStatus == 0 || this.mStatus == 4) {
            return;
        }
        try {
            if (this.mReuseSpdySession != null) {
                notifyStatus(1, null);
                this.mSession = this.mReuseSpdySession;
                this.isCreated = true;
                notifyStatus(0, new e3.b());
                auth();
                return;
            }
            if (this.mAgent == null) {
                initSpdyAgent();
            }
            if (anet.channel.b.z() && u3.j.h() && s3.b.c(this.mIp)) {
                try {
                    this.mConnectIp = u3.j.b(this.mIp);
                } catch (Exception unused) {
                }
            }
            try {
                int i14 = this.mConnType.f3830a;
                try {
                    List<ProxyStrategy> proxyStrategies = this.mConnStrategy.getProxyStrategies();
                    try {
                        try {
                            try {
                                try {
                                    if (anet.channel.b.o1()) {
                                        c10 = 11;
                                        try {
                                            if (this.mConnType.b() && proxyStrategies != null && !proxyStrategies.isEmpty()) {
                                                arrayList = new ArrayList();
                                                for (ProxyStrategy proxyStrategy : proxyStrategies) {
                                                    if ("tunnel".equalsIgnoreCase(proxyStrategy.protocol)) {
                                                        if (u3.j.g()) {
                                                            try {
                                                                if (s3.b.d(proxyStrategy.ip)) {
                                                                    continue;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                str = TAG;
                                                                i10 = 2;
                                                                bVar = null;
                                                                notifyStatus(i10, bVar);
                                                                ALog.d(str, "connect exception ", this.mSeq, th, new Object[0]);
                                                            }
                                                        }
                                                        arrayList.add(new StrategyInfo(proxyStrategy.ip, proxyStrategy.port, proxyStrategy.hashCode()));
                                                    }
                                                }
                                                c11 = 5;
                                                c12 = '\n';
                                                c13 = 3;
                                                c14 = 0;
                                                if (!arrayList.isEmpty()) {
                                                    this.isTunnel = true;
                                                    i14 |= 512;
                                                }
                                            }
                                            if (anet.channel.b.K0() && this.mConnType.b() && this.mConnStrategy.isSupportMultiPath() && !anet.channel.g.m()) {
                                                i14 |= 2048;
                                            }
                                            if (this.mConnType.b() && this.isAccs) {
                                                i14 |= 16;
                                            }
                                            if (!anet.channel.b.t1() && this.mConnType.f3830a == 256 && k3.a.d(this.mRealHost)) {
                                                if (k3.a.c() != 0) {
                                                    boolean z10 = NetworkStatusHelper.f3968a;
                                                    if (!anet.channel.status.b.f3981j) {
                                                        c15 = 1;
                                                    }
                                                }
                                                this.mSessionStat.conntype = "http3_1rtt";
                                                i14 |= AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED;
                                                String str3 = this.mSeq;
                                                String str4 = this.mHost;
                                                String str5 = this.mConnectIp;
                                                c15 = 1;
                                                Object[] objArr = new Object[4];
                                                objArr[c14] = "host";
                                                objArr[1] = str4;
                                                objArr[2] = TUNNEL_IP;
                                                objArr[c13] = str5;
                                                ALog.f(TAG, "connect降级为1rtt", str3, objArr);
                                            } else {
                                                c15 = 1;
                                            }
                                            String strValueOf = String.valueOf(System.currentTimeMillis());
                                            String str6 = this.mSeq;
                                            String str7 = this.mHost;
                                            String str8 = this.mConnectIp;
                                            Integer numValueOf = Integer.valueOf(this.mPort);
                                            ConnType connType3 = this.mConnType;
                                            String str9 = this.mProxyIp;
                                            Integer numValueOf2 = Integer.valueOf(this.mProxyPort);
                                            Object[] objArr2 = new Object[16];
                                            objArr2[c14] = "host";
                                            objArr2[c15] = str7;
                                            objArr2[2] = TUNNEL_IP;
                                            objArr2[c13] = str8;
                                            objArr2[4] = TUNNEL_PORT;
                                            objArr2[c11] = numValueOf;
                                            objArr2[6] = "sessionId";
                                            objArr2[7] = strValueOf;
                                            objArr2[8] = "SpdyProtocol,";
                                            objArr2[9] = connType3;
                                            objArr2[c12] = "proxyIp,";
                                            objArr2[c10] = str9;
                                            objArr2[12] = "proxyPort,";
                                            objArr2[13] = numValueOf2;
                                            objArr2[14] = "proxyStrategies";
                                            objArr2[15] = proxyStrategies;
                                            ALog.e(TAG, "connect", str6, objArr2);
                                            String str10 = this.mConnectIp;
                                            int i15 = this.mPort;
                                            String str11 = this.mHost + "_" + this.mAppkey;
                                            String str12 = this.mProxyIp;
                                            int i16 = this.mProxyPort;
                                            str = TAG;
                                            bVar = null;
                                            sessionInfo = new SessionInfo(str10, i15, str11, str12, i16, strValueOf, this, i14);
                                            iD = (int) (this.mConnTimeout * s.d());
                                            if (anet.channel.b.t1() && anet.channel.status.b.f3981j && this.mConnType.b() && 443 == this.mPort && iD > 5000) {
                                                iD = 5000;
                                            }
                                            String str13 = this.mSeq;
                                            Integer numValueOf3 = Integer.valueOf(iD);
                                            Object[] objArr3 = new Object[2];
                                            objArr3[c14] = "connTimeout";
                                            objArr3[1] = numValueOf3;
                                            ALog.f(str, "real connTimeout", str13, objArr3);
                                            sessionInfo.setConnectionTimeoutMs(iD);
                                            o.f12759c.getClass();
                                            ConcurrentHashMap concurrentHashMap = d3.n.f12756b;
                                            boolean z11 = NetworkStatusHelper.f3968a;
                                            num = (Integer) concurrentHashMap.get(NetworkStatusHelper.c(anet.channel.status.b.f3974c));
                                            if (num == null) {
                                                iIntValue = 0;
                                            } else {
                                                iIntValue = num.intValue();
                                            }
                                            i11 = o.f12758b.f12708e;
                                            if (iIntValue <= 0 && i11 > 0) {
                                                iIntValue = Math.min(iIntValue, i11);
                                            } else if (iIntValue <= 0) {
                                                iIntValue = i11;
                                            }
                                            if (anet.channel.b.L0() && iIntValue > 0 && iIntValue < 1460 && anet.channel.status.b.f3974c.isWifi()) {
                                                sessionInfo.setMss(iIntValue);
                                                this.mSessionStat.mss = iIntValue;
                                                String str14 = this.mSeq;
                                                Integer numValueOf4 = Integer.valueOf(iIntValue);
                                                Object[] objArr4 = new Object[2];
                                                objArr4[c14] = "setMss";
                                                objArr4[1] = numValueOf4;
                                                ALog.e(str, "connect", str14, objArr4);
                                            }
                                            if ("auto".equals(this.mConnType.f3831b)) {
                                                if (this.mIpToHost) {
                                                    str2 = this.mIp;
                                                } else {
                                                    str2 = this.mRealHost;
                                                }
                                                sessionInfo.setCertHost(str2);
                                            } else {
                                                connType = this.mConnType;
                                                if (connType.f3830a == 40 || connType.b()) {
                                                    if (this.mIpToHost) {
                                                        str2 = this.mIp;
                                                    } else {
                                                        str2 = this.mRealHost;
                                                    }
                                                    sessionInfo.setCertHost(str2);
                                                } else {
                                                    i12 = this.tnetPublicKey;
                                                    if (i12 >= 0) {
                                                        sessionInfo.setPubKeySeqNum(i12);
                                                    } else {
                                                        connType2 = this.mConnType;
                                                        aVar = this.iSecurity;
                                                        if (aVar != null) {
                                                            zB = aVar.b();
                                                        } else {
                                                            zB = true;
                                                        }
                                                        if ("cdn".equals(connType2.f3831b)) {
                                                            i13 = 1;
                                                        } else if (anet.channel.g.g() == ENV.TEST) {
                                                            i13 = 0;
                                                        } else if ("open".equals(connType2.f3831b)) {
                                                            if (zB) {
                                                                i13 = 11;
                                                            } else {
                                                                i13 = 10;
                                                            }
                                                        } else if ("acs".equals(connType2.f3831b)) {
                                                            if (zB) {
                                                                i13 = 4;
                                                            } else {
                                                                i13 = 3;
                                                            }
                                                        } else if ("ae".equals(connType2.f3831b)) {
                                                            i13 = 5;
                                                        } else {
                                                            i13 = -1;
                                                        }
                                                        this.tnetPublicKey = i13;
                                                        sessionInfo.setPubKeySeqNum(i13);
                                                    }
                                                }
                                            }
                                            if (this.mConnType.b()) {
                                                iR = anet.channel.b.r();
                                                if (iR >= 0) {
                                                    sessionInfo.setXquicCongControl(iR);
                                                }
                                                if (arrayList != null && !arrayList.isEmpty()) {
                                                    sessionInfo.setTunnelInfos(arrayList);
                                                }
                                                try {
                                                    if (anet.channel.b.K0() && !anet.channel.g.m()) {
                                                        sessionInfo.setMultiPathCompensateEnable(true);
                                                        sessionInfo.setMultiPathParallelAddSpeedEnable(true);
                                                    }
                                                } catch (Throwable unused2) {
                                                    ALog.e(str, "SessionInfo setMultiPath error.", this.mSeq, new Object[0]);
                                                }
                                            }
                                            notifyStatus(1, null);
                                            spdySessionCreateSession = this.mAgent.createSession(sessionInfo);
                                            this.mSession = spdySessionCreateSession;
                                            if (spdySessionCreateSession.getRefCount() > 1) {
                                                ALog.e(str, "get session ref count > 1!!!", this.mSeq, new Object[0]);
                                                this.isCreated = true;
                                                notifyStatus(0, new e3.b());
                                                auth();
                                                return;
                                            }
                                            this.mLastPingTime = System.currentTimeMillis();
                                            this.mSessionStat.isProxy = !TextUtils.isEmpty(this.mProxyIp) ? 1 : 0;
                                            SessionStatistic sessionStatistic = this.mSessionStat;
                                            sessionStatistic.isTunnel = this.isTunnel;
                                            sessionStatistic.isBackground = anet.channel.g.m();
                                            this.mConnectedTime = 0L;
                                            return;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            str = TAG;
                                            i10 = 2;
                                            bVar = null;
                                            notifyStatus(i10, bVar);
                                            ALog.d(str, "connect exception ", this.mSeq, th, new Object[0]);
                                        }
                                    }
                                    c10 = 11;
                                    if (anet.channel.b.L0()) {
                                        sessionInfo.setMss(iIntValue);
                                        this.mSessionStat.mss = iIntValue;
                                        String str15 = this.mSeq;
                                        Integer numValueOf5 = Integer.valueOf(iIntValue);
                                        Object[] objArr5 = new Object[2];
                                        objArr5[c14] = "setMss";
                                        objArr5[1] = numValueOf5;
                                        ALog.e(str, "connect", str15, objArr5);
                                    }
                                } catch (Exception unused3) {
                                }
                                sessionInfo = new SessionInfo(str10, i15, str11, str12, i16, strValueOf, this, i14);
                                iD = (int) (this.mConnTimeout * s.d());
                                if (anet.channel.b.t1()) {
                                    iD = 5000;
                                }
                                String str16 = this.mSeq;
                                Integer numValueOf6 = Integer.valueOf(iD);
                                Object[] objArr6 = new Object[2];
                                objArr6[c14] = "connTimeout";
                                objArr6[1] = numValueOf6;
                                ALog.f(str, "real connTimeout", str16, objArr6);
                                sessionInfo.setConnectionTimeoutMs(iD);
                                o.f12759c.getClass();
                                ConcurrentHashMap concurrentHashMap2 = d3.n.f12756b;
                                boolean z12 = NetworkStatusHelper.f3968a;
                                num = (Integer) concurrentHashMap2.get(NetworkStatusHelper.c(anet.channel.status.b.f3974c));
                                if (num == null) {
                                    iIntValue = 0;
                                } else {
                                    iIntValue = num.intValue();
                                }
                                i11 = o.f12758b.f12708e;
                                if (iIntValue <= 0) {
                                    if (iIntValue <= 0) {
                                        iIntValue = i11;
                                    }
                                } else if (iIntValue <= 0) {
                                    iIntValue = i11;
                                }
                                if ("auto".equals(this.mConnType.f3831b)) {
                                    connType = this.mConnType;
                                    if (connType.f3830a == 40) {
                                        i12 = this.tnetPublicKey;
                                        if (i12 >= 0) {
                                            sessionInfo.setPubKeySeqNum(i12);
                                        } else {
                                            connType2 = this.mConnType;
                                            aVar = this.iSecurity;
                                            if (aVar != null) {
                                                zB = aVar.b();
                                            } else {
                                                zB = true;
                                            }
                                            if ("cdn".equals(connType2.f3831b)) {
                                                i13 = 1;
                                            } else if (anet.channel.g.g() == ENV.TEST) {
                                                i13 = 0;
                                            } else if ("open".equals(connType2.f3831b)) {
                                                if (zB) {
                                                    i13 = 11;
                                                } else {
                                                    i13 = 10;
                                                }
                                            } else if ("acs".equals(connType2.f3831b)) {
                                                if (zB) {
                                                    i13 = 4;
                                                } else {
                                                    i13 = 3;
                                                }
                                            } else if ("ae".equals(connType2.f3831b)) {
                                                i13 = 5;
                                            } else {
                                                i13 = -1;
                                            }
                                            this.tnetPublicKey = i13;
                                            sessionInfo.setPubKeySeqNum(i13);
                                        }
                                    }
                                    if (this.mIpToHost) {
                                        str2 = this.mIp;
                                    } else {
                                        str2 = this.mRealHost;
                                    }
                                    sessionInfo.setCertHost(str2);
                                } else {
                                    if (this.mIpToHost) {
                                        str2 = this.mIp;
                                    } else {
                                        str2 = this.mRealHost;
                                    }
                                    sessionInfo.setCertHost(str2);
                                }
                                if (this.mConnType.b()) {
                                    iR = anet.channel.b.r();
                                    if (iR >= 0) {
                                        sessionInfo.setXquicCongControl(iR);
                                    }
                                    if (arrayList != null) {
                                        sessionInfo.setTunnelInfos(arrayList);
                                    }
                                    if (anet.channel.b.K0()) {
                                        sessionInfo.setMultiPathCompensateEnable(true);
                                        sessionInfo.setMultiPathParallelAddSpeedEnable(true);
                                    }
                                }
                                notifyStatus(1, null);
                                spdySessionCreateSession = this.mAgent.createSession(sessionInfo);
                                this.mSession = spdySessionCreateSession;
                                if (spdySessionCreateSession.getRefCount() > 1) {
                                    ALog.e(str, "get session ref count > 1!!!", this.mSeq, new Object[0]);
                                    this.isCreated = true;
                                    notifyStatus(0, new e3.b());
                                    auth();
                                    return;
                                }
                                this.mLastPingTime = System.currentTimeMillis();
                                this.mSessionStat.isProxy = !TextUtils.isEmpty(this.mProxyIp) ? 1 : 0;
                                SessionStatistic sessionStatistic2 = this.mSessionStat;
                                sessionStatistic2.isTunnel = this.isTunnel;
                                sessionStatistic2.isBackground = anet.channel.g.m();
                                this.mConnectedTime = 0L;
                                return;
                            } catch (Throwable th4) {
                                th = th4;
                                i10 = 2;
                                notifyStatus(i10, bVar);
                                ALog.d(str, "connect exception ", this.mSeq, th, new Object[0]);
                            }
                            int i17 = this.mProxyPort;
                            str = TAG;
                            bVar = null;
                        } catch (Throwable th5) {
                            th = th5;
                            str = TAG;
                            bVar = null;
                            i10 = 2;
                            notifyStatus(i10, bVar);
                            ALog.d(str, "connect exception ", this.mSeq, th, new Object[0]);
                        }
                        Object[] objArr7 = new Object[16];
                        objArr7[c14] = "host";
                        objArr7[c15] = str7;
                        objArr7[2] = TUNNEL_IP;
                        objArr7[c13] = str8;
                        objArr7[4] = TUNNEL_PORT;
                        objArr7[c11] = numValueOf;
                        objArr7[6] = "sessionId";
                        objArr7[7] = strValueOf;
                        objArr7[8] = "SpdyProtocol,";
                        objArr7[9] = connType3;
                        objArr7[c12] = "proxyIp,";
                        objArr7[c10] = str9;
                        objArr7[12] = "proxyPort,";
                        objArr7[13] = numValueOf2;
                        objArr7[14] = "proxyStrategies";
                        objArr7[15] = proxyStrategies;
                        ALog.e(TAG, "connect", str6, objArr7);
                        String str17 = this.mConnectIp;
                        int i18 = this.mPort;
                        String str18 = this.mHost + "_" + this.mAppkey;
                        String str19 = this.mProxyIp;
                    } catch (Throwable th6) {
                        th = th6;
                        str = TAG;
                    }
                    c11 = 5;
                    c12 = '\n';
                    c13 = 3;
                    c14 = 0;
                    arrayList = null;
                    if (anet.channel.b.K0()) {
                        i14 |= 2048;
                    }
                    if (this.mConnType.b()) {
                        i14 |= 16;
                    }
                    if (!anet.channel.b.t1()) {
                        c15 = 1;
                    } else {
                        c15 = 1;
                    }
                    String strValueOf2 = String.valueOf(System.currentTimeMillis());
                    String str20 = this.mSeq;
                    String str21 = this.mHost;
                    String str22 = this.mConnectIp;
                    Integer numValueOf7 = Integer.valueOf(this.mPort);
                    ConnType connType4 = this.mConnType;
                    String str23 = this.mProxyIp;
                    Integer numValueOf8 = Integer.valueOf(this.mProxyPort);
                } catch (Throwable th7) {
                    th = th7;
                    str = TAG;
                }
            } catch (Throwable th8) {
                th = th8;
                str = TAG;
                bVar = null;
                i10 = 2;
                notifyStatus(i10, bVar);
                ALog.d(str, "connect exception ", this.mSeq, th, new Object[0]);
            }
        } catch (Throwable th9) {
            th = th9;
        }
    }

    public long getLastReceiveDataTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1879258876") ? ((Long) iSurgeon.surgeon$dispatch("-1879258876", new Object[]{this})).longValue() : this.lastReceiveDataTime;
    }

    @Override // anet.channel.k
    public Runnable getRecvTimeOutRunnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1410207768") ? (Runnable) iSurgeon.surgeon$dispatch("1410207768", new Object[]{this}) : new c();
    }

    public byte[] getSSLMeta(SpdySession spdySession) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261816195")) {
            return (byte[]) iSurgeon.surgeon$dispatch("-1261816195", new Object[]{this, spdySession});
        }
        String domain = spdySession.getDomain();
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArrD = null;
        if (TextUtils.isEmpty(domain)) {
            ALog.f(TAG, "get sslticket host is null", null, new Object[0]);
            return null;
        }
        try {
            m3.a aVar = this.iSecurity;
            if (aVar != null) {
                bArrD = aVar.d(this.mContext, SSL_TIKET_KEY2 + domain);
            }
        } catch (Throwable th2) {
            ALog.d(TAG, "getSSLMeta", null, th2, new Object[0]);
        }
        if (bArrD != null && bArrD.length > 0) {
            this.mSessionStat.isHitTicket = 1;
        }
        this.mSessionStat.ticketTime = System.currentTimeMillis() - jCurrentTimeMillis;
        return bArrD;
    }

    public SpdySession getSpdySession() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-751961437") ? (SpdySession) iSurgeon.surgeon$dispatch("-751961437", new Object[]{this}) : this.mSession;
    }

    public void initConfig(anet.channel.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879279660")) {
            iSurgeon.surgeon$dispatch("-879279660", new Object[]{this, cVar});
        } else if (cVar != null) {
            this.mAppkey = cVar.a();
            this.iSecurity = cVar.e();
        }
    }

    public void initSessionInfo(anet.channel.o oVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-829536222")) {
            iSurgeon.surgeon$dispatch("-829536222", new Object[]{this, oVar});
            return;
        }
        if (oVar != null) {
            this.dataFrameCb = oVar.f3866f;
            this.auth = oVar.f3864d;
            if (oVar.f3862b) {
                this.mSessionStat.isKL = 1L;
                this.autoReCreate = true;
                h3.d dVar = oVar.f3865e;
                this.heartbeat = dVar;
                boolean z10 = oVar.f3863c;
                this.isAccs = z10;
                if (dVar == null) {
                    if (!z10 || anet.channel.b.w()) {
                        this.heartbeat = h3.c.b();
                    } else {
                        this.heartbeat = h3.c.a();
                    }
                }
            }
        }
        if (anet.channel.b.v0() && this.heartbeat == null) {
            h3.e eVar = new h3.e();
            eVar.f13645a = null;
            eVar.f13646b = false;
            eVar.f13647c = System.currentTimeMillis();
            this.heartbeat = eVar;
        }
    }

    @Override // anet.channel.k
    public boolean isAvailable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-377962319")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-377962319", new Object[]{this})).booleanValue();
        }
        return this.mStatus == 4;
    }

    @Override // anet.channel.k
    public boolean isReuse(anet.channel.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-33602242")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-33602242", new Object[]{this, kVar})).booleanValue();
        }
        if (kVar != null) {
            try {
                if (getConnType().equals(kVar.getConnType())) {
                    boolean z10 = this.isCreated && this.mSession.equals(((TnetSpdySession) kVar).mSession);
                    ALog.f(TAG, "reuse session.", this.mSeq, "isReuse", Boolean.valueOf(z10), "session", kVar.mSeq);
                    return z10;
                }
            } catch (Exception unused) {
                ALog.e(TAG, "[isReuse]error.", null, new Object[0]);
            }
        }
        return false;
    }

    @Override // anet.channel.k
    public boolean isSupportSmoothReconnect() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1606034622") ? ((Boolean) iSurgeon.surgeon$dispatch("1606034622", new Object[]{this})).booleanValue() : true ^ this.isAccs;
    }

    @Override // anet.channel.k
    public void onDisconnect() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1888862653")) {
            iSurgeon.surgeon$dispatch("-1888862653", new Object[]{this});
        } else {
            this.mHasUnrevPing = false;
        }
    }

    @Override // anet.channel.k
    public void ping(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-145167864")) {
            iSurgeon.surgeon$dispatch("-145167864", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            ping(z10, this.mReadTimeout);
        }
    }

    public int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2097127533")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2097127533", new Object[]{this, spdySession, bArr})).intValue();
        }
        String domain = spdySession.getDomain();
        if (TextUtils.isEmpty(domain)) {
            return -1;
        }
        try {
            m3.a aVar = this.iSecurity;
            if (aVar == null) {
                return -1;
            }
            Context context = this.mContext;
            StringBuilder sb2 = new StringBuilder(SSL_TIKET_KEY2);
            sb2.append(domain);
            return aVar.c(context, sb2.toString(), bArr) ? 0 : -1;
        } catch (Throwable th2) {
            ALog.d(TAG, "putSSLMeta", null, th2, new Object[0]);
            return -1;
        }
    }

    @Override // anet.channel.k
    public l3.a request(l3.c cVar, anet.channel.j jVar) {
        char c10;
        char c11;
        char c12;
        SpdyRequest spdyRequest;
        String str;
        Map<String, String> addonHeaders;
        anet.channel.strategy.d dVar;
        long j10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-893952326")) {
            return (l3.a) iSurgeon.surgeon$dispatch("-893952326", new Object[]{this, cVar, jVar});
        }
        l3.d dVar2 = l3.d.f14548d;
        RequestStatistic requestStatistic = cVar != null ? cVar.f14529r : new RequestStatistic(this.mRealHost, null);
        requestStatistic.setConnType(this.mConnType);
        if ("http3_1rtt".equals(this.mSessionStat.conntype)) {
            requestStatistic.protocolType = this.mSessionStat.conntype;
        }
        long jE = 0;
        if (requestStatistic.start == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            requestStatistic.reqStart = jCurrentTimeMillis;
            requestStatistic.start = jCurrentTimeMillis;
        }
        requestStatistic.setIPAndPort(this.mConnectIp, this.mPort);
        requestStatistic.ipRefer = this.mConnStrategy.getIpSource();
        requestStatistic.ipType = this.mConnStrategy.getIpType();
        requestStatistic.ipSortType = this.mConnStrategy.getIpSortType();
        requestStatistic.cdnType = this.mConnStrategy.getCdnType();
        requestStatistic.unit = this.unit;
        if (this.mConnType.b()) {
            requestStatistic.cid = this.mSessionStat.scid + "|" + this.mSessionStat.dcid;
            requestStatistic.isTunnel = this.isTunnel;
        }
        SessionStatistic sessionStatistic = this.mSessionStat;
        requestStatistic.xqcConnEnv = sessionStatistic.xqcConnEnv;
        requestStatistic.isComplex = sessionStatistic.isComplex;
        requestStatistic.isStandby = sessionStatistic.isStandby;
        int i10 = sessionStatistic.policyRaceTag;
        requestStatistic.policyRaceTag = i10;
        if (i10 == 1) {
            if (u3.a.f16320a) {
                try {
                    if (u3.a.f16321b != null) {
                        c10 = 6;
                        try {
                            jE = u3.a.f16321b.e("aidc", "policyrace_android");
                        } catch (Throwable unused) {
                            ALog.e("awcn.ABSwitchUtils", "ABGlobal get error", null, new Object[0]);
                            u3.a.f16320a = false;
                        }
                    } else {
                        c10 = 6;
                    }
                } catch (Throwable unused2) {
                    c10 = 6;
                }
                j10 = jE;
            } else {
                j10 = 0;
                c10 = 6;
            }
            requestStatistic.raceABBucket = j10;
        } else {
            c10 = 6;
        }
        if (cVar != null && jVar != null) {
            try {
                try {
                    try {
                        if (this.mSession != null) {
                            try {
                                if (this.mStatus == 0 || this.mStatus == 4) {
                                    if (this.mIpToHost) {
                                        cVar.g(this.mPort, this.mIp);
                                    }
                                    cVar.h(this.mConnType.d());
                                    URL urlE = cVar.e();
                                    ALog.f(TAG, CodeInputView.EMPTY_TEXT, cVar.f14523l, "request URL", urlE.toString());
                                    ALog.f(TAG, CodeInputView.EMPTY_TEXT, cVar.f14523l, "request Method", cVar.f14516e);
                                    ALog.f(TAG, CodeInputView.EMPTY_TEXT, cVar.f14523l, "request headers", Collections.unmodifiableMap(cVar.f14517f));
                                    if (TextUtils.isEmpty(this.mProxyIp) || this.mProxyPort <= 0) {
                                        c11 = 0;
                                        c12 = 4;
                                        spdyRequest = new SpdyRequest(urlE, cVar.f14516e, RequestPriority.DEFAULT_PRIORITY, cVar.f14527p, cVar.f14525n);
                                    } else {
                                        c11 = 0;
                                        c12 = 4;
                                        spdyRequest = new SpdyRequest(urlE, urlE.getHost(), urlE.getPort(), this.mProxyIp, this.mProxyPort, cVar.f14516e, RequestPriority.DEFAULT_PRIORITY, cVar.f14527p, cVar.f14525n, 0);
                                    }
                                    SpdyRequest spdyRequest2 = spdyRequest;
                                    if (!anet.channel.b.u() || !this.isQuicTry0RTT || requestStatistic.maxRetryTime <= 0 || this.isRequestSuccess) {
                                        spdyRequest2.setRequestRdTimeoutMs(cVar.f14526o);
                                    } else {
                                        spdyRequest2.setRequestRdTimeoutMs(3000);
                                        requestStatistic.is0RttOptimize = true;
                                    }
                                    Map mapUnmodifiableMap = Collections.unmodifiableMap(cVar.f14517f);
                                    if (mapUnmodifiableMap.containsKey("Host")) {
                                        HashMap map = new HashMap(Collections.unmodifiableMap(cVar.f14517f));
                                        String str2 = (String) map.remove("Host");
                                        if (this.mIpToHost) {
                                            str2 = this.mIp;
                                        }
                                        map.put(":host", str2);
                                        spdyRequest2.addHeaders(map);
                                    } else {
                                        spdyRequest2.addHeaders(mapUnmodifiableMap);
                                        spdyRequest2.addHeader(":host", this.mIpToHost ? this.mIp : cVar.f14513b.f16356b);
                                    }
                                    String str3 = "headerHost";
                                    if (!anet.channel.b.x() || (dVar = this.mConnStrategy) == null || dVar.getAddonHeaders() == null) {
                                        str = "headerHost";
                                    } else {
                                        HashMap map2 = new HashMap(this.mConnStrategy.getAddonHeaders());
                                        if (map2.containsKey("Host")) {
                                            String str4 = (String) map2.remove("Host");
                                            spdyRequest2.addHeader(":host", str4);
                                            String str5 = cVar.f14523l;
                                            Object[] objArr = new Object[2];
                                            objArr[c11] = "headerHost";
                                            objArr[1] = str4;
                                            ALog.f(TAG, "addonHeaders.", str5, objArr);
                                        }
                                        Iterator it = map2.entrySet().iterator();
                                        while (it.hasNext()) {
                                            Map.Entry entry = (Map.Entry) it.next();
                                            spdyRequest2.addHeader((String) entry.getKey(), (String) entry.getValue());
                                            String str6 = cVar.f14523l;
                                            Object key = entry.getKey();
                                            Object value = entry.getValue();
                                            String str7 = str3;
                                            Object[] objArr2 = new Object[2];
                                            objArr2[c11] = key;
                                            objArr2[1] = value;
                                            ALog.f(TAG, "addonHeaders.", str6, objArr2);
                                            it = it;
                                            str3 = str7;
                                        }
                                        str = str3;
                                    }
                                    if (anet.channel.b.S()) {
                                        String unionHostAndPath = SessionCenter.getUnionHostAndPath(cVar.f14513b);
                                        String strB = n.a().b(unionHostAndPath);
                                        if (!TextUtils.isEmpty(strB) && !TextUtils.isEmpty(this.mConnStrategy.getCdnType())) {
                                            Iterator<anet.channel.strategy.d> it2 = n.a().p(unionHostAndPath, true, null).iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    addonHeaders = null;
                                                    break;
                                                }
                                                anet.channel.strategy.d next = it2.next();
                                                if (next != null && next.getAddonHeaders() != null && this.mConnStrategy.getCdnType().equals(next.getCdnType())) {
                                                    addonHeaders = next.getAddonHeaders();
                                                    break;
                                                }
                                            }
                                            if (addonHeaders != null) {
                                                HashMap map3 = new HashMap(addonHeaders);
                                                if (map3.containsKey("Host")) {
                                                    String str8 = (String) map3.remove("Host");
                                                    spdyRequest2.addHeader(":host", str8);
                                                    String str9 = cVar.f14523l;
                                                    Object[] objArr3 = new Object[2];
                                                    objArr3[c11] = str;
                                                    objArr3[1] = str8;
                                                    ALog.f(TAG, "use cname addonHeaders.", str9, objArr3);
                                                }
                                                for (Map.Entry entry2 : map3.entrySet()) {
                                                    spdyRequest2.addHeader((String) entry2.getKey(), (String) entry2.getValue());
                                                    String str10 = cVar.f14523l;
                                                    Object key2 = entry2.getKey();
                                                    Object value2 = entry2.getValue();
                                                    Object[] objArr4 = new Object[2];
                                                    objArr4[c11] = key2;
                                                    objArr4[1] = value2;
                                                    ALog.f(TAG, "use cname addonHeaders.", str10, objArr4);
                                                }
                                            } else {
                                                String str11 = cVar.f14523l;
                                                u3.i iVar = cVar.f14513b;
                                                String cdnType = this.mConnStrategy.getCdnType();
                                                Object[] objArr5 = new Object[8];
                                                objArr5[c11] = "url";
                                                objArr5[1] = iVar;
                                                objArr5[2] = "host";
                                                objArr5[3] = unionHostAndPath;
                                                objArr5[c12] = "cname";
                                                objArr5[5] = strB;
                                                objArr5[c10] = "cdnType";
                                                objArr5[7] = cdnType;
                                                ALog.f(TAG, "use cname and cdn, no addonHeaders.", str11, objArr5);
                                            }
                                        }
                                    }
                                    SpdyDataProvider spdyDataProvider = new SpdyDataProvider(cVar.a());
                                    cVar.f14529r.sendStart = System.currentTimeMillis();
                                    cVar.f14529r.isSpdySessionReused = this.isCreated ? 1 : 0;
                                    RequestStatistic requestStatistic2 = cVar.f14529r;
                                    requestStatistic2.isKL = this.mSessionStat.isKL;
                                    if (this.isCreated) {
                                        requestStatistic2.isSessionReused = 1;
                                    }
                                    g3.a.f13434b.a(cVar.f14529r.span, "netReqSendStart", "type=TnetSpdySession");
                                    RequestStatistic requestStatistic3 = cVar.f14529r;
                                    requestStatistic3.processTime = requestStatistic3.sendStart - cVar.f14529r.start;
                                    int iSubmitRequest = this.mSession.submitRequest(spdyRequest2, spdyDataProvider, this, new f(cVar, jVar));
                                    String str12 = cVar.f14523l;
                                    Integer numValueOf = Integer.valueOf(iSubmitRequest);
                                    Object[] objArr6 = new Object[2];
                                    objArr6[c11] = "streamId";
                                    objArr6[1] = numValueOf;
                                    ALog.c(TAG, CodeInputView.EMPTY_TEXT, str12, objArr6);
                                    l3.d dVar3 = new l3.d(this.mSession, iSubmitRequest, cVar.f14523l);
                                    try {
                                        SessionStatistic sessionStatistic2 = this.mSessionStat;
                                        sessionStatistic2.requestCount++;
                                        sessionStatistic2.stdRCount++;
                                        this.mLastPingTime = System.currentTimeMillis();
                                        h3.d dVar4 = this.heartbeat;
                                        if (dVar4 != null) {
                                            dVar4.reSchedule();
                                        }
                                        return dVar3;
                                    } catch (Exception e10) {
                                        e = e10;
                                        dVar2 = dVar3;
                                        ALog.d(TAG, "send request error.", this.mSeq, e, new Object[0]);
                                        jVar.onFinish(-101, u3.g.a(-101), requestStatistic);
                                        return dVar2;
                                    } catch (SpdyErrorException e11) {
                                        e = e11;
                                        dVar2 = dVar3;
                                        if (e.SpdyErrorGetCode() == -1104 || e.SpdyErrorGetCode() == -1103) {
                                            ALog.e(TAG, "Send request on closed session!!!", this.mSeq, new Object[0]);
                                            notifyStatus(6, new e3.b());
                                        }
                                        cVar.f14529r.netErrorCode = e.SpdyErrorGetCode() != 0 ? e.SpdyErrorGetCode() : -300;
                                        jVar.onFinish(-300, q.b(u3.g.a(-300), ":", String.valueOf(e.SpdyErrorGetCode())), requestStatistic);
                                        return dVar2;
                                    }
                                }
                            } catch (SpdyErrorException e12) {
                                e = e12;
                            }
                        }
                        ALog.e(TAG, "send request status invalid.", this.mSeq, "spdySession", this.mSession, AHEScrollableLayout.MSG_PROPERTY_status, Integer.valueOf(this.mStatus));
                        cVar.f14529r.netErrorCode = -301;
                        jVar.onFinish(-301, u3.g.a(-301), cVar.f14529r);
                    } catch (Exception e13) {
                        e = e13;
                    }
                } catch (Exception e14) {
                    e = e14;
                }
            } catch (SpdyErrorException e15) {
                e = e15;
            }
        } else if (jVar != null) {
            jVar.onFinish(-102, u3.g.a(-102), requestStatistic);
        }
        return dVar2;
    }

    public void reuseSessionInfo(TnetSpdySession tnetSpdySession) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1279272646")) {
            iSurgeon.surgeon$dispatch("-1279272646", new Object[]{this, tnetSpdySession});
            return;
        }
        if (tnetSpdySession != null) {
            this.dataFrameCb = tnetSpdySession.dataFrameCb;
            this.auth = tnetSpdySession.auth;
            this.autoReCreate = false;
            this.heartbeat = null;
            this.isAccs = tnetSpdySession.isAccs;
        }
    }

    @Override // anet.channel.k
    public void sendCustomFrame(int i10, byte[] bArr, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-460842191")) {
            iSurgeon.surgeon$dispatch("-460842191", new Object[]{this, Integer.valueOf(i10), bArr, Integer.valueOf(i11)});
        } else {
            sendCustomFrame(i10, bArr, i11, 1, 4);
        }
    }

    public void setReuseSpdySession(SpdySession spdySession) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-496429225")) {
            iSurgeon.surgeon$dispatch("-496429225", new Object[]{this, spdySession});
        } else {
            this.mReuseSpdySession = spdySession;
        }
    }

    public void setTnetPublicKey(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-351410928")) {
            iSurgeon.surgeon$dispatch("-351410928", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.tnetPublicKey = i10;
        }
    }

    public void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1408154849")) {
            iSurgeon.surgeon$dispatch("1408154849", new Object[]{this, spdySession, obj, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        ALog.e(TAG, "spdyCustomControlFrameFailCallback", this.mSeq, "dataId", Integer.valueOf(i10));
        onDataFrameException(i10, i11, true, "tnet error");
        CustomFrameStat customFrameStat = new CustomFrameStat();
        customFrameStat.host = this.mRealHost;
        customFrameStat.isAccs = this.isAccs;
        customFrameStat.errCode = i11;
        customFrameStat.ret = 0;
        y2.a.f17057a.commitStat(customFrameStat);
    }

    public void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i10, int i11, int i12, int i13, byte[] bArr) {
        int i14;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "159299520")) {
            iSurgeon.surgeon$dispatch("159299520", new Object[]{this, spdySession, obj, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), bArr});
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = new HashMap();
        map.put("frameRecvTime", Long.valueOf(jElapsedRealtime));
        ALog.e(TAG, "[spdyCustomControlFrameRecvCallback]", this.mSeq, "dataId", Integer.valueOf(i10), "type", Integer.valueOf(i11), "len", Integer.valueOf(i13), "frameCb", this.dataFrameCb);
        if (i13 < 512) {
            String string = CodeInputView.EMPTY_TEXT;
            for (byte b10 : bArr) {
                StringBuilder sbA = m0.b.a(string);
                sbA.append(Integer.toHexString(b10 & 255));
                sbA.append(" ");
                string = sbA.toString();
            }
            ALog.e(TAG, null, this.mSeq, "str", string);
        }
        anet.channel.d dVar = this.dataFrameCb;
        if (dVar != null) {
            i14 = i11;
            dVar.a(this, bArr, i10, i14, i13, map);
        } else {
            i14 = i11;
            ALog.e(TAG, "AccsFrameCb is null", this.mSeq, new Object[0]);
            y2.a.f17057a.commitStat(new ExceptionStatistic(-105, null, "rt"));
        }
        SessionStatistic sessionStatistic = this.mSessionStat;
        sessionStatistic.inceptCount++;
        if (i14 == 201) {
            sessionStatistic.reliableChannelCount++;
        } else if (i14 == 202) {
            sessionStatistic.unreliableChannelCount++;
        }
        h3.d dVar2 = this.heartbeat;
        if (dVar2 != null) {
            dVar2.reSchedule();
        }
    }

    public void spdyPingRecvCallback(SpdySession spdySession, long j10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1049286348")) {
            iSurgeon.surgeon$dispatch("-1049286348", new Object[]{this, spdySession, Long.valueOf(j10), obj});
            return;
        }
        ALog.f(TAG, "ping receive", this.mSeq, "Host", this.mHost, "id", Long.valueOf(j10));
        if (j10 < 0) {
            return;
        }
        this.mHasUnrevPing = false;
        this.requestErrorCount = 0;
        h3.d dVar = this.heartbeat;
        if (dVar != null) {
            dVar.reSchedule();
        }
        handleCallbacks(128, null);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0162 A[Catch: Exception -> 0x017c, TRY_LEAVE, TryCatch #0 {Exception -> 0x017c, blocks: (B:25:0x009b, B:28:0x00a5, B:41:0x0157, B:37:0x0130, B:43:0x0162, B:38:0x0139, B:30:0x00c7, B:32:0x00cb, B:35:0x00d5), top: B:61:0x009b, inners: #1, #2 }] */
    public void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1116830026")) {
            iSurgeon.surgeon$dispatch("1116830026", new Object[]{this, spdySession, obj, superviseConnectInfo, Integer.valueOf(i10)});
            return;
        }
        ALog.e(TAG, "spdySessionCloseCallback", this.mSeq, " errorCode:", Integer.valueOf(i10));
        if (this.mSessionStat.closeReason == null) {
            updateCloseReason("error_close_" + i10);
        }
        h3.d dVar = this.heartbeat;
        if (dVar != null) {
            dVar.stop();
            this.heartbeat = null;
        }
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e10) {
                ALog.d(TAG, "session clean up failed!", null, e10, new Object[0]);
            }
        }
        if (i10 == -3516 || i10 == -5004) {
            anet.channel.strategy.b bVar = new anet.channel.strategy.b();
            bVar.f4029a = false;
            n.a().n(this.mRealHost, this.mConnStrategy, bVar);
        }
        notifyStatus(6, new e3.b());
        if (superviseConnectInfo != null) {
            SessionStatistic sessionStatistic = this.mSessionStat;
            sessionStatistic.requestCount = superviseConnectInfo.reused_counter;
            sessionStatistic.liveTime = superviseConnectInfo.keepalive_period_second;
            try {
                if (this.mConnType.b()) {
                    SessionStatistic sessionStatistic2 = this.mSessionStat;
                    sessionStatistic2.xqc0RttStatus = superviseConnectInfo.xqc0RttStatus;
                    sessionStatistic2.firstStreamDataLatency = superviseConnectInfo.firstStreamDataLatency;
                    sessionStatistic2.retransmissionRate = superviseConnectInfo.retransmissionRate;
                    sessionStatistic2.lossRate = superviseConnectInfo.lossRate;
                    sessionStatistic2.tlpCount = superviseConnectInfo.tlpCount;
                    sessionStatistic2.rtoCount = superviseConnectInfo.rtoCount;
                    sessionStatistic2.srtt = superviseConnectInfo.srtt;
                    if (this.isTunnel) {
                        try {
                            if (this.tunnelInfo == null) {
                                this.tunnelInfo = new JSONObject();
                            }
                            this.tunnelInfo.put(TUNNEL_0RTT_STATUS, superviseConnectInfo.tunnel0RTTStatus);
                            this.tunnelInfo.put(TUNNEL_ERROR_CODE, superviseConnectInfo.tunnelErrorCode);
                            this.tunnelInfo.put(TUNNEL_DEGRADED, superviseConnectInfo.tunnelDegraded);
                            this.tunnelInfo.put(TUNNEL_RETRY_TIMES, superviseConnectInfo.tunnelRetryTimes);
                            this.tunnelInfo.put(TUNNEL_SRTT, superviseConnectInfo.tunnelSrtt);
                            this.tunnelInfo.put(TUNNEL_RETRANSMISSION_RATE, superviseConnectInfo.tunnelRetransmissionRate);
                            this.tunnelInfo.put(TUNNEL_LOSS_RATE, superviseConnectInfo.tunnelLossRate);
                            String string = this.tunnelInfo.toString();
                            ALog.e(TAG, "[spdySessionCloseCallback]", this.mSeq, "tunnelInfo", string);
                            this.mSessionStat.tunnelInfo = string;
                        } catch (Exception e11) {
                            ALog.d(TAG, "[Tunnel Info Error]", this.mSeq, e11, new Object[0]);
                        }
                    }
                    try {
                        SessionStatistic sessionStatistic3 = this.mSessionStat;
                        sessionStatistic3.isMPQuic = this.isMPQuic;
                        sessionStatistic3.mpquicStatus = superviseConnectInfo.mpquicStatus;
                        sessionStatistic3.mpquicSendWeight = superviseConnectInfo.defaultPathSendWeight;
                        sessionStatistic3.mpquicRecvWeight = superviseConnectInfo.defaultPathRecvWeight;
                        sessionStatistic3.multiNetworkStatus = superviseConnectInfo.multiNetStatus;
                        sessionStatistic3.mpquicOpened = anet.channel.b.K0() ? 1 : 0;
                    } catch (Exception e12) {
                        ALog.d(TAG, "[MPQUIC stat error]", this.mSeq, e12, new Object[0]);
                    }
                    if (spdySession != null) {
                        ALog.e(TAG, "[spdySessionCloseCallback]", this.mSeq, "host", this.mRealHost, "connectInfo", spdySession.getConnectInfoOnDisConnected());
                    }
                } else if (spdySession != null) {
                    ALog.e(TAG, "[spdySessionCloseCallback]", this.mSeq, "host", this.mRealHost, "connectInfo", spdySession.getConnectInfoOnDisConnected());
                }
            } catch (Exception unused) {
            }
        }
        SessionStatistic sessionStatistic4 = this.mSessionStat;
        if (sessionStatistic4.errorCode == 0) {
            sessionStatistic4.errorCode = i10;
        }
        sessionStatistic4.lastPingInterval = (int) (System.currentTimeMillis() - this.mLastPingTime);
        if ("bg".equals(this.mSessionStat.isBg) && !anet.channel.g.m()) {
            this.mSessionStat.isBg = "fg";
        }
        y2.a.f17057a.commitStat(this.mSessionStat);
        if (s3.b.d(this.mSessionStat.ip)) {
            y2.a.f17057a.commitStat(new SessionMonitor(this.mSessionStat));
        }
        y2.a.f17057a.a(this.mSessionStat.getAlarmObject());
        if (anet.channel.b.f1(this.mRealHost)) {
            z2.b.a().getClass();
        }
    }

    public void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "782203297")) {
            iSurgeon.surgeon$dispatch("782203297", new Object[]{this, spdySession, superviseConnectInfo});
            return;
        }
        SessionStatistic sessionStatistic = this.mSessionStat;
        sessionStatistic.connectionTime = superviseConnectInfo.connectTime;
        sessionStatistic.sslTime = superviseConnectInfo.handshakeTime;
        sessionStatistic.sslCalTime = superviseConnectInfo.doHandshakeTime;
        boolean z10 = NetworkStatusHelper.f3968a;
        sessionStatistic.netType = anet.channel.status.b.f3975d;
        this.mSessionStat.isVpn = anet.channel.status.b.f3981j ? 1 : 0;
        this.mConnectedTime = System.currentTimeMillis();
        if (this.mConnType.b()) {
            SessionStatistic sessionStatistic2 = this.mSessionStat;
            sessionStatistic2.scid = superviseConnectInfo.scid;
            sessionStatistic2.dcid = superviseConnectInfo.dcid;
            sessionStatistic2.congControlKind = superviseConnectInfo.congControlKind;
            this.isQuicTry0RTT = spdySession.isQuicTry0RTT();
            if (this.isTunnel) {
                try {
                    StrategyInfo currStrategyInfo = superviseConnectInfo.getCurrStrategyInfo();
                    if (this.tunnelInfo == null) {
                        this.tunnelInfo = new JSONObject();
                    }
                    if (currStrategyInfo != null) {
                        this.tunnelInfo.put(TUNNEL_IP, currStrategyInfo.getTunnelStrategyHost());
                        this.tunnelInfo.put(TUNNEL_PORT, currStrategyInfo.getTunnelStrategyPort());
                    }
                    this.tunnelInfo.put(TUNNEL_CONNECT_TIME, superviseConnectInfo.tunnelConnectTime);
                    this.tunnelInfo.put("cid", superviseConnectInfo.tunnelScid + "|" + superviseConnectInfo.tunnelDcid);
                    this.tunnelInfo.put(TUNNEL_TYPE, superviseConnectInfo.tunnelType);
                } catch (Exception e10) {
                    ALog.d(TAG, "[Tunnel Info Error]", this.mSeq, e10, new Object[0]);
                }
            }
            ALog.e(TAG, "[HTTP3 spdySessionConnectCB]", this.mSeq, "connectInfo", spdySession.getConnectInfoOnConnected());
        }
        notifyStatus(0, new e3.b());
        auth();
        ALog.e(TAG, "spdySessionConnectCB connect", this.mSeq, TUNNEL_CONNECT_TIME, Integer.valueOf(superviseConnectInfo.connectTime), "sslTime", Integer.valueOf(superviseConnectInfo.handshakeTime));
        if (anet.channel.b.f1(this.mRealHost)) {
            z2.b.a().getClass();
        }
    }

    public void spdySessionFailedError(SpdySession spdySession, int i10, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1818110485")) {
            iSurgeon.surgeon$dispatch("-1818110485", new Object[]{this, spdySession, Integer.valueOf(i10), obj});
            return;
        }
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e10) {
                ALog.d(TAG, "[spdySessionFailedError]session clean up failed!", null, e10, new Object[0]);
            }
        }
        notifyStatus(2, new e3.b(i10, "tnet connect fail"));
        ALog.e(TAG, null, this.mSeq, " errorId:", Integer.valueOf(i10));
        SessionStatistic sessionStatistic = this.mSessionStat;
        sessionStatistic.errorCode = i10;
        sessionStatistic.ret = 0;
        if (!sessionStatistic.isReported) {
            sessionStatistic.ret = 2;
        }
        boolean z10 = NetworkStatusHelper.f3968a;
        sessionStatistic.netType = anet.channel.status.b.f3975d;
        this.mSessionStat.isVpn = anet.channel.status.b.f3981j ? 1 : 0;
        if ("bg".equals(this.mSessionStat.isBg) && !anet.channel.g.m()) {
            this.mSessionStat.isBg = "fg";
        }
        y2.a.f17057a.commitStat(this.mSessionStat);
        if (s3.b.d(this.mSessionStat.ip)) {
            y2.a.f17057a.commitStat(new SessionMonitor(this.mSessionStat));
        }
        y2.a.f17057a.a(this.mSessionStat.getAlarmObject());
    }

    public void spdySessionOnWritable(SpdySession spdySession, Object obj, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1179458945")) {
            iSurgeon.surgeon$dispatch("1179458945", new Object[]{this, spdySession, obj, Integer.valueOf(i10)});
        } else if (this.eagainStatus.compareAndSet(true, false)) {
            ALog.e(TAG, "[spdySessionOnWritable] session writable", this.mSeq, "size", Integer.valueOf(i10));
            flushWaitingFrameData();
        }
    }

    @Override // anet.channel.k
    public void close(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "27562718")) {
            iSurgeon.surgeon$dispatch("27562718", new Object[]{this, str});
            return;
        }
        updateCloseReason(str);
        ALog.e(TAG, "force close! closeReason=" + str, this.mSeq, "session", this);
        notifyStatus(7, null);
        try {
            h3.d dVar = this.heartbeat;
            if (dVar != null) {
                dVar.stop();
                this.heartbeat = null;
            }
            SpdySession spdySession = this.mSession;
            if (spdySession != null) {
                spdySession.closeSession();
            }
        } catch (Exception unused) {
        }
    }

    @Override // anet.channel.k
    public void ping(boolean z10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-205207045")) {
            iSurgeon.surgeon$dispatch("-205207045", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10)});
            return;
        }
        ALog.f(TAG, "ping", this.mSeq, "host", this.mHost, "thread", Thread.currentThread().getName());
        if (z10) {
            try {
                if (this.mSession == null) {
                    ALog.e(TAG, this.mHost + " session null", this.mSeq, new Object[0]);
                    close("session null");
                    return;
                }
                if (this.mStatus != 0 && this.mStatus != 4) {
                    return;
                }
                handleCallbacks(64, null);
                if (this.mHasUnrevPing) {
                    return;
                }
                this.mHasUnrevPing = true;
                this.mSessionStat.ppkgCount++;
                this.mSession.submitPing();
                ALog.c(TAG, this.mHost + " submit ping ms:" + (System.currentTimeMillis() - this.mLastPingTime) + " force:" + z10, this.mSeq, new Object[0]);
                setPingTimeout(i10);
                this.mLastPingTime = System.currentTimeMillis();
                h3.d dVar = this.heartbeat;
                if (dVar != null) {
                    dVar.reSchedule();
                }
            } catch (SpdyErrorException e10) {
                if (e10.SpdyErrorGetCode() == -1104 || e10.SpdyErrorGetCode() == -1103) {
                    ALog.e(TAG, "Send request on closed session!!!", this.mSeq, new Object[0]);
                    notifyStatus(6, new e3.b());
                }
                ALog.d(TAG, "ping", this.mSeq, e10, new Object[0]);
            } catch (Exception e11) {
                ALog.d(TAG, "ping", this.mSeq, e11, new Object[0]);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0232 A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #9 {all -> 0x00a9, blocks: (B:11:0x0092, B:13:0x0096, B:22:0x00b5, B:24:0x00d5, B:27:0x00db, B:29:0x00e0, B:30:0x00eb, B:32:0x00f3, B:35:0x00f8, B:37:0x00fb, B:38:0x00fe, B:46:0x0112, B:53:0x0125, B:73:0x0153, B:87:0x01a3, B:89:0x01be, B:91:0x01dc, B:93:0x01e2, B:97:0x0214, B:101:0x0232, B:50:0x011d, B:39:0x0101, B:40:0x0104, B:41:0x0107, B:42:0x010a, B:43:0x010d, B:45:0x0110, B:65:0x0141, B:71:0x014f, B:68:0x0147, B:84:0x0177), top: B:111:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01dc A[Catch: all -> 0x00a9, TryCatch #9 {all -> 0x00a9, blocks: (B:11:0x0092, B:13:0x0096, B:22:0x00b5, B:24:0x00d5, B:27:0x00db, B:29:0x00e0, B:30:0x00eb, B:32:0x00f3, B:35:0x00f8, B:37:0x00fb, B:38:0x00fe, B:46:0x0112, B:53:0x0125, B:73:0x0153, B:87:0x01a3, B:89:0x01be, B:91:0x01dc, B:93:0x01e2, B:97:0x0214, B:101:0x0232, B:50:0x011d, B:39:0x0101, B:40:0x0104, B:41:0x0107, B:42:0x010a, B:43:0x010d, B:45:0x0110, B:65:0x0141, B:71:0x014f, B:68:0x0147, B:84:0x0177), top: B:111:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x022e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    @Override // anet.channel.k
    public void sendCustomFrame(int i10, byte[] bArr, int i11, @DataChannel$Definition int i12, @DataQoS$Definition int i13) {
        ?? r11;
        String str;
        int iSpdyErrorGetCode;
        Object obj;
        SpdySession.QosLevel qosLevel;
        Object obj2;
        Object obj3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-486771887")) {
            iSurgeon.surgeon$dispatch("-486771887", new Object[]{this, Integer.valueOf(i10), bArr, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        if (this.eagainStatus.get()) {
            ALog.e(TAG, "[sendCustomFrame]add waiting frame data.", this.mSeq, "frameDataId", Integer.valueOf(i10));
            addWaitingFrameData(new g(i10, bArr, i11, i12, i13));
            return;
        }
        int i14 = i10;
        CustomFrameStat customFrameStat = new CustomFrameStat();
        customFrameStat.host = this.mRealHost;
        customFrameStat.isAccs = this.isAccs;
        customFrameStat.connType = this.mConnType.f3832c;
        try {
            try {
                if (this.dataFrameCb == null) {
                    ALog.e(TAG, "sendCustomFrame error dataFrameCb is null", this.mSeq, new Object[0]);
                    customFrameStat.errCode = -1;
                    return;
                }
                str = this.mSeq;
                ALog.e(TAG, "sendCustomFrame", str, "dataId", Integer.valueOf(i14), "type", Integer.valueOf(i11));
                ?? r12 = this.mStatus;
                try {
                    if (r12 == 4 && this.mSession != null) {
                        if (bArr == null || bArr.length <= 16384) {
                            try {
                                if (this.mConnType.b()) {
                                    try {
                                        SpdyProtocol.DataChannel dataChannel = SpdyProtocol.DataChannel.ReliableChannel;
                                        if (i12 == 2) {
                                            dataChannel = SpdyProtocol.DataChannel.UnreliableChannel;
                                        }
                                        SpdyProtocol.DataChannel dataChannel2 = dataChannel;
                                        switch (i13) {
                                            case 1:
                                                qosLevel = SpdySession.QosLevel.HIGHEST;
                                                break;
                                            case 2:
                                                qosLevel = SpdySession.QosLevel.HIGH;
                                                break;
                                            case 3:
                                                qosLevel = SpdySession.QosLevel.MEDIUM;
                                                break;
                                            case 4:
                                                qosLevel = SpdySession.QosLevel.NORMAL;
                                                break;
                                            case 5:
                                                qosLevel = SpdySession.QosLevel.LOW;
                                                break;
                                            case 6:
                                                qosLevel = SpdySession.QosLevel.LOWEST;
                                                break;
                                            default:
                                                qosLevel = SpdySession.QosLevel.DEFAULT_LEVEL;
                                                break;
                                        }
                                        customFrameStat.dataQoS = i13;
                                        customFrameStat.dataChannel = i12;
                                        SpdySession spdySession = this.mSession;
                                        int length = bArr == null ? 0 : bArr.length;
                                        str = TAG;
                                        int i15 = length;
                                        obj = "SpdyErrorException: ";
                                        try {
                                            spdySession.sendCustomControlFrame(dataChannel2, qosLevel, i14, i11, 0, i15, bArr);
                                            i14 = i10;
                                            obj3 = obj;
                                        } catch (SpdyErrorException e10) {
                                            e = e10;
                                            obj2 = obj;
                                            i14 = i10;
                                            r11 = obj2;
                                            iSpdyErrorGetCode = e.SpdyErrorGetCode();
                                            ALog.e(str, "sendCustomFrame error", this.mSeq, "error", Integer.valueOf(iSpdyErrorGetCode));
                                            customFrameStat.errCode = iSpdyErrorGetCode;
                                            if (iSpdyErrorGetCode != -3848) {
                                            }
                                            onDataFrameException(i14, -300, true, ((String) r11) + e.toString());
                                            if (iSpdyErrorGetCode != -1104) {
                                                notifyStatus(6, new e3.b());
                                            } else {
                                                notifyStatus(6, new e3.b());
                                            }
                                            return;
                                        }
                                    } catch (Exception e11) {
                                        e = e11;
                                        str = TAG;
                                        i14 = i10;
                                        ALog.d(str, "sendCustomFrame error", this.mSeq, e, new Object[0]);
                                        customFrameStat.errCode = -4;
                                        onDataFrameException(i14, -101, true, e.toString());
                                        return;
                                    } catch (SpdyErrorException e12) {
                                        e = e12;
                                        obj = "SpdyErrorException: ";
                                        str = TAG;
                                    }
                                } else {
                                    Object obj4 = "SpdyErrorException: ";
                                    str = TAG;
                                    try {
                                        try {
                                            this.mSession.sendCustomControlFrame(i10, i11, 0, bArr == null ? 0 : bArr.length, bArr);
                                            i14 = i10;
                                            obj3 = obj4;
                                        } catch (Exception e13) {
                                            e = e13;
                                            i14 = i10;
                                            ALog.d(str, "sendCustomFrame error", this.mSeq, e, new Object[0]);
                                            customFrameStat.errCode = -4;
                                            onDataFrameException(i14, -101, true, e.toString());
                                            return;
                                        } catch (SpdyErrorException e14) {
                                            e = e14;
                                            i14 = i10;
                                            r11 = obj4;
                                            iSpdyErrorGetCode = e.SpdyErrorGetCode();
                                            ALog.e(str, "sendCustomFrame error", this.mSeq, "error", Integer.valueOf(iSpdyErrorGetCode));
                                            customFrameStat.errCode = iSpdyErrorGetCode;
                                            if (iSpdyErrorGetCode != -3848) {
                                            }
                                            onDataFrameException(i14, -300, true, ((String) r11) + e.toString());
                                            if (iSpdyErrorGetCode != -1104) {
                                                notifyStatus(6, new e3.b());
                                            } else {
                                                notifyStatus(6, new e3.b());
                                            }
                                            return;
                                        }
                                    } catch (SpdyErrorException e15) {
                                        e = e15;
                                        obj2 = obj4;
                                        i14 = i10;
                                        r11 = obj2;
                                        iSpdyErrorGetCode = e.SpdyErrorGetCode();
                                        ALog.e(str, "sendCustomFrame error", this.mSeq, "error", Integer.valueOf(iSpdyErrorGetCode));
                                        customFrameStat.errCode = iSpdyErrorGetCode;
                                        if (iSpdyErrorGetCode != -3848 && anet.channel.b.a0()) {
                                            this.eagainStatus.set(true);
                                            ALog.e(str, "[sendCustomFrame]eagain, add waiting list.", this.mSeq, "dataId", Integer.valueOf(i14));
                                            addWaitingFrameData(new g(i14, bArr, i11, i12, i13));
                                            return;
                                        }
                                        onDataFrameException(i14, -300, true, ((String) r11) + e.toString());
                                        if (iSpdyErrorGetCode != -1104 || iSpdyErrorGetCode == -1103) {
                                            notifyStatus(6, new e3.b());
                                        }
                                        return;
                                    }
                                }
                                SessionStatistic sessionStatistic = this.mSessionStat;
                                sessionStatistic.requestCount++;
                                sessionStatistic.cfRCount++;
                                this.mLastPingTime = System.currentTimeMillis();
                                customFrameStat.ret = 1;
                                r12 = obj3;
                            } catch (Exception e16) {
                                e = e16;
                            }
                        } else {
                            customFrameStat.errCode = -2;
                            onDataFrameException(i14, -303, false, null);
                        }
                    }
                    r12 = "SpdyErrorException: ";
                    str = TAG;
                    ALog.e(str, "sendCustomFrame", this.mSeq, "sendCustomFrame con invalid mStatus:" + this.mStatus);
                    customFrameStat.errCode = -3;
                    onDataFrameException(i14, -301, true, "session invalid");
                } catch (Exception e17) {
                    e = e17;
                } catch (SpdyErrorException e18) {
                    e = e18;
                    r11 = r12;
                }
            } finally {
                y2.a.f17057a.commitStat(customFrameStat);
            }
        } catch (Exception e19) {
            e = e19;
            str = TAG;
        } catch (SpdyErrorException e20) {
            e = e20;
            r11 = "SpdyErrorException: ";
            str = TAG;
        }
    }
}
