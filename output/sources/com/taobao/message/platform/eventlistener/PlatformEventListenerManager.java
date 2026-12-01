package com.taobao.message.platform.eventlistener;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.event.StickyEventChannelSupport;
import com.taobao.message.kit.util.MessageLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class PlatformEventListenerManager implements StickyEventChannelSupport {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "PlatformEventListenerManager";
    private List<EventListener> globalEventListenerList = new ArrayList();
    private List<Event> mStickyEvent = new ArrayList();

    private List<EventListener> getEventListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1076497202") ? (List) iSurgeon.surgeon$dispatch("-1076497202", new Object[]{this}) : this.globalEventListenerList;
    }

    @Override // com.taobao.message.common.inter.service.event.EventChannelSupport
    public void addEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2030932122")) {
            iSurgeon.surgeon$dispatch("2030932122", new Object[]{this, eventListener});
            return;
        }
        synchronized (this) {
            try {
                getEventListener().add(eventListener);
                Iterator it = new ArrayList(this.mStickyEvent).iterator();
                while (it.hasNext()) {
                    eventListener.onEvent((Event) it.next());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.taobao.message.common.inter.service.event.EventChannelSupport
    public void postEvent(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1632468275")) {
            iSurgeon.surgeon$dispatch("1632468275", new Object[]{this, event});
            return;
        }
        synchronized (this) {
            if (event.isSticky) {
                this.mStickyEvent.add(event);
            }
            try {
                for (EventListener eventListener : getEventListener()) {
                    if (eventListener != null) {
                        try {
                            eventListener.onEvent(event);
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            MessageLog.e(TAG, e12, "postEvent on ", eventListener.getClass().getSimpleName(), " error");
                        }
                    }
                }
            } catch (Exception e13) {
                e13.printStackTrace();
                MessageLog.e(TAG, e13, "postEvent error");
            }
        }
    }

    @Override // com.taobao.message.common.inter.service.event.EventChannelSupport
    public void removeEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-479738033")) {
            iSurgeon.surgeon$dispatch("-479738033", new Object[]{this, eventListener});
        } else {
            synchronized (this) {
                getEventListener().remove(eventListener);
            }
        }
    }

    @Override // com.taobao.message.common.inter.service.event.StickyEventChannelSupport
    public void removeStickyEvent(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1553313126")) {
            iSurgeon.surgeon$dispatch("1553313126", new Object[]{this, event});
        } else {
            synchronized (this) {
                this.mStickyEvent.remove(event);
            }
        }
    }
}
