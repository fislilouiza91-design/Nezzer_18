package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final float[][] f1137v = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final float[][] f1138w = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1147i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1148j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1149k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float[] f1150l = new float[2];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1151m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1152n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final MotionLayout f1153o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f1154p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f1155q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f1156r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f1157s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1158t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f1159u;

    public w(Context context, MotionLayout motionLayout, XmlResourceParser xmlResourceParser) {
        this.f1139a = 0;
        this.f1140b = 0;
        this.f1141c = 0;
        this.f1142d = -1;
        this.f1143e = -1;
        this.f1144f = -1;
        this.f1145g = 0.5f;
        this.f1146h = 0.5f;
        this.f1147i = 0.0f;
        this.f1148j = 1.0f;
        this.f1154p = 4.0f;
        this.f1155q = 1.2f;
        this.f1156r = true;
        this.f1157s = 1.0f;
        this.f1158t = 0;
        this.f1159u = 10.0f;
        this.f1153o = motionLayout;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), com.aliexpress.app.d.J2);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 9) {
                this.f1142d = typedArrayObtainStyledAttributes.getResourceId(index, this.f1142d);
            } else if (index == 10) {
                int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f1139a);
                this.f1139a = i11;
                float[] fArr = f1137v[i11];
                this.f1146h = fArr[0];
                this.f1145g = fArr[1];
            } else if (index == 0) {
                int i12 = typedArrayObtainStyledAttributes.getInt(index, this.f1140b);
                this.f1140b = i12;
                float[] fArr2 = f1138w[i12];
                this.f1147i = fArr2[0];
                this.f1148j = fArr2[1];
            } else if (index == 5) {
                this.f1154p = typedArrayObtainStyledAttributes.getFloat(index, this.f1154p);
            } else if (index == 4) {
                this.f1155q = typedArrayObtainStyledAttributes.getFloat(index, this.f1155q);
            } else if (index == 6) {
                this.f1156r = typedArrayObtainStyledAttributes.getBoolean(index, this.f1156r);
            } else if (index == 1) {
                this.f1157s = typedArrayObtainStyledAttributes.getFloat(index, this.f1157s);
            } else if (index == 2) {
                this.f1159u = typedArrayObtainStyledAttributes.getFloat(index, this.f1159u);
            } else if (index == 11) {
                this.f1143e = typedArrayObtainStyledAttributes.getResourceId(index, this.f1143e);
            } else if (index == 8) {
                this.f1141c = typedArrayObtainStyledAttributes.getInt(index, this.f1141c);
            } else if (index == 7) {
                this.f1158t = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == 3) {
                this.f1144f = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final RectF a(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i10 = this.f1143e;
        if (i10 == -1 || (viewFindViewById = viewGroup.findViewById(i10)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    public final void b(boolean z10) {
        float[][] fArr = f1137v;
        float[][] fArr2 = f1138w;
        if (z10) {
            fArr2[4] = fArr2[3];
            fArr2[5] = fArr2[2];
            fArr[5] = fArr[2];
            fArr[6] = fArr[1];
        } else {
            fArr2[4] = fArr2[2];
            fArr2[5] = fArr2[3];
            fArr[5] = fArr[1];
            fArr[6] = fArr[2];
        }
        float[] fArr3 = fArr[this.f1139a];
        this.f1146h = fArr3[0];
        this.f1145g = fArr3[1];
        float[] fArr4 = fArr2[this.f1140b];
        this.f1147i = fArr4[0];
        this.f1148j = fArr4[1];
    }

    public final String toString() {
        return this.f1147i + " , " + this.f1148j;
    }
}
