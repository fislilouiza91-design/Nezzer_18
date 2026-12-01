package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class Constraints extends ViewGroup {
    public static final String TAG = "Constraints";
    b myConstraintSet;

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public b getConstraintSet() {
        if (this.myConstraintSet == null) {
            this.myConstraintSet = new b();
        }
        b bVar = this.myConstraintSet;
        bVar.getClass();
        int childCount = getChildCount();
        HashMap<Integer, b.a> map = bVar.f1536c;
        map.clear();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (bVar.f1535b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new b.a());
            }
            b.a aVar = map.get(Integer.valueOf(id));
            if (childAt instanceof ConstraintHelper) {
                ConstraintHelper constraintHelper = (ConstraintHelper) childAt;
                aVar.c(id, layoutParams);
                if (constraintHelper instanceof Barrier) {
                    b.C0012b c0012b = aVar.f1540d;
                    c0012b.f1551d0 = 1;
                    Barrier barrier = (Barrier) constraintHelper;
                    c0012b.f1547b0 = barrier.getType();
                    c0012b.f1553e0 = barrier.getReferencedIds();
                    c0012b.f1549c0 = barrier.getMargin();
                }
            }
            aVar.c(id, layoutParams);
        }
        return this.myConstraintSet;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        super.setVisibility(8);
    }

    public static class LayoutParams extends ConstraintLayout.LayoutParams {

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public final float f1499m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public final boolean f1500n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public final float f1501o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public final float f1502p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public final float f1503q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public final float f1504r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public final float f1505s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        public final float f1506t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        public final float f1507u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        public final float f1508v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public final float f1509w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public final float f1510x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public final float f1511y0;

        public LayoutParams() {
            super(-2, -2);
            this.f1499m0 = 1.0f;
            this.f1500n0 = false;
            this.f1501o0 = 0.0f;
            this.f1502p0 = 0.0f;
            this.f1503q0 = 0.0f;
            this.f1504r0 = 0.0f;
            this.f1505s0 = 1.0f;
            this.f1506t0 = 1.0f;
            this.f1507u0 = 0.0f;
            this.f1508v0 = 0.0f;
            this.f1509w0 = 0.0f;
            this.f1510x0 = 0.0f;
            this.f1511y0 = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1499m0 = 1.0f;
            this.f1500n0 = false;
            this.f1501o0 = 0.0f;
            this.f1502p0 = 0.0f;
            this.f1503q0 = 0.0f;
            this.f1504r0 = 0.0f;
            this.f1505s0 = 1.0f;
            this.f1506t0 = 1.0f;
            this.f1507u0 = 0.0f;
            this.f1508v0 = 0.0f;
            this.f1509w0 = 0.0f;
            this.f1510x0 = 0.0f;
            this.f1511y0 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.i0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 15) {
                    this.f1499m0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1499m0);
                } else if (index == 28) {
                    this.f1501o0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1501o0);
                    this.f1500n0 = true;
                } else if (index == 23) {
                    this.f1503q0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1503q0);
                } else if (index == 24) {
                    this.f1504r0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1504r0);
                } else if (index == 22) {
                    this.f1502p0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1502p0);
                } else if (index == 20) {
                    this.f1505s0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1505s0);
                } else if (index == 21) {
                    this.f1506t0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1506t0);
                } else if (index == 16) {
                    this.f1507u0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1507u0);
                } else if (index == 17) {
                    this.f1508v0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1508v0);
                } else if (index == 18) {
                    this.f1509w0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1509w0);
                } else if (index == 19) {
                    this.f1510x0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1510x0);
                } else if (index == 27) {
                    this.f1511y0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1511y0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
