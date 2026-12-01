package b10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import j00.c;
import j00.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends c implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "__loginRefresh__";

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1130694497") ? (String) iSurgeon.surgeon$dispatch("1130694497", new Object[]{this}) : this.c;
    }

    @Override // j00.c
    public final void f(@NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1136485781")) {
            iSurgeon.surgeon$dispatch("-1136485781", new Object[]{this, dVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2099310115")) {
            iSurgeon2.surgeon$dispatch("2099310115", new Object[]{this});
        } else {
            try {
                EventCenter.b().e(this, new EventType[]{EventType.build("AccountEvent", 100)});
            } catch (Exception unused) {
            }
        }
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624445420")) {
            iSurgeon.surgeon$dispatch("-624445420", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1424733564")) {
            iSurgeon2.surgeon$dispatch("1424733564", new Object[]{this});
        } else {
            try {
                EventCenter.b().f(this);
            } catch (Exception unused) {
            }
        }
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1204749734")) {
            iSurgeon.surgeon$dispatch("-1204749734", new Object[]{this, eventBean});
        } else if (eventBean != null && eventBean.getEventId() == 100) {
            k(null, "event_page_refresh");
        }
    }
}
