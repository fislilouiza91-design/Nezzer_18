package com.lazada.msg.ui.util;

import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.mtop.time.GetTimeStampData;
import com.lazada.msg.ui.mtop.time.GetTimeStampRequest;
import com.lazada.msg.ui.mtop.time.GetTimeStampResponse;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.IRemoteListener;
import com.taobao.tao.remotebusiness.RemoteBusiness;
import java.util.Date;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class LazadaTimeStampManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static LazadaTimeStampManager f48180e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f48181a = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f48182b = new Date().getTime();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f48183c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f48184d = false;

    public LazadaTimeStampManager() {
        d();
    }

    public static void a(LazadaTimeStampManager lazadaTimeStampManager, long j12) {
        lazadaTimeStampManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2000156564")) {
            iSurgeon.surgeon$dispatch("2000156564", new Object[]{lazadaTimeStampManager, Long.valueOf(j12)});
            return;
        }
        lazadaTimeStampManager.f48181a = SystemClock.elapsedRealtime();
        lazadaTimeStampManager.f48182b = j12;
        MessageLog.d("LazadaTimeStampManager", "update baseServerTimeStamp: ", Long.valueOf(j12), " | update baseTimeElapsed: ", Long.valueOf(lazadaTimeStampManager.f48181a));
    }

    public static LazadaTimeStampManager c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2127825775")) {
            return (LazadaTimeStampManager) iSurgeon.surgeon$dispatch("-2127825775", new Object[0]);
        }
        if (f48180e == null) {
            f48180e = new LazadaTimeStampManager();
        }
        return f48180e;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1655454366")) {
            return ((Long) iSurgeon.surgeon$dispatch("1655454366", new Object[]{this})).longValue();
        }
        long jElapsedRealtime = (SystemClock.elapsedRealtime() + this.f48182b) - this.f48181a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "115705626")) {
            iSurgeon2.surgeon$dispatch("115705626", new Object[]{this});
            return jElapsedRealtime;
        }
        if (SystemClock.elapsedRealtime() - this.f48181a <= 3600000 && this.f48183c) {
            return jElapsedRealtime;
        }
        d();
        return jElapsedRealtime;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1387414559")) {
            iSurgeon.surgeon$dispatch("1387414559", new Object[]{this});
        } else {
            if (this.f48184d) {
                return;
            }
            this.f48184d = true;
            RemoteBusiness remoteBusinessBuild = RemoteBusiness.build((sx1.a) new GetTimeStampRequest(), Env.getTTID());
            remoteBusinessBuild.registeListener((IRemoteListener) new IRemoteBaseListener() { // from class: com.lazada.msg.ui.util.LazadaTimeStampManager.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.tao.remotebusiness.IRemoteListener
                public void onError(int i12, MtopResponse mtopResponse, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-290319165")) {
                        iSurgeon2.surgeon$dispatch("-290319165", new Object[]{this, Integer.valueOf(i12), mtopResponse, obj});
                        return;
                    }
                    LazadaTimeStampManager.this.f48184d = false;
                    LazadaTimeStampManager.this.getClass();
                    MessageLog.e("LazadaTimeStampManager", "pull baseServerTimeStamp fail: ", mtopResponse == null ? null : mtopResponse.getRetMsg());
                }

                @Override // com.taobao.tao.remotebusiness.IRemoteListener
                public void onSuccess(int i12, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-514262572")) {
                        iSurgeon2.surgeon$dispatch("-514262572", new Object[]{this, Integer.valueOf(i12), mtopResponse, baseOutDo, obj});
                        return;
                    }
                    LazadaTimeStampManager.this.f48184d = false;
                    String t7 = ((GetTimeStampData) ((GetTimeStampResponse) baseOutDo).getData()).getT();
                    LazadaTimeStampManager.this.getClass();
                    MessageLog.d("LazadaTimeStampManager", "pull baseServerTimeStamp success: ", t7);
                    long j12 = Long.parseLong(t7);
                    LazadaTimeStampManager.this.f48183c = true;
                    LazadaTimeStampManager.a(LazadaTimeStampManager.this, j12);
                }

                @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
                public void onSystemError(int i12, MtopResponse mtopResponse, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1640185812")) {
                        iSurgeon2.surgeon$dispatch("1640185812", new Object[]{this, Integer.valueOf(i12), mtopResponse, obj});
                        return;
                    }
                    LazadaTimeStampManager.this.f48184d = false;
                    LazadaTimeStampManager.this.getClass();
                    MessageLog.e("LazadaTimeStampManager", "pull baseServerTimeStamp system fail: ", mtopResponse == null ? null : mtopResponse.getRetMsg());
                }
            });
            remoteBusinessBuild.startRequest(GetTimeStampResponse.class);
        }
    }
}
