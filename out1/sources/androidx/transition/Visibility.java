package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import s2.j;
import s2.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class Visibility extends Transition {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String[] f3514z = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3515y = 3;

    @SuppressLint({"UniqueConstants"})
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface Mode {
    }

    public static class a extends AnimatorListenerAdapter implements Transition.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f3516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ViewGroup f3518c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f3520e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f3521f = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f3519d = true;

        public a(View view, int i10) {
            this.f3516a = view;
            this.f3517b = i10;
            this.f3518c = (ViewGroup) view.getParent();
            f(true);
        }

        @Override // androidx.transition.Transition.d
        public final void a(@NonNull Transition transition) {
            f(true);
        }

        @Override // androidx.transition.Transition.d
        public final void b(@NonNull Transition transition) {
        }

        @Override // androidx.transition.Transition.d
        public final void c(@NonNull Transition transition) {
            f(false);
        }

        @Override // androidx.transition.Transition.d
        public final void d(@NonNull Transition transition) {
            if (!this.f3521f) {
                k.f15730a.d(this.f3517b, this.f3516a);
                ViewGroup viewGroup = this.f3518c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            f(false);
            transition.z(this);
        }

        @Override // androidx.transition.Transition.d
        public final void e(@NonNull Transition transition) {
        }

        public final void f(boolean z10) {
            ViewGroup viewGroup;
            if (!this.f3519d || this.f3520e == z10 || (viewGroup = this.f3518c) == null) {
                return;
            }
            this.f3520e = z10;
            j.a(viewGroup, z10);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f3521f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (!this.f3521f) {
                k.f15730a.d(this.f3517b, this.f3516a);
                ViewGroup viewGroup = this.f3518c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            f(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationPause(Animator animator) {
            if (this.f3521f) {
                return;
            }
            k.f15730a.d(this.f3517b, this.f3516a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public final void onAnimationResume(Animator animator) {
            if (this.f3521f) {
                return;
            }
            k.f15730a.d(0, this.f3516a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3525d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ViewGroup f3526e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ViewGroup f3527f;
    }

    public static void N(s2.g gVar) {
        int visibility = gVar.f15723b.getVisibility();
        HashMap map = gVar.f15722a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = gVar.f15723b;
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static b O(s2.g gVar, s2.g gVar2) {
        b bVar = new b();
        bVar.f3522a = false;
        bVar.f3523b = false;
        if (gVar != null) {
            HashMap map = gVar.f15722a;
            if (map.containsKey("android:visibility:visibility")) {
                bVar.f3524c = ((Integer) map.get("android:visibility:visibility")).intValue();
                bVar.f3526e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                bVar.f3524c = -1;
                bVar.f3526e = null;
            }
        } else {
            bVar.f3524c = -1;
            bVar.f3526e = null;
        }
        if (gVar2 != null) {
            HashMap map2 = gVar2.f15722a;
            if (map2.containsKey("android:visibility:visibility")) {
                bVar.f3525d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                bVar.f3527f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                bVar.f3525d = -1;
                bVar.f3527f = null;
            }
        } else {
            bVar.f3525d = -1;
            bVar.f3527f = null;
        }
        if (gVar != null && gVar2 != null) {
            int i10 = bVar.f3524c;
            int i11 = bVar.f3525d;
            if (i10 != i11 || bVar.f3526e != bVar.f3527f) {
                if (i10 != i11) {
                    if (i10 == 0) {
                        bVar.f3523b = false;
                        bVar.f3522a = true;
                        return bVar;
                    }
                    if (i11 == 0) {
                        bVar.f3523b = true;
                        bVar.f3522a = true;
                        return bVar;
                    }
                } else {
                    if (bVar.f3527f == null) {
                        bVar.f3523b = false;
                        bVar.f3522a = true;
                        return bVar;
                    }
                    if (bVar.f3526e == null) {
                        bVar.f3523b = true;
                        bVar.f3522a = true;
                        return bVar;
                    }
                }
            }
        } else {
            if (gVar == null && bVar.f3525d == 0) {
                bVar.f3523b = true;
                bVar.f3522a = true;
                return bVar;
            }
            if (gVar2 == null && bVar.f3524c == 0) {
                bVar.f3523b = false;
                bVar.f3522a = true;
            }
        }
        return bVar;
    }

    public abstract ObjectAnimator P(ViewGroup viewGroup, View view, s2.g gVar, s2.g gVar2);

    public abstract ObjectAnimator Q(ViewGroup viewGroup, View view, s2.g gVar);

    @Override // androidx.transition.Transition
    public void d(@NonNull s2.g gVar) {
        N(gVar);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0089  */
    /* JADX WARN: Code duplicated, block: B:69:0x015b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0174 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:90:0x0217  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (O(p(r5, false), u(r5, false)).f3522a != false) goto L9;
     */
    @Override // androidx.transition.Transition
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator l(@androidx.annotation.NonNull android.view.ViewGroup r25, @androidx.annotation.Nullable s2.g r26, @androidx.annotation.Nullable s2.g r27) {
        /*
            Method dump skipped, instruction units count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.l(android.view.ViewGroup, s2.g, s2.g):android.animation.Animator");
    }

    @Override // androidx.transition.Transition
    @Nullable
    public final String[] t() {
        return f3514z;
    }

    @Override // androidx.transition.Transition
    public final boolean v(s2.g gVar, s2.g gVar2) {
        if (gVar == null && gVar2 == null) {
            return false;
        }
        if (gVar != null && gVar2 != null && gVar2.f15722a.containsKey("android:visibility:visibility") != gVar.f15722a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b bVarO = O(gVar, gVar2);
        if (bVarO.f3522a) {
            return bVarO.f3524c == 0 || bVarO.f3525d == 0;
        }
        return false;
    }
}
