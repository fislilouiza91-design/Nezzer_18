package lm1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.exception.CompositeException;
import com.lazada.msg.ui.util.d0;
import com.lazada.msg.ui.util.j0;
import com.taobao.message.kit.network.Cancelable;
import com.taobao.message.ripple.utils.ExceptionHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nCompositeCancelable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompositeCancelable.kt\ncom/lazada/msg/ui/bases/CompositeCancelable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n1#2:175\n*E\n"})
public final class h implements Cancelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public d0<Cancelable> a;
    public volatile boolean b;

    /* JADX WARN: Type inference failed for: r0v5, types: [T[], java.lang.Object[]] */
    public final void a(@NotNull Cancelable cancelable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1739233069")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1739233069", new Object[]{this, cancelable})).getClass();
            return;
        }
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        d0<Cancelable> d0Var = this.a;
                        if (d0Var == null) {
                            d0Var = new d0<>();
                            int iA = j0.a();
                            d0Var.a = iA - 1;
                            d0Var.c = (int) (0.75f * iA);
                            d0Var.d = new Object[iA];
                            this.a = d0Var;
                        }
                        d0Var.a(cancelable);
                        return;
                    }
                    l lVar = l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        cancelable.cancel();
    }

    public final void b(@NotNull nm1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1361581043")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-1361581043", new Object[]{this, aVar})).getClass();
            return;
        }
        if (this.b) {
            return;
        }
        synchronized (this) {
            if (this.b) {
                return;
            }
            d0<Cancelable> d0Var = this.a;
            if (d0Var != null && d0Var.d(aVar)) {
                l lVar = l.a;
            }
        }
    }

    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-549759488")) {
            iSurgeon.surgeon$dispatch("-549759488", new Object[]{this});
            return;
        }
        if (this.b) {
            return;
        }
        synchronized (this) {
            if (this.b) {
                return;
            }
            this.b = true;
            d0<Cancelable> d0Var = this.a;
            ArrayList arrayList = null;
            this.a = null;
            l lVar = l.a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-505460691")) {
                iSurgeon2.surgeon$dispatch("-505460691", new Object[]{this, d0Var});
                return;
            }
            if (d0Var == null) {
                return;
            }
            Object[] objArrB = d0Var.b();
            kotlin.jvm.internal.i.e(objArrB, "array");
            for (Object obj : objArrB) {
                if (obj instanceof Cancelable) {
                    try {
                        ((Cancelable) obj).cancel();
                    } catch (Throwable th) {
                        com.lazada.msg.ui.exception.a.a(th);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th);
                    }
                }
            }
            if (arrayList != null) {
                if (arrayList.size() != 1) {
                    throw new CompositeException(arrayList);
                }
                RuntimeException runtimeExceptionWrapOrThrow = ExceptionHelper.wrapOrThrow((Throwable) arrayList.get(0));
                kotlin.jvm.internal.i.e(runtimeExceptionWrapOrThrow, "wrapOrThrow(errors[0])");
                throw runtimeExceptionWrapOrThrow;
            }
        }
    }

    public final boolean isCanceled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1508034939") ? ((Boolean) iSurgeon.surgeon$dispatch("1508034939", new Object[]{this})).booleanValue() : this.b;
    }
}
