package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import com.alibaba.fastjson.parser.JSONToken;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f911e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f912f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f913g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f914h = Float.NaN;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f915i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f916j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f917k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f918l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f919m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f920n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f921o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f922p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f923q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f924r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f925s = Float.NaN;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseIntArray f926a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f926a = sparseIntArray;
            sparseIntArray.append(0, 1);
            sparseIntArray.append(11, 2);
            sparseIntArray.append(7, 4);
            sparseIntArray.append(8, 5);
            sparseIntArray.append(9, 6);
            sparseIntArray.append(1, 19);
            sparseIntArray.append(2, 20);
            sparseIntArray.append(5, 7);
            sparseIntArray.append(17, 8);
            sparseIntArray.append(16, 9);
            sparseIntArray.append(15, 10);
            sparseIntArray.append(13, 12);
            sparseIntArray.append(12, 13);
            sparseIntArray.append(6, 14);
            sparseIntArray.append(3, 15);
            sparseIntArray.append(4, 16);
            sparseIntArray.append(10, 17);
            sparseIntArray.append(14, 18);
        }
    }

    public d() {
        this.f910d = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public final void a(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f912f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f913g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f914h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f915i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f916j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f917k)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f918l)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f922p)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f923q)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f924r)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f919m)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f920n)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f921o)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f925s)) {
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.N1);
        SparseIntArray sparseIntArray = a.f926a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f926a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f912f = typedArrayObtainStyledAttributes.getFloat(index, this.f912f);
                    break;
                case 2:
                    this.f913g = typedArrayObtainStyledAttributes.getDimension(index, this.f913g);
                    break;
                case 3:
                case 11:
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
                case 4:
                    this.f914h = typedArrayObtainStyledAttributes.getFloat(index, this.f914h);
                    break;
                case 5:
                    this.f915i = typedArrayObtainStyledAttributes.getFloat(index, this.f915i);
                    break;
                case 6:
                    this.f916j = typedArrayObtainStyledAttributes.getFloat(index, this.f916j);
                    break;
                case 7:
                    this.f920n = typedArrayObtainStyledAttributes.getFloat(index, this.f920n);
                    break;
                case 8:
                    this.f919m = typedArrayObtainStyledAttributes.getFloat(index, this.f919m);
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
                    this.f911e = typedArrayObtainStyledAttributes.getInteger(index, this.f911e);
                    break;
                case JSONToken.LBRACKET /* 14 */:
                    this.f921o = typedArrayObtainStyledAttributes.getFloat(index, this.f921o);
                    break;
                case 15:
                    this.f922p = typedArrayObtainStyledAttributes.getDimension(index, this.f922p);
                    break;
                case 16:
                    this.f923q = typedArrayObtainStyledAttributes.getDimension(index, this.f923q);
                    break;
                case JSONToken.COLON /* 17 */:
                    this.f924r = typedArrayObtainStyledAttributes.getDimension(index, this.f924r);
                    break;
                case 18:
                    this.f925s = typedArrayObtainStyledAttributes.getFloat(index, this.f925s);
                    break;
                case 19:
                    this.f917k = typedArrayObtainStyledAttributes.getDimension(index, this.f917k);
                    break;
                case 20:
                    this.f918l = typedArrayObtainStyledAttributes.getDimension(index, this.f918l);
                    break;
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public final void c(HashMap<String, Integer> map) {
        if (this.f911e == -1) {
            return;
        }
        if (!Float.isNaN(this.f912f)) {
            map.put("alpha", Integer.valueOf(this.f911e));
        }
        if (!Float.isNaN(this.f913g)) {
            map.put("elevation", Integer.valueOf(this.f911e));
        }
        if (!Float.isNaN(this.f914h)) {
            map.put("rotation", Integer.valueOf(this.f911e));
        }
        if (!Float.isNaN(this.f915i)) {
            map.put("rotationX", Integer.valueOf(this.f911e));
        }
        if (!Float.isNaN(this.f916j)) {
            map.put("rotationY", Integer.valueOf(this.f911e));
        }
        if (!Float.isNaN(this.f917k)) {
            map.put("transformPivotX", Integer.valueOf(this.f911e));
        }
        if (!Float.isNaN(this.f918l)) {
            map.put("transformPivotY", Integer.valueOf(this.f911e));
        }
        if (!Float.isNaN(this.f922p)) {
            map.put("translationX", Integer.valueOf(this.f911e));
        }
        if (!Float.isNaN(this.f923q)) {
            map.put("translationY", Integer.valueOf(this.f911e));
        }
        if (!Float.isNaN(this.f924r)) {
            map.put("translationZ", Integer.valueOf(this.f911e));
        }
        if (!Float.isNaN(this.f919m)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f911e));
        }
        if (!Float.isNaN(this.f920n)) {
            map.put("scaleX", Integer.valueOf(this.f911e));
        }
        if (!Float.isNaN(this.f921o)) {
            map.put("scaleY", Integer.valueOf(this.f911e));
        }
        if (!Float.isNaN(this.f925s)) {
            map.put("progress", Integer.valueOf(this.f911e));
        }
        if (this.f910d.size() > 0) {
            Iterator<String> it = this.f910d.keySet().iterator();
            while (it.hasNext()) {
                map.put(android.taobao.windvane.embed.a.c("CUSTOM,", it.next()), Integer.valueOf(this.f911e));
            }
        }
    }
}
