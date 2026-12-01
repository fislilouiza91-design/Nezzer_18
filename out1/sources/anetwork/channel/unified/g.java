package anetwork.channel.unified;

import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final anetwork.channel.entity.i f4419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a4.a f4420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile AtomicBoolean f4422d = new AtomicBoolean();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile d f4423e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile e f4424f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile h f4425g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile ScheduledFuture f4426h = null;

    public g(anetwork.channel.entity.i iVar, anetwork.channel.entity.g gVar) {
        this.f4419a = iVar;
        this.f4421c = iVar.f4342m;
        this.f4420b = gVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1076293445")) {
            iSurgeon.surgeon$dispatch("1076293445", new Object[]{this});
        } else if (this.f4424f != null) {
            this.f4424f.cancel();
            ALog.f("anet.RequestContext", "cancelMultiPathTask", this.f4421c, new Object[0]);
            this.f4424f = null;
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-772796380")) {
            iSurgeon.surgeon$dispatch("-772796380", new Object[]{this});
        } else if (this.f4423e != null) {
            this.f4423e.cancel();
            this.f4423e = null;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1056568300")) {
            iSurgeon.surgeon$dispatch("1056568300", new Object[]{this});
        } else if (this.f4425g != null) {
            this.f4425g.cancel();
            this.f4425g = null;
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "835870274")) {
            iSurgeon.surgeon$dispatch("835870274", new Object[]{this});
            return;
        }
        ScheduledFuture scheduledFuture = this.f4426h;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f4426h = null;
        }
    }
}
