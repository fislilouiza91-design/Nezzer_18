package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends RecyclerView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f3659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f3660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f3661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayoutManager f3662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f3665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3668j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3669k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3670l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3671m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3674c;
    }

    public f(@NonNull ViewPager2 viewPager2) {
        this.f3660b = viewPager2;
        RecyclerView recyclerView = viewPager2.mRecyclerView;
        this.f3661c = recyclerView;
        this.f3662d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f3665g = new a();
        d();
    }

    public final void b(int i10) {
        c cVar = this.f3659a;
        if (cVar != null) {
            cVar.c(i10);
        }
    }

    public final void c(int i10) {
        if ((this.f3663e == 3 && this.f3664f == 0) || this.f3664f == i10) {
            return;
        }
        this.f3664f = i10;
        c cVar = this.f3659a;
        if (cVar != null) {
            cVar.a(i10);
        }
    }

    public final void d() {
        this.f3663e = 0;
        this.f3664f = 0;
        a aVar = this.f3665g;
        aVar.f3672a = -1;
        aVar.f3673b = 0.0f;
        aVar.f3674c = 0;
        this.f3666h = -1;
        this.f3667i = -1;
        this.f3668j = false;
        this.f3669k = false;
        this.f3671m = false;
        this.f3670l = false;
    }

    public final void e(boolean z10) {
        this.f3671m = z10;
        this.f3663e = z10 ? 4 : 1;
        int i10 = this.f3667i;
        if (i10 != -1) {
            this.f3666h = i10;
            this.f3667i = -1;
        } else if (this.f3666h == -1) {
            this.f3666h = this.f3662d.findFirstVisibleItemPosition();
        }
        c(1);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x011c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0128  */
    /* JADX WARN: Code duplicated, block: B:67:0x0132 A[LOOP:2: B:64:0x0126->B:67:0x0132, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0135 A[SYNTHETIC] */
    public final void f() {
        int top;
        int childCount;
        int top2;
        int i10;
        int bottom;
        int i11;
        LinearLayoutManager linearLayoutManager = this.f3662d;
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        a aVar = this.f3665g;
        aVar.f3672a = iFindFirstVisibleItemPosition;
        if (iFindFirstVisibleItemPosition == -1) {
            aVar.f3672a = -1;
            aVar.f3673b = 0.0f;
            aVar.f3674c = 0;
            return;
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            aVar.f3672a = -1;
            aVar.f3673b = 0.0f;
            aVar.f3674c = 0;
            return;
        }
        int leftDecorationWidth = linearLayoutManager.getLeftDecorationWidth(viewFindViewByPosition);
        int rightDecorationWidth = linearLayoutManager.getRightDecorationWidth(viewFindViewByPosition);
        int topDecorationHeight = linearLayoutManager.getTopDecorationHeight(viewFindViewByPosition);
        int bottomDecorationHeight = linearLayoutManager.getBottomDecorationHeight(viewFindViewByPosition);
        ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            leftDecorationWidth += marginLayoutParams.leftMargin;
            rightDecorationWidth += marginLayoutParams.rightMargin;
            topDecorationHeight += marginLayoutParams.topMargin;
            bottomDecorationHeight += marginLayoutParams.bottomMargin;
        }
        int height = viewFindViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
        int width = viewFindViewByPosition.getWidth() + leftDecorationWidth + rightDecorationWidth;
        int orientation = linearLayoutManager.getOrientation();
        RecyclerView recyclerView = this.f3661c;
        if (orientation == 0) {
            top = (viewFindViewByPosition.getLeft() - leftDecorationWidth) - recyclerView.getPaddingLeft();
            if (this.f3660b.isRtl()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewFindViewByPosition.getTop() - topDecorationHeight) - recyclerView.getPaddingTop();
        }
        int i12 = -top;
        aVar.f3674c = i12;
        if (i12 >= 0) {
            aVar.f3673b = height != 0 ? i12 / height : 0.0f;
            return;
        }
        int childCount2 = linearLayoutManager.getChildCount();
        if (childCount2 != 0) {
            boolean z10 = linearLayoutManager.getOrientation() == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, childCount2, 2);
            for (int i13 = 0; i13 < childCount2; i13++) {
                View childAt = linearLayoutManager.getChildAt(i13);
                if (childAt == null) {
                    throw new IllegalStateException("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : b.f3649a;
                int[] iArr2 = iArr[i13];
                if (z10) {
                    top2 = childAt.getLeft();
                    i10 = marginLayoutParams2.leftMargin;
                } else {
                    top2 = childAt.getTop();
                    i10 = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i10;
                int[] iArr3 = iArr[i13];
                if (z10) {
                    bottom = childAt.getRight();
                    i11 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = childAt.getBottom();
                    i11 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i11;
            }
            Arrays.sort(iArr, new androidx.viewpager2.widget.a());
            int i14 = 1;
            while (true) {
                if (i14 >= childCount2) {
                    int[] iArr4 = iArr[0];
                    int i15 = iArr4[1];
                    int i16 = iArr4[0];
                    int i17 = i15 - i16;
                    if (i16 <= 0 && iArr[childCount2 - 1][1] >= i17) {
                        if (linearLayoutManager.getChildCount() <= 1) {
                        }
                    }
                } else if (iArr[i14 - 1][1] == iArr[i14][0]) {
                    i14++;
                }
                childCount = linearLayoutManager.getChildCount();
                for (int i18 = 0; i18 < childCount; i18++) {
                    if (!b.a(linearLayoutManager.getChildAt(i18))) {
                        throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                    }
                }
            }
        } else if (linearLayoutManager.getChildCount() <= 1) {
            childCount = linearLayoutManager.getChildCount();
            while (i18 < childCount) {
                if (!b.a(linearLayoutManager.getChildAt(i18))) {
                    throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                }
            }
        }
        Locale locale = Locale.US;
        throw new IllegalStateException(androidx.appcompat.view.menu.c.a(aVar.f3674c, "Page can only be offset by a positive amount, not by "));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
        c cVar;
        int i11 = this.f3663e;
        boolean z10 = true;
        if (!(i11 == 1 && this.f3664f == 1) && i10 == 1) {
            e(false);
            return;
        }
        if ((i11 == 1 || i11 == 4) && i10 == 2) {
            if (this.f3669k) {
                c(2);
                this.f3668j = true;
                return;
            }
            return;
        }
        if (i11 != 1 && i11 != 4) {
            z10 = false;
        }
        a aVar = this.f3665g;
        if (z10 && i10 == 0) {
            f();
            if (!this.f3669k) {
                int i12 = aVar.f3672a;
                if (i12 != -1 && (cVar = this.f3659a) != null) {
                    cVar.b(i12, 0.0f, 0);
                }
            } else if (aVar.f3674c == 0) {
                int i13 = this.f3666h;
                int i14 = aVar.f3672a;
                if (i13 != i14) {
                    b(i14);
                }
            }
            c(0);
            d();
        }
        if (this.f3663e == 2 && i10 == 0 && this.f3670l) {
            f();
            if (aVar.f3674c == 0) {
                int i15 = this.f3667i;
                int i16 = aVar.f3672a;
                if (i15 != i16) {
                    if (i16 == -1) {
                        i16 = 0;
                    }
                    b(i16);
                }
                c(0);
                d();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(@NonNull RecyclerView recyclerView, int i10, int i11) {
        int i12;
        this.f3669k = true;
        f();
        boolean z10 = this.f3668j;
        a aVar = this.f3665g;
        if (z10) {
            this.f3668j = false;
            if (i11 <= 0) {
                if (i11 == 0) {
                    if ((i10 < 0) == this.f3660b.isRtl()) {
                        if (aVar.f3674c != 0) {
                            i12 = aVar.f3672a + 1;
                        }
                    }
                }
                i12 = aVar.f3672a;
            } else if (aVar.f3674c != 0) {
                i12 = aVar.f3672a + 1;
            } else {
                i12 = aVar.f3672a;
            }
            this.f3667i = i12;
            if (this.f3666h != i12) {
                b(i12);
            }
        } else if (this.f3663e == 0) {
            int i13 = aVar.f3672a;
            if (i13 == -1) {
                i13 = 0;
            }
            b(i13);
        }
        int i14 = aVar.f3672a;
        if (i14 == -1) {
            i14 = 0;
        }
        float f10 = aVar.f3673b;
        int i15 = aVar.f3674c;
        c cVar = this.f3659a;
        if (cVar != null) {
            cVar.b(i14, f10, i15);
        }
        int i16 = aVar.f3672a;
        int i17 = this.f3667i;
        if ((i16 == i17 || i17 == -1) && aVar.f3674c == 0 && this.f3664f != 1) {
            c(0);
            d();
        }
    }
}
