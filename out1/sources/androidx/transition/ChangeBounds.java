package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import java.util.HashMap;
import java.util.WeakHashMap;
import s2.j;
import s2.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ChangeBounds extends Transition {
    public static final c A;
    public static final d B;
    public static final e C;
    public static final f D;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String[] f3467y = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final b f3468z;

    public static class a extends Property<Drawable, PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f3469a;

        @Override // android.util.Property
        public final PointF get(Drawable drawable) {
            Rect rect = this.f3469a;
            drawable.copyBounds(rect);
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        public final void set(Drawable drawable, PointF pointF) {
            Drawable drawable2 = drawable;
            PointF pointF2 = pointF;
            Rect rect = this.f3469a;
            drawable2.copyBounds(rect);
            rect.offsetTo(Math.round(pointF2.x), Math.round(pointF2.y));
            drawable2.setBounds(rect);
        }
    }

    public static class b extends Property<i, PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            iVar2.getClass();
            iVar2.f3472a = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            iVar2.f3473b = iRound;
            int i10 = iVar2.f3477f + 1;
            iVar2.f3477f = i10;
            if (i10 == iVar2.f3478g) {
                k.a(iVar2.f3476e, iVar2.f3472a, iRound, iVar2.f3474c, iVar2.f3475d);
                iVar2.f3477f = 0;
                iVar2.f3478g = 0;
            }
        }
    }

    public static class c extends Property<i, PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            iVar2.getClass();
            iVar2.f3474c = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            iVar2.f3475d = iRound;
            int i10 = iVar2.f3478g + 1;
            iVar2.f3478g = i10;
            if (iVar2.f3477f == i10) {
                k.a(iVar2.f3476e, iVar2.f3472a, iVar2.f3473b, iVar2.f3474c, iRound);
                iVar2.f3477f = 0;
                iVar2.f3478g = 0;
            }
        }
    }

    public static class d extends Property<View, PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            k.a(view2, view2.getLeft(), view2.getTop(), Math.round(pointF2.x), Math.round(pointF2.y));
        }
    }

    public static class e extends Property<View, PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            k.a(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
        }
    }

    public static class f extends Property<View, PointF> {
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int iRound = Math.round(pointF2.x);
            int iRound2 = Math.round(pointF2.y);
            k.a(view2, iRound, iRound2, view2.getWidth() + iRound, view2.getHeight() + iRound2);
        }
    }

    public class g extends AnimatorListenerAdapter {
        private i mViewBounds;

        public g(i iVar) {
            this.mViewBounds = iVar;
        }
    }

    public class h extends androidx.transition.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3470a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f3471b;

        public h(ViewGroup viewGroup) {
            this.f3471b = viewGroup;
        }

        @Override // androidx.transition.d, androidx.transition.Transition.d
        public final void a(@NonNull Transition transition) {
            j.a(this.f3471b, true);
        }

        @Override // androidx.transition.d, androidx.transition.Transition.d
        public final void c(@NonNull Transition transition) {
            j.a(this.f3471b, false);
        }

        @Override // androidx.transition.Transition.d
        public final void d(@NonNull Transition transition) {
            if (!this.f3470a) {
                j.a(this.f3471b, false);
            }
            transition.z(this);
        }

        @Override // androidx.transition.d, androidx.transition.Transition.d
        public final void e(@NonNull Transition transition) {
            j.a(this.f3471b, false);
            this.f3470a = true;
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3475d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f3476e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3477f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f3478g;
    }

    static {
        new a(PointF.class, "boundsOrigin").f3469a = new Rect();
        f3468z = new b(PointF.class, "topLeft");
        A = new c(PointF.class, "bottomRight");
        B = new d(PointF.class, "bottomRight");
        C = new e(PointF.class, "topLeft");
        D = new f(PointF.class, "position");
    }

    public static void N(s2.g gVar) {
        View view = gVar.f15723b;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        if (!ViewCompat.g.c(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = gVar.f15722a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", gVar.f15723b.getParent());
    }

    @Override // androidx.transition.Transition
    public final void d(@NonNull s2.g gVar) {
        N(gVar);
    }

    @Override // androidx.transition.Transition
    public final void g(@NonNull s2.g gVar) {
        N(gVar);
    }

    @Override // androidx.transition.Transition
    @Nullable
    public final Animator l(@NonNull ViewGroup viewGroup, @Nullable s2.g gVar, @Nullable s2.g gVar2) {
        int i10;
        ChangeBounds changeBounds;
        Animator animatorOfObject;
        if (gVar != null && gVar2 != null) {
            HashMap map = gVar.f15722a;
            HashMap map2 = gVar2.f15722a;
            ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
            ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
            if (viewGroup2 != null && viewGroup3 != null) {
                Rect rect = (Rect) map.get("android:changeBounds:bounds");
                Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
                int i11 = rect.left;
                int i12 = rect2.left;
                int i13 = rect.top;
                int i14 = rect2.top;
                int i15 = rect.right;
                int i16 = rect2.right;
                int i17 = rect.bottom;
                int i18 = rect2.bottom;
                int i19 = i15 - i11;
                int i20 = i17 - i13;
                int i21 = i16 - i12;
                int i22 = i18 - i14;
                Rect rect3 = (Rect) map.get("android:changeBounds:clip");
                Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
                if ((i19 == 0 || i20 == 0) && (i21 == 0 || i22 == 0)) {
                    i10 = 0;
                } else {
                    i10 = (i11 == i12 && i13 == i14) ? 0 : 1;
                    if (i15 != i16 || i17 != i18) {
                        i10++;
                    }
                }
                if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                    i10++;
                }
                if (i10 > 0) {
                    View view = gVar2.f15723b;
                    k.a(view, i11, i13, i15, i17);
                    if (i10 != 2) {
                        changeBounds = this;
                        animatorOfObject = (i11 == i12 && i13 == i14) ? ObjectAnimator.ofObject(view, B, (TypeConverter) null, changeBounds.f3504u.a(i15, i17, i16, i18)) : ObjectAnimator.ofObject(view, C, (TypeConverter) null, changeBounds.f3504u.a(i11, i13, i12, i14));
                    } else if (i19 == i21 && i20 == i22) {
                        changeBounds = this;
                        animatorOfObject = ObjectAnimator.ofObject(view, D, (TypeConverter) null, changeBounds.f3504u.a(i11, i13, i12, i14));
                    } else {
                        changeBounds = this;
                        i iVar = new i();
                        iVar.f3476e = view;
                        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(iVar, f3468z, (TypeConverter) null, changeBounds.f3504u.a(i11, i13, i12, i14));
                        ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(iVar, A, (TypeConverter) null, changeBounds.f3504u.a(i15, i17, i16, i18));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorOfObject, objectAnimatorOfObject2);
                        animatorSet.addListener(new g(iVar));
                        animatorOfObject = animatorSet;
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                        j.a(viewGroup4, true);
                        changeBounds.a(new h(viewGroup4));
                    }
                    return animatorOfObject;
                }
            }
        }
        return null;
    }

    @Override // androidx.transition.Transition
    @Nullable
    public final String[] t() {
        return f3467y;
    }
}
