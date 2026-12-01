package com.aliexpress.android.globalhouyi.trigger;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class j implements Handler.Callback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final r30.c a;
    public final Handler b = new Handler(Looper.getMainLooper(), this);

    public j(r30.c cVar) {
        this.a = cVar;
    }

    public final void a(Event event, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-281408129")) {
            iSurgeon.surgeon$dispatch("-281408129", new Object[]{this, event, Long.valueOf(j)});
            return;
        }
        t30.f.f("EventDispatchManager.dispatchEvent:event:{%s},delay:{%s}.", event, Long.valueOf(j));
        if (j < 0) {
            j = 0;
        }
        try {
            Message message = new Message();
            message.what = 2048;
            message.obj = event.attachKeyCode;
            Bundle bundle = new Bundle();
            bundle.putParcelable("event", event);
            bundle.putInt("retryTime", 0);
            message.setData(bundle);
            this.b.sendMessageDelayed(message, j);
        } catch (Throwable th) {
            t30.f.h("DispatchManager.dispatchEvent.error.", th);
        }
    }

    public final void b(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1523686962")) {
            iSurgeon.surgeon$dispatch("1523686962", new Object[]{this, str, Boolean.valueOf(z)});
            return;
        }
        Handler handler = this.b;
        if (z) {
            handler.removeCallbacksAndMessages(null);
        } else {
            handler.removeCallbacksAndMessages(str);
        }
        t30.f.f("DispatchManager.removeNotStartedEventsByType:keyCode-{%s}, allRemove-{%s}", str, Boolean.valueOf(z));
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        r30.c cVar = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875255118")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1875255118", new Object[]{this, message})).booleanValue();
        }
        try {
            Event event = (Event) message.getData().get("event");
            t30.f.f("DispatchManager.handleMessage,event {%s}.", event);
            int i = message.getData().getInt("retryTime");
            if (!cVar.b.m()) {
                cVar.g(event, getClass().getSimpleName());
                return true;
            }
            if (i >= 3) {
                t30.f.f("DispatchManager.handleMessage.isUpdatingConfig,event {%s} retryTime{%s} >= LimitTime {%s} .And dropped event.", event, Integer.valueOf(i), 3);
                return true;
            }
            Bundle data = message.getData();
            data.putInt("retryTime", i + 1);
            Message message2 = new Message();
            message2.setData(data);
            this.b.sendMessageDelayed(message2, 300L);
            t30.f.f("DispatchManager.handleMessage.isUpdatingConfig,event {%s} retry after 300ms.", event);
            return true;
        } catch (Throwable th) {
            t30.f.h("DispatchManager.handleMessage.error.", th);
            return false;
        }
    }
}
