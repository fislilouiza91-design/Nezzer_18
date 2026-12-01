package lm1;

import android.os.Handler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.IMLogKt;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.kit.network.Cancelable;
import com.taobao.message.kit.util.MessageLog;
import java.io.Closeable;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nCancelableHandlerEventListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancelableHandlerEventListener.kt\ncom/lazada/msg/ui/bases/CancelableHandlerEventListener\n+ 2 IMLog.kt\ncom/lazada/msg/ui/util/IMLogKt\n*L\n1#1,65:1\n55#2,6:66\n*S KotlinDebug\n*F\n+ 1 CancelableHandlerEventListener.kt\ncom/lazada/msg/ui/bases/CancelableHandlerEventListener\n*L\n41#1:66,6\n*E\n"})
public abstract class e implements EventListener, Cancelable, Closeable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Handler a;
    public volatile boolean b;

    @Nullable
    public EventChannelSupport c;

    public e(@NotNull EventChannelSupport eventChannelSupport, @NotNull Handler handler) {
        this.a = handler;
        this.c = eventChannelSupport;
    }

    public static void f(e eVar, Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1418858737")) {
            iSurgeon.surgeon$dispatch("-1418858737", new Object[]{eVar, event});
            return;
        }
        if (eVar.b) {
            return;
        }
        try {
            eVar.i(event);
        } catch (Exception e) {
            if (IMLogKt.a()) {
                return;
            }
            MessageLog.e("HandlerEventListener", e, new Object[]{"handler[" + eVar.getClass().getCanonicalName() + ']'});
        }
    }

    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2104109025")) {
            iSurgeon.surgeon$dispatch("2104109025", new Object[]{this});
            return;
        }
        this.b = true;
        EventChannelSupport eventChannelSupport = this.c;
        if (eventChannelSupport != null) {
            eventChannelSupport.removeEventListener(this);
        }
        this.c = null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "313989271")) {
            iSurgeon.surgeon$dispatch("313989271", new Object[]{this});
        } else {
            cancel();
        }
    }

    public boolean h(@NotNull Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1251533523")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1251533523", new Object[]{this, event})).booleanValue();
        }
        return true;
    }

    public abstract void i(@NotNull Event<?> event);

    public final boolean isCanceled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1096564004") ? ((Boolean) iSurgeon.surgeon$dispatch("-1096564004", new Object[]{this})).booleanValue() : this.b;
    }

    @Override // com.taobao.message.common.inter.service.event.EventListener
    public void onEvent(@Nullable Event<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "348127326")) {
            iSurgeon.surgeon$dispatch("348127326", new Object[]{this, event});
        } else {
            if (this.b || event == null || !h(event)) {
                return;
            }
            this.a.post(new com.aliexpress.adc.cache.upr.config.e(this, event, 2));
        }
    }
}
