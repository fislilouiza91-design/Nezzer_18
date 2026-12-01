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
import com.aliexpress.module.widget.service.constant.WidgetConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class n extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p4.l f55719a = new p4.l(5288751146867425108L);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p4.l f55720b = new p4.l(9144262755562405950L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p4.l f55721c = new p4.l(2691126191158604142L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c1 f55722d = new c1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c1 f55723e = new c1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f55724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public JSONObject f55725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.ahe.android.hybridengine.g f55726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public JSONObject f55727i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f55728j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f55729k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AHERootView f55730l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e5.c f55731m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f55732n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f55733o;

    public n(@NonNull e5.c cVar) {
        this.f55731m = cVar;
        this.f55724f = (c) cVar.b();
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
            this.f55732n = zL;
            if (zL) {
                JSONObject jSONObject = new JSONObject();
                this.f55727i = jSONObject;
                jSONObject.put("type", (Object) "BNAHE");
                JSONObject jSONObject2 = new JSONObject();
                this.f55725g = jSONObject2;
                this.f55727i.put("params", (Object) jSONObject2);
                JSONObject jSONObject3 = this.f55725g;
                e5.c cVar = this.f55731m;
                jSONObject3.put(WidgetConstant.WIDGET, (Object) cVar.i());
                AHERuntimeContext aHERuntimeContext = cVar.i().getAHERuntimeContext();
                if (aHERuntimeContext != null) {
                    this.f55730l = aHERuntimeContext.T();
                    this.f55726h = aHERuntimeContext.v();
                }
            }
        }
        this.f55733o = fVar.i();
        c1 c1Var = this.f55723e;
        c1Var.getClass();
        c1Var.f7149a = 0;
    }

    public final void c(AHENativeRecyclerView aHENativeRecyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1859702044")) {
            iSurgeon.surgeon$dispatch("-1859702044", new Object[]{this, aHENativeRecyclerView});
            return;
        }
        this.f55723e.f7149a = aHENativeRecyclerView.computeHorizontalScrollRange();
        aHENativeRecyclerView.computeVerticalScrollRange();
        int measuredWidth = aHENativeRecyclerView.getMeasuredWidth();
        c1 c1Var = this.f55722d;
        c1Var.f7149a = measuredWidth;
        aHENativeRecyclerView.getMeasuredHeight();
        p4.l lVar = this.f55719a;
        lVar.n(c1Var);
        p4.l lVar2 = this.f55720b;
        lVar2.n(c1Var);
        p4.l lVar3 = this.f55721c;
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
        if (this.f55732n) {
            this.f55725g.put("offsetX", (Object) Integer.valueOf(this.f55728j));
            this.f55725g.put("offsetY", (Object) Integer.valueOf(this.f55729k));
            this.f55725g.put("action", (Object) str);
            this.f55725g.put("sourceId", (Object) this.f55733o);
            this.f55726h.f(this.f55730l, this.f55727i);
        }
    }

    public final void e(p4.l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1678326374")) {
            iSurgeon.surgeon$dispatch("1678326374", new Object[]{this, lVar});
            return;
        }
        lVar.k(this.f55728j);
        lVar.l(this.f55729k);
        lVar.j(this.f55723e);
        this.f55724f.k(lVar);
    }

    public final void f(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "775162241")) {
            iSurgeon.surgeon$dispatch("775162241", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f55728j = i12;
        }
    }

    public final void g(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "776085762")) {
            iSurgeon.surgeon$dispatch("776085762", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f55729k = i12;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-309560958")) {
            iSurgeon.surgeon$dispatch("-309560958", new Object[]{this, recyclerView, Integer.valueOf(i12)});
            return;
        }
        if (i12 == 1) {
            e(this.f55720b);
            d("scroll_beigin");
        } else if (i12 == 0) {
            e(this.f55721c);
            d("scroll_end");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(@NonNull RecyclerView recyclerView, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1998625699")) {
            iSurgeon.surgeon$dispatch("-1998625699", new Object[]{this, recyclerView, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        this.f55728j += i12;
        this.f55729k += i13;
        e(this.f55719a);
        d("scrolling");
    }
}
