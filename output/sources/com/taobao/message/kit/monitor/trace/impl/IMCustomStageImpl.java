package com.taobao.message.kit.monitor.trace.impl;

import android.taobao.windvane.webview.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.monitor.trace.TracerConsts;
import com.taobao.message.kit.monitor.trace.interf.IMStage;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class IMCustomStageImpl implements IMStage {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int TYPE_CUSTOM = 1;
    public static final int TYPE_STANDARD = 0;
    long duration;
    String errorCode;
    long finishTime;
    String name;
    long startTime;
    private int type;

    public IMCustomStageImpl(String str, int i12) {
        this.name = str;
        this.type = i12;
    }

    private long checkTimeMicros(Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-539742945")) {
            return ((Long) iSurgeon.surgeon$dispatch("-539742945", new Object[]{this, l12})).longValue();
        }
        return (l12 == null || l12.longValue() <= 0) ? nowMicros() : l12.longValue();
    }

    private long nowMicros() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-230920353") ? ((Long) iSurgeon.surgeon$dispatch("-230920353", new Object[]{this})).longValue() : Tracer.nowMicros();
    }

    @Override // com.taobao.message.kit.monitor.trace.interf.IMStage
    public long duration() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1298159814") ? ((Long) iSurgeon.surgeon$dispatch("-1298159814", new Object[]{this})).longValue() : this.duration;
    }

    @Override // com.taobao.message.kit.monitor.trace.interf.IMStage
    public String errorCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1312704517") ? (String) iSurgeon.surgeon$dispatch("1312704517", new Object[]{this}) : this.errorCode;
    }

    @Override // com.taobao.message.kit.monitor.trace.interf.IMStage
    public void finish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1478833881")) {
            iSurgeon.surgeon$dispatch("-1478833881", new Object[]{this});
        } else {
            finish(Long.valueOf(nowMicros()));
        }
    }

    @Override // com.taobao.message.kit.monitor.trace.interf.IMStage
    public boolean isFinished() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2135779614")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2135779614", new Object[]{this})).booleanValue();
        }
        return this.finishTime > 0;
    }

    @Override // com.taobao.message.kit.monitor.trace.interf.IMStage
    public boolean isSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1786167323") ? ((Boolean) iSurgeon.surgeon$dispatch("1786167323", new Object[]{this})).booleanValue() : TracerConsts.SPAN_STATUS_SUC.equals(this.errorCode);
    }

    @Override // com.taobao.message.kit.monitor.trace.interf.IMStage
    public String name() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1832082671") ? (String) iSurgeon.surgeon$dispatch("-1832082671", new Object[]{this}) : this.name;
    }

    @Override // com.taobao.message.kit.monitor.trace.interf.IMStage
    public void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1798077426")) {
            iSurgeon.surgeon$dispatch("-1798077426", new Object[]{this});
        } else {
            start(Long.valueOf(Tracer.nowMicros()));
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1483199758")) {
            return (String) iSurgeon.surgeon$dispatch("-1483199758", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("IMCustomStageImpl{name='");
        sb2.append(this.name);
        sb2.append("', startTime=");
        sb2.append(this.startTime);
        sb2.append(", duration=");
        sb2.append(this.duration);
        sb2.append(", finishTime=");
        sb2.append(this.finishTime);
        sb2.append(", errorCode='");
        sb2.append(this.errorCode);
        sb2.append("', type=");
        return c.a(sb2, this.type, '}');
    }

    @Override // com.taobao.message.kit.monitor.trace.interf.IMStage
    public void finish(Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1614163098")) {
            iSurgeon.surgeon$dispatch("-1614163098", new Object[]{this, l12});
        } else {
            finish(l12, TracerConsts.SPAN_STATUS_SUC);
        }
    }

    @Override // com.taobao.message.kit.monitor.trace.interf.IMStage
    public void start(Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-782901171")) {
            iSurgeon.surgeon$dispatch("-782901171", new Object[]{this, l12});
        } else {
            this.startTime = checkTimeMicros(l12);
        }
    }

    @Override // com.taobao.message.kit.monitor.trace.interf.IMStage
    public void finish(Long l12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2101137488")) {
            iSurgeon.surgeon$dispatch("-2101137488", new Object[]{this, l12, str});
            return;
        }
        long jCheckTimeMicros = checkTimeMicros(l12);
        this.finishTime = jCheckTimeMicros;
        long j12 = this.startTime;
        this.duration = jCheckTimeMicros - j12 > 0 ? jCheckTimeMicros - j12 : 0L;
        this.errorCode = str;
    }
}
