package androidx.constraintlayout.motion.widget;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n implements Comparable<n> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1017c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1015a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1016b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1018d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1019e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1020f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1021g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1022h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1023i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1024j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1025k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f1026l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1027m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1028n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f1029o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1030p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final LinkedHashMap<String, ConstraintAttribute> f1031q = new LinkedHashMap<>();

    public static boolean b(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) != Float.isNaN(f11);
        }
        return Math.abs(f10 - f11) > 1.0E-6f;
    }

    public final void a(int i10, HashMap map) {
        for (String str : map.keySet()) {
            s sVar = (s) map.get(str);
            str.getClass();
            switch (str) {
                case "rotationX":
                    sVar.b(Float.isNaN(this.f1020f) ? 0.0f : this.f1020f, i10);
                    break;
                case "rotationY":
                    sVar.b(Float.isNaN(this.f1021g) ? 0.0f : this.f1021g, i10);
                    break;
                case "translationX":
                    sVar.b(Float.isNaN(this.f1026l) ? 0.0f : this.f1026l, i10);
                    break;
                case "translationY":
                    sVar.b(Float.isNaN(this.f1027m) ? 0.0f : this.f1027m, i10);
                    break;
                case "translationZ":
                    sVar.b(Float.isNaN(this.f1028n) ? 0.0f : this.f1028n, i10);
                    break;
                case "progress":
                    sVar.b(Float.isNaN(this.f1030p) ? 0.0f : this.f1030p, i10);
                    break;
                case "scaleX":
                    sVar.b(Float.isNaN(this.f1022h) ? 1.0f : this.f1022h, i10);
                    break;
                case "scaleY":
                    sVar.b(Float.isNaN(this.f1023i) ? 1.0f : this.f1023i, i10);
                    break;
                case "transformPivotX":
                    sVar.b(Float.isNaN(this.f1024j) ? 0.0f : this.f1024j, i10);
                    break;
                case "transformPivotY":
                    sVar.b(Float.isNaN(this.f1025k) ? 0.0f : this.f1025k, i10);
                    break;
                case "rotation":
                    sVar.b(Float.isNaN(this.f1019e) ? 0.0f : this.f1019e, i10);
                    break;
                case "elevation":
                    sVar.b(Float.isNaN(this.f1018d) ? 0.0f : this.f1018d, i10);
                    break;
                case "transitionPathRotate":
                    sVar.b(Float.isNaN(this.f1029o) ? 0.0f : this.f1029o, i10);
                    break;
                case "alpha":
                    sVar.b(Float.isNaN(this.f1015a) ? 1.0f : this.f1015a, i10);
                    break;
                default:
                    if (!str.startsWith("CUSTOM")) {
                        break;
                    } else {
                        String str2 = str.split(",")[1];
                        LinkedHashMap<String, ConstraintAttribute> linkedHashMap = this.f1031q;
                        if (linkedHashMap.containsKey(str2)) {
                            ConstraintAttribute constraintAttribute = linkedHashMap.get(str2);
                            if (sVar instanceof s.b) {
                                ((s.b) sVar).f1118f.append(i10, constraintAttribute);
                            } else {
                                constraintAttribute.b();
                                Objects.toString(sVar);
                            }
                        }
                        break;
                    }
                    break;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(n nVar) {
        nVar.getClass();
        return Float.compare(0.0f, 0.0f);
    }

    public final void d(ConstraintWidget constraintWidget, androidx.constraintlayout.widget.b bVar, int i10) {
        constraintWidget.s();
        constraintWidget.t();
        androidx.constraintlayout.widget.b.a aVarH = bVar.h(i10);
        androidx.constraintlayout.widget.b.d dVar = aVarH.f1538b;
        int i11 = dVar.f1590c;
        this.f1016b = i11;
        int i12 = dVar.f1589b;
        this.f1017c = i12;
        this.f1015a = (i12 == 0 || i11 != 0) ? dVar.f1591d : 0.0f;
        androidx.constraintlayout.widget.b.e eVar = aVarH.f1541e;
        boolean z10 = eVar.f1605l;
        this.f1018d = eVar.f1606m;
        this.f1019e = eVar.f1595b;
        this.f1020f = eVar.f1596c;
        this.f1021g = eVar.f1597d;
        this.f1022h = eVar.f1598e;
        this.f1023i = eVar.f1599f;
        this.f1024j = eVar.f1600g;
        this.f1025k = eVar.f1601h;
        this.f1026l = eVar.f1602i;
        this.f1027m = eVar.f1603j;
        this.f1028n = eVar.f1604k;
        androidx.constraintlayout.widget.b.c cVar = aVarH.f1539c;
        j1.c.c(cVar.f1583c);
        this.f1029o = cVar.f1587g;
        this.f1030p = aVarH.f1538b.f1592e;
        for (String str : aVarH.f1542f.keySet()) {
            ConstraintAttribute constraintAttribute = aVarH.f1542f.get(str);
            if (constraintAttribute.f1430b != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.f1031q.put(str, constraintAttribute);
            }
        }
    }
}
