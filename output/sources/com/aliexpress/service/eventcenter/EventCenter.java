package com.aliexpress.service.eventcenter;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.eventcenter.lbm.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class EventCenter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EventCenter f39209b = new EventCenter();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TYPE f39210a = TYPE.TYPE_LBM;

    public enum TYPE {
        TYPE_EVENT_BUS,
        TYPE_LBM
    }

    public static EventCenter b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1166124988") ? (EventCenter) iSurgeon.surgeon$dispatch("1166124988", new Object[0]) : f39209b;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54951532")) {
            iSurgeon.surgeon$dispatch("-54951532", new Object[]{this});
        }
    }

    public final void c(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "103613084")) {
            iSurgeon.surgeon$dispatch("103613084", new Object[]{this, application});
        } else if (TYPE.TYPE_LBM == this.f39210a) {
            c.d().f(application);
        }
    }

    public final void d(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-820255606")) {
            iSurgeon.surgeon$dispatch("-820255606", new Object[]{this, eventBean});
        } else if (TYPE.TYPE_LBM == this.f39210a) {
            c.d().g(eventBean);
        }
    }

    public final void e(a aVar, EventType... eventTypeArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1867922274")) {
            iSurgeon.surgeon$dispatch("1867922274", new Object[]{this, aVar, eventTypeArr});
        } else if (TYPE.TYPE_LBM == this.f39210a) {
            c.d().h(aVar, eventTypeArr);
        }
    }

    public final void f(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-301280944")) {
            iSurgeon.surgeon$dispatch("-301280944", new Object[]{this, aVar});
        } else if (TYPE.TYPE_LBM == this.f39210a) {
            c.d().i(aVar);
        }
    }
}
