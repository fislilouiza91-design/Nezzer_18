package x11;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f72637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f72638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GradientDrawable f72639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GradientDrawable f72640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f72641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f72642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f72643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f72644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f72645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f72646j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f72647k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f72648l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f72649m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f72650n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f72651o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f72652p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f72653q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f72654r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f72655s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f72656t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float[] f72657u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f72658v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f72659w;

    public b(Context context, View view, AttributeSet attributeSet) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f72639c = gradientDrawable;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.f72640d = gradientDrawable2;
        this.f72657u = new float[8];
        this.f72637a = view;
        this.f72638b = context;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        gradientDrawable.setOrientation(orientation);
        gradientDrawable2.setOrientation(orientation);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-844347980")) {
            iSurgeon.surgeon$dispatch("-844347980", new Object[]{this, context, attributeSet});
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25012e3);
            this.f72641e = typedArrayObtainStyledAttributes.getColor(0, 0);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            if (resourceId != 0) {
                int[] intArray = context.getResources().getIntArray(resourceId);
                this.f72642f = intArray;
                this.f72641e = intArray[0];
            } else {
                this.f72642f = new int[]{this.f72641e};
            }
            this.f72643g = typedArrayObtainStyledAttributes.getColor(2, Integer.MAX_VALUE);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(3, 0);
            if (resourceId2 != 0) {
                int[] intArray2 = context.getResources().getIntArray(resourceId2);
                this.f72644h = intArray2;
                this.f72643g = intArray2[0];
            } else {
                this.f72644h = new int[]{this.f72643g};
            }
            this.f72645i = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
            this.f72650n = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, 0);
            this.f72651o = typedArrayObtainStyledAttributes.getColor(12, 0);
            this.f72652p = typedArrayObtainStyledAttributes.getColor(13, Integer.MAX_VALUE);
            this.f72653q = typedArrayObtainStyledAttributes.getColor(15, Integer.MAX_VALUE);
            this.f72654r = typedArrayObtainStyledAttributes.getBoolean(9, false);
            this.f72655s = typedArrayObtainStyledAttributes.getBoolean(11, false);
            this.f72646j = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
            this.f72647k = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
            this.f72648l = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
            this.f72649m = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            this.f72656t = typedArrayObtainStyledAttributes.getBoolean(10, true);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public final int a(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1859666721") ? ((Integer) iSurgeon.surgeon$dispatch("1859666721", new Object[]{this, Float.valueOf(f12)})).intValue() : (int) ((f12 * this.f72638b.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "368839448") ? ((Boolean) iSurgeon.surgeon$dispatch("368839448", new Object[]{this})).booleanValue() : this.f72654r;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-259294723") ? ((Boolean) iSurgeon.surgeon$dispatch("-259294723", new Object[]{this})).booleanValue() : this.f72655s;
    }

    public final void d(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1863398220")) {
            iSurgeon.surgeon$dispatch("1863398220", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.f72641e = i12;
        this.f72642f = new int[]{i12};
        e();
    }

    public final void e() {
        int i12 = this.f72653q;
        int i13 = this.f72652p;
        int i14 = this.f72643g;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1007077690")) {
            iSurgeon.surgeon$dispatch("1007077690", new Object[]{this});
            return;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        boolean z12 = this.f72656t;
        View view = this.f72637a;
        GradientDrawable gradientDrawable = this.f72639c;
        if (z12) {
            h(gradientDrawable, this.f72642f, this.f72651o);
            int i15 = this.f72641e;
            ISurgeon iSurgeon2 = $surgeonFlag;
            view.setBackground(new RippleDrawable(InstrumentAPI.support(iSurgeon2, "-2093786486") ? (ColorStateList) iSurgeon2.surgeon$dispatch("-2093786486", new Object[]{this, Integer.valueOf(i15), Integer.valueOf(i14)}) : new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_focused}, new int[]{R.attr.state_activated}, new int[0]}, new int[]{i14, i14, i14, i15}), gradientDrawable, null));
        } else {
            h(gradientDrawable, this.f72642f, this.f72651o);
            stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
            if (i14 != Integer.MAX_VALUE || i13 != Integer.MAX_VALUE) {
                GradientDrawable gradientDrawable2 = this.f72640d;
                int[] iArr = i14 == Integer.MAX_VALUE ? this.f72642f : this.f72644h;
                if (i13 == Integer.MAX_VALUE) {
                    i13 = this.f72651o;
                }
                h(gradientDrawable2, iArr, i13);
                stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
            }
            view.setBackground(stateListDrawable);
        }
        if (!(view instanceof TextView) || i12 == Integer.MAX_VALUE) {
            return;
        }
        ((TextView) view).setTextColor(new ColorStateList(new int[][]{new int[]{-16842919}, new int[]{R.attr.state_pressed}}, new int[]{((TextView) view).getTextColors().getDefaultColor(), i12}));
    }

    public final void f(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "453162444")) {
            iSurgeon.surgeon$dispatch("453162444", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f72645i = a(i12);
            e();
        }
    }

    public final void g(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "295505484")) {
            iSurgeon.surgeon$dispatch("295505484", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            this.f72658v = i12;
            this.f72659w = i13;
        }
    }

    public final void h(GradientDrawable gradientDrawable, int[] iArr, int i12) {
        int i13 = this.f72648l;
        int i14 = this.f72649m;
        int i15 = this.f72647k;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1436303999")) {
            iSurgeon.surgeon$dispatch("-1436303999", new Object[]{this, gradientDrawable, iArr, Integer.valueOf(i12)});
            return;
        }
        if (iArr.length < 2) {
            gradientDrawable.setColor(iArr[0]);
        } else {
            gradientDrawable.setColors(iArr);
        }
        int i16 = this.f72646j;
        if (i16 > 0 || i15 > 0 || i14 > 0 || i13 > 0) {
            float f12 = i16;
            float[] fArr = this.f72657u;
            fArr[0] = f12;
            fArr[1] = f12;
            float f13 = i15;
            fArr[2] = f13;
            fArr[3] = f13;
            float f14 = i14;
            fArr[4] = f14;
            fArr[5] = f14;
            float f15 = i13;
            fArr[6] = f15;
            fArr[7] = f15;
            gradientDrawable.setCornerRadii(fArr);
        } else {
            gradientDrawable.setCornerRadius(this.f72645i);
        }
        int i17 = this.f72658v;
        if (i17 != 0) {
            gradientDrawable.setStroke(this.f72650n, i12, this.f72659w, i17);
        } else {
            gradientDrawable.setStroke(this.f72650n, i12);
        }
    }

    public final void i(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "797272578")) {
            iSurgeon.surgeon$dispatch("797272578", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f72651o = i12;
            e();
        }
    }

    public final void j(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1235192926")) {
            iSurgeon.surgeon$dispatch("-1235192926", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f72650n = a(f12);
            e();
        }
    }
}
