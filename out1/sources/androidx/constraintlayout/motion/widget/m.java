package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m extends c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Method f1007q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Method f1008r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Method f1009s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f1010t;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f995e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f996f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f997g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f998h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f999i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1000j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f1001k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f1002l = 0.1f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1003m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1004n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1005o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1006p = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1011u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f1012v = new RectF();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RectF f1013w = new RectF();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SparseIntArray f1014a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1014a = sparseIntArray;
            sparseIntArray.append(0, 8);
            sparseIntArray.append(4, 4);
            sparseIntArray.append(5, 1);
            sparseIntArray.append(6, 2);
            sparseIntArray.append(1, 7);
            sparseIntArray.append(7, 6);
            sparseIntArray.append(9, 5);
            sparseIntArray.append(3, 9);
            sparseIntArray.append(2, 10);
            sparseIntArray.append(8, 11);
        }
    }

    public m() {
        this.f910d = new HashMap<>();
    }

    public static void d(RectF rectF, View view, boolean z10) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z10) {
            view.getMatrix().mapRect(rectF);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public final void a(HashSet<String> hashSet) {
    }

    @Override // androidx.constraintlayout.motion.widget.c
    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.R1);
        SparseIntArray sparseIntArray = a.f1014a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            SparseIntArray sparseIntArray2 = a.f1014a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f997g = typedArrayObtainStyledAttributes.getString(index);
                    continue;
                    break;
                case 2:
                    this.f998h = typedArrayObtainStyledAttributes.getString(index);
                    continue;
                    break;
                case 4:
                    this.f995e = typedArrayObtainStyledAttributes.getString(index);
                    continue;
                    break;
                case 5:
                    this.f1002l = typedArrayObtainStyledAttributes.getFloat(index, this.f1002l);
                    continue;
                    break;
                case 6:
                    this.f999i = typedArrayObtainStyledAttributes.getResourceId(index, this.f999i);
                    continue;
                    break;
                case 7:
                    if (MotionLayout.IS_IN_EDIT_MODE) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f908b);
                        this.f908b = resourceId;
                        if (resourceId == -1) {
                            this.f909c = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            continue;
                        }
                    } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f909c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.f908b = typedArrayObtainStyledAttributes.getResourceId(index, this.f908b);
                    }
                    break;
                case 8:
                    int integer = typedArrayObtainStyledAttributes.getInteger(index, this.f907a);
                    this.f907a = integer;
                    this.f1006p = (integer + 0.5f) / 100.0f;
                    continue;
                    break;
                case 9:
                    this.f1000j = typedArrayObtainStyledAttributes.getResourceId(index, this.f1000j);
                    continue;
                    break;
                case 10:
                    this.f1011u = typedArrayObtainStyledAttributes.getBoolean(index, this.f1011u);
                    continue;
                    break;
                case 11:
                    this.f996f = typedArrayObtainStyledAttributes.getResourceId(index, this.f996f);
                    break;
            }
            Integer.toHexString(index);
            sparseIntArray2.get(index);
        }
    }
}
