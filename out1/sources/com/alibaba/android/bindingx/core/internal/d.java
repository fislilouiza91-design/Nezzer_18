package com.alibaba.android.bindingx.core.internal;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends AbstractEventHandler implements o.a {
    public w A;
    public w B;
    public a C;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9048n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public double f9049o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double f9050p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double f9051q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public double f9052r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public double f9053s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public double f9054t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public o f9055u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public p f9056v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public p f9057w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p f9058x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f9059y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public LinkedList<Double> f9060z;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f9061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f9062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f9063c;
    }

    public static void u(LinkedList linkedList) {
        int size = linkedList.size();
        if (size > 1) {
            for (int i10 = 1; i10 < size; i10++) {
                int i11 = i10 - 1;
                if (linkedList.get(i11) != null && linkedList.get(i10) != null) {
                    if (((Double) linkedList.get(i10)).doubleValue() - ((Double) linkedList.get(i11)).doubleValue() < -180) {
                        double d10 = 360;
                        linkedList.set(i10, Double.valueOf(((Math.floor(((Double) linkedList.get(i11)).doubleValue() / d10) + 1.0d) * d10) + ((Double) linkedList.get(i10)).doubleValue()));
                    }
                    if (((Double) linkedList.get(i10)).doubleValue() - ((Double) linkedList.get(i11)).doubleValue() > 180) {
                        linkedList.set(i10, Double.valueOf(((Double) linkedList.get(i10)).doubleValue() - ((double) 360)));
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0199 A[Catch: Exception -> 0x01fa, TryCatch #0 {Exception -> 0x01fa, blocks: (B:55:0x0195, B:57:0x0199, B:58:0x01ce, B:60:0x01f0), top: B:63:0x0195 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01f0 A[Catch: Exception -> 0x01fa, TRY_LEAVE, TryCatch #0 {Exception -> 0x01fa, blocks: (B:55:0x0195, B:57:0x0199, B:58:0x01ce, B:60:0x01f0), top: B:63:0x0195 }] */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    @Override // com.alibaba.android.bindingx.core.internal.o.a
    public final void a(double d10, double d11, double d12) {
        double d13;
        double d14;
        double d15;
        double d16;
        double d17;
        double d18;
        double d19;
        double dRound = Math.round(d10);
        double dRound2 = Math.round(d11);
        double dRound3 = Math.round(d12);
        if (dRound == this.f9052r && dRound2 == this.f9053s && dRound3 == this.f9054t) {
            return;
        }
        if (!this.f9048n) {
            this.f9048n = true;
            t("start", dRound, dRound2, dRound3, new Object[0]);
            this.f9049o = dRound;
            this.f9050p = dRound2;
            this.f9051q = dRound3;
        }
        try {
            if (!"2d".equals(this.f9059y)) {
                d13 = dRound2;
                d14 = dRound3;
                if ("3d".equals(this.f9059y)) {
                    if (this.f9058x != null) {
                        LinkedList<Double> linkedList = this.f9060z;
                        linkedList.add(Double.valueOf(dRound));
                        if (linkedList.size() > 5) {
                            linkedList.removeFirst();
                        }
                        u(linkedList);
                        r rVarA = this.f9058x.a(d13, d14, (linkedList.get(linkedList.size() - 1).doubleValue() - this.f9049o) % 360.0d);
                        d15 = d13;
                        d16 = d14;
                        if (Double.isNaN(rVarA.f9130a) || Double.isNaN(rVarA.f9131b) || Double.isNaN(rVarA.f9132c) || Double.isInfinite(rVarA.f9130a) || Double.isInfinite(rVarA.f9131b) || Double.isInfinite(rVarA.f9132c)) {
                            return;
                        }
                        double d20 = rVarA.f9130a;
                        a aVar = this.C;
                        aVar.f9061a = d20;
                        aVar.f9062b = rVarA.f9131b;
                        aVar.f9063c = rVarA.f9132c;
                    }
                    a aVar2 = this.C;
                    d17 = aVar2.f9061a;
                    d18 = aVar2.f9062b;
                    d19 = aVar2.f9063c;
                    this.f9052r = dRound;
                    this.f9053s = d15;
                    this.f9054t = d16;
                    if (rh.g.f15682a) {
                        String.format(Locale.getDefault(), "[OrientationHandler] orientation changed. (alpha:%f,beta:%f,gamma:%f,x:%f,y:%f,z:%f)", Double.valueOf(dRound), Double.valueOf(d15), Double.valueOf(d16), Double.valueOf(d17), Double.valueOf(d18), Double.valueOf(d19));
                    }
                    JSMath.applyOrientationValuesToScope(this.f9024d, dRound, d15, d16, this.f9049o, this.f9050p, this.f9051q, d17, d18, d19);
                    if (q(this.f9030j, this.f9024d)) {
                        return;
                    }
                    p("orientation", this.f9021a, this.f9024d);
                    return;
                }
                return;
            }
            if (this.f9056v == null || this.f9057w == null) {
                d13 = dRound2;
                d14 = dRound3;
            } else {
                LinkedList<Double> linkedList2 = this.f9060z;
                linkedList2.add(Double.valueOf(dRound));
                if (linkedList2.size() > 5) {
                    linkedList2.removeFirst();
                }
                u(linkedList2);
                double dDoubleValue = (linkedList2.get(linkedList2.size() - 1).doubleValue() - this.f9049o) % 360.0d;
                d13 = dRound2;
                d14 = dRound3;
                r rVarA2 = this.f9056v.a(d13, d14, dDoubleValue);
                r rVarA3 = this.f9057w.a(d13, d14, dDoubleValue);
                w wVar = this.A;
                wVar.f9155a = 0.0d;
                wVar.f9156b = 0.0d;
                wVar.f9157c = 1.0d;
                wVar.a(rVarA2);
                w wVar2 = this.B;
                wVar2.f9155a = 0.0d;
                wVar2.f9156b = 1.0d;
                wVar2.f9157c = 1.0d;
                wVar2.a(rVarA3);
                double degrees = Math.toDegrees(Math.acos(wVar.f9155a)) - 90.0d;
                double degrees2 = Math.toDegrees(Math.acos(wVar2.f9156b)) - 90.0d;
                if (Double.isNaN(degrees) || Double.isNaN(degrees2) || Double.isInfinite(degrees) || Double.isInfinite(degrees2)) {
                    return;
                }
                double dRound4 = Math.round(degrees);
                double dRound5 = Math.round(degrees2);
                a aVar3 = this.C;
                aVar3.f9061a = dRound4;
                aVar3.f9062b = dRound5;
            }
            if (rh.g.f15682a) {
                String.format(Locale.getDefault(), "[OrientationHandler] orientation changed. (alpha:%f,beta:%f,gamma:%f,x:%f,y:%f,z:%f)", Double.valueOf(dRound), Double.valueOf(d15), Double.valueOf(d16), Double.valueOf(d17), Double.valueOf(d18), Double.valueOf(d19));
            }
            JSMath.applyOrientationValuesToScope(this.f9024d, dRound, d15, d16, this.f9049o, this.f9050p, this.f9051q, d17, d18, d19);
            if (q(this.f9030j, this.f9024d)) {
                p("orientation", this.f9021a, this.f9024d);
                return;
            }
            return;
        } catch (Exception unused) {
            return;
        }
        d15 = d13;
        d16 = d14;
        a aVar4 = this.C;
        d17 = aVar4.f9061a;
        d18 = aVar4.f9062b;
        d19 = aVar4.f9063c;
        this.f9052r = dRound;
        this.f9053s = d15;
        this.f9054t = d16;
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler, rh.e
    public final void g(@NonNull String str, @Nullable Map map, @Nullable m mVar, @NonNull List list, @Nullable com.twitter.sdk.android.core.g gVar) {
        String lowerCase;
        super.g(str, map, mVar, list, gVar);
        if (map != null) {
            String str2 = (String) map.get("sceneType");
            lowerCase = TextUtils.isEmpty(str2) ? "2d" : str2.toLowerCase();
        } else {
            lowerCase = null;
        }
        if (TextUtils.isEmpty(lowerCase) || (!"2d".equals(lowerCase) && !"3d".equals(lowerCase))) {
            lowerCase = "2d";
        }
        this.f9059y = lowerCase;
        if ("2d".equals(lowerCase)) {
            this.f9056v = new p(null, Double.valueOf(90.0d), null);
            this.f9057w = new p(Double.valueOf(0.0d), null, Double.valueOf(90.0d));
        } else if ("3d".equals(lowerCase)) {
            this.f9058x = new p(null, null, null);
        }
    }

    @Override // rh.e
    public final boolean h(@NonNull String str) {
        o();
        o oVar = this.f9055u;
        if (oVar == null) {
            return false;
        }
        t("end", this.f9052r, this.f9053s, this.f9054t, new Object[0]);
        ArrayList<o.a> arrayList = oVar.f9115o;
        if (arrayList != null) {
            return arrayList.remove(this);
        }
        return false;
    }

    @Override // rh.e
    public final boolean l(@NonNull String str) {
        boolean zD;
        o oVar = this.f9055u;
        if (oVar == null) {
            return false;
        }
        ArrayList<o.a> arrayList = oVar.f9115o;
        if (arrayList != null && !arrayList.contains(this)) {
            arrayList.add(this);
        }
        if (!oVar.f9114n) {
            Set<Integer> set = oVar.f9111k;
            if (set == null) {
                if (oVar.f9106f == null) {
                    oVar.f9106f = new float[9];
                }
                if (oVar.f9107g == null) {
                    oVar.f9107g = new double[3];
                }
                if (oVar.f9105e == null) {
                    oVar.f9105e = new float[4];
                }
                Iterator it = oVar.f9110j.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        oVar.f9114n = true;
                        oVar.f9111k = null;
                        oVar.f9106f = null;
                        oVar.f9107g = null;
                        zD = false;
                        break;
                    }
                    Set<Integer> set2 = (Set) it.next();
                    oVar.f9111k = set2;
                    if (oVar.d(set2)) {
                        zD = true;
                        break;
                    }
                }
            } else {
                zD = oVar.d(set);
            }
        } else {
            zD = false;
            break;
        }
        if (zD) {
            oVar.f9112l = true;
            oVar.f9113m = oVar.f9111k == o.f9100t;
        }
        return zD;
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler, rh.e
    public final void onDestroy() {
        super.onDestroy();
        o oVar = this.f9055u;
        if (oVar != null) {
            ArrayList<o.a> arrayList = oVar.f9115o;
            if (arrayList != null) {
                arrayList.remove(this);
            }
            o oVar2 = this.f9055u;
            oVar2.getClass();
            oVar2.e(new HashSet(oVar2.f9109i));
            oVar2.f9112l = false;
            oVar2.f9113m = false;
        }
        if (this.f9021a != null) {
            this.f9021a.clear();
            this.f9021a = null;
        }
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public final void r(@NonNull Map<String, Object> map) {
        t("exit", ((Double) map.get("alpha")).doubleValue(), ((Double) map.get("beta")).doubleValue(), ((Double) map.get("gamma")).doubleValue(), new Object[0]);
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public final void s(String str, @NonNull Map<String, Object> map) {
        t("interceptor", ((Double) map.get("alpha")).doubleValue(), ((Double) map.get("beta")).doubleValue(), ((Double) map.get("gamma")).doubleValue(), Collections.singletonMap("interceptor", str));
    }

    public final void t(String str, double d10, double d11, double d12, Object... objArr) {
        if (this.f9023c != null) {
            HashMap mapB = androidx.appcompat.widget.k.b("state", str);
            mapB.put("alpha", Double.valueOf(d10));
            mapB.put("beta", Double.valueOf(d11));
            mapB.put("gamma", Double.valueOf(d12));
            mapB.put("token", this.f9027g);
            if (objArr.length > 0) {
                Object obj = objArr[0];
                if (obj instanceof Map) {
                    mapB.putAll((Map) obj);
                }
            }
            this.f9023c.a(mapB);
        }
    }
}
