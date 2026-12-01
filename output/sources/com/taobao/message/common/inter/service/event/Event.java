package com.taobao.message.common.inter.service.event;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Event<T> implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Object arg1;
    public Object arg2;
    public Object arg3;
    public T content;
    public boolean isSticky;
    public String name;
    public String type;

    public static <T> Event<T> obtain(String str, String str2, T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "86504031")) {
            return (Event) iSurgeon.surgeon$dispatch("86504031", new Object[]{str, str2, t7});
        }
        Event<T> event = new Event<>();
        event.type = str;
        event.name = str2;
        event.content = t7;
        return event;
    }

    public static <T> Event<T> obtainStickyEvent(String str, String str2, T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1334960898")) {
            return (Event) iSurgeon.surgeon$dispatch("-1334960898", new Object[]{str, str2, t7});
        }
        Event<T> event = new Event<>();
        event.type = str;
        event.name = str2;
        event.content = t7;
        event.isSticky = true;
        return event;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Event m185clone() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878267485")) {
            return (Event) iSurgeon.surgeon$dispatch("1878267485", new Object[]{this});
        }
        try {
            return (Event) super.clone();
        } catch (CloneNotSupportedException unused) {
            Event event = new Event();
            event.type = this.type;
            event.name = this.name;
            event.content = this.content;
            event.arg1 = this.arg1;
            event.arg2 = this.arg2;
            event.arg3 = this.arg3;
            event.isSticky = this.isSticky;
            return event;
        }
    }
}
