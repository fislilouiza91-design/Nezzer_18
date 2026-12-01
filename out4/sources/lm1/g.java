package lm1;

import android.os.Handler;
import androidx.annotation.MainThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.IMLogKt;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.kit.network.Cancelable;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import java.io.Closeable;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nCancelableHandlerTaskObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancelableHandlerTaskObserver.kt\ncom/lazada/msg/ui/bases/CancelableHandlerTaskObserver\n+ 2 IMLog.kt\ncom/lazada/msg/ui/util/IMLogKt\n*L\n1#1,109:1\n55#2,6:110\n55#2,6:116\n55#2,6:122\n55#2,6:128\n*S KotlinDebug\n*F\n+ 1 CancelableHandlerTaskObserver.kt\ncom/lazada/msg/ui/bases/CancelableHandlerTaskObserver\n*L\n32#1:110,6\n43#1:116,6\n66#1:122,6\n87#1:128,6\n*E\n"})
public abstract class g<T> implements TaskObserver<T>, Cancelable, Closeable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Handler a;
    public volatile boolean b;

    public g(@NotNull Handler handler) {
        kotlin.jvm.internal.i.f(handler, "mHandler");
        this.a = handler;
    }

    public static void f(g gVar, Object obj, DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1185487772")) {
            iSurgeon.surgeon$dispatch("1185487772", new Object[]{gVar, obj, dataInfo});
            return;
        }
        if (gVar.b) {
            return;
        }
        try {
            gVar.n(obj, dataInfo);
        } catch (Exception e) {
            if (IMLogKt.a()) {
                return;
            }
            MessageLog.e("HandlerTaskObserver", e, new Object[]{"handler[" + gVar.getClass().getCanonicalName() + "], onHandleData"});
        }
    }

    public static void h(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-656009299")) {
            iSurgeon.surgeon$dispatch("-656009299", new Object[]{gVar});
            return;
        }
        if (gVar.b) {
            return;
        }
        try {
            gVar.k();
        } catch (Exception e) {
            if (IMLogKt.a()) {
                return;
            }
            MessageLog.e("HandlerTaskObserver", e, new Object[]{"handler[" + gVar.getClass().getCanonicalName() + "], onHandleCompleted"});
        }
    }

    public static void i(g gVar, String str, String str2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "661702338")) {
            iSurgeon.surgeon$dispatch("661702338", new Object[]{gVar, str, str2, obj});
            return;
        }
        if (gVar.b) {
            return;
        }
        try {
            gVar.r(obj, str, str2);
        } catch (Exception e) {
            if (IMLogKt.a()) {
                return;
            }
            MessageLog.e("HandlerTaskObserver", e, new Object[]{"handler[" + gVar.getClass().getCanonicalName() + "], onHandleError"});
        }
    }

    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358136502")) {
            iSurgeon.surgeon$dispatch("-1358136502", new Object[]{this});
        } else {
            this.b = true;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1321716722")) {
            iSurgeon.surgeon$dispatch("-1321716722", new Object[]{this});
        } else {
            cancel();
        }
    }

    public final boolean isCanceled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-424920635") ? ((Boolean) iSurgeon.surgeon$dispatch("-424920635", new Object[]{this})).booleanValue() : this.b;
    }

    @MainThread
    public void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "605846498")) {
            iSurgeon.surgeon$dispatch("605846498", new Object[]{this});
        }
    }

    @MainThread
    public abstract void n(@Nullable T t, @Nullable DataInfo dataInfo);

    public final void onCompleted() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-942722662")) {
            iSurgeon.surgeon$dispatch("-942722662", new Object[]{this});
        } else {
            this.a.post(new com.alibaba.aliexpresshd.home.ui.h(this, 2));
        }
    }

    public final void onData(@Nullable T t, @Nullable DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-385276787")) {
            iSurgeon.surgeon$dispatch("-385276787", new Object[]{this, t, dataInfo});
            return;
        }
        if (this.b) {
            return;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "234345784")) {
                iSurgeon2.surgeon$dispatch("234345784", new Object[]{this, t, dataInfo});
            }
        } catch (Exception e) {
            if (!IMLogKt.a()) {
                MessageLog.e("HandlerTaskObserver", e, new Object[]{"handler[" + getClass().getCanonicalName() + "], onPreHandleData"});
            }
        }
        this.a.post(new com.alibaba.aliexpress.android.search.image.presenter.j(1, this, t, dataInfo));
    }

    public final void onError(@Nullable final String str, @Nullable final String str2, @Nullable final Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1372159763")) {
            iSurgeon.surgeon$dispatch("-1372159763", new Object[]{this, str, str2, obj});
        } else {
            this.a.post(new Runnable() { // from class: lm1.f
                @Override // java.lang.Runnable
                public final void run() {
                    g.i(this.a, str, str2, obj);
                }
            });
        }
    }

    @MainThread
    public abstract void r(@Nullable Object obj, @Nullable String str, @Nullable String str2);
}
