package com.google.android.flexbox;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.q;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    public final com.google.android.flexbox.a a;
    public boolean[] b;

    @Nullable
    public int[] c;

    @Nullable
    public long[] d;

    @Nullable
    public long[] e;

    public static class a {
        public List<com.google.android.flexbox.b> a;
        public int b;
    }

    public static class b implements Comparable<b> {
        public int a;
        public int b;

        @Override // java.lang.Comparable
        public final int compareTo(@NonNull b bVar) {
            b bVar2 = bVar;
            int i = this.b;
            int i2 = bVar2.b;
            return i != i2 ? i - i2 : this.a - bVar2.a;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Order{order=");
            sb.append(this.b);
            sb.append(", index=");
            return android.taobao.windvane.webview.c.a(sb, this.a, '}');
        }
    }

    public c(com.google.android.flexbox.a aVar) {
        this.a = aVar;
    }

    public static ArrayList e(int i, int i2, List list) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        com.google.android.flexbox.b bVar = new com.google.android.flexbox.b();
        bVar.g = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(bVar);
            }
            arrayList.add((com.google.android.flexbox.b) list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public static int[] r(int i, ArrayList arrayList, SparseIntArray sparseIntArray) {
        Collections.sort(arrayList);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            b bVar = (b) it.next();
            int i3 = bVar.a;
            iArr[i2] = i3;
            sparseIntArray.append(i3, bVar.b);
            i2++;
        }
        return iArr;
    }

    public final void a(List<com.google.android.flexbox.b> list, com.google.android.flexbox.b bVar, int i, int i2) {
        bVar.m = i2;
        this.a.onNewFlexLineAdded(bVar);
        bVar.p = i;
        list.add(bVar);
    }

    public final void b(a aVar, int i, int i2, int i3, int i4, int i5, @Nullable List<com.google.android.flexbox.b> list) {
        int childHeightMeasureSpec;
        int i6;
        boolean z;
        com.google.android.flexbox.a aVar2 = this.a;
        boolean zIsMainAxisDirectionHorizontal = aVar2.isMainAxisDirectionHorizontal();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        List<com.google.android.flexbox.b> arrayList = list == null ? new ArrayList<>() : list;
        aVar.a = arrayList;
        boolean z2 = i5 == -1;
        int paddingStart = zIsMainAxisDirectionHorizontal ? aVar2.getPaddingStart() : aVar2.getPaddingTop();
        int paddingEnd = zIsMainAxisDirectionHorizontal ? aVar2.getPaddingEnd() : aVar2.getPaddingBottom();
        int paddingTop = zIsMainAxisDirectionHorizontal ? aVar2.getPaddingTop() : aVar2.getPaddingStart();
        int paddingBottom = zIsMainAxisDirectionHorizontal ? aVar2.getPaddingBottom() : aVar2.getPaddingEnd();
        com.google.android.flexbox.b bVar = new com.google.android.flexbox.b();
        int i7 = i4;
        bVar.o = i7;
        int i8 = paddingStart + paddingEnd;
        bVar.e = i8;
        int flexItemCount = aVar2.getFlexItemCount();
        boolean z3 = z2;
        int iCombineMeasuredStates = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = Integer.MIN_VALUE;
        while (i7 < flexItemCount) {
            int i12 = flexItemCount;
            View reorderedFlexItemAt = aVar2.getReorderedFlexItemAt(i7);
            if (reorderedFlexItemAt != null) {
                if (reorderedFlexItemAt.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                    if (flexItem.getAlignSelf() == 4) {
                        bVar.n.add(Integer.valueOf(i7));
                    }
                    int width = zIsMainAxisDirectionHorizontal ? flexItem.getWidth() : flexItem.getHeight();
                    if (flexItem.getFlexBasisPercent() != -1.0f && mode == 1073741824) {
                        width = Math.round(size * flexItem.getFlexBasisPercent());
                    }
                    if (zIsMainAxisDirectionHorizontal) {
                        childHeightMeasureSpec = aVar2.getChildWidthMeasureSpec(i, flexItem.getMarginStart() + i8 + flexItem.getMarginEnd(), width);
                        int childHeightMeasureSpec2 = aVar2.getChildHeightMeasureSpec(i2, paddingTop + paddingBottom + flexItem.getMarginTop() + flexItem.getMarginBottom() + i9, flexItem.getHeight());
                        reorderedFlexItemAt.measure(childHeightMeasureSpec, childHeightMeasureSpec2);
                        v(reorderedFlexItemAt, i7, childHeightMeasureSpec, childHeightMeasureSpec2);
                    } else {
                        int childWidthMeasureSpec = aVar2.getChildWidthMeasureSpec(i2, paddingTop + paddingBottom + flexItem.getMarginStart() + flexItem.getMarginEnd() + i9, flexItem.getWidth());
                        childHeightMeasureSpec = aVar2.getChildHeightMeasureSpec(i, flexItem.getMarginTop() + i8 + flexItem.getMarginBottom(), width);
                        reorderedFlexItemAt.measure(childWidthMeasureSpec, childHeightMeasureSpec);
                        v(reorderedFlexItemAt, i7, childWidthMeasureSpec, childHeightMeasureSpec);
                    }
                    aVar2.updateViewCache(i7, reorderedFlexItemAt);
                    c(i7, reorderedFlexItemAt);
                    WeakHashMap weakHashMap = ViewCompat.a;
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, reorderedFlexItemAt.getMeasuredState());
                    int i13 = bVar.e;
                    int measuredWidth = (zIsMainAxisDirectionHorizontal ? reorderedFlexItemAt.getMeasuredWidth() : reorderedFlexItemAt.getMeasuredHeight()) + (zIsMainAxisDirectionHorizontal ? flexItem.getMarginStart() : flexItem.getMarginTop()) + (zIsMainAxisDirectionHorizontal ? flexItem.getMarginEnd() : flexItem.getMarginBottom());
                    if (aVar2.getFlexWrap() != 0) {
                        if (!flexItem.isWrapBefore()) {
                            if (mode != 0) {
                                int decorationLengthMainAxis = aVar2.getDecorationLengthMainAxis(reorderedFlexItemAt, i7, i10);
                                if (decorationLengthMainAxis > 0) {
                                    measuredWidth += decorationLengthMainAxis;
                                }
                                if (size < i13 + measuredWidth) {
                                }
                            }
                            bVar.h++;
                            i10++;
                            i6 = i11;
                        }
                        if (bVar.a() > 0) {
                            a(arrayList, bVar, i7 > 0 ? i7 - 1 : 0, i9);
                            i9 += bVar.g;
                        }
                        if (zIsMainAxisDirectionHorizontal) {
                            if (flexItem.getHeight() == -1) {
                                reorderedFlexItemAt.measure(childHeightMeasureSpec, aVar2.getChildHeightMeasureSpec(i2, aVar2.getPaddingBottom() + aVar2.getPaddingTop() + flexItem.getMarginTop() + flexItem.getMarginBottom() + i9, flexItem.getHeight()));
                                c(i7, reorderedFlexItemAt);
                            }
                        } else if (flexItem.getWidth() == -1) {
                            reorderedFlexItemAt.measure(aVar2.getChildWidthMeasureSpec(i2, aVar2.getPaddingRight() + aVar2.getPaddingLeft() + flexItem.getMarginLeft() + flexItem.getMarginRight() + i9, flexItem.getWidth()), childHeightMeasureSpec);
                            c(i7, reorderedFlexItemAt);
                        }
                        bVar = new com.google.android.flexbox.b();
                        bVar.h = 1;
                        bVar.e = i8;
                        bVar.o = i7;
                        i6 = Integer.MIN_VALUE;
                        i10 = 0;
                    } else {
                        bVar.h++;
                        i10++;
                        i6 = i11;
                    }
                    int[] iArr = this.c;
                    if (iArr != null) {
                        iArr[i7] = arrayList.size();
                    }
                    bVar.e = (zIsMainAxisDirectionHorizontal ? reorderedFlexItemAt.getMeasuredWidth() : reorderedFlexItemAt.getMeasuredHeight()) + (zIsMainAxisDirectionHorizontal ? flexItem.getMarginStart() : flexItem.getMarginTop()) + (zIsMainAxisDirectionHorizontal ? flexItem.getMarginEnd() : flexItem.getMarginBottom()) + bVar.e;
                    bVar.j += flexItem.getFlexGrow();
                    bVar.k += flexItem.getFlexShrink();
                    aVar2.onNewFlexItemAdded(reorderedFlexItemAt, i7, i10, bVar);
                    int iMax = Math.max(i6, aVar2.getDecorationLengthCrossAxis(reorderedFlexItemAt) + (zIsMainAxisDirectionHorizontal ? reorderedFlexItemAt.getMeasuredHeight() : reorderedFlexItemAt.getMeasuredWidth()) + (zIsMainAxisDirectionHorizontal ? flexItem.getMarginTop() : flexItem.getMarginStart()) + (zIsMainAxisDirectionHorizontal ? flexItem.getMarginBottom() : flexItem.getMarginEnd()));
                    bVar.g = Math.max(bVar.g, iMax);
                    if (zIsMainAxisDirectionHorizontal) {
                        if (aVar2.getFlexWrap() != 2) {
                            bVar.l = Math.max(bVar.l, reorderedFlexItemAt.getBaseline() + flexItem.getMarginTop());
                        } else {
                            bVar.l = Math.max(bVar.l, (reorderedFlexItemAt.getMeasuredHeight() - reorderedFlexItemAt.getBaseline()) + flexItem.getMarginBottom());
                        }
                    }
                    if (i7 == i12 - 1 && bVar.a() != 0) {
                        a(arrayList, bVar, i7, i9);
                        i9 += bVar.g;
                    }
                    if (i5 == -1 || arrayList.size() <= 0 || ((com.google.android.flexbox.b) androidx.appcompat.view.menu.a.a(1, arrayList)).p < i5 || i7 < i5 || z3) {
                        z = z3;
                    } else {
                        i9 = -bVar.g;
                        z = true;
                    }
                    if (i9 > i3 && z) {
                        break;
                    } else {
                        i11 = iMax;
                    }
                } else {
                    bVar.i++;
                    bVar.h++;
                    if (i7 == i12 - 1 && bVar.a() != 0) {
                        a(arrayList, bVar, i7, i9);
                    }
                }
                i7++;
                z3 = z;
                flexItemCount = i12;
                mode = mode;
            } else if (i7 == i12 - 1 && bVar.a() != 0) {
                a(arrayList, bVar, i7, i9);
            }
            z = z3;
            mode = mode;
            i7++;
            z3 = z;
            flexItemCount = i12;
            mode = mode;
        }
        aVar.b = iCombineMeasuredStates;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    public final void c(int i, View view) {
        boolean z;
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z2 = true;
        if (measuredWidth >= flexItem.getMinWidth()) {
            if (measuredWidth > flexItem.getMaxWidth()) {
                measuredWidth = flexItem.getMaxWidth();
            } else {
                z = false;
            }
            if (measuredHeight < flexItem.getMinHeight()) {
                measuredHeight = flexItem.getMinHeight();
            } else if (measuredHeight > flexItem.getMaxHeight()) {
                measuredHeight = flexItem.getMaxHeight();
            } else {
                z2 = z;
            }
            if (z2) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                v(view, i, iMakeMeasureSpec, iMakeMeasureSpec2);
                this.a.updateViewCache(i, view);
            }
        }
        measuredWidth = flexItem.getMinWidth();
        z = true;
        if (measuredHeight < flexItem.getMinHeight()) {
            measuredHeight = flexItem.getMinHeight();
        } else if (measuredHeight > flexItem.getMaxHeight()) {
            measuredHeight = flexItem.getMaxHeight();
        } else {
            z2 = z;
        }
        if (z2) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            v(view, i, iMakeMeasureSpec3, iMakeMeasureSpec4);
            this.a.updateViewCache(i, view);
        }
    }

    public final void d(int i, List list) {
        int i2 = this.c[i];
        if (i2 == -1) {
            i2 = 0;
        }
        for (int size = list.size() - 1; size >= i2; size--) {
            list.remove(size);
        }
        int[] iArr = this.c;
        int length = iArr.length - 1;
        if (i > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i, length, -1);
        }
        long[] jArr = this.d;
        int length2 = jArr.length - 1;
        if (i > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i, length2, 0L);
        }
    }

    @NonNull
    public final ArrayList f(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            FlexItem flexItem = (FlexItem) this.a.getFlexItemAt(i2).getLayoutParams();
            b bVar = new b();
            bVar.b = flexItem.getOrder();
            bVar.a = i2;
            arrayList.add(bVar);
        }
        return arrayList;
    }

    public final void g(int i, int i2, int i3) {
        int mode;
        int size;
        com.google.android.flexbox.a aVar = this.a;
        int flexDirection = aVar.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(flexDirection, "Invalid flex direction: "));
            }
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        }
        List<com.google.android.flexbox.b> flexLinesInternal = aVar.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = aVar.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).g = size - i3;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = aVar.getAlignContent();
                if (alignContent == 1) {
                    com.google.android.flexbox.b bVar = new com.google.android.flexbox.b();
                    bVar.g = size - sumOfCrossSize;
                    flexLinesInternal.add(0, bVar);
                    return;
                }
                if (alignContent == 2) {
                    aVar.setFlexLines(e(size, sumOfCrossSize, flexLinesInternal));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size2 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size3 = flexLinesInternal.size();
                    float f = BitmapDescriptorFactory.HUE_RED;
                    while (i4 < size3) {
                        arrayList.add(flexLinesInternal.get(i4));
                        if (i4 != flexLinesInternal.size() - 1) {
                            com.google.android.flexbox.b bVar2 = new com.google.android.flexbox.b();
                            if (i4 == flexLinesInternal.size() - 2) {
                                bVar2.g = Math.round(f + size2);
                                f = BitmapDescriptorFactory.HUE_RED;
                            } else {
                                bVar2.g = Math.round(size2);
                            }
                            int i5 = bVar2.g;
                            float f2 = (size2 - i5) + f;
                            if (f2 > 1.0f) {
                                bVar2.g = i5 + 1;
                                f2 -= 1.0f;
                            } else if (f2 < -1.0f) {
                                bVar2.g = i5 - 1;
                                f2 += 1.0f;
                            }
                            f = f2;
                            arrayList.add(bVar2);
                        }
                        i4++;
                    }
                    aVar.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        aVar.setFlexLines(e(size, sumOfCrossSize, flexLinesInternal));
                        return;
                    }
                    int size4 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    com.google.android.flexbox.b bVar3 = new com.google.android.flexbox.b();
                    bVar3.g = size4;
                    for (com.google.android.flexbox.b bVar4 : flexLinesInternal) {
                        arrayList2.add(bVar3);
                        arrayList2.add(bVar4);
                        arrayList2.add(bVar3);
                    }
                    aVar.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size5 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size6 = flexLinesInternal.size();
                    float f3 = BitmapDescriptorFactory.HUE_RED;
                    while (i4 < size6) {
                        com.google.android.flexbox.b bVar5 = flexLinesInternal.get(i4);
                        float f4 = bVar5.g + size5;
                        if (i4 == flexLinesInternal.size() - 1) {
                            f4 += f3;
                            f3 = BitmapDescriptorFactory.HUE_RED;
                        }
                        int iRound = Math.round(f4);
                        float f5 = (f4 - iRound) + f3;
                        if (f5 > 1.0f) {
                            iRound++;
                            f5 -= 1.0f;
                        } else if (f5 < -1.0f) {
                            iRound--;
                            f5 += 1.0f;
                        }
                        f3 = f5;
                        bVar5.g = iRound;
                        i4++;
                    }
                }
            }
        }
    }

    public final void h(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i4;
        int i5;
        com.google.android.flexbox.a aVar = this.a;
        int flexItemCount = aVar.getFlexItemCount();
        boolean[] zArr = this.b;
        if (zArr == null) {
            if (flexItemCount < 10) {
                flexItemCount = 10;
            }
            this.b = new boolean[flexItemCount];
        } else if (zArr.length < flexItemCount) {
            int length = zArr.length * 2;
            if (length >= flexItemCount) {
                flexItemCount = length;
            }
            this.b = new boolean[flexItemCount];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i3 >= aVar.getFlexItemCount()) {
            return;
        }
        int flexDirection = aVar.getFlexDirection();
        int flexDirection2 = aVar.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            if (mode != 1073741824) {
                size = aVar.getLargestMainSize();
            }
            paddingLeft = aVar.getPaddingLeft();
            paddingRight = aVar.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(flexDirection, "Invalid flex direction: "));
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = aVar.getLargestMainSize();
            }
            paddingLeft = aVar.getPaddingTop();
            paddingRight = aVar.getPaddingBottom();
        }
        int i6 = paddingRight + paddingLeft;
        int i7 = size;
        int[] iArr = this.c;
        int i8 = iArr != null ? iArr[i3] : 0;
        List<com.google.android.flexbox.b> flexLinesInternal = aVar.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i8 < size2) {
            com.google.android.flexbox.b bVar = flexLinesInternal.get(i8);
            if (bVar.e < i7) {
                i4 = i;
                i5 = i2;
                l(i4, i5, bVar, i7, i6, false);
            } else {
                i4 = i;
                i5 = i2;
                q(i4, i5, bVar, i7, i6, false);
            }
            i8++;
            i = i4;
            i2 = i5;
        }
    }

    public final void i(int i) {
        int[] iArr = this.c;
        if (iArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.c = new int[i];
        } else if (iArr.length < i) {
            int length = iArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.c = Arrays.copyOf(iArr, i);
        }
    }

    public final void j(int i) {
        long[] jArr = this.d;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.d = new long[i];
        } else if (jArr.length < i) {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.d = Arrays.copyOf(jArr, i);
        }
    }

    public final void k(int i) {
        long[] jArr = this.e;
        if (jArr == null) {
            if (i < 10) {
                i = 10;
            }
            this.e = new long[i];
        } else if (jArr.length < i) {
            int length = jArr.length * 2;
            if (length >= i) {
                i = length;
            }
            this.e = Arrays.copyOf(jArr, i);
        }
    }

    public final void l(int i, int i2, com.google.android.flexbox.b bVar, int i3, int i4, boolean z) {
        int i5;
        float f;
        int iMax;
        double d;
        double d2;
        float f2 = bVar.j;
        if (f2 <= BitmapDescriptorFactory.HUE_RED || i3 < (i5 = bVar.e)) {
            return;
        }
        float f3 = (i3 - i5) / f2;
        bVar.e = i4 + bVar.f;
        if (!z) {
            bVar.g = Integer.MIN_VALUE;
        }
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        float f4 = BitmapDescriptorFactory.HUE_RED;
        while (i6 < bVar.h) {
            int i8 = bVar.o + i6;
            com.google.android.flexbox.a aVar = this.a;
            View reorderedFlexItemAt = aVar.getReorderedFlexItemAt(i8);
            if (reorderedFlexItemAt == null || reorderedFlexItemAt.getVisibility() == 8) {
                f = f3;
                z2 = z2;
            } else {
                FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                int flexDirection = aVar.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    f = f3;
                    boolean z3 = z2;
                    int measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr = this.e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i8];
                    }
                    int measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr2 = this.e;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i8] >> 32);
                    }
                    if (this.b[i8] || flexItem.getFlexGrow() <= BitmapDescriptorFactory.HUE_RED) {
                        z2 = z3;
                    } else {
                        float flexGrow = (flexItem.getFlexGrow() * f) + measuredWidth;
                        if (i6 == bVar.h - 1) {
                            flexGrow += f4;
                            f4 = BitmapDescriptorFactory.HUE_RED;
                        }
                        int iRound = Math.round(flexGrow);
                        if (iRound > flexItem.getMaxWidth()) {
                            iRound = flexItem.getMaxWidth();
                            this.b[i8] = true;
                            bVar.j -= flexItem.getFlexGrow();
                            z2 = true;
                        } else {
                            float f5 = (flexGrow - iRound) + f4;
                            double d3 = f5;
                            if (d3 > 1.0d) {
                                iRound++;
                                d = d3 - 1.0d;
                            } else {
                                if (d3 < -1.0d) {
                                    iRound--;
                                    d = d3 + 1.0d;
                                }
                                f4 = f5;
                                z2 = z3;
                            }
                            f5 = (float) d;
                            f4 = f5;
                            z2 = z3;
                        }
                        int iM = m(i2, flexItem, bVar.m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        reorderedFlexItemAt.measure(iMakeMeasureSpec, iM);
                        int measuredWidth2 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight2 = reorderedFlexItemAt.getMeasuredHeight();
                        v(reorderedFlexItemAt, i8, iMakeMeasureSpec, iM);
                        aVar.updateViewCache(i8, reorderedFlexItemAt);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i7, aVar.getDecorationLengthCrossAxis(reorderedFlexItemAt) + measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom());
                    bVar.e = measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight() + bVar.e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr3 = this.e;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i8] >> 32);
                    }
                    int measuredWidth3 = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr4 = this.e;
                    f = f3;
                    boolean z4 = z2;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i8];
                    }
                    if (this.b[i8] || flexItem.getFlexGrow() <= BitmapDescriptorFactory.HUE_RED) {
                        z2 = z4;
                    } else {
                        float flexGrow2 = (flexItem.getFlexGrow() * f) + measuredHeight3;
                        if (i6 == bVar.h - 1) {
                            flexGrow2 += f4;
                            f4 = BitmapDescriptorFactory.HUE_RED;
                        }
                        int iRound2 = Math.round(flexGrow2);
                        if (iRound2 > flexItem.getMaxHeight()) {
                            iRound2 = flexItem.getMaxHeight();
                            this.b[i8] = true;
                            bVar.j -= flexItem.getFlexGrow();
                            z2 = true;
                        } else {
                            float f6 = (flexGrow2 - iRound2) + f4;
                            double d4 = f6;
                            if (d4 > 1.0d) {
                                iRound2++;
                                d2 = d4 - 1.0d;
                            } else {
                                if (d4 < -1.0d) {
                                    iRound2--;
                                    d2 = d4 + 1.0d;
                                }
                                f4 = f6;
                                z2 = z4;
                            }
                            f6 = (float) d2;
                            f4 = f6;
                            z2 = z4;
                        }
                        int iN = n(i, flexItem, bVar.m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        reorderedFlexItemAt.measure(iN, iMakeMeasureSpec2);
                        measuredWidth3 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight4 = reorderedFlexItemAt.getMeasuredHeight();
                        v(reorderedFlexItemAt, i8, iN, iMakeMeasureSpec2);
                        aVar.updateViewCache(i8, reorderedFlexItemAt);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i7, aVar.getDecorationLengthCrossAxis(reorderedFlexItemAt) + measuredWidth3 + flexItem.getMarginLeft() + flexItem.getMarginRight());
                    bVar.e = measuredHeight3 + flexItem.getMarginTop() + flexItem.getMarginBottom() + bVar.e;
                }
                bVar.g = Math.max(bVar.g, iMax);
                i7 = iMax;
            }
            i6++;
            f3 = f;
        }
        if (!z2 || i5 == bVar.e) {
            return;
        }
        l(i, i2, bVar, i3, i4, true);
    }

    public final int m(int i, FlexItem flexItem, int i2) {
        com.google.android.flexbox.a aVar = this.a;
        int childHeightMeasureSpec = aVar.getChildHeightMeasureSpec(i, aVar.getPaddingBottom() + aVar.getPaddingTop() + flexItem.getMarginTop() + flexItem.getMarginBottom() + i2, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(childHeightMeasureSpec);
        if (size > flexItem.getMaxHeight()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMaxHeight(), View.MeasureSpec.getMode(childHeightMeasureSpec));
        }
        return size < flexItem.getMinHeight() ? View.MeasureSpec.makeMeasureSpec(flexItem.getMinHeight(), View.MeasureSpec.getMode(childHeightMeasureSpec)) : childHeightMeasureSpec;
    }

    public final int n(int i, FlexItem flexItem, int i2) {
        com.google.android.flexbox.a aVar = this.a;
        int childWidthMeasureSpec = aVar.getChildWidthMeasureSpec(i, aVar.getPaddingRight() + aVar.getPaddingLeft() + flexItem.getMarginLeft() + flexItem.getMarginRight() + i2, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(childWidthMeasureSpec);
        if (size > flexItem.getMaxWidth()) {
            return View.MeasureSpec.makeMeasureSpec(flexItem.getMaxWidth(), View.MeasureSpec.getMode(childWidthMeasureSpec));
        }
        return size < flexItem.getMinWidth() ? View.MeasureSpec.makeMeasureSpec(flexItem.getMinWidth(), View.MeasureSpec.getMode(childWidthMeasureSpec)) : childWidthMeasureSpec;
    }

    public final void o(View view, com.google.android.flexbox.b bVar, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        com.google.android.flexbox.a aVar = this.a;
        int alignItems = aVar.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int i5 = bVar.g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (aVar.getFlexWrap() != 2) {
                    int i6 = i2 + i5;
                    view.layout(i, (i6 - view.getMeasuredHeight()) - flexItem.getMarginBottom(), i3, i6 - flexItem.getMarginBottom());
                    return;
                } else {
                    view.layout(i, view.getMeasuredHeight() + (i2 - i5) + flexItem.getMarginTop(), i3, view.getMeasuredHeight() + (i4 - i5) + flexItem.getMarginTop());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i5 - view.getMeasuredHeight()) + flexItem.getMarginTop()) - flexItem.getMarginBottom()) / 2;
                if (aVar.getFlexWrap() != 2) {
                    int i7 = i2 + measuredHeight;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else {
                    int i8 = i2 - measuredHeight;
                    view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                    return;
                }
            }
            if (alignItems == 3) {
                if (aVar.getFlexWrap() != 2) {
                    int iMax = Math.max(bVar.l - view.getBaseline(), flexItem.getMarginTop());
                    view.layout(i, i2 + iMax, i3, i4 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max(view.getBaseline() + (bVar.l - view.getMeasuredHeight()), flexItem.getMarginBottom());
                    view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (aVar.getFlexWrap() != 2) {
            view.layout(i, i2 + flexItem.getMarginTop(), i3, i4 + flexItem.getMarginTop());
        } else {
            view.layout(i, i2 - flexItem.getMarginBottom(), i3, i4 - flexItem.getMarginBottom());
        }
    }

    public final void p(View view, com.google.android.flexbox.b bVar, boolean z, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.a.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int i5 = bVar.g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    view.layout(((i + i5) - view.getMeasuredWidth()) - flexItem.getMarginRight(), i2, ((i3 + i5) - view.getMeasuredWidth()) - flexItem.getMarginRight(), i4);
                    return;
                }
                view.layout(view.getMeasuredWidth() + (i - i5) + flexItem.getMarginLeft(), i2, view.getMeasuredWidth() + (i3 - i5) + flexItem.getMarginLeft(), i4);
                return;
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int iC = ((q.c(marginLayoutParams) + (i5 - view.getMeasuredWidth())) - q.b(marginLayoutParams)) / 2;
                if (z) {
                    view.layout(i - iC, i2, i3 - iC, i4);
                    return;
                } else {
                    view.layout(i + iC, i2, i3 + iC, i4);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z) {
            view.layout(i - flexItem.getMarginRight(), i2, i3 - flexItem.getMarginRight(), i4);
        } else {
            view.layout(i + flexItem.getMarginLeft(), i2, i3 + flexItem.getMarginLeft(), i4);
        }
    }

    public final void q(int i, int i2, com.google.android.flexbox.b bVar, int i3, int i4, boolean z) {
        int iMax;
        int i5 = bVar.e;
        float f = bVar.k;
        if (f <= BitmapDescriptorFactory.HUE_RED || i3 > i5) {
            return;
        }
        float f2 = (i5 - i3) / f;
        bVar.e = i4 + bVar.f;
        if (!z) {
            bVar.g = Integer.MIN_VALUE;
        }
        boolean z2 = false;
        int i6 = 0;
        float f3 = BitmapDescriptorFactory.HUE_RED;
        for (int i7 = 0; i7 < bVar.h; i7++) {
            int i8 = bVar.o + i7;
            com.google.android.flexbox.a aVar = this.a;
            View reorderedFlexItemAt = aVar.getReorderedFlexItemAt(i8);
            if (reorderedFlexItemAt != null && reorderedFlexItemAt.getVisibility() != 8) {
                FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                int flexDirection = aVar.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr = this.e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i8];
                    }
                    int measuredHeight = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr2 = this.e;
                    if (jArr2 != null) {
                        measuredHeight = (int) (jArr2[i8] >> 32);
                    }
                    if (!this.b[i8] && flexItem.getFlexShrink() > BitmapDescriptorFactory.HUE_RED) {
                        float flexShrink = measuredWidth - (flexItem.getFlexShrink() * f2);
                        if (i7 == bVar.h - 1) {
                            flexShrink += f3;
                            f3 = BitmapDescriptorFactory.HUE_RED;
                        }
                        int iRound = Math.round(flexShrink);
                        if (iRound < flexItem.getMinWidth()) {
                            iRound = flexItem.getMinWidth();
                            this.b[i8] = true;
                            bVar.k -= flexItem.getFlexShrink();
                            z2 = true;
                        } else {
                            float f4 = (flexShrink - iRound) + f3;
                            double d = f4;
                            if (d > 1.0d) {
                                iRound++;
                                f4 -= 1.0f;
                            } else if (d < -1.0d) {
                                iRound--;
                                f4 += 1.0f;
                            }
                            f3 = f4;
                        }
                        int iM = m(i2, flexItem, bVar.m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        reorderedFlexItemAt.measure(iMakeMeasureSpec, iM);
                        int measuredWidth2 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight2 = reorderedFlexItemAt.getMeasuredHeight();
                        v(reorderedFlexItemAt, i8, iMakeMeasureSpec, iM);
                        aVar.updateViewCache(i8, reorderedFlexItemAt);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i6, aVar.getDecorationLengthCrossAxis(reorderedFlexItemAt) + measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom());
                    bVar.e = measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight() + bVar.e;
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = reorderedFlexItemAt.getMeasuredHeight();
                    long[] jArr3 = this.e;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i8] >> 32);
                    }
                    int measuredWidth3 = reorderedFlexItemAt.getMeasuredWidth();
                    long[] jArr4 = this.e;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i8];
                    }
                    if (!this.b[i8] && flexItem.getFlexShrink() > BitmapDescriptorFactory.HUE_RED) {
                        float flexShrink2 = measuredHeight3 - (flexItem.getFlexShrink() * f2);
                        if (i7 == bVar.h - 1) {
                            flexShrink2 += f3;
                            f3 = BitmapDescriptorFactory.HUE_RED;
                        }
                        int iRound2 = Math.round(flexShrink2);
                        if (iRound2 < flexItem.getMinHeight()) {
                            iRound2 = flexItem.getMinHeight();
                            this.b[i8] = true;
                            bVar.k -= flexItem.getFlexShrink();
                            z2 = true;
                        } else {
                            float f5 = (flexShrink2 - iRound2) + f3;
                            double d2 = f5;
                            if (d2 > 1.0d) {
                                iRound2++;
                                f5 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                iRound2--;
                                f5 += 1.0f;
                            }
                            f3 = f5;
                        }
                        int iN = n(i, flexItem, bVar.m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        reorderedFlexItemAt.measure(iN, iMakeMeasureSpec2);
                        measuredWidth3 = reorderedFlexItemAt.getMeasuredWidth();
                        int measuredHeight4 = reorderedFlexItemAt.getMeasuredHeight();
                        v(reorderedFlexItemAt, i8, iN, iMakeMeasureSpec2);
                        aVar.updateViewCache(i8, reorderedFlexItemAt);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i6, aVar.getDecorationLengthCrossAxis(reorderedFlexItemAt) + measuredWidth3 + flexItem.getMarginLeft() + flexItem.getMarginRight());
                    bVar.e = measuredHeight3 + flexItem.getMarginTop() + flexItem.getMarginBottom() + bVar.e;
                }
                bVar.g = Math.max(bVar.g, iMax);
                i6 = iMax;
            }
        }
        if (!z2 || i5 == bVar.e) {
            return;
        }
        q(i, i2, bVar, i3, i4, true);
    }

    public final void s(int i, int i2, View view) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int marginLeft = (i - flexItem.getMarginLeft()) - flexItem.getMarginRight();
        com.google.android.flexbox.a aVar = this.a;
        int iMin = Math.min(Math.max(marginLeft - aVar.getDecorationLengthCrossAxis(view), flexItem.getMinWidth()), flexItem.getMaxWidth());
        long[] jArr = this.e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) (jArr[i2] >> 32) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        v(view, i2, iMakeMeasureSpec2, iMakeMeasureSpec);
        aVar.updateViewCache(i2, view);
    }

    public final void t(int i, int i2, View view) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int marginTop = (i - flexItem.getMarginTop()) - flexItem.getMarginBottom();
        com.google.android.flexbox.a aVar = this.a;
        int iMin = Math.min(Math.max(marginTop - aVar.getDecorationLengthCrossAxis(view), flexItem.getMinHeight()), flexItem.getMaxHeight());
        long[] jArr = this.e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) jArr[i2] : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        v(view, i2, iMakeMeasureSpec, iMakeMeasureSpec2);
        aVar.updateViewCache(i2, view);
    }

    public final void u(int i) {
        View reorderedFlexItemAt;
        com.google.android.flexbox.a aVar = this.a;
        if (i >= aVar.getFlexItemCount()) {
            return;
        }
        int flexDirection = aVar.getFlexDirection();
        if (aVar.getAlignItems() != 4) {
            for (com.google.android.flexbox.b bVar : aVar.getFlexLinesInternal()) {
                for (Integer num : bVar.n) {
                    View reorderedFlexItemAt2 = aVar.getReorderedFlexItemAt(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        t(bVar.g, num.intValue(), reorderedFlexItemAt2);
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(flexDirection, "Invalid flex direction: "));
                        }
                        s(bVar.g, num.intValue(), reorderedFlexItemAt2);
                    }
                }
            }
            return;
        }
        int[] iArr = this.c;
        List<com.google.android.flexbox.b> flexLinesInternal = aVar.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
            com.google.android.flexbox.b bVar2 = flexLinesInternal.get(i2);
            int i3 = bVar2.h;
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = bVar2.o + i4;
                if (i4 < aVar.getFlexItemCount() && (reorderedFlexItemAt = aVar.getReorderedFlexItemAt(i5)) != null && reorderedFlexItemAt.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) reorderedFlexItemAt.getLayoutParams();
                    if (flexItem.getAlignSelf() == -1 || flexItem.getAlignSelf() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            t(bVar2.g, i5, reorderedFlexItemAt);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(flexDirection, "Invalid flex direction: "));
                            }
                            s(bVar2.g, i5, reorderedFlexItemAt);
                        }
                    }
                }
            }
        }
    }

    public final void v(View view, int i, int i2, int i3) {
        long[] jArr = this.d;
        if (jArr != null) {
            jArr[i] = (((long) i2) & 4294967295L) | (((long) i3) << 32);
        }
        long[] jArr2 = this.e;
        if (jArr2 != null) {
            jArr2[i] = (4294967295L & ((long) view.getMeasuredWidth())) | (((long) view.getMeasuredHeight()) << 32);
        }
    }
}
