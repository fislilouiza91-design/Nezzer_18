package g50;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.p004lifecycle.LiveData;
import com.alibaba.aliexpress.res.widget.dialog.BottomSheetRecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public static final SparseIntArray f53401y;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public final i50.a f53402w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f53403x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f53401y = sparseIntArray;
        sparseIntArray.put(2131363752, 3);
        sparseIntArray.put(2131365465, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(@Nullable f fVar, @NonNull View view) {
        Object[] objArrH = ViewDataBinding.h(fVar, view, 5, null, f53401y);
        FrameLayout frameLayout = (FrameLayout) objArrH[2];
        super(fVar, view, frameLayout, (BottomSheetRecyclerView) objArrH[4], (AppCompatTextView) objArrH[1]);
        this.f53403x = -1L;
        this.f53397s.setTag(null);
        ((ConstraintLayout) objArrH[0]).setTag(null);
        this.f53399u.setTag(null);
        view.setTag(2131363043, this);
        this.f53402w = new i50.a(this);
        f();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void a() {
        long j12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-414784850")) {
            iSurgeon.surgeon$dispatch("-414784850", new Object[]{this});
            return;
        }
        synchronized (this) {
            j12 = this.f53403x;
            this.f53403x = 0L;
        }
        com.aliexpress.android.moduleaidetail.ui.overlay.c cVar = this.f53400v;
        long j13 = 7 & j12;
        String strD = null;
        if (j13 != 0) {
            LiveData<String> liveDataT0 = cVar != null ? cVar.T0() : null;
            n(0, liveDataT0);
            if (liveDataT0 != null) {
                strD = liveDataT0.d();
            }
        }
        if ((j12 & 4) != 0) {
            this.f53397s.setOnClickListener(this.f53402w);
        }
        if (j13 != 0) {
            d2.d.b(this.f53399u, strD);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1975182446")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1975182446", new Object[]{this})).booleanValue();
        }
        synchronized (this) {
            try {
                return this.f53403x != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "449547659")) {
            iSurgeon.surgeon$dispatch("449547659", new Object[]{this});
            return;
        }
        synchronized (this) {
            this.f53403x = 4L;
        }
        k();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean i(int i12, int i13, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1181999022")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1181999022", new Object[]{this, Integer.valueOf(i12), obj, Integer.valueOf(i13)})).booleanValue();
        }
        if (i12 == 0) {
            LiveData liveData = (LiveData) obj;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-2072609050")) {
                return ((Boolean) iSurgeon2.surgeon$dispatch("-2072609050", new Object[]{this, liveData, Integer.valueOf(i13)})).booleanValue();
            }
            if (i13 == 0) {
                synchronized (this) {
                    this.f53403x |= 1;
                }
                return true;
            }
        }
        return false;
    }

    @Override // g50.a
    public final void q(@Nullable com.aliexpress.android.moduleaidetail.ui.overlay.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "293345517")) {
            iSurgeon.surgeon$dispatch("293345517", new Object[]{this, cVar});
            return;
        }
        this.f53400v = cVar;
        synchronized (this) {
            this.f53403x |= 2;
        }
        notifyPropertyChanged(9);
        k();
    }

    public final void r(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "339598848")) {
            iSurgeon.surgeon$dispatch("339598848", new Object[]{this, 1, view});
            return;
        }
        com.aliexpress.android.moduleaidetail.ui.overlay.c cVar = this.f53400v;
        if (cVar != null) {
            cVar.O0();
        }
    }
}
