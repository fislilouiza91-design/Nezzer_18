package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.ConstraintAttribute;
import com.alibaba.fastjson.parser.JSONToken;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f978e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f979f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f980g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f981h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f982i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f983j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f984k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f985l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f986m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f987n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f988o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f989p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f990q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f991r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f992s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f993t = 0.0f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseIntArray f994a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f994a = sparseIntArray;
            sparseIntArray.append(0, 1);
            sparseIntArray.append(9, 2);
            sparseIntArray.append(5, 4);
            sparseIntArray.append(6, 5);
            sparseIntArray.append(7, 6);
            sparseIntArray.append(3, 7);
            sparseIntArray.append(15, 8);
            sparseIntArray.append(14, 9);
            sparseIntArray.append(13, 10);
            sparseIntArray.append(11, 12);
            sparseIntArray.append(10, 13);
            sparseIntArray.append(4, 14);
            sparseIntArray.append(1, 15);
            sparseIntArray.append(2, 16);
            sparseIntArray.append(8, 17);
            sparseIntArray.append(12, 18);
            sparseIntArray.append(18, 20);
            sparseIntArray.append(17, 21);
            sparseIntArray.append(19, 19);
        }
    }

    public l() {
        this.f910d = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public final void a(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f979f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f980g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f981h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f982i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f983j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f987n)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f988o)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f989p)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f984k)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f985l)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f986m)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f990q)) {
            hashSet.add("progress");
        }
        if (this.f910d.size() > 0) {
            Iterator<String> it = this.f910d.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + it.next());
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.Q1);
        SparseIntArray sparseIntArray = a.f994a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f994a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f979f = typedArrayObtainStyledAttributes.getFloat(index, this.f979f);
                    break;
                case 2:
                    this.f980g = typedArrayObtainStyledAttributes.getDimension(index, this.f980g);
                    break;
                case 3:
                case 11:
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
                case 4:
                    this.f981h = typedArrayObtainStyledAttributes.getFloat(index, this.f981h);
                    break;
                case 5:
                    this.f982i = typedArrayObtainStyledAttributes.getFloat(index, this.f982i);
                    break;
                case 6:
                    this.f983j = typedArrayObtainStyledAttributes.getFloat(index, this.f983j);
                    break;
                case 7:
                    this.f985l = typedArrayObtainStyledAttributes.getFloat(index, this.f985l);
                    break;
                case 8:
                    this.f984k = typedArrayObtainStyledAttributes.getFloat(index, this.f984k);
                    break;
                case 9:
                    typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 10:
                    if (MotionLayout.IS_IN_EDIT_MODE) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f908b);
                        this.f908b = resourceId;
                        if (resourceId == -1) {
                            this.f909c = typedArrayObtainStyledAttributes.getString(index);
                        }
                    } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f909c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.f908b = typedArrayObtainStyledAttributes.getResourceId(index, this.f908b);
                    }
                    break;
                case 12:
                    this.f907a = typedArrayObtainStyledAttributes.getInt(index, this.f907a);
                    break;
                case JSONToken.RBRACE /* 13 */:
                    this.f978e = typedArrayObtainStyledAttributes.getInteger(index, this.f978e);
                    break;
                case JSONToken.LBRACKET /* 14 */:
                    this.f986m = typedArrayObtainStyledAttributes.getFloat(index, this.f986m);
                    break;
                case 15:
                    this.f987n = typedArrayObtainStyledAttributes.getDimension(index, this.f987n);
                    break;
                case 16:
                    this.f988o = typedArrayObtainStyledAttributes.getDimension(index, this.f988o);
                    break;
                case JSONToken.COLON /* 17 */:
                    this.f989p = typedArrayObtainStyledAttributes.getDimension(index, this.f989p);
                    break;
                case 18:
                    this.f990q = typedArrayObtainStyledAttributes.getFloat(index, this.f990q);
                    break;
                case 19:
                    this.f991r = typedArrayObtainStyledAttributes.getInt(index, this.f991r);
                    break;
                case 20:
                    this.f992s = typedArrayObtainStyledAttributes.getFloat(index, this.f992s);
                    break;
                case JSONToken.SET /* 21 */:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 5) {
                        this.f993t = typedArrayObtainStyledAttributes.getDimension(index, this.f993t);
                    } else {
                        this.f993t = typedArrayObtainStyledAttributes.getFloat(index, this.f993t);
                    }
                    break;
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public final void c(HashMap<String, Integer> map) {
        if (this.f978e == -1) {
            return;
        }
        if (!Float.isNaN(this.f979f)) {
            map.put("alpha", Integer.valueOf(this.f978e));
        }
        if (!Float.isNaN(this.f980g)) {
            map.put("elevation", Integer.valueOf(this.f978e));
        }
        if (!Float.isNaN(this.f981h)) {
            map.put("rotation", Integer.valueOf(this.f978e));
        }
        if (!Float.isNaN(this.f982i)) {
            map.put("rotationX", Integer.valueOf(this.f978e));
        }
        if (!Float.isNaN(this.f983j)) {
            map.put("rotationY", Integer.valueOf(this.f978e));
        }
        if (!Float.isNaN(this.f987n)) {
            map.put("translationX", Integer.valueOf(this.f978e));
        }
        if (!Float.isNaN(this.f988o)) {
            map.put("translationY", Integer.valueOf(this.f978e));
        }
        if (!Float.isNaN(this.f989p)) {
            map.put("translationZ", Integer.valueOf(this.f978e));
        }
        if (!Float.isNaN(this.f984k)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f978e));
        }
        if (!Float.isNaN(this.f985l)) {
            map.put("scaleX", Integer.valueOf(this.f978e));
        }
        if (!Float.isNaN(this.f985l)) {
            map.put("scaleY", Integer.valueOf(this.f978e));
        }
        if (!Float.isNaN(this.f990q)) {
            map.put("progress", Integer.valueOf(this.f978e));
        }
        if (this.f910d.size() > 0) {
            Iterator<String> it = this.f910d.keySet().iterator();
            while (it.hasNext()) {
                map.put(android.taobao.windvane.embed.a.c("CUSTOM,", it.next()), Integer.valueOf(this.f978e));
            }
        }
    }

    public final void d(HashMap<String, t> map) {
        for (String str : map.keySet()) {
            t tVar = map.get(str);
            if (!str.startsWith("CUSTOM")) {
                switch (str) {
                    case "rotationX":
                        if (Float.isNaN(this.f982i)) {
                            break;
                        } else {
                            tVar.c(this.f907a, this.f982i, this.f992s, this.f991r, this.f993t);
                            break;
                        }
                        break;
                    case "rotationY":
                        if (Float.isNaN(this.f983j)) {
                            break;
                        } else {
                            tVar.c(this.f907a, this.f983j, this.f992s, this.f991r, this.f993t);
                            break;
                        }
                        break;
                    case "translationX":
                        if (Float.isNaN(this.f987n)) {
                            break;
                        } else {
                            tVar.c(this.f907a, this.f987n, this.f992s, this.f991r, this.f993t);
                            break;
                        }
                        break;
                    case "translationY":
                        if (Float.isNaN(this.f988o)) {
                            break;
                        } else {
                            tVar.c(this.f907a, this.f988o, this.f992s, this.f991r, this.f993t);
                            break;
                        }
                        break;
                    case "translationZ":
                        if (Float.isNaN(this.f989p)) {
                            break;
                        } else {
                            tVar.c(this.f907a, this.f989p, this.f992s, this.f991r, this.f993t);
                            break;
                        }
                        break;
                    case "progress":
                        if (Float.isNaN(this.f990q)) {
                            break;
                        } else {
                            tVar.c(this.f907a, this.f990q, this.f992s, this.f991r, this.f993t);
                            break;
                        }
                        break;
                    case "scaleX":
                        if (Float.isNaN(this.f985l)) {
                            break;
                        } else {
                            tVar.c(this.f907a, this.f985l, this.f992s, this.f991r, this.f993t);
                            break;
                        }
                        break;
                    case "scaleY":
                        if (Float.isNaN(this.f986m)) {
                            break;
                        } else {
                            tVar.c(this.f907a, this.f986m, this.f992s, this.f991r, this.f993t);
                            break;
                        }
                        break;
                    case "rotation":
                        if (Float.isNaN(this.f981h)) {
                            break;
                        } else {
                            tVar.c(this.f907a, this.f981h, this.f992s, this.f991r, this.f993t);
                            break;
                        }
                        break;
                    case "elevation":
                        if (Float.isNaN(this.f980g)) {
                            break;
                        } else {
                            tVar.c(this.f907a, this.f980g, this.f992s, this.f991r, this.f993t);
                            break;
                        }
                        break;
                    case "transitionPathRotate":
                        if (Float.isNaN(this.f984k)) {
                            break;
                        } else {
                            tVar.c(this.f907a, this.f984k, this.f992s, this.f991r, this.f993t);
                            break;
                        }
                        break;
                    case "alpha":
                        if (Float.isNaN(this.f979f)) {
                            break;
                        } else {
                            tVar.c(this.f907a, this.f979f, this.f992s, this.f991r, this.f993t);
                            break;
                        }
                        break;
                }
            } else {
                ConstraintAttribute constraintAttribute = this.f910d.get(str.substring(7));
                if (constraintAttribute != null) {
                    t.b bVar = (t.b) tVar;
                    int i10 = this.f907a;
                    float f10 = this.f992s;
                    int i11 = this.f991r;
                    float f11 = this.f993t;
                    bVar.f1132l.append(i10, constraintAttribute);
                    bVar.f1133m.append(i10, new float[]{f10, f11});
                    bVar.f1122b = Math.max(bVar.f1122b, i11);
                }
            }
        }
    }
}
