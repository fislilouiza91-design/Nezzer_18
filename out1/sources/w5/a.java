package w5;

import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d6.d;
import java.lang.ref.WeakReference;
import y5.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a implements d.b<Integer, WeakReference<View>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f16733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f16734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f16735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f16736d;

    public a(@Nullable e eVar, boolean z10, boolean z11, boolean z12) {
        this.f16733a = eVar;
        this.f16734b = z10;
        this.f16735c = z11;
        this.f16736d = z12;
    }

    @Override // d6.d.b
    public void a(b6.e<Integer, WeakReference<View>> eVar, String str, RecyclerView recyclerView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2028283226")) {
            iSurgeon.surgeon$dispatch("2028283226", new Object[]{this, eVar, str, recyclerView, Integer.valueOf(i10)});
            return;
        }
        if (!this.f16734b && i10 == 0) {
            if (this.f16736d) {
                eVar.g(str);
            } else {
                eVar.a();
            }
        }
    }

    @Override // d6.d.b
    public void b(b6.e<Integer, WeakReference<View>> eVar, String str, RecyclerView recyclerView, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2126543036")) {
            iSurgeon.surgeon$dispatch("2126543036", new Object[]{this, eVar, str, recyclerView, Integer.valueOf(i10), Integer.valueOf(i11)});
        }
    }

    public final void c(b6.e<Integer, WeakReference<View>> eVar, String str, RecyclerView recyclerView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1484475562")) {
            iSurgeon.surgeon$dispatch("-1484475562", new Object[]{this, eVar, str, recyclerView, view});
            return;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        WeakReference<View> weakReference = new WeakReference<>(view);
        eVar.i(Integer.valueOf(childAdapterPosition), weakReference);
        if (this.f16735c) {
            return;
        }
        eVar.f(Integer.valueOf(childAdapterPosition), weakReference, str);
    }

    public final void d(b6.e<Integer, WeakReference<View>> eVar, String str, RecyclerView recyclerView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-452376156")) {
            iSurgeon.surgeon$dispatch("-452376156", new Object[]{this, eVar, str, recyclerView, view});
            return;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        e eVar2 = this.f16733a;
        if (childAdapterPosition != -1) {
            eVar.b(Integer.valueOf(childAdapterPosition), str);
            if (!this.f16735c) {
                eVar.d(Integer.valueOf(childAdapterPosition), str);
                return;
            }
            eVar.c(Integer.valueOf(childAdapterPosition), str, false);
            if (eVar2 != null) {
                eVar2.d(new c(childAdapterPosition, -1L, new WeakReference(view)), str, false);
                return;
            }
            return;
        }
        if (eVar2 != null) {
            for (Integer num : eVar.e().keySet()) {
                View viewFindViewByPosition = recyclerView.getLayoutManager().findViewByPosition(num.intValue());
                if (viewFindViewByPosition == null || recyclerView.getChildAdapterPosition(viewFindViewByPosition) != num.intValue()) {
                    eVar.c(num, str, false);
                } else {
                    eVar.i(num, new WeakReference(viewFindViewByPosition));
                }
            }
            eVar2.b(str);
            eVar.h(str);
        }
    }
}
