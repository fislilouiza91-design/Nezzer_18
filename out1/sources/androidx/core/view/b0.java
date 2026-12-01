package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewParent f1943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewParent f1944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f1945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f1947e;

    public b0(@NonNull ViewGroup viewGroup) {
        this.f1945c = viewGroup;
    }

    public final boolean a(float f10, float f11, boolean z10) {
        ViewParent viewParentE;
        if (this.f1946d && (viewParentE = e(0)) != null) {
            try {
                return a1.a(viewParentE, this.f1945c, f10, f11, z10);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentE);
            }
        }
        return false;
    }

    public final boolean b(float f10, float f11) {
        ViewParent viewParentE;
        if (this.f1946d && (viewParentE = e(0)) != null) {
            try {
                return a1.b(viewParentE, this.f1945c, f10, f11);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentE);
            }
        }
        return false;
    }

    public final boolean c(int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2, int i12) {
        ViewParent viewParentE;
        int i13;
        int i14;
        if (!this.f1946d || (viewParentE = e(i12)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.f1945c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            i13 = iArr2[0];
            i14 = iArr2[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr == null) {
            if (this.f1947e == null) {
                this.f1947e = new int[2];
            }
            iArr = this.f1947e;
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        if (viewParentE instanceof c0) {
            ((c0) viewParentE).onNestedPreScroll(viewGroup, i10, i11, iArr3, i12);
        } else if (i12 == 0) {
            try {
                a1.c(viewParentE, viewGroup, i10, i11, iArr3);
            } catch (AbstractMethodError unused) {
                Objects.toString(viewParentE);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i13;
            iArr2[1] = iArr2[1] - i14;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    public final boolean d(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, @Nullable int[] iArr2) {
        ViewParent viewParentE;
        int i15;
        int i16;
        int[] iArr3;
        ViewGroup viewGroup;
        if (this.f1946d && (viewParentE = e(i14)) != null) {
            if (i10 != 0 || i11 != 0 || i12 != 0 || i13 != 0) {
                ViewGroup viewGroup2 = this.f1945c;
                if (iArr != null) {
                    viewGroup2.getLocationInWindow(iArr);
                    i15 = iArr[0];
                    i16 = iArr[1];
                } else {
                    i15 = 0;
                    i16 = 0;
                }
                if (iArr2 == null) {
                    if (this.f1947e == null) {
                        this.f1947e = new int[2];
                    }
                    int[] iArr4 = this.f1947e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (!(viewParentE instanceof d0)) {
                    iArr3[0] = iArr3[0] + i12;
                    iArr3[1] = iArr3[1] + i13;
                    if (viewParentE instanceof c0) {
                        c0 c0Var = (c0) viewParentE;
                        viewGroup = viewGroup2;
                        c0Var.onNestedScroll(viewGroup, i10, i11, i12, i13, i14);
                    } else if (i14 == 0) {
                        try {
                            a1.d(viewParentE, viewGroup2, i10, i11, i12, i13);
                        } catch (AbstractMethodError unused) {
                            Objects.toString(viewParentE);
                        }
                    }
                    if (iArr != null) {
                        viewGroup2.getLocationInWindow(iArr);
                        iArr[0] = iArr[0] - i15;
                        iArr[1] = iArr[1] - i16;
                    }
                    return true;
                }
                d0 d0Var = (d0) viewParentE;
                viewGroup = viewGroup2;
                d0Var.onNestedScroll(viewGroup, i10, i11, i12, i13, i14, iArr3);
                viewGroup2 = viewGroup;
                if (iArr != null) {
                    viewGroup2.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i15;
                    iArr[1] = iArr[1] - i16;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    public final ViewParent e(int i10) {
        if (i10 == 0) {
            return this.f1943a;
        }
        if (i10 != 1) {
            return null;
        }
        return this.f1944b;
    }

    public final boolean f(int i10) {
        return e(i10) != null;
    }

    public final void g(boolean z10) {
        if (this.f1946d) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.i.z(this.f1945c);
        }
        this.f1946d = z10;
    }

    public final boolean h(int i10, int i11) {
        boolean zF;
        if (!f(i11)) {
            if (this.f1946d) {
                ViewGroup viewGroup = this.f1945c;
                View view = viewGroup;
                for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
                    boolean z10 = parent instanceof c0;
                    if (z10) {
                        zF = ((c0) parent).onStartNestedScroll(view, viewGroup, i10, i11);
                    } else if (i11 == 0) {
                        try {
                            zF = a1.f(parent, view, viewGroup, i10);
                        } catch (AbstractMethodError unused) {
                            Objects.toString(parent);
                            zF = false;
                        }
                    } else {
                        zF = false;
                    }
                    if (zF) {
                        if (i11 == 0) {
                            this.f1943a = parent;
                        } else if (i11 == 1) {
                            this.f1944b = parent;
                        }
                        if (z10) {
                            ((c0) parent).onNestedScrollAccepted(view, viewGroup, i10, i11);
                        } else if (i11 == 0) {
                            try {
                                a1.e(parent, view, viewGroup, i10);
                            } catch (AbstractMethodError unused2) {
                                Objects.toString(parent);
                            }
                        }
                    } else {
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void i(int i10) {
        ViewParent viewParentE = e(i10);
        if (viewParentE != null) {
            boolean z10 = viewParentE instanceof c0;
            ViewGroup viewGroup = this.f1945c;
            if (z10) {
                ((c0) viewParentE).onStopNestedScroll(viewGroup, i10);
            } else if (i10 == 0) {
                try {
                    a1.g(viewParentE, viewGroup);
                } catch (AbstractMethodError unused) {
                    Objects.toString(viewParentE);
                }
            }
            if (i10 == 0) {
                this.f1943a = null;
            } else {
                if (i10 != 1) {
                    return;
                }
                this.f1944b = null;
            }
        }
    }
}
