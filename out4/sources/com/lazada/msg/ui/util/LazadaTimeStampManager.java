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
import com.taobao.tao.remotebusiness.RemoteBusiness;
import java.util.Date;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class LazadaTimeStampManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static LazadaTimeStampManager e;
    public long a = SystemClock.elapsedRealtime();
    public long b = new Date().getTime();
    public volatile boolean c = false;
    public volatile boolean d = false;

    public LazadaTimeStampManager() {
        d();
    }

    public static void a(LazadaTimeStampManager lazadaTimeStampManager, long j) {
        lazadaTimeStampManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2000156564")) {
            iSurgeon.surgeon$dispatch("2000156564", new Object[]{lazadaTimeStampManager, Long.valueOf(j)});
            return;
        }
        lazadaTimeStampManager.a = SystemClock.elapsedRealtime();
        lazadaTimeStampManager.b = j;
        MessageLog.d("LazadaTimeStampManager", new Object[]{"update baseServerTimeStamp: ", Long.valueOf(j), " | update baseTimeElapsed: ", Long.valueOf(lazadaTimeStampManager.a)});
    }

    public static LazadaTimeStampManager c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2127825775")) {
            return (LazadaTimeStampManager) iSurgeon.surgeon$dispatch("-2127825775", new Object[0]);
        }
        if (e == null) {
            e = new LazadaTimeStampManager();
        }
        return e;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1655454366")) {
            return ((Long) iSurgeon.surgeon$dispatch("1655454366", new Object[]{this})).longValue();
        }
        long jElapsedRealtime = (SystemClock.elapsedRealtime() + this.b) - this.a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "115705626")) {
            iSurgeon2.surgeon$dispatch("115705626", new Object[]{this});
            return jElapsedRealtime;
        }
        if (SystemClock.elapsedRealtime() - this.a <= 3600000 && this.c) {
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
            if (this.d) {
                return;
            }
            this.d = true;
            RemoteBusiness remoteBusinessBuild = RemoteBusiness.build(new GetTimeStampRequest(), Env.getTTID());
            remoteBusinessBuild.registeListener(new IRemoteBaseListener() { // from class: com.lazada.msg.ui.util.LazadaTimeStampManager.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onError(int i, MtopResponse mtopResponse, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-290319165")) {
                        iSurgeon2.surgeon$dispatch("-290319165", new Object[]{this, Integer.valueOf(i), mtopResponse, obj});
                        return;
                    }
                    LazadaTimeStampManager.this.d = false;
                    LazadaTimeStampManager.this.getClass();
                    MessageLog.e("LazadaTimeStampManager", new Object[]{"pull baseServerTimeStamp fail: ", mtopResponse == null ? null : mtopResponse.getRetMsg()});
                }

                public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-514262572")) {
                        iSurgeon2.surgeon$dispatch("-514262572", new Object[]{this, Integer.valueOf(i), mtopResponse, baseOutDo, obj});
                        return;
                    }
                    LazadaTimeStampManager.this.d = false;
                    String t = ((GetTimeStampData) ((GetTimeStampResponse) baseOutDo).getData()).getT();
                    LazadaTimeStampManager.this.getClass();
                    MessageLog.d("LazadaTimeStampManager", new Object[]{"pull baseServerTimeStamp success: ", t});
                    long j = Long.parseLong(t);
                    LazadaTimeStampManager.this.c = true;
                    LazadaTimeStampManager.a(LazadaTimeStampManager.this, j);
                }

                public void onSystemError(int i, MtopResponse mtopResponse, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1640185812")) {
                        iSurgeon2.surgeon$dispatch("1640185812", new Object[]{this, Integer.valueOf(i), mtopResponse, obj});
                        return;
                    }
                    LazadaTimeStampManager.this.d = false;
                    LazadaTimeStampManager.this.getClass();
                    MessageLog.e("LazadaTimeStampManager", new Object[]{"pull baseServerTimeStamp system fail: ", mtopResponse == null ? null : mtopResponse.getRetMsg()});
                }
            });
            remoteBusinessBuild.startRequest(GetTimeStampResponse.class);
        }
    }
}
