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
public final class f extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f928e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f929f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f930g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f931h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f932i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f933j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f934k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f935l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f936m = Float.NaN;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f937n = Float.NaN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f938o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f939p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f940q = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f941r = Float.NaN;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f942s = Float.NaN;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f943t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f944u = Float.NaN;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseIntArray f945a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f945a = sparseIntArray;
            sparseIntArray.append(13, 1);
            sparseIntArray.append(11, 2);
            sparseIntArray.append(14, 3);
            sparseIntArray.append(10, 4);
            sparseIntArray.append(18, 5);
            sparseIntArray.append(17, 6);
            sparseIntArray.append(16, 7);
            sparseIntArray.append(19, 8);
            sparseIntArray.append(0, 9);
            sparseIntArray.append(9, 10);
            sparseIntArray.append(5, 11);
            sparseIntArray.append(6, 12);
            sparseIntArray.append(7, 13);
            sparseIntArray.append(15, 14);
            sparseIntArray.append(3, 15);
            sparseIntArray.append(4, 16);
            sparseIntArray.append(1, 17);
            sparseIntArray.append(2, 18);
            sparseIntArray.append(8, 19);
            sparseIntArray.append(12, 20);
        }
    }

    public f() {
        this.f910d = new HashMap<>();
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public final void a(HashSet<String> hashSet) {
        if (!Float.isNaN(this.f934k)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f935l)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f936m)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f938o)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f939p)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f940q)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f941r)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f937n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f942s)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f943t)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f944u)) {
            hashSet.add("translationZ");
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.O1);
        SparseIntArray sparseIntArray = a.f945a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f945a;
            switch (sparseIntArray2.get(index)) {
                case 1:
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
                case 2:
                    this.f907a = typedArrayObtainStyledAttributes.getInt(index, this.f907a);
                    break;
                case 3:
                    typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 4:
                    this.f928e = typedArrayObtainStyledAttributes.getInteger(index, this.f928e);
                    break;
                case 5:
                    this.f929f = typedArrayObtainStyledAttributes.getInt(index, this.f929f);
                    break;
                case 6:
                    this.f930g = typedArrayObtainStyledAttributes.getFloat(index, this.f930g);
                    break;
                case 7:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 5) {
                        this.f931h = typedArrayObtainStyledAttributes.getDimension(index, this.f931h);
                    } else {
                        this.f931h = typedArrayObtainStyledAttributes.getFloat(index, this.f931h);
                    }
                    break;
                case 8:
                    this.f933j = typedArrayObtainStyledAttributes.getInt(index, this.f933j);
                    break;
                case 9:
                    this.f934k = typedArrayObtainStyledAttributes.getFloat(index, this.f934k);
                    break;
                case 10:
                    this.f935l = typedArrayObtainStyledAttributes.getDimension(index, this.f935l);
                    break;
                case 11:
                    this.f936m = typedArrayObtainStyledAttributes.getFloat(index, this.f936m);
                    break;
                case 12:
                    this.f938o = typedArrayObtainStyledAttributes.getFloat(index, this.f938o);
                    break;
                case JSONToken.RBRACE /* 13 */:
                    this.f939p = typedArrayObtainStyledAttributes.getFloat(index, this.f939p);
                    break;
                case JSONToken.LBRACKET /* 14 */:
                    this.f937n = typedArrayObtainStyledAttributes.getFloat(index, this.f937n);
                    break;
                case 15:
                    this.f940q = typedArrayObtainStyledAttributes.getFloat(index, this.f940q);
                    break;
                case 16:
                    this.f941r = typedArrayObtainStyledAttributes.getFloat(index, this.f941r);
                    break;
                case JSONToken.COLON /* 17 */:
                    this.f942s = typedArrayObtainStyledAttributes.getDimension(index, this.f942s);
                    break;
                case 18:
                    this.f943t = typedArrayObtainStyledAttributes.getDimension(index, this.f943t);
                    break;
                case 19:
                    this.f944u = typedArrayObtainStyledAttributes.getDimension(index, this.f944u);
                    break;
                case 20:
                    this.f932i = typedArrayObtainStyledAttributes.getFloat(index, this.f932i);
                    break;
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    public final void d(HashMap<String, h> map) {
        float f10;
        for (String str : map.keySet()) {
            if (str.startsWith("CUSTOM")) {
                ConstraintAttribute constraintAttribute = this.f910d.get(str.substring(7));
                if (constraintAttribute != null) {
                    if (constraintAttribute.f1430b == ConstraintAttribute.AttributeType.FLOAT_TYPE) {
                        h hVar = map.get(str);
                        int i10 = this.f907a;
                        int i11 = this.f929f;
                        int i12 = this.f933j;
                        hVar.f951f.add(new h.o(this.f930g, this.f931h, constraintAttribute.b(), i10));
                        if (i12 != -1) {
                            hVar.f950e = i12;
                        }
                        hVar.f949d = i11;
                        hVar.f947b = constraintAttribute;
                    }
                }
            } else {
                switch (str) {
                    case "rotationX":
                        f10 = this.f938o;
                        break;
                    case "rotationY":
                        f10 = this.f939p;
                        break;
                    case "translationX":
                        f10 = this.f942s;
                        break;
                    case "translationY":
                        f10 = this.f943t;
                        break;
                    case "translationZ":
                        f10 = this.f944u;
                        break;
                    case "progress":
                        f10 = this.f932i;
                        break;
                    case "scaleX":
                        f10 = this.f940q;
                        break;
                    case "scaleY":
                        f10 = this.f941r;
                        break;
                    case "rotation":
                        f10 = this.f936m;
                        break;
                    case "elevation":
                        f10 = this.f935l;
                        break;
                    case "transitionPathRotate":
                        f10 = this.f937n;
                        break;
                    case "alpha":
                        f10 = this.f934k;
                        break;
                    case "waveOffset":
                        f10 = this.f931h;
                        break;
                    default:
                        f10 = Float.NaN;
                        break;
                }
                if (!Float.isNaN(f10)) {
                    h hVar2 = map.get(str);
                    int i13 = this.f907a;
                    int i14 = this.f929f;
                    int i15 = this.f933j;
                    hVar2.f951f.add(new h.o(this.f930g, this.f931h, f10, i13));
                    if (i15 != -1) {
                        hVar2.f950e = i15;
                    }
                    hVar2.f949d = i14;
                }
            }
        }
    }
}
