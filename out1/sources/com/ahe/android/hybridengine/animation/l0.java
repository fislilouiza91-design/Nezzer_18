package com.ahe.android.hybridengine.animation;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class l0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinkedList f4995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WeakReference<com.ahe.android.hybridengine.n> f4996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a.C0051a f4997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e0 f4998g;

    public final void a(int i10, int i11, int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1768722347")) {
            iSurgeon.surgeon$dispatch("-1768722347", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1896935713")) {
            iSurgeon2.surgeon$dispatch("-1896935713", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), "scroll"});
            return;
        }
        if (rh.g.f15682a) {
            String.format(Locale.getDefault(), "[ScrollHandler] scroll changed. (contentOffsetX:%d,contentOffsetY:%d,dx:%d,dy:%d,tdx:%d,tdy:%d)", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15));
        }
        this.f4992a = i10;
        this.f4993b = i11;
        if (!this.f4994c) {
            this.f4994c = true;
        }
        try {
            WeakReference<com.ahe.android.hybridengine.n> weakReference = this.f4996e;
            com.ahe.android.hybridengine.n nVar = weakReference != null ? weakReference.get() : null;
            if (this.f4995d == null || nVar == null) {
                return;
            }
            nVar.registerConstant("x", String.valueOf(i10));
            nVar.registerConstant("y", String.valueOf(i11));
            nVar.registerConstant("dx", String.valueOf(i12));
            nVar.registerConstant("dy", String.valueOf(i13));
            for (int i16 = 0; i16 < this.f4995d.size(); i16++) {
                k0 k0Var = (k0) this.f4995d.get(i16);
                Object objConsumeExpression = nVar.consumeExpression(k0Var.b(), k0Var.b());
                if (objConsumeExpression != null) {
                    c(k0Var.a(), objConsumeExpression, k0Var.c());
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void b(com.ahe.android.hybridengine.n nVar, e0 e0Var, a.C0051a c0051a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "12800636")) {
            iSurgeon.surgeon$dispatch("12800636", new Object[]{this, nVar, e0Var, c0051a});
            return;
        }
        AHEAnimationSpec aHEAnimationSpecD = e0Var.d();
        if (aHEAnimationSpecD == null || aHEAnimationSpecD.getAnimations() == null) {
            return;
        }
        JSONArray animations = aHEAnimationSpecD.getAnimations();
        LinkedList linkedList = this.f4995d;
        if (linkedList == null) {
            this.f4995d = new LinkedList();
        } else {
            linkedList.clear();
        }
        this.f4996e = new WeakReference<>(nVar);
        for (int i10 = 0; i10 < animations.size(); i10++) {
            this.f4995d.add(new k0(animations.getJSONObject(i10)));
        }
        this.f4997f = c0051a;
        this.f4998g = e0Var;
    }

    public abstract void c(JSONObject jSONObject, Object obj, String str);
}
