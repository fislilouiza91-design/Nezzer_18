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
    public final ViewGroup f3733a;

    /* JADX INFO: renamed from: androidx.percentlayout.widget.a$a, reason: collision with other inner class name */
    @Deprecated
    public static class C0035a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f3742i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3734a = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3735b = -1.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3736c = -1.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f3737d = -1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f3738e = -1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f3739f = -1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f3740g = -1.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f3741h = -1.0f;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final c f3743j = new c(0, 0);

        public final void a(ViewGroup.LayoutParams layoutParams, int i12, int i13) {
            int i14 = layoutParams.width;
            c cVar = this.f3743j;
            ((ViewGroup.MarginLayoutParams) cVar).width = i14;
            int i15 = layoutParams.height;
            ((ViewGroup.MarginLayoutParams) cVar).height = i15;
            boolean z12 = false;
            boolean z13 = (cVar.f3745b || i14 == 0) && this.f3734a < 0.0f;
            if ((cVar.f3744a || i15 == 0) && this.f3735b < 0.0f) {
                z12 = true;
            }
            float f12 = this.f3734a;
            if (f12 >= 0.0f) {
                layoutParams.width = Math.round(i12 * f12);
            }
            float f13 = this.f3735b;
            if (f13 >= 0.0f) {
                layoutParams.height = Math.round(i13 * f13);
            }
            float f14 = this.f3742i;
            if (f14 >= 0.0f) {
                if (z13) {
                    layoutParams.width = Math.round(layoutParams.height * f14);
                    cVar.f3745b = true;
                }
                if (z12) {
                    layoutParams.height = Math.round(layoutParams.width / this.f3742i);
                    cVar.f3744a = true;
                }
            }
        }

        public final String toString() {
            return String.format("PercentLayoutInformation width: %f height %f, margins (%f, %f,  %f, %f, %f, %f)", Float.valueOf(this.f3734a), Float.valueOf(this.f3735b), Float.valueOf(this.f3736c), Float.valueOf(this.f3737d), Float.valueOf(this.f3738e), Float.valueOf(this.f3739f), Float.valueOf(this.f3740g), Float.valueOf(this.f3741h));
        }
    }

    @Deprecated
    public interface b {
        C0035a a();
    }

    public static class c extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3745b;
    }

    public a(@NonNull ViewGroup viewGroup) {
        this.f3733a = viewGroup;
    }

    public static C0035a b(Context context, AttributeSet attributeSet) {
        C0035a c0035a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.O2);
        float fraction = typedArrayObtainStyledAttributes.getFraction(9, 1, 1, -1.0f);
        if (fraction != -1.0f) {
            c0035a = new C0035a();
            c0035a.f3734a = fraction;
        } else {
            c0035a = null;
        }
        float fraction2 = typedArrayObtainStyledAttributes.getFraction(1, 1, 1, -1.0f);
        if (fraction2 != -1.0f) {
            if (c0035a == null) {
                c0035a = new C0035a();
            }
            c0035a.f3735b = fraction2;
        }
        float fraction3 = typedArrayObtainStyledAttributes.getFraction(5, 1, 1, -1.0f);
        if (fraction3 != -1.0f) {
            if (c0035a == null) {
                c0035a = new C0035a();
            }
            c0035a.f3736c = fraction3;
            c0035a.f3737d = fraction3;
            c0035a.f3738e = fraction3;
            c0035a.f3739f = fraction3;
        }
        float fraction4 = typedArrayObtainStyledAttributes.getFraction(4, 1, 1, -1.0f);
        if (fraction4 != -1.0f) {
            if (c0035a == null) {
                c0035a = new C0035a();
            }
            c0035a.f3736c = fraction4;
        }
        float fraction5 = typedArrayObtainStyledAttributes.getFraction(8, 1, 1, -1.0f);
        if (fraction5 != -1.0f) {
            if (c0035a == null) {
                c0035a = new C0035a();
            }
            c0035a.f3737d = fraction5;
        }
        float fraction6 = typedArrayObtainStyledAttributes.getFraction(6, 1, 1, -1.0f);
        if (fraction6 != -1.0f) {
            if (c0035a == null) {
                c0035a = new C0035a();
            }
            c0035a.f3738e = fraction6;
        }
        float fraction7 = typedArrayObtainStyledAttributes.getFraction(2, 1, 1, -1.0f);
        if (fraction7 != -1.0f) {
            if (c0035a == null) {
                c0035a = new C0035a();
            }
            c0035a.f3739f = fraction7;
        }
        float fraction8 = typedArrayObtainStyledAttributes.getFraction(7, 1, 1, -1.0f);
        if (fraction8 != -1.0f) {
            if (c0035a == null) {
                c0035a = new C0035a();
            }
            c0035a.f3740g = fraction8;
        }
        float fraction9 = typedArrayObtainStyledAttributes.getFraction(3, 1, 1, -1.0f);
        if (fraction9 != -1.0f) {
            if (c0035a == null) {
                c0035a = new C0035a();
            }
            c0035a.f3741h = fraction9;
        }
        float fraction10 = typedArrayObtainStyledAttributes.getFraction(0, 1, 1, -1.0f);
        if (fraction10 != -1.0f) {
            if (c0035a == null) {
                c0035a = new C0035a();
            }
            c0035a.f3742i = fraction10;
        }
        typedArrayObtainStyledAttributes.recycle();
        return c0035a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i12, int i13) {
        C0035a c0035aA;
        boolean z12;
        int size = View.MeasureSpec.getSize(i12);
        ViewGroup viewGroup = this.f3733a;
        int paddingLeft = (size - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i13) - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom();
        int childCount = viewGroup.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = viewGroup.getChildAt(i14);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof b) && (c0035aA = ((b) layoutParams).a()) != null) {
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    c0035aA.a(marginLayoutParams, paddingLeft, size2);
                    int i15 = marginLayoutParams.leftMargin;
                    c cVar = c0035aA.f3743j;
                    ((ViewGroup.MarginLayoutParams) cVar).leftMargin = i15;
                    ((ViewGroup.MarginLayoutParams) cVar).topMargin = marginLayoutParams.topMargin;
                    ((ViewGroup.MarginLayoutParams) cVar).rightMargin = marginLayoutParams.rightMargin;
                    ((ViewGroup.MarginLayoutParams) cVar).bottomMargin = marginLayoutParams.bottomMargin;
                    q.h(cVar, q.c(marginLayoutParams));
                    q.g(cVar, q.b(marginLayoutParams));
                    float f12 = c0035aA.f3736c;
                    if (f12 >= 0.0f) {
                        marginLayoutParams.leftMargin = Math.round(paddingLeft * f12);
                    }
                    float f13 = c0035aA.f3737d;
                    if (f13 >= 0.0f) {
                        marginLayoutParams.topMargin = Math.round(size2 * f13);
                    }
                    float f14 = c0035aA.f3738e;
                    if (f14 >= 0.0f) {
                        marginLayoutParams.rightMargin = Math.round(paddingLeft * f14);
                    }
                    float f15 = c0035aA.f3739f;
                    if (f15 >= 0.0f) {
                        marginLayoutParams.bottomMargin = Math.round(size2 * f15);
                    }
                    float f16 = c0035aA.f3740g;
                    if (f16 >= 0.0f) {
                        q.h(marginLayoutParams, Math.round(paddingLeft * f16));
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    float f17 = c0035aA.f3741h;
                    if (f17 >= 0.0f) {
                        q.g(marginLayoutParams, Math.round(paddingLeft * f17));
                        z12 = true;
                    }
                    if (z12) {
                        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                        q.e(marginLayoutParams, ViewCompat.e.d(childAt));
                    }
                } else {
                    c0035aA.a(layoutParams, paddingLeft, size2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c() {
        C0035a c0035aA;
        ViewGroup viewGroup = this.f3733a;
        int childCount = viewGroup.getChildCount();
        boolean z12 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = viewGroup.getChildAt(i12);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof b) && (c0035aA = ((b) layoutParams).a()) != null) {
                int measuredWidthAndState = childAt.getMeasuredWidthAndState() & (-16777216);
                c cVar = c0035aA.f3743j;
                if (measuredWidthAndState == 16777216 && c0035aA.f3734a >= 0.0f && ((ViewGroup.MarginLayoutParams) cVar).width == -2) {
                    layoutParams.width = -2;
                    z12 = true;
                }
                if ((childAt.getMeasuredHeightAndState() & (-16777216)) == 16777216 && c0035aA.f3735b >= 0.0f && ((ViewGroup.MarginLayoutParams) cVar).height == -2) {
                    layoutParams.height = -2;
                    z12 = true;
                }
            }
        }
        return z12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        C0035a c0035aA;
        ViewGroup viewGroup = this.f3733a;
        int childCount = viewGroup.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getChildAt(i12).getLayoutParams();
            if ((layoutParams instanceof b) && (c0035aA = ((b) layoutParams).a()) != null) {
                boolean z12 = layoutParams instanceof ViewGroup.MarginLayoutParams;
                c cVar = c0035aA.f3743j;
                if (z12) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (!cVar.f3745b) {
                        ((ViewGroup.LayoutParams) marginLayoutParams).width = ((ViewGroup.MarginLayoutParams) cVar).width;
                    }
                    if (!cVar.f3744a) {
                        ((ViewGroup.LayoutParams) marginLayoutParams).height = ((ViewGroup.MarginLayoutParams) cVar).height;
                    }
                    cVar.f3745b = false;
                    cVar.f3744a = false;
                    marginLayoutParams.leftMargin = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
                    marginLayoutParams.topMargin = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
                    marginLayoutParams.rightMargin = ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
                    marginLayoutParams.bottomMargin = ((ViewGroup.MarginLayoutParams) cVar).bottomMargin;
                    q.h(marginLayoutParams, q.c(cVar));
                    q.g(marginLayoutParams, q.b(cVar));
                } else {
                    if (!cVar.f3745b) {
                        layoutParams.width = ((ViewGroup.MarginLayoutParams) cVar).width;
                    }
                    if (!cVar.f3744a) {
                        layoutParams.height = ((ViewGroup.MarginLayoutParams) cVar).height;
                    }
                    cVar.f3745b = false;
                    cVar.f3744a = false;
                }
            }
        }
    }
}
