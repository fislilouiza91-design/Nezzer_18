package c10;

import android.graphics.Bitmap;
import androidx.lifecycle.j;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.util.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.util.pool.TaskPriority;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import te.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e10.b a = new e10.b();

    @NotNull
    public final String b = "image_preload";

    @Nullable
    public c20.c c;

    public static void b(d dVar, e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1154536540")) {
            iSurgeon.surgeon$dispatch("-1154536540", new Object[]{dVar, eVar});
            return;
        }
        i.f(dVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1455428953")) {
            iSurgeon2.surgeon$dispatch("1455428953", new Object[]{dVar, eVar});
            return;
        }
        List<d10.b> listA = e10.b.a(dVar.a, eVar.b(), eVar.c(), ky.a.a.a(eVar.a(), null, false, false));
        if (listA.isEmpty()) {
            return;
        }
        for (d10.b bVar : listA) {
            c20.c cVar = dVar.c;
            if (cVar != null && cVar.b()) {
                return;
            }
            RequestParams requestParamsP = RequestParams.p();
            String strA = bVar.a();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "377834828")) {
                strA = (String) iSurgeon3.surgeon$dispatch("377834828", new Object[]{dVar, strA});
            } else if (strA != null && t.t(strA, "//", false)) {
                strA = "https:".concat(strA);
            }
            RequestParams requestParamsJ = requestParamsP.O0(strA).n0(RequestParams.Priority.HIGH).N0(bVar.b()).S0(bVar.b()).P(bVar.b()).j(Bitmap.Config.RGB_565);
            requestParamsJ.s0(f.a("ProductList").d(bVar.b()));
            g.n().H(true).x(new qe.f(eVar.a()), requestParamsJ);
        }
    }

    @Override // c10.c
    public final void a(@NotNull e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "587048578")) {
            iSurgeon.surgeon$dispatch("587048578", new Object[]{this, eVar});
        } else {
            this.c = c20.b.a.e(TaskPriority.HIGH, "image_preload", new j(this, eVar, 1));
        }
    }

    @Override // c10.c
    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1152129501")) {
            iSurgeon.surgeon$dispatch("1152129501", new Object[]{this});
            return;
        }
        c20.c cVar = this.c;
        if (cVar != null) {
            cVar.a();
        }
        this.c = null;
    }

    @Override // c10.c
    @NotNull
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "483499246") ? (String) iSurgeon.surgeon$dispatch("483499246", new Object[]{this}) : this.b;
    }
}
