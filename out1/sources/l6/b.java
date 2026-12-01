package l6;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements RecyclerView.OnChildAttachStateChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView f14557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m6.d f14558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m6.e f14559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<Integer, Long> f14560d = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f14561e;

    public b(RecyclerView recyclerView, m6.d dVar, m6.e eVar, long j10) {
        this.f14557a = recyclerView;
        this.f14558b = dVar;
        this.f14559c = eVar;
        this.f14561e = j10;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1292737944")) {
            iSurgeon.surgeon$dispatch("-1292737944", new Object[]{this});
            return;
        }
        RecyclerView recyclerView = this.f14557a;
        if (recyclerView != null) {
            try {
                if (recyclerView.getLayoutManager() != null && this.f14558b != null) {
                    HashMap<Integer, Long> map = this.f14560d;
                    for (Integer num : new ArrayList(map.keySet())) {
                        int iIntValue = num.intValue();
                        View viewFindViewByPosition = recyclerView.getLayoutManager().findViewByPosition(iIntValue);
                        if (viewFindViewByPosition != null) {
                            long jLongValue = map.get(num).longValue();
                            if (jLongValue == 0 && f.b(viewFindViewByPosition, this.f14559c.a())) {
                                map.put(num, Long.valueOf(System.currentTimeMillis()));
                            } else if (jLongValue > 0 && f.a(viewFindViewByPosition)) {
                                c(recyclerView, iIntValue);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                f.c(th2.toString());
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-665742129")) {
            iSurgeon.surgeon$dispatch("-665742129", new Object[]{this});
        }
    }

    public final void c(RecyclerView recyclerView, int i10) {
        m6.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1266359259")) {
            iSurgeon.surgeon$dispatch("1266359259", new Object[]{this, Integer.valueOf(i10), recyclerView});
            return;
        }
        if (recyclerView == null || recyclerView.getLayoutManager() == null || (dVar = this.f14558b) == null || recyclerView.getLayoutManager().findViewByPosition(i10) == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<Integer, Long> map = this.f14560d;
        long jLongValue = map.get(Integer.valueOf(i10)).longValue();
        if (jLongValue <= 0 || jLongValue >= jCurrentTimeMillis) {
            return;
        }
        long j10 = jCurrentTimeMillis - jLongValue;
        map.put(Integer.valueOf(i10), 0L);
        if (j10 >= this.f14561e) {
            dVar.a(i10, j10);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "517711774")) {
            iSurgeon.surgeon$dispatch("517711774", new Object[]{this});
            return;
        }
        RecyclerView recyclerView = this.f14557a;
        if (recyclerView != null) {
            try {
                if (recyclerView.getLayoutManager() != null && this.f14558b != null) {
                    for (Map.Entry<Integer, Long> entry : this.f14560d.entrySet()) {
                        if (f.b(recyclerView.getLayoutManager().findViewByPosition(entry.getKey().intValue()), this.f14559c.a())) {
                            c(recyclerView, entry.getKey().intValue());
                        }
                    }
                }
            } catch (Throwable th2) {
                f.c(th2.toString());
            }
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "515446362")) {
            iSurgeon.surgeon$dispatch("515446362", new Object[]{this});
        } else {
            a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void onChildViewAttachedToWindow(View view) {
        RecyclerView recyclerView;
        int childAdapterPosition;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791574685")) {
            iSurgeon.surgeon$dispatch("1791574685", new Object[]{this, view});
            return;
        }
        if (view == null || (recyclerView = this.f14557a) == null || (childAdapterPosition = recyclerView.getChildAdapterPosition(view)) < 0) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1192986683")) {
            iSurgeon2.surgeon$dispatch("-1192986683", new Object[]{this, Integer.valueOf(childAdapterPosition)});
            return;
        }
        HashMap<Integer, Long> map = this.f14560d;
        if (map.get(Integer.valueOf(childAdapterPosition)) == null || map.get(Integer.valueOf(childAdapterPosition)).longValue() <= 0) {
            map.put(Integer.valueOf(childAdapterPosition), 0L);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
    public final void onChildViewDetachedFromWindow(View view) {
        int childAdapterPosition;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-455109670")) {
            iSurgeon.surgeon$dispatch("-455109670", new Object[]{this, view});
            return;
        }
        RecyclerView recyclerView = this.f14557a;
        if (!(view == null && recyclerView == null) && (childAdapterPosition = recyclerView.getChildAdapterPosition(view)) >= 0) {
            try {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1134743415")) {
                    iSurgeon2.surgeon$dispatch("-1134743415", new Object[]{this, Integer.valueOf(childAdapterPosition)});
                    return;
                }
                if (this.f14558b != null) {
                    c(recyclerView, childAdapterPosition);
                }
                this.f14560d.remove(Integer.valueOf(childAdapterPosition));
            } catch (Throwable th2) {
                f.c(th2.toString());
            }
        }
    }
}
