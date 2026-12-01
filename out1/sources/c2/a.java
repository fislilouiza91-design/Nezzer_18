package c2;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.collection.i;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.alibaba.fastjson.parser.JSONToken;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import v1.w;
import v1.x;
import v1.z;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a extends androidx.core.view.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Rect f4593k = new Rect(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0047a f4594l = new C0047a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f4595m = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AccessibilityManager f4600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f4601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f4602g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f4596a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f4597b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f4598c = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f4599d = new int[2];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4603h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4604i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4605j = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c2.a$a, reason: collision with other inner class name */
    public static class C0047a {
    }

    public static class b {
    }

    public class c extends x {
        public c() {
        }

        @Override // v1.x
        public final w a(int i10) {
            return new w(AccessibilityNodeInfo.obtain(a.this.j(i10).f16548a));
        }

        @Override // v1.x
        public final w b(int i10) {
            a aVar = a.this;
            int i11 = i10 == 2 ? aVar.f4603h : aVar.f4604i;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return a(i11);
        }

        @Override // v1.x
        public final boolean c(int i10, int i11, Bundle bundle) {
            int i12;
            a aVar = a.this;
            View view = aVar.f4601f;
            if (i10 == -1) {
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                return ViewCompat.d.j(view, i11, bundle);
            }
            if (i11 == 1) {
                return aVar.p(i10);
            }
            if (i11 == 2) {
                return aVar.a(i10);
            }
            if (i11 != 64) {
                if (i11 != 128) {
                    return aVar.l(i10, i11, bundle);
                }
                if (aVar.f4603h != i10) {
                    return false;
                }
                aVar.f4603h = Integer.MIN_VALUE;
                view.invalidate();
                aVar.q(i10, 65536);
                return true;
            }
            AccessibilityManager accessibilityManager = aVar.f4600e;
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i12 = aVar.f4603h) == i10) {
                return false;
            }
            if (i12 != Integer.MIN_VALUE) {
                aVar.f4603h = Integer.MIN_VALUE;
                view.invalidate();
                aVar.q(i12, 65536);
            }
            aVar.f4603h = i10;
            view.invalidate();
            aVar.q(i10, 32768);
            return true;
        }
    }

    public a(@NonNull View view) {
        this.f4601f = view;
        this.f4600e = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        if (ViewCompat.d.c(view) == 0) {
            ViewCompat.d.s(view, 1);
        }
    }

    public final boolean a(int i10) {
        if (this.f4604i != i10) {
            return false;
        }
        this.f4604i = Integer.MIN_VALUE;
        o(i10, false);
        q(i10, 8);
        return true;
    }

    public final AccessibilityEvent b(int i10, int i11) {
        View view = this.f4601f;
        if (i10 == -1) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
            return accessibilityEventObtain;
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain(i11);
        w wVarJ = j(i10);
        accessibilityEventObtain2.getText().add(wVarJ.f());
        AccessibilityNodeInfo accessibilityNodeInfo = wVarJ.f16548a;
        accessibilityEventObtain2.setContentDescription(accessibilityNodeInfo.getContentDescription());
        accessibilityEventObtain2.setScrollable(accessibilityNodeInfo.isScrollable());
        accessibilityEventObtain2.setPassword(accessibilityNodeInfo.isPassword());
        accessibilityEventObtain2.setEnabled(accessibilityNodeInfo.isEnabled());
        accessibilityEventObtain2.setChecked(accessibilityNodeInfo.isChecked());
        if (accessibilityEventObtain2.getText().isEmpty() && accessibilityEventObtain2.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain2.setClassName(accessibilityNodeInfo.getClassName());
        z.a(accessibilityEventObtain2, view, i10);
        accessibilityEventObtain2.setPackageName(view.getContext().getPackageName());
        return accessibilityEventObtain2;
    }

    @NonNull
    public final w c(int i10) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        w wVar = new w(accessibilityNodeInfoObtain);
        wVar.o(true);
        wVar.p(true);
        wVar.j("android.view.View");
        Rect rect = f4593k;
        wVar.h(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        View view = this.f4601f;
        accessibilityNodeInfoObtain.setParent(view);
        n(i10, wVar);
        if (wVar.f() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f4597b;
        wVar.e(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(view.getContext().getPackageName());
        wVar.f16549b = i10;
        accessibilityNodeInfoObtain.setSource(view, i10);
        if (this.f4603h == i10) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            wVar.a(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            wVar.a(64);
        }
        boolean z10 = this.f4604i == i10;
        if (z10) {
            wVar.a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            wVar.a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z10);
        int[] iArr = this.f4599d;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.f4596a;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            wVar.e(rect3);
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f4598c;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                accessibilityNodeInfoObtain.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (parent instanceof View) {
                        View view2 = (View) parent;
                        if (view2.getAlpha() > 0.0f && view2.getVisibility() == 0) {
                            parent = view2.getParent();
                        }
                    }
                    if (parent != null) {
                        wVar.f16548a.setVisibleToUser(true);
                    }
                }
            }
        }
        return wVar;
    }

    public final boolean d(@NonNull MotionEvent motionEvent) {
        AccessibilityManager accessibilityManager = this.f4600e;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iF = f(motionEvent.getX(), motionEvent.getY());
            r(iF);
            return iF != Integer.MIN_VALUE;
        }
        if (action != 10 || this.f4605j == Integer.MIN_VALUE) {
            return false;
        }
        r(Integer.MIN_VALUE);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    public final boolean e(@NonNull KeyEvent keyEvent) {
        int i10;
        int i11 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i12 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case JSONToken.SET /* 21 */:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i12 = 33;
                                } else if (keyCode == 21) {
                                    i12 = 17;
                                } else if (keyCode != 22) {
                                    i12 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z10 = false;
                                while (i11 < repeatCount && i(i12, null)) {
                                    i11++;
                                    z10 = true;
                                }
                                return z10;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i10 = this.f4604i;
                                if (i10 != Integer.MIN_VALUE) {
                                    l(i10, 16, null);
                                }
                                return true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i10 = this.f4604i;
                    if (i10 != Integer.MIN_VALUE) {
                        l(i10, 16, null);
                    }
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return i(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return i(1, null);
                }
            }
        }
        return false;
    }

    public abstract int f(float f10, float f11);

    public abstract void g(ArrayList arrayList);

    @Override // androidx.core.view.a
    public final x getAccessibilityNodeProvider(View view) {
        if (this.f4602g == null) {
            this.f4602g = new c();
        }
        return this.f4602g;
    }

    public final void h(int i10) {
        View view;
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f4600e.isEnabled() || (parent = (view = this.f4601f).getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventB = b(i10, 2048);
        v1.b.b(accessibilityEventB, 0);
        parent.requestSendAccessibilityEvent(view, accessibilityEventB);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:57:0x010a  */
    /* JADX WARN: Code duplicated, block: B:66:0x011f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0140  */
    /* JADX WARN: Code duplicated, block: B:89:0x019b  */
    public final boolean i(int i10, @Nullable Rect rect) {
        Object obj;
        Object obj2;
        w wVar;
        int i11;
        Rect rect2;
        int iJ;
        Rect rect3;
        int i12;
        w wVar2;
        int i13;
        int iD;
        int iE;
        ArrayList arrayList = new ArrayList();
        g(arrayList);
        i iVar = new i();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            iVar.g(i14, c(i14));
        }
        int i15 = this.f4604i;
        int iF = Integer.MIN_VALUE;
        w wVar3 = i15 == Integer.MIN_VALUE ? null : (w) iVar.e(i15, null);
        C0047a c0047a = f4594l;
        b bVar = f4595m;
        View view = this.f4601f;
        if (i10 == 1 || i10 == 2) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            boolean z10 = ViewCompat.e.d(view) == 1;
            bVar.getClass();
            int iJ2 = iVar.j();
            ArrayList arrayList2 = new ArrayList(iJ2);
            for (int i16 = 0; i16 < iJ2; i16++) {
                arrayList2.add((w) iVar.k(i16));
            }
            Collections.sort(arrayList2, new c2.b.a(z10, c0047a));
            if (i10 == 1) {
                int size = arrayList2.size();
                if (wVar3 != null) {
                    size = arrayList2.indexOf(wVar3);
                }
                int i17 = size - 1;
                if (i17 >= 0) {
                    obj = arrayList2.get(i17);
                    obj2 = obj;
                } else {
                    obj2 = null;
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (wVar3 == null ? -1 : arrayList2.lastIndexOf(wVar3)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                    obj2 = obj;
                } else {
                    obj2 = null;
                }
            }
            wVar = (w) obj2;
        } else {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect4 = new Rect();
            int i18 = this.f4604i;
            if (i18 != Integer.MIN_VALUE) {
                j(i18).e(rect4);
            } else if (rect != null) {
                rect4.set(rect);
            } else {
                int width = view.getWidth();
                int height = view.getHeight();
                if (i10 == 17) {
                    rect4.set(width, 0, width, height);
                } else if (i10 == 33) {
                    rect4.set(0, height, width, height);
                } else if (i10 == 66) {
                    rect4.set(-1, 0, -1, height);
                } else {
                    if (i10 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect4.set(0, -1, width, -1);
                }
                rect2 = new Rect(rect4);
                if (i10 != 17) {
                    rect2.offset(rect4.width() + 1, 0);
                } else if (i10 != 33) {
                    rect2.offset(0, rect4.height() + 1);
                } else if (i10 != 66) {
                    rect2.offset(-(rect4.width() + 1), 0);
                } else {
                    if (i10 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect2.offset(0, -(rect4.height() + 1));
                }
                bVar.getClass();
                iJ = iVar.j();
                rect3 = new Rect();
                wVar = null;
                for (i12 = 0; i12 < iJ; i12++) {
                    wVar2 = (w) iVar.k(i12);
                    if (wVar2 == wVar3) {
                        c0047a.getClass();
                        wVar2.e(rect3);
                        if (c2.b.c(i10, rect4, rect3)) {
                            if (c2.b.c(i10, rect4, rect2) || c2.b.a(i10, rect4, rect3, rect2)) {
                                rect2.set(rect3);
                                wVar = wVar2;
                            } else if (c2.b.a(i10, rect4, rect2, rect3)) {
                                int iD2 = c2.b.d(i10, rect4, rect3);
                                int iE2 = c2.b.e(i10, rect4, rect3);
                                i13 = (iE2 * iE2) + (iD2 * 13 * iD2);
                                iD = c2.b.d(i10, rect4, rect2);
                                iE = c2.b.e(i10, rect4, rect2);
                                if (i13 < (iE * iE) + (iD * 13 * iD)) {
                                    rect2.set(rect3);
                                    wVar = wVar2;
                                }
                            }
                        }
                    }
                }
            }
            rect2 = new Rect(rect4);
            if (i10 != 17) {
                rect2.offset(rect4.width() + 1, 0);
            } else if (i10 != 33) {
                rect2.offset(0, rect4.height() + 1);
            } else if (i10 != 66) {
                rect2.offset(-(rect4.width() + 1), 0);
            } else {
                if (i10 == 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                rect2.offset(0, -(rect4.height() + 1));
            }
            bVar.getClass();
            iJ = iVar.j();
            rect3 = new Rect();
            wVar = null;
            while (i12 < iJ) {
                wVar2 = (w) iVar.k(i12);
                if (wVar2 == wVar3) {
                    c0047a.getClass();
                    wVar2.e(rect3);
                    if (c2.b.c(i10, rect4, rect3)) {
                        if (c2.b.c(i10, rect4, rect2)) {
                            rect2.set(rect3);
                            wVar = wVar2;
                        } else if (c2.b.a(i10, rect4, rect2, rect3)) {
                            int iD3 = c2.b.d(i10, rect4, rect3);
                            int iE3 = c2.b.e(i10, rect4, rect3);
                            i13 = (iE3 * iE3) + (iD3 * 13 * iD3);
                            iD = c2.b.d(i10, rect4, rect2);
                            iE = c2.b.e(i10, rect4, rect2);
                            if (i13 < (iE * iE) + (iD * 13 * iD)) {
                                rect2.set(rect3);
                                wVar = wVar2;
                            }
                        }
                    }
                }
            }
        }
        w wVar4 = wVar;
        if (wVar4 != null) {
            if (iVar.f829a) {
                iVar.d();
            }
            int i19 = 0;
            while (true) {
                if (i19 >= iVar.f832d) {
                    i11 = -1;
                    break;
                }
                if (iVar.f831c[i19] == wVar4) {
                    i11 = i19;
                    break;
                }
                i19++;
            }
            iF = iVar.f(i11);
        }
        return p(iF);
    }

    @NonNull
    public final w j(int i10) {
        if (i10 != -1) {
            return c(i10);
        }
        View view = this.f4601f;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
        w wVar = new w(accessibilityNodeInfoObtain);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        g(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            wVar.f16548a.addChild(view, ((Integer) arrayList.get(i11)).intValue());
        }
        return wVar;
    }

    public final void k(boolean z10, int i10, @Nullable Rect rect) {
        int i11 = this.f4604i;
        if (i11 != Integer.MIN_VALUE) {
            a(i11);
        }
        if (z10) {
            i(i10, rect);
        }
    }

    public abstract boolean l(int i10, int i11, @Nullable Bundle bundle);

    public abstract void n(int i10, @NonNull w wVar);

    @Override // androidx.core.view.a
    public final void onInitializeAccessibilityNodeInfo(View view, w wVar) {
        super.onInitializeAccessibilityNodeInfo(view, wVar);
        m(wVar);
    }

    public final boolean p(int i10) {
        int i11;
        View view = this.f4601f;
        if ((!view.isFocused() && !view.requestFocus()) || (i11 = this.f4604i) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            a(i11);
        }
        this.f4604i = i10;
        o(i10, true);
        q(i10, 8);
        return true;
    }

    public final void q(int i10, int i11) {
        View view;
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f4600e.isEnabled() || (parent = (view = this.f4601f).getParent()) == null) {
            return;
        }
        parent.requestSendAccessibilityEvent(view, b(i10, i11));
    }

    public final void r(int i10) {
        int i11 = this.f4605j;
        if (i11 == i10) {
            return;
        }
        this.f4605j = i10;
        q(i10, 128);
        q(i11, 256);
    }

    public void m(@NonNull w wVar) {
    }

    public void o(int i10, boolean z10) {
    }
}
