package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.aliexpress.app.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.framework.common.NetworkUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FlexboxLayout extends ViewGroup implements a {
    public static final int SHOW_DIVIDER_BEGINNING = 1;
    public static final int SHOW_DIVIDER_END = 4;
    public static final int SHOW_DIVIDER_MIDDLE = 2;
    public static final int SHOW_DIVIDER_NONE = 0;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;

    @Nullable
    public Drawable f;

    @Nullable
    public Drawable g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int[] l;
    public SparseIntArray m;
    public final c n;
    public List<b> o;
    public final c.a p;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DividerMode {
    }

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    public final void a(Canvas canvas, boolean z, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.o.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.o.get(i2);
            for (int i3 = 0; i3 < bVar.h; i3++) {
                View reorderedChildAt = getReorderedChildAt(i);
                if (reorderedChildAt != null && reorderedChildAt.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                    if (e(i, i3)) {
                        d(canvas, z ? reorderedChildAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (reorderedChildAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.k, bVar.b, bVar.g);
                    }
                    if (i3 == bVar.h - 1 && (this.i & 4) > 0) {
                        d(canvas, z ? (reorderedChildAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.k : reorderedChildAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, bVar.b, bVar.g);
                    }
                    i++;
                }
            }
            if (f(i2)) {
                c(canvas, paddingLeft, z2 ? bVar.d : bVar.b - this.j, iMax);
            }
            if (g(i2) && (this.h & 4) > 0) {
                c(canvas, paddingLeft, z2 ? bVar.b - this.j : bVar.d, iMax);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.m == null) {
            this.m = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.m;
        c cVar = this.n;
        a aVar = cVar.a;
        int flexItemCount = aVar.getFlexItemCount();
        ArrayList arrayListF = cVar.f(flexItemCount);
        c.b bVar = new c.b();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            bVar.b = 1;
        } else {
            bVar.b = ((FlexItem) layoutParams).getOrder();
        }
        if (i == -1 || i == flexItemCount || i >= aVar.getFlexItemCount()) {
            bVar.a = flexItemCount;
        } else {
            bVar.a = i;
            for (int i2 = i; i2 < flexItemCount; i2++) {
                ((c.b) arrayListF.get(i2)).a++;
            }
        }
        arrayListF.add(bVar);
        this.l = c.r(flexItemCount + 1, arrayListF, sparseIntArray);
        super.addView(view, i, layoutParams);
    }

    public final void b(Canvas canvas, boolean z, boolean z2) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.o.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.o.get(i2);
            for (int i3 = 0; i3 < bVar.h; i3++) {
                View reorderedChildAt = getReorderedChildAt(i);
                if (reorderedChildAt != null && reorderedChildAt.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                    if (e(i, i3)) {
                        c(canvas, bVar.a, z2 ? reorderedChildAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : (reorderedChildAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.j, bVar.g);
                    }
                    if (i3 == bVar.h - 1 && (this.h & 4) > 0) {
                        c(canvas, bVar.a, z2 ? (reorderedChildAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.j : reorderedChildAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, bVar.g);
                    }
                    i++;
                }
            }
            if (f(i2)) {
                d(canvas, z ? bVar.c : bVar.a - this.k, paddingTop, iMax);
            }
            if (g(i2) && (this.i & 4) > 0) {
                d(canvas, z ? bVar.a - this.k : bVar.c, paddingTop, iMax);
            }
        }
    }

    public final void c(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.j + i2);
        this.f.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public final void d(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.k + i, i3 + i2);
        this.g.draw(canvas);
    }

    public final boolean e(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View reorderedChildAt = getReorderedChildAt(i - i3);
            if (reorderedChildAt != null && reorderedChildAt.getVisibility() != 8) {
                if (isMainAxisDirectionHorizontal()) {
                    return (this.i & 2) != 0;
                }
                return (this.h & 2) != 0;
            }
        }
        if (isMainAxisDirectionHorizontal()) {
            return (this.i & 1) != 0;
        }
        return (this.h & 1) != 0;
    }

    public final boolean f(int i) {
        if (i >= 0 && i < this.o.size()) {
            for (int i2 = 0; i2 < i; i2++) {
                if (this.o.get(i2).a() > 0) {
                    if (isMainAxisDirectionHorizontal()) {
                        return (this.h & 2) != 0;
                    }
                    return (this.i & 2) != 0;
                }
            }
            if (isMainAxisDirectionHorizontal()) {
                return (this.h & 1) != 0;
            }
            if ((this.i & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean g(int i) {
        if (i >= 0 && i < this.o.size()) {
            for (int i2 = i + 1; i2 < this.o.size(); i2++) {
                if (this.o.get(i2).a() > 0) {
                    return false;
                }
            }
            if (isMainAxisDirectionHorizontal()) {
                return (this.h & 4) != 0;
            }
            if ((this.i & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignContent() {
        return this.e;
    }

    @Override // com.google.android.flexbox.a
    public int getAlignItems() {
        return this.d;
    }

    @Override // com.google.android.flexbox.a
    public int getChildHeightMeasureSpec(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.google.android.flexbox.a
    public int getChildWidthMeasureSpec(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.google.android.flexbox.a
    public int getDecorationLengthCrossAxis(View view) {
        return 0;
    }

    @Override // com.google.android.flexbox.a
    public int getDecorationLengthMainAxis(View view, int i, int i2) {
        int i3;
        int i4;
        if (isMainAxisDirectionHorizontal()) {
            i3 = e(i, i2) ? this.k : 0;
            if ((this.i & 4) <= 0) {
                return i3;
            }
            i4 = this.k;
        } else {
            i3 = e(i, i2) ? this.j : 0;
            if ((this.h & 4) <= 0) {
                return i3;
            }
            i4 = this.j;
        }
        return i3 + i4;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.f;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.g;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexDirection() {
        return this.a;
    }

    @Override // com.google.android.flexbox.a
    public View getFlexItemAt(int i) {
        return getChildAt(i);
    }

    @Override // com.google.android.flexbox.a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<b> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.o.size());
        for (b bVar : this.o) {
            if (bVar.a() != 0) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.a
    public List<b> getFlexLinesInternal() {
        return this.o;
    }

    @Override // com.google.android.flexbox.a
    public int getFlexWrap() {
        return this.b;
    }

    public int getJustifyContent() {
        return this.c;
    }

    @Override // com.google.android.flexbox.a
    public int getLargestMainSize() {
        Iterator<b> it = this.o.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().e);
        }
        return iMax;
    }

    public View getReorderedChildAt(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.l;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    @Override // com.google.android.flexbox.a
    public View getReorderedFlexItemAt(int i) {
        return getReorderedChildAt(i);
    }

    public int getShowDividerHorizontal() {
        return this.h;
    }

    public int getShowDividerVertical() {
        return this.i;
    }

    @Override // com.google.android.flexbox.a
    public int getSumOfCrossSize() {
        int size = this.o.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.o.get(i2);
            if (f(i2)) {
                i += isMainAxisDirectionHorizontal() ? this.j : this.k;
            }
            if (g(i2)) {
                i += isMainAxisDirectionHorizontal() ? this.j : this.k;
            }
            i += bVar.g;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0  */
    public final void h(boolean z, int i, int i2, int i3, int i4) {
        float measuredWidth;
        float measuredWidth2;
        float f;
        int i5;
        View reorderedChildAt;
        int i6;
        int i7;
        int i8;
        View view;
        b bVar;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i9 = i3 - i;
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.o.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar2 = this.o.get(i10);
            if (f(i10)) {
                int i11 = this.j;
                paddingBottom -= i11;
                paddingTop += i11;
            }
            int i12 = paddingBottom;
            int i13 = this.c;
            int i14 = 2;
            if (i13 == 0) {
                measuredWidth = paddingLeft;
                measuredWidth2 = i9 - paddingRight;
            } else if (i13 != 1) {
                if (i13 == 2) {
                    int i15 = bVar2.e;
                    measuredWidth = paddingLeft + ((i9 - i15) / 2.0f);
                    measuredWidth2 = (i9 - paddingRight) - ((i9 - i15) / 2.0f);
                } else if (i13 == 3) {
                    measuredWidth = paddingLeft;
                    int iA = bVar2.a();
                    f = (i9 - bVar2.e) / (iA != 1 ? iA - 1 : 1.0f);
                    measuredWidth2 = i9 - paddingRight;
                } else {
                    if (i13 != 4) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.c);
                    }
                    int iA2 = bVar2.a();
                    f = iA2 != 0 ? (i9 - bVar2.e) / iA2 : BitmapDescriptorFactory.HUE_RED;
                    float f2 = f / 2.0f;
                    measuredWidth = paddingLeft + f2;
                    measuredWidth2 = (i9 - paddingRight) - f2;
                }
                float fMax = Math.max(f, BitmapDescriptorFactory.HUE_RED);
                i5 = 0;
                while (i5 < bVar2.h) {
                    int i16 = bVar2.o + i5;
                    reorderedChildAt = getReorderedChildAt(i16);
                    if (reorderedChildAt != null || reorderedChildAt.getVisibility() == 8) {
                        i6 = i5;
                        i7 = i12;
                    } else {
                        LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                        float f3 = measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                        float f4 = measuredWidth2 - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        if (e(i16, i5)) {
                            int i17 = this.k;
                            float f5 = i17;
                            f3 += f5;
                            f4 -= f5;
                            i8 = i17;
                        } else {
                            i8 = 0;
                        }
                        int i18 = (i5 != bVar2.h + (-1) || (this.i & 4) <= 0) ? 0 : this.k;
                        if (this.b == i14) {
                            if (z) {
                                int i19 = i5;
                                view = reorderedChildAt;
                                i6 = i19;
                                this.n.o(view, bVar2, Math.round(f4) - reorderedChildAt.getMeasuredWidth(), i12 - reorderedChildAt.getMeasuredHeight(), Math.round(f4), i12);
                            } else {
                                i6 = i5;
                                view = reorderedChildAt;
                                this.n.o(view, bVar2, Math.round(f3), i12 - view.getMeasuredHeight(), view.getMeasuredWidth() + Math.round(f3), i12);
                            }
                            i7 = i12;
                        } else {
                            i6 = i5;
                            view = reorderedChildAt;
                            i7 = i12;
                            if (z) {
                                this.n.o(view, bVar2, Math.round(f4) - view.getMeasuredWidth(), paddingTop, Math.round(f4), view.getMeasuredHeight() + paddingTop);
                            } else {
                                int i20 = paddingTop;
                                this.n.o(view, bVar2, Math.round(f3), i20, view.getMeasuredWidth() + Math.round(f3), view.getMeasuredHeight() + i20);
                                paddingTop = i20;
                            }
                        }
                        measuredWidth = f3 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        measuredWidth2 = f4 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
                        if (z) {
                            bVar = bVar2;
                            bVar.b(view, i18, 0, i8, 0);
                        } else {
                            bVar = bVar2;
                            bVar.b(view, i8, 0, i18, 0);
                        }
                        bVar2 = bVar;
                    }
                    i5 = i6 + 1;
                    i12 = i7;
                    i14 = 2;
                }
                int i21 = bVar2.g;
                paddingTop += i21;
                paddingBottom = i12 - i21;
            } else {
                int i22 = bVar2.e;
                measuredWidth2 = i22 - paddingLeft;
                measuredWidth = (i9 - i22) + paddingRight;
            }
            f = BitmapDescriptorFactory.HUE_RED;
            float fMax2 = Math.max(f, BitmapDescriptorFactory.HUE_RED);
            i5 = 0;
            while (i5 < bVar2.h) {
                int i110 = bVar2.o + i5;
                reorderedChildAt = getReorderedChildAt(i110);
                if (reorderedChildAt != null) {
                    i6 = i5;
                    i7 = i12;
                } else {
                    i6 = i5;
                    i7 = i12;
                }
                i5 = i6 + 1;
                i12 = i7;
                i14 = 2;
            }
            int i23 = bVar2.g;
            paddingTop += i23;
            paddingBottom = i12 - i23;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b5  */
    public final void i(boolean z, boolean z2, int i, int i2, int i3, int i4) {
        float measuredHeight;
        float f;
        float f2;
        int i5;
        View reorderedChildAt;
        int i6;
        int i7;
        View view;
        b bVar;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i8 = i4 - i2;
        int i9 = (i3 - i) - paddingRight;
        int size = this.o.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar2 = this.o.get(i10);
            if (f(i10)) {
                int i11 = this.k;
                paddingLeft += i11;
                i9 -= i11;
            }
            int i12 = i9;
            int i13 = this.c;
            int i14 = 4;
            if (i13 == 0) {
                measuredHeight = paddingTop;
                f = i8 - paddingBottom;
            } else if (i13 != 1) {
                if (i13 == 2) {
                    float f3 = (i8 - bVar2.e) / 2.0f;
                    measuredHeight = paddingTop + f3;
                    f = (i8 - paddingBottom) - f3;
                } else if (i13 == 3) {
                    measuredHeight = paddingTop;
                    int iA = bVar2.a();
                    f2 = (i8 - bVar2.e) / (iA != 1 ? iA - 1 : 1.0f);
                    f = i8 - paddingBottom;
                } else {
                    if (i13 != 4) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.c);
                    }
                    int iA2 = bVar2.a();
                    f2 = iA2 != 0 ? (i8 - bVar2.e) / iA2 : BitmapDescriptorFactory.HUE_RED;
                    float f4 = f2 / 2.0f;
                    measuredHeight = paddingTop + f4;
                    f = (i8 - paddingBottom) - f4;
                }
                float fMax = Math.max(f2, BitmapDescriptorFactory.HUE_RED);
                i5 = 0;
                while (i5 < bVar2.h) {
                    int i15 = bVar2.o + i5;
                    reorderedChildAt = getReorderedChildAt(i15);
                    if (reorderedChildAt != null || reorderedChildAt.getVisibility() == 8) {
                        i5 = i5;
                        i6 = i12;
                    } else {
                        LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                        float f5 = measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        float f6 = f - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        if (e(i15, i5)) {
                            i7 = this.j;
                            float f7 = i7;
                            f5 += f7;
                            f6 -= f7;
                        } else {
                            i7 = 0;
                        }
                        float f8 = f6;
                        int i16 = (i5 != bVar2.h + (-1) || (this.h & i14) <= 0) ? 0 : this.j;
                        if (z) {
                            if (z2) {
                                view = reorderedChildAt;
                                this.n.p(view, bVar2, true, i12 - reorderedChildAt.getMeasuredWidth(), Math.round(f8) - reorderedChildAt.getMeasuredHeight(), i12, Math.round(f8));
                            } else {
                                view = reorderedChildAt;
                                this.n.p(view, bVar2, true, i12 - view.getMeasuredWidth(), Math.round(f5), i12, view.getMeasuredHeight() + Math.round(f5));
                            }
                            i6 = i12;
                        } else {
                            i5 = i5;
                            view = reorderedChildAt;
                            i6 = i12;
                            if (z2) {
                                this.n.p(view, bVar2, false, paddingLeft, Math.round(f8) - view.getMeasuredHeight(), view.getMeasuredWidth() + paddingLeft, Math.round(f8));
                            } else {
                                int i17 = paddingLeft;
                                this.n.p(view, bVar2, false, i17, Math.round(f5), view.getMeasuredWidth() + i17, view.getMeasuredHeight() + Math.round(f5));
                                paddingLeft = i17;
                            }
                        }
                        measuredHeight = f5 + view.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        float measuredHeight2 = f8 - ((view.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin);
                        if (z2) {
                            bVar = bVar2;
                            bVar.b(view, 0, i16, 0, i7);
                        } else {
                            bVar = bVar2;
                            bVar.b(view, 0, i7, 0, i16);
                        }
                        bVar2 = bVar;
                        f = measuredHeight2;
                    }
                    i5++;
                    i12 = i6;
                    i14 = 4;
                }
                int i18 = bVar2.g;
                paddingLeft += i18;
                i9 = i12 - i18;
            } else {
                int i19 = bVar2.e;
                f = i19 - paddingTop;
                measuredHeight = (i8 - i19) + paddingBottom;
            }
            f2 = BitmapDescriptorFactory.HUE_RED;
            float fMax2 = Math.max(f2, BitmapDescriptorFactory.HUE_RED);
            i5 = 0;
            while (i5 < bVar2.h) {
                int i110 = bVar2.o + i5;
                reorderedChildAt = getReorderedChildAt(i110);
                if (reorderedChildAt != null) {
                }
                i5 = i5;
                i6 = i12;
                i5++;
                i12 = i6;
                i14 = 4;
            }
            int i111 = bVar2.g;
            paddingLeft += i111;
            i9 = i12 - i111;
        }
    }

    @Override // com.google.android.flexbox.a
    public boolean isMainAxisDirectionHorizontal() {
        int i = this.a;
        return i == 0 || i == 1;
    }

    public final void j(int i, int i2, int i3, int i4) {
        int paddingBottom;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + getSumOfCrossSize();
            largestMainSize = getLargestMainSize();
        } else {
            if (i != 2 && i != 3) {
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "Invalid flex direction: "));
            }
            paddingBottom = getLargestMainSize();
            largestMainSize = getPaddingRight() + getPaddingLeft() + getSumOfCrossSize();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                WeakHashMap weakHashMap = ViewCompat.a;
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = largestMainSize;
            }
            WeakHashMap weakHashMap2 = ViewCompat.a;
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            WeakHashMap weakHashMap3 = ViewCompat.a;
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i2, i4);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException(androidx.appcompat.view.menu.c.a(mode, "Unknown width mode is set: "));
            }
            if (size < largestMainSize) {
                WeakHashMap weakHashMap4 = ViewCompat.a;
                i4 = View.combineMeasuredStates(i4, 16777216);
            }
            WeakHashMap weakHashMap5 = ViewCompat.a;
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < paddingBottom) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = paddingBottom;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(paddingBottom, i3, i4);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException(androidx.appcompat.view.menu.c.a(mode2, "Unknown height mode is set: "));
            }
            if (size2 < paddingBottom) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.g == null && this.f == null) {
            return;
        }
        if (this.h == 0 && this.i == 0) {
            return;
        }
        WeakHashMap weakHashMap = ViewCompat.a;
        int iD = ViewCompat.e.d(this);
        int i = this.a;
        if (i == 0) {
            a(canvas, iD == 1, this.b == 2);
            return;
        }
        if (i == 1) {
            a(canvas, iD != 1, this.b == 2);
            return;
        }
        if (i == 2) {
            boolean z = iD == 1;
            if (this.b == 2) {
                z = !z;
            }
            b(canvas, z, false);
            return;
        }
        if (i != 3) {
            return;
        }
        boolean z2 = iD == 1;
        if (this.b == 2) {
            z2 = !z2;
        }
        b(canvas, z2, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        WeakHashMap weakHashMap = ViewCompat.a;
        int iD = ViewCompat.e.d(this);
        int i5 = this.a;
        if (i5 == 0) {
            h(iD == 1, i, i2, i3, i4);
            return;
        }
        if (i5 == 1) {
            h(iD != 1, i, i2, i3, i4);
            return;
        }
        if (i5 == 2) {
            z2 = iD == 1;
            if (this.b == 2) {
                z2 = !z2;
            }
            i(z2, false, i, i2, i3, i4);
            return;
        }
        if (i5 != 3) {
            throw new IllegalStateException("Invalid flex direction is set: " + this.a);
        }
        z2 = iD == 1;
        if (this.b == 2) {
            z2 = !z2;
        }
        i(z2, true, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        super.onMeasure(i, i2);
        if (this.m == null) {
            this.m = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.m;
        c cVar = this.n;
        a aVar = cVar.a;
        int flexItemCount = aVar.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            SparseIntArray sparseIntArray2 = this.m;
            int flexItemCount2 = cVar.a.getFlexItemCount();
            this.l = c.r(flexItemCount2, cVar.f(flexItemCount2), sparseIntArray2);
            break;
        }
        for (int i4 = 0; i4 < flexItemCount; i4++) {
            View flexItemAt = aVar.getFlexItemAt(i4);
            if (flexItemAt != null && ((FlexItem) flexItemAt.getLayoutParams()).getOrder() != sparseIntArray.get(i4)) {
                SparseIntArray sparseIntArray3 = this.m;
                int flexItemCount3 = cVar.a.getFlexItemCount();
                this.l = c.r(flexItemCount3, cVar.f(flexItemCount3), sparseIntArray3);
                break;
            }
        }
        int i5 = this.a;
        c.a aVar2 = this.p;
        if (i5 != 0 && i5 != 1) {
            if (i5 != 2 && i5 != 3) {
                throw new IllegalStateException("Invalid value for the flex direction is set: " + this.a);
            }
            this.o.clear();
            aVar2.a = null;
            aVar2.b = 0;
            this.n.b(this.p, i2, i, NetworkUtil.UNAVAILABLE, 0, -1, null);
            this.o = aVar2.a;
            cVar.h(i, i2, 0);
            cVar.g(i, i2, getPaddingRight() + getPaddingLeft());
            cVar.u(0);
            j(this.a, i, i2, aVar2.b);
            return;
        }
        this.o.clear();
        aVar2.a = null;
        aVar2.b = 0;
        this.n.b(this.p, i, i2, NetworkUtil.UNAVAILABLE, 0, -1, null);
        this.o = aVar2.a;
        cVar.h(i, i2, 0);
        if (this.d == 3) {
            int i6 = 0;
            for (b bVar : this.o) {
                int iMax = Integer.MIN_VALUE;
                int i7 = i6;
                while (true) {
                    i3 = bVar.h + i6;
                    if (i7 < i3) {
                        View reorderedChildAt = getReorderedChildAt(i7);
                        LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                        iMax = this.b != 2 ? Math.max(iMax, reorderedChildAt.getHeight() + Math.max(bVar.l - reorderedChildAt.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) : Math.max(iMax, reorderedChildAt.getHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + Math.max(reorderedChildAt.getBaseline() + (bVar.l - reorderedChildAt.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
                        i7++;
                    }
                }
                bVar.g = iMax;
                i6 = i3;
            }
        }
        cVar.g(i, i2, getPaddingBottom() + getPaddingTop());
        cVar.u(0);
        j(this.a, i, i2, aVar2.b);
    }

    @Override // com.google.android.flexbox.a
    public void onNewFlexItemAdded(View view, int i, int i2, b bVar) {
        if (e(i, i2)) {
            if (isMainAxisDirectionHorizontal()) {
                int i3 = bVar.e;
                int i4 = this.k;
                bVar.e = i3 + i4;
                bVar.f += i4;
                return;
            }
            int i5 = bVar.e;
            int i6 = this.j;
            bVar.e = i5 + i6;
            bVar.f += i6;
        }
    }

    @Override // com.google.android.flexbox.a
    public void onNewFlexLineAdded(b bVar) {
        if (isMainAxisDirectionHorizontal()) {
            if ((this.i & 4) > 0) {
                int i = bVar.e;
                int i2 = this.k;
                bVar.e = i + i2;
                bVar.f += i2;
                return;
            }
            return;
        }
        if ((this.h & 4) > 0) {
            int i3 = bVar.e;
            int i4 = this.j;
            bVar.e = i3 + i4;
            bVar.f += i4;
        }
    }

    public void setAlignContent(int i) {
        if (this.e != i) {
            this.e = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.d != i) {
            this.d = i;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable drawable) {
        if (drawable == this.f) {
            return;
        }
        this.f = drawable;
        if (drawable != null) {
            this.j = drawable.getIntrinsicHeight();
        } else {
            this.j = 0;
        }
        if (this.f == null && this.g == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        if (drawable == this.g) {
            return;
        }
        this.g = drawable;
        if (drawable != null) {
            this.k = drawable.getIntrinsicWidth();
        } else {
            this.k = 0;
        }
        if (this.f == null && this.g == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setFlexDirection(int i) {
        if (this.a != i) {
            this.a = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.a
    public void setFlexLines(List<b> list) {
        this.o = list;
    }

    public void setFlexWrap(int i) {
        if (this.b != i) {
            this.b = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.c != i) {
            this.c = i;
            requestLayout();
        }
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.h) {
            this.h = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.i) {
            this.i = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.a
    public void updateViewCache(int i, View view) {
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = new c(this);
        this.o = new ArrayList();
        this.p = new c.a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.c1, i, 0);
        this.a = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.b = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.c = typedArrayObtainStyledAttributes.getInt(7, 0);
        this.d = typedArrayObtainStyledAttributes.getInt(1, 4);
        this.e = typedArrayObtainStyledAttributes.getInt(0, 5);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(2);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(3);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(4);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i2 = typedArrayObtainStyledAttributes.getInt(8, 0);
        if (i2 != 0) {
            this.i = i2;
            this.h = i2;
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(10, 0);
        if (i3 != 0) {
            this.i = i3;
        }
        int i4 = typedArrayObtainStyledAttributes.getInt(9, 0);
        if (i4 != 0) {
            this.h = i4;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new a();
        private int mAlignSelf;
        private float mFlexBasisPercent;
        private float mFlexGrow;
        private float mFlexShrink;
        private int mMaxHeight;
        private int mMaxWidth;
        private int mMinHeight;
        private int mMinWidth;
        private int mOrder;
        private boolean mWrapBefore;

        public static class a implements Parcelable.Creator<LayoutParams> {
            @Override // android.os.Parcelable.Creator
            public final LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final LayoutParams[] newArray(int i) {
                return new LayoutParams[i];
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mOrder = 1;
            this.mFlexGrow = BitmapDescriptorFactory.HUE_RED;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.d1);
            this.mOrder = typedArrayObtainStyledAttributes.getInt(8, 1);
            this.mFlexGrow = typedArrayObtainStyledAttributes.getFloat(2, BitmapDescriptorFactory.HUE_RED);
            this.mFlexShrink = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
            this.mAlignSelf = typedArrayObtainStyledAttributes.getInt(0, -1);
            this.mFlexBasisPercent = typedArrayObtainStyledAttributes.getFraction(1, 1, 1, -1.0f);
            this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
            this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 16777215);
            this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 16777215);
            this.mWrapBefore = typedArrayObtainStyledAttributes.getBoolean(9, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getAlignSelf() {
            return this.mAlignSelf;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexBasisPercent() {
            return this.mFlexBasisPercent;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexGrow() {
            return this.mFlexGrow;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexShrink() {
            return this.mFlexShrink;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxHeight() {
            return this.mMaxHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxWidth() {
            return this.mMaxWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinHeight() {
            return this.mMinHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinWidth() {
            return this.mMinWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return this.mOrder;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean isWrapBefore() {
            return this.mWrapBefore;
        }

        public void setAlignSelf(int i) {
            this.mAlignSelf = i;
        }

        public void setFlexBasisPercent(float f) {
            this.mFlexBasisPercent = f;
        }

        public void setFlexGrow(float f) {
            this.mFlexGrow = f;
        }

        public void setFlexShrink(float f) {
            this.mFlexShrink = f;
        }

        public void setHeight(int i) {
            ((ViewGroup.MarginLayoutParams) this).height = i;
        }

        public void setMaxHeight(int i) {
            this.mMaxHeight = i;
        }

        public void setMaxWidth(int i) {
            this.mMaxWidth = i;
        }

        public void setMinHeight(int i) {
            this.mMinHeight = i;
        }

        public void setMinWidth(int i) {
            this.mMinWidth = i;
        }

        public void setOrder(int i) {
            this.mOrder = i;
        }

        public void setWidth(int i) {
            ((ViewGroup.MarginLayoutParams) this).width = i;
        }

        public void setWrapBefore(boolean z) {
            this.mWrapBefore = z;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.mOrder);
            parcel.writeFloat(this.mFlexGrow);
            parcel.writeFloat(this.mFlexShrink);
            parcel.writeInt(this.mAlignSelf);
            parcel.writeFloat(this.mFlexBasisPercent);
            parcel.writeInt(this.mMinWidth);
            parcel.writeInt(this.mMinHeight);
            parcel.writeInt(this.mMaxWidth);
            parcel.writeInt(this.mMaxHeight);
            parcel.writeByte(this.mWrapBefore ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.mOrder = 1;
            this.mFlexGrow = BitmapDescriptorFactory.HUE_RED;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            this.mOrder = layoutParams.mOrder;
            this.mFlexGrow = layoutParams.mFlexGrow;
            this.mFlexShrink = layoutParams.mFlexShrink;
            this.mAlignSelf = layoutParams.mAlignSelf;
            this.mFlexBasisPercent = layoutParams.mFlexBasisPercent;
            this.mMinWidth = layoutParams.mMinWidth;
            this.mMinHeight = layoutParams.mMinHeight;
            this.mMaxWidth = layoutParams.mMaxWidth;
            this.mMaxHeight = layoutParams.mMaxHeight;
            this.mWrapBefore = layoutParams.mWrapBefore;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.mOrder = 1;
            this.mFlexGrow = BitmapDescriptorFactory.HUE_RED;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(int i, int i2) {
            super(new ViewGroup.LayoutParams(i, i2));
            this.mOrder = 1;
            this.mFlexGrow = BitmapDescriptorFactory.HUE_RED;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.mOrder = 1;
            this.mFlexGrow = BitmapDescriptorFactory.HUE_RED;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
        }

        public LayoutParams(Parcel parcel) {
            super(0, 0);
            this.mOrder = 1;
            this.mFlexGrow = BitmapDescriptorFactory.HUE_RED;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            this.mOrder = parcel.readInt();
            this.mFlexGrow = parcel.readFloat();
            this.mFlexShrink = parcel.readFloat();
            this.mAlignSelf = parcel.readInt();
            this.mFlexBasisPercent = parcel.readFloat();
            this.mMinWidth = parcel.readInt();
            this.mMinHeight = parcel.readInt();
            this.mMaxWidth = parcel.readInt();
            this.mMaxHeight = parcel.readInt();
            this.mWrapBefore = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }
}
