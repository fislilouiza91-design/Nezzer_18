package wd0;

import android.content.Intent;
import android.util.SparseArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.service.task.task.BusinessResult;
import d61.e;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import ni0.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a<Param> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SparseArray<C0226a> a = new SparseArray<>();
    public final AtomicInteger b = new AtomicInteger(1);

    /* JADX INFO: renamed from: wd0.a$a, reason: collision with other inner class name */
    public static class C0226a implements b61.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public boolean a;

        @Nullable
        public BusinessResult b;

        @Nullable
        public f c;

        public C0226a() {
            this(0);
        }

        public final void a(@Nullable b61.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1892802567")) {
                iSurgeon.surgeon$dispatch("-1892802567", new Object[]{this, bVar});
                return;
            }
            synchronized (this) {
                this.c = (f) bVar;
                if (this.a) {
                    return;
                }
                ((f) bVar).onBusinessResult(this.b);
            }
        }

        public final void onBusinessResult(@Nullable BusinessResult businessResult) {
            b61.b bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "56949934")) {
                iSurgeon.surgeon$dispatch("56949934", new Object[]{this, businessResult});
                return;
            }
            synchronized (this) {
                this.b = businessResult;
                this.a = false;
                ISurgeon iSurgeon2 = $surgeonFlag;
                bVar = InstrumentAPI.support(iSurgeon2, "-769756247") ? (b61.b) iSurgeon2.surgeon$dispatch("-769756247", new Object[]{this}) : this.c;
            }
            if (bVar != null) {
                bVar.onBusinessResult(businessResult);
            }
        }

        public C0226a(int i) {
            this.a = true;
            this.c = null;
        }
    }

    public static String b(ni0.a aVar, String str) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-951756338")) {
            return (String) iSurgeon.surgeon$dispatch("-951756338", new Object[]{aVar, str, null});
        }
        i.g(str, DialogData.ActionBtn.ACTION_URL);
        int andIncrement = aVar.b.getAndIncrement();
        e.b().b(new b(aVar, str, andIncrement));
        if (!w.u(str, "?", false)) {
            return str + "?preApiToken=" + andIncrement;
        }
        if (w.x(str, '&')) {
            return str + "preApiToken=" + andIncrement;
        }
        return str + "&preApiToken=" + andIncrement;
    }

    public static void d(ni0.a aVar, Intent intent, ni0.c cVar, f fVar) {
        int i = 0;
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1745544899")) {
            iSurgeon.surgeon$dispatch("-1745544899", new Object[]{aVar, intent, cVar, fVar, false});
            return;
        }
        i.g(intent, "intent");
        String stringExtra = intent.getStringExtra("preApiToken");
        if (stringExtra != null) {
            intent.removeExtra("preApiToken");
            try {
                i = Integer.parseInt(stringExtra);
            } catch (NumberFormatException unused) {
            }
        }
        C0226a c0226a = null;
        if (i > 0) {
            synchronized (aVar.a) {
                C0226a c0226a2 = aVar.a.get(i);
                if (c0226a2 != null) {
                    aVar.a.remove(i);
                    c0226a = c0226a2;
                }
            }
        }
        if (c0226a == null) {
            aVar.f(intent, cVar, fVar);
        } else {
            c0226a.a(fVar);
        }
    }

    @NotNull
    public final SparseArray<C0226a> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2071957507") ? (SparseArray) iSurgeon.surgeon$dispatch("-2071957507", new Object[]{this}) : this.a;
    }

    @NotNull
    public final C0226a c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2062928538")) {
            return (C0226a) iSurgeon.surgeon$dispatch("-2062928538", new Object[]{this, Integer.valueOf(i)});
        }
        C0226a c0226a = new C0226a(0);
        this.a.put(i, c0226a);
        return c0226a;
    }
}
