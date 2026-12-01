package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f971i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f972j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f973k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f974l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f975m;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseIntArray f976a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f976a = sparseIntArray;
            sparseIntArray.append(4, 1);
            sparseIntArray.append(2, 2);
            sparseIntArray.append(11, 3);
            sparseIntArray.append(0, 4);
            sparseIntArray.append(1, 5);
            sparseIntArray.append(8, 6);
            sparseIntArray.append(9, 7);
            sparseIntArray.append(3, 9);
            sparseIntArray.append(10, 8);
            sparseIntArray.append(7, 11);
            sparseIntArray.append(6, 12);
            sparseIntArray.append(5, 10);
        }
    }

    public j() {
        this.f977e = -1;
        this.f968f = null;
        this.f969g = -1;
        this.f970h = 0;
        this.f971i = Float.NaN;
        this.f972j = Float.NaN;
        this.f973k = Float.NaN;
        this.f974l = Float.NaN;
        this.f975m = 0;
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.P1);
        SparseIntArray sparseIntArray = a.f976a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f976a;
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
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f968f = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.f968f = j1.c.f14119c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    this.f977e = typedArrayObtainStyledAttributes.getInteger(index, this.f977e);
                    break;
                case 5:
                    this.f970h = typedArrayObtainStyledAttributes.getInt(index, this.f970h);
                    break;
                case 6:
                    this.f973k = typedArrayObtainStyledAttributes.getFloat(index, this.f973k);
                    break;
                case 7:
                    this.f974l = typedArrayObtainStyledAttributes.getFloat(index, this.f974l);
                    break;
                case 8:
                    float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f972j);
                    this.f971i = f10;
                    this.f972j = f10;
                    break;
                case 9:
                    this.f975m = typedArrayObtainStyledAttributes.getInt(index, this.f975m);
                    break;
                case 10:
                    this.f969g = typedArrayObtainStyledAttributes.getInt(index, this.f969g);
                    break;
                case 11:
                    this.f971i = typedArrayObtainStyledAttributes.getFloat(index, this.f971i);
                    break;
                case 12:
                    this.f972j = typedArrayObtainStyledAttributes.getFloat(index, this.f972j);
                    break;
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
            }
        }
    }
}
