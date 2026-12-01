package com.ahe.android.hybridengine.animation;

import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h0 extends l0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4975i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4976j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4977k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference<AHEWidgetNode> f4978l;

    @Override // com.ahe.android.hybridengine.animation.l0
    public final void c(JSONObject jSONObject, Object obj, String str) {
        AHEWidgetNode aHEWidgetNode;
        View viewK;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1317035856")) {
            iSurgeon.surgeon$dispatch("1317035856", new Object[]{this, str, obj, jSONObject});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1940924736")) {
            viewK = (View) iSurgeon2.surgeon$dispatch("1940924736", new Object[]{this});
        } else {
            WeakReference<AHEWidgetNode> weakReference = this.f4978l;
            viewK = (weakReference == null || (aHEWidgetNode = weakReference.get()) == null) ? null : aHEWidgetNode.getAHERuntimeContext().K();
        }
        if (!TextUtils.isEmpty(str) && viewK != null) {
            str.getClass();
            if (str.equals("height")) {
                g0 g0Var = new g0(viewK, obj);
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    g0Var.run();
                    return;
                } else {
                    s5.c.m(g0Var);
                    return;
                }
            }
            if (str.equals("width")) {
                f0 f0Var = new f0(viewK, obj);
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    f0Var.run();
                    return;
                } else {
                    s5.c.m(f0Var);
                    return;
                }
            }
        }
        s0 s0VarC = g.c(str);
        if (s0VarC != null) {
            s0VarC.a(viewK, str, obj, jSONObject);
        }
    }

    public final boolean d(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-966772891")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-966772891", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)})).booleanValue();
        }
        if (i10 == i11) {
            return true;
        }
        return (i10 > 0 && i11 > 0) || (i10 < 0 && i11 < 0);
    }

    public final void e(float f10, float f11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1376555647")) {
            iSurgeon.surgeon$dispatch("-1376555647", new Object[]{this, Float.valueOf(f10), Float.valueOf(f11)});
        } else {
            this.f4997f.a(AHEAnimationStatus.SCROLL_END, this.f4998g);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1733165286")) {
            iSurgeon.surgeon$dispatch("-1733165286", new Object[]{this});
        } else {
            this.f4997f.a(AHEAnimationStatus.SCROLL_START, this.f4998g);
        }
    }

    public final void g(float f10, float f11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1357131537")) {
            iSurgeon.surgeon$dispatch("-1357131537", new Object[]{this, Float.valueOf(f10), Float.valueOf(f11)});
            return;
        }
        int i10 = (int) (f10 - this.f4992a);
        int i11 = (int) (f11 - this.f4993b);
        this.f4992a = (int) f10;
        this.f4993b = (int) f11;
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (!d(i11, this.f4977k)) {
            this.f4975i = this.f4993b;
        }
        if (!d(i10, this.f4976j)) {
            this.f4974h = this.f4992a;
        }
        int i12 = this.f4992a;
        int i13 = i12 - this.f4974h;
        int i14 = this.f4993b;
        int i15 = i14 - this.f4975i;
        this.f4976j = i10;
        this.f4977k = i11;
        a(i12, i14, i10, i11, i13, i15);
        this.f4997f.a(AHEAnimationStatus.SCROLL_SCROLLING, this.f4998g);
    }
}
