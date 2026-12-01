package i5;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.c1;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class n extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p4.l f13947a = new p4.l(5288751146867425108L);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p4.l f13948b = new p4.l(9144262755562405950L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p4.l f13949c = new p4.l(2691126191158604142L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c1 f13950d = new c1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c1 f13951e = new c1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f13952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public JSONObject f13953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.ahe.android.hybridengine.g f13954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public JSONObject f13955i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13956j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13957k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AHERootView f13958l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e5.c f13959m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f13960n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f13961o;

    public n(@NonNull e5.c cVar) {
        this.f13959m = cVar;
        this.f13952f = (c) cVar.b();
    }

    public void b(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1058800084")) {
            iSurgeon.surgeon$dispatch("1058800084", new Object[]{this, fVar});
            return;
        }
        boolean zL = fVar.l();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-475583379")) {
            iSurgeon2.surgeon$dispatch("-475583379", new Object[]{this, Boolean.valueOf(zL)});
        } else {
            this.f13960n = zL;
            if (zL) {
                JSONObject jSONObject = new JSONObject();
                this.f13955i = jSONObject;
                jSONObject.put("type", (Object) "BNAHE");
                JSONObject jSONObject2 = new JSONObject();
                this.f13953g = jSONObject2;
                this.f13955i.put("params", (Object) jSONObject2);
                JSONObject jSONObject3 = this.f13953g;
                e5.c cVar = this.f13959m;
                jSONObject3.put("widget", (Object) cVar.i());
                AHERuntimeContext aHERuntimeContext = cVar.i().getAHERuntimeContext();
                if (aHERuntimeContext != null) {
                    this.f13958l = aHERuntimeContext.T();
                    this.f13954h = aHERuntimeContext.v();
                }
            }
        }
        this.f13961o = fVar.i();
        c1 c1Var = this.f13951e;
        c1Var.getClass();
        c1Var.f5046a = 0;
    }

    public final void c(AHENativeRecyclerView aHENativeRecyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1859702044")) {
            iSurgeon.surgeon$dispatch("-1859702044", new Object[]{this, aHENativeRecyclerView});
            return;
        }
        this.f13951e.f5046a = aHENativeRecyclerView.computeHorizontalScrollRange();
        aHENativeRecyclerView.computeVerticalScrollRange();
        int measuredWidth = aHENativeRecyclerView.getMeasuredWidth();
        c1 c1Var = this.f13950d;
        c1Var.f5046a = measuredWidth;
        aHENativeRecyclerView.getMeasuredHeight();
        p4.l lVar = this.f13947a;
        lVar.n(c1Var);
        p4.l lVar2 = this.f13948b;
        lVar2.n(c1Var);
        p4.l lVar3 = this.f13949c;
        lVar3.n(c1Var);
        lVar.m(aHENativeRecyclerView);
        lVar2.m(aHENativeRecyclerView);
        lVar3.m(aHENativeRecyclerView);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-727835777")) {
            iSurgeon2.surgeon$dispatch("-727835777", new Object[]{this, aHENativeRecyclerView});
            return;
        }
        f(aHENativeRecyclerView.getScrolledX());
        g(aHENativeRecyclerView.getScrolledY());
        new Handler(Looper.getMainLooper()).post(new m(this));
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1468758")) {
            iSurgeon.surgeon$dispatch("-1468758", new Object[]{this, str});
            return;
        }
        if (this.f13960n) {
            this.f13953g.put("offsetX", (Object) Integer.valueOf(this.f13956j));
            this.f13953g.put("offsetY", (Object) Integer.valueOf(this.f13957k));
            this.f13953g.put("action", (Object) str);
            this.f13953g.put("sourceId", (Object) this.f13961o);
            this.f13954h.f(this.f13958l, this.f13955i);
        }
    }

    public final void e(p4.l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1678326374")) {
            iSurgeon.surgeon$dispatch("1678326374", new Object[]{this, lVar});
            return;
        }
        lVar.k(this.f13956j);
        lVar.l(this.f13957k);
        lVar.j(this.f13951e);
        this.f13952f.k(lVar);
    }

    public final void f(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "775162241")) {
            iSurgeon.surgeon$dispatch("775162241", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f13956j = i10;
        }
    }

    public final void g(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "776085762")) {
            iSurgeon.surgeon$dispatch("776085762", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f13957k = i10;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-309560958")) {
            iSurgeon.surgeon$dispatch("-309560958", new Object[]{this, recyclerView, Integer.valueOf(i10)});
            return;
        }
        if (i10 == 1) {
            e(this.f13948b);
            d("scroll_beigin");
        } else if (i10 == 0) {
            e(this.f13949c);
            d("scroll_end");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(@NonNull RecyclerView recyclerView, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1998625699")) {
            iSurgeon.surgeon$dispatch("-1998625699", new Object[]{this, recyclerView, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        this.f13956j += i10;
        this.f13957k += i11;
        e(this.f13947a);
        d("scrolling");
    }
}
