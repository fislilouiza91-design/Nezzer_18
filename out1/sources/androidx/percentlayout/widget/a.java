package androidx.percentlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.core.view.q;
import com.aliexpress.app.d;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f3205a;

    /* JADX INFO: renamed from: androidx.percentlayout.widget.a$a, reason: collision with other inner class name */
    @Deprecated
    public static class C0026a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f3214i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3206a = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3207b = -1.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3208c = -1.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f3209d = -1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f3210e = -1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f3211f = -1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f3212g = -1.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f3213h = -1.0f;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final c f3215j = new c(0, 0);

        public final void a(ViewGroup.LayoutParams layoutParams, int i10, int i11) {
            int i12 = layoutParams.width;
            c cVar = this.f3215j;
            ((ViewGroup.MarginLayoutParams) cVar).width = i12;
            int i13 = layoutParams.height;
            ((ViewGroup.MarginLayoutParams) cVar).height = i13;
            boolean z10 = false;
            boolean z11 = (cVar.f3217b || i12 == 0) && this.f3206a < 0.0f;
            if ((cVar.f3216a || i13 == 0) && this.f3207b < 0.0f) {
                z10 = true;
            }
            float f10 = this.f3206a;
            if (f10 >= 0.0f) {
                layoutParams.width = Math.round(i10 * f10);
            }
            float f11 = this.f3207b;
            if (f11 >= 0.0f) {
                layoutParams.height = Math.round(i11 * f11);
            }
            float f12 = this.f3214i;
            if (f12 >= 0.0f) {
                if (z11) {
                    layoutParams.width = Math.round(layoutParams.height * f12);
                    cVar.f3217b = true;
                }
                if (z10) {
                    layoutParams.height = Math.round(layoutParams.width / this.f3214i);
                    cVar.f3216a = true;
                }
            }
        }

        public final String toString() {
            return String.format("PercentLayoutInformation width: %f height %f, margins (%f, %f,  %f, %f, %f, %f)", Float.valueOf(this.f3206a), Float.valueOf(this.f3207b), Float.valueOf(this.f3208c), Float.valueOf(this.f3209d), Float.valueOf(this.f3210e), Float.valueOf(this.f3211f), Float.valueOf(this.f3212g), Float.valueOf(this.f3213h));
        }
    }

    @Deprecated
    public interface b {
        C0026a a();
    }

    public static class c extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3217b;
    }

    public a(@NonNull ViewGroup viewGroup) {
        this.f3205a = viewGroup;
    }

    public static C0026a b(Context context, AttributeSet attributeSet) {
        C0026a c0026a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.O2);
        float fraction = typedArrayObtainStyledAttributes.getFraction(9, 1, 1, -1.0f);
        if (fraction != -1.0f) {
            c0026a = new C0026a();
            c0026a.f3206a = fraction;
        } else {
            c0026a = null;
        }
        float fraction2 = typedArrayObtainStyledAttributes.getFraction(1, 1, 1, -1.0f);
        if (fraction2 != -1.0f) {
            if (c0026a == null) {
                c0026a = new C0026a();
            }
            c0026a.f3207b = fraction2;
        }
        float fraction3 = typedArrayObtainStyledAttributes.getFraction(5, 1, 1, -1.0f);
        if (fraction3 != -1.0f) {
            if (c0026a == null) {
                c0026a = new C0026a();
            }
            c0026a.f3208c = fraction3;
            c0026a.f3209d = fraction3;
            c0026a.f3210e = fraction3;
            c0026a.f3211f = fraction3;
        }
        float fraction4 = typedArrayObtainStyledAttributes.getFraction(4, 1, 1, -1.0f);
        if (fraction4 != -1.0f) {
            if (c0026a == null) {
                c0026a = new C0026a();
            }
            c0026a.f3208c = fraction4;
        }
        float fraction5 = typedArrayObtainStyledAttributes.getFraction(8, 1, 1, -1.0f);
        if (fraction5 != -1.0f) {
            if (c0026a == null) {
                c0026a = new C0026a();
            }
            c0026a.f3209d = fraction5;
        }
        float fraction6 = typedArrayObtainStyledAttributes.getFraction(6, 1, 1, -1.0f);
        if (fraction6 != -1.0f) {
            if (c0026a == null) {
                c0026a = new C0026a();
            }
            c0026a.f3210e = fraction6;
        }
        float fraction7 = typedArrayObtainStyledAttributes.getFraction(2, 1, 1, -1.0f);
        if (fraction7 != -1.0f) {
            if (c0026a == null) {
                c0026a = new C0026a();
            }
            c0026a.f3211f = fraction7;
        }
        float fraction8 = typedArrayObtainStyledAttributes.getFraction(7, 1, 1, -1.0f);
        if (fraction8 != -1.0f) {
            if (c0026a == null) {
                c0026a = new C0026a();
            }
            c0026a.f3212g = fraction8;
        }
        float fraction9 = typedArrayObtainStyledAttributes.getFraction(3, 1, 1, -1.0f);
        if (fraction9 != -1.0f) {
            if (c0026a == null) {
                c0026a = new C0026a();
            }
            c0026a.f3213h = fraction9;
        }
        float fraction10 = typedArrayObtainStyledAttributes.getFraction(0, 1, 1, -1.0f);
        if (fraction10 != -1.0f) {
            if (c0026a == null) {
                c0026a = new C0026a();
            }
            c0026a.f3214i = fraction10;
        }
        typedArrayObtainStyledAttributes.recycle();
        return c0026a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i10, int i11) {
        C0026a c0026aA;
        boolean z10;
        int size = View.MeasureSpec.getSize(i10);
        ViewGroup viewGroup = this.f3205a;
        int paddingLeft = (size - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i11) - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
        int childCount = viewGroup.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = viewGroup.getChildAt(i12);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof b) && (c0026aA = ((b) layoutParams).a()) != null) {
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    c0026aA.a(marginLayoutParams, paddingLeft, size2);
                    int i13 = marginLayoutParams.leftMargin;
                    c cVar = c0026aA.f3215j;
                    ((ViewGroup.MarginLayoutParams) cVar).leftMargin = i13;
                    ((ViewGroup.MarginLayoutParams) cVar).topMargin = marginLayoutParams.topMargin;
                    ((ViewGroup.MarginLayoutParams) cVar).rightMargin = marginLayoutParams.rightMargin;
                    ((ViewGroup.MarginLayoutParams) cVar).bottomMargin = marginLayoutParams.bottomMargin;
                    q.h(cVar, q.c(marginLayoutParams));
                    q.g(cVar, q.b(marginLayoutParams));
                    float f10 = c0026aA.f3208c;
                    if (f10 >= 0.0f) {
                        marginLayoutParams.leftMargin = Math.round(paddingLeft * f10);
                    }
                    float f11 = c0026aA.f3209d;
                    if (f11 >= 0.0f) {
                        marginLayoutParams.topMargin = Math.round(size2 * f11);
                    }
                    float f12 = c0026aA.f3210e;
                    if (f12 >= 0.0f) {
                        marginLayoutParams.rightMargin = Math.round(paddingLeft * f12);
                    }
                    float f13 = c0026aA.f3211f;
                    if (f13 >= 0.0f) {
                        marginLayoutParams.bottomMargin = Math.round(size2 * f13);
                    }
                    float f14 = c0026aA.f3212g;
                    if (f14 >= 0.0f) {
                        q.h(marginLayoutParams, Math.round(paddingLeft * f14));
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    float f15 = c0026aA.f3213h;
                    if (f15 >= 0.0f) {
                        q.g(marginLayoutParams, Math.round(paddingLeft * f15));
                        z10 = true;
                    }
                    if (z10) {
                        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                        q.e(marginLayoutParams, ViewCompat.e.d(childAt));
                    }
                } else {
                    c0026aA.a(layoutParams, paddingLeft, size2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c() {
        C0026a c0026aA;
        ViewGroup viewGroup = this.f3205a;
        int childCount = viewGroup.getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof b) && (c0026aA = ((b) layoutParams).a()) != null) {
                int measuredWidthAndState = childAt.getMeasuredWidthAndState() & (-16777216);
                c cVar = c0026aA.f3215j;
                if (measuredWidthAndState == 16777216 && c0026aA.f3206a >= 0.0f && ((ViewGroup.MarginLayoutParams) cVar).width == -2) {
                    layoutParams.width = -2;
                    z10 = true;
                }
                if ((childAt.getMeasuredHeightAndState() & (-16777216)) == 16777216 && c0026aA.f3207b >= 0.0f && ((ViewGroup.MarginLayoutParams) cVar).height == -2) {
                    layoutParams.height = -2;
                    z10 = true;
                }
            }
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        C0026a c0026aA;
        ViewGroup viewGroup = this.f3205a;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getChildAt(i10).getLayoutParams();
            if ((layoutParams instanceof b) && (c0026aA = ((b) layoutParams).a()) != null) {
                boolean z10 = layoutParams instanceof ViewGroup.MarginLayoutParams;
                c cVar = c0026aA.f3215j;
                if (z10) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (!cVar.f3217b) {
                        ((ViewGroup.LayoutParams) marginLayoutParams).width = ((ViewGroup.MarginLayoutParams) cVar).width;
                    }
                    if (!cVar.f3216a) {
                        ((ViewGroup.LayoutParams) marginLayoutParams).height = ((ViewGroup.MarginLayoutParams) cVar).height;
                    }
                    cVar.f3217b = false;
                    cVar.f3216a = false;
                    marginLayoutParams.leftMargin = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
                    marginLayoutParams.topMargin = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
                    marginLayoutParams.rightMargin = ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
                    marginLayoutParams.bottomMargin = ((ViewGroup.MarginLayoutParams) cVar).bottomMargin;
                    q.h(marginLayoutParams, q.c(cVar));
                    q.g(marginLayoutParams, q.b(cVar));
                } else {
                    if (!cVar.f3217b) {
                        layoutParams.width = ((ViewGroup.MarginLayoutParams) cVar).width;
                    }
                    if (!cVar.f3216a) {
                        layoutParams.height = ((ViewGroup.MarginLayoutParams) cVar).height;
                    }
                    cVar.f3217b = false;
                    cVar.f3216a = false;
                }
            }
        }
    }
}
