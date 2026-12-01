package com.taobao.message.platform.eventlistener;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.msgboxtree.tree.Tree;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class NodeEventListenerManager implements NodeEventChannelSupport {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int MODE_ONLY_CURRENT_NODE = 2;
    public static final int MODE_VISIBLE_CHILD_TREE = 1;
    private List<EventListenerInfo> mEventListenerInfoList = new ArrayList();
    private Tree mTree;

    public static class EventListenerInfo {
        public EventListener eventListener;
        public int mode;
        public Code nodeCode;

        public EventListenerInfo(Code code, int i, EventListener eventListener) {
            this.nodeCode = code;
            this.mode = i;
            this.eventListener = eventListener;
        }
    }

    public NodeEventListenerManager(Tree tree) {
        this.mTree = tree;
    }

    @Override // com.taobao.message.platform.eventlistener.NodeEventChannelSupport
    public void addEventListener(Code code, int i, EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2044555073")) {
            iSurgeon.surgeon$dispatch("2044555073", new Object[]{this, code, Integer.valueOf(i), eventListener});
        } else {
            synchronized (this) {
                this.mEventListenerInfoList.add(new EventListenerInfo(code, i, eventListener));
            }
        }
    }

    @Override // com.taobao.message.platform.eventlistener.NodeEventChannelSupport
    public void postEvent(Code code, Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-714754939")) {
            iSurgeon.surgeon$dispatch("-714754939", new Object[]{this, code, event});
            return;
        }
        synchronized (this) {
            try {
                for (EventListenerInfo eventListenerInfo : this.mEventListenerInfoList) {
                    if (eventListenerInfo.mode == 2 && eventListenerInfo.nodeCode.equals(code)) {
                        eventListenerInfo.eventListener.onEvent(event);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.message.platform.eventlistener.NodeEventChannelSupport
    public void removeEventListener(Code code, EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1078145279")) {
            iSurgeon.surgeon$dispatch("-1078145279", new Object[]{this, code, eventListener});
            return;
        }
        synchronized (this) {
            for (int i = 0; i < this.mEventListenerInfoList.size(); i++) {
                try {
                    EventListenerInfo eventListenerInfo = this.mEventListenerInfoList.get(i);
                    if (eventListenerInfo.eventListener == eventListener && eventListenerInfo.nodeCode.equals(code)) {
                        this.mEventListenerInfoList.remove(i);
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
