package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.graphics.Rect;
import android.taobao.windvane.extra.uc.v;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import s2.h;
import s2.k;
import s2.m;
import s2.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class Transition implements Cloneable {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f3481v = {2, 1, 3, 4};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f3482w = new a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final ThreadLocal<androidx.collection.a<Animator, b>> f3483x = new ThreadLocal<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<s2.g> f3494k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList<s2.g> f3495l;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public s2.b f3502s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c f3503t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3484a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3485b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3486c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TimeInterpolator f3487d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<Integer> f3488e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<View> f3489f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f3490g = new h();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f3491h = new h();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TransitionSet f3492i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f3493j = f3481v;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<Animator> f3496m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3497n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3498o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3499p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList<d> f3500q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList<Animator> f3501r = new ArrayList<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a f3504u = f3482w;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface MatchOrder {
    }

    public static class a extends PathMotion {
        public final Path a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f3505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f3506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public s2.g f3507c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public q f3508d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Transition f3509e;
    }

    public static abstract class c {
        public abstract Rect a();
    }

    public interface d {
        void a(@NonNull Transition transition);

        void b(@NonNull Transition transition);

        void c(@NonNull Transition transition);

        void d(@NonNull Transition transition);

        void e(@NonNull Transition transition);
    }

    public static void c(h hVar, View view, s2.g gVar) {
        hVar.f15725a.put(view, gVar);
        int id = view.getId();
        if (id >= 0) {
            SparseArray<View> sparseArray = hVar.f15726b;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        String strK = ViewCompat.i.k(view);
        if (strK != null) {
            androidx.collection.a<String, View> aVar = hVar.f15728d;
            if (aVar.containsKey(strK)) {
                aVar.put(strK, null);
            } else {
                aVar.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                androidx.collection.e<View> eVar = hVar.f15727c;
                if (eVar.indexOfKey(itemIdAtPosition) < 0) {
                    ViewCompat.d.r(view, true);
                    eVar.put(itemIdAtPosition, view);
                    return;
                }
                View view2 = eVar.get(itemIdAtPosition);
                if (view2 != null) {
                    ViewCompat.d.r(view2, false);
                    eVar.put(itemIdAtPosition, null);
                }
            }
        }
    }

    public static androidx.collection.a<Animator, b> q() {
        ThreadLocal<androidx.collection.a<Animator, b>> threadLocal = f3483x;
        androidx.collection.a<Animator, b> aVar = threadLocal.get();
        if (aVar != null) {
            return aVar;
        }
        androidx.collection.a<Animator, b> aVar2 = new androidx.collection.a<>();
        threadLocal.set(aVar2);
        return aVar2;
    }

    @NonNull
    public void A(@NonNull View view) {
        this.f3489f.remove(view);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void B(View view) {
        if (this.f3498o) {
            if (!this.f3499p) {
                androidx.collection.a<Animator, b> aVarQ = q();
                int size = aVarQ.size();
                m mVar = k.f15730a;
                WindowId windowId = view.getWindowId();
                for (int i10 = size - 1; i10 >= 0; i10--) {
                    b bVarValueAt = aVarQ.valueAt(i10);
                    if (bVarValueAt.f3505a != null && bVarValueAt.f3508d.f15741a.equals(windowId)) {
                        aVarQ.keyAt(i10).resume();
                    }
                }
                ArrayList<d> arrayList = this.f3500q;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f3500q.clone();
                    int size2 = arrayList2.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        ((d) arrayList2.get(i11)).a(this);
                    }
                }
            }
            this.f3498o = false;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void D() {
        L();
        androidx.collection.a<Animator, b> aVarQ = q();
        for (Animator animator : this.f3501r) {
            if (aVarQ.containsKey(animator)) {
                L();
                if (animator != null) {
                    animator.addListener(new s2.c(this, aVarQ));
                    long j10 = this.f3486c;
                    if (j10 >= 0) {
                        animator.setDuration(j10);
                    }
                    long j11 = this.f3485b;
                    if (j11 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j11);
                    }
                    TimeInterpolator timeInterpolator = this.f3487d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new s2.d(this));
                    animator.start();
                }
            }
        }
        this.f3501r.clear();
        n();
    }

    @NonNull
    public void F(long j10) {
        this.f3486c = j10;
    }

    public void G(@Nullable c cVar) {
        this.f3503t = cVar;
    }

    @NonNull
    public void H(@Nullable TimeInterpolator timeInterpolator) {
        this.f3487d = timeInterpolator;
    }

    public void I(@Nullable a aVar) {
        if (aVar == null) {
            this.f3504u = f3482w;
        } else {
            this.f3504u = aVar;
        }
    }

    public void J(@Nullable s2.b bVar) {
        this.f3502s = bVar;
    }

    @NonNull
    public void K(long j10) {
        this.f3485b = j10;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final void L() {
        if (this.f3497n == 0) {
            ArrayList<d> arrayList = this.f3500q;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f3500q.clone();
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((d) arrayList2.get(i10)).b(this);
                }
            }
            this.f3499p = false;
        }
        this.f3497n++;
    }

    public String M(String str) {
        StringBuilder sbA = m0.b.a(str);
        sbA.append(getClass().getSimpleName());
        sbA.append("@");
        sbA.append(Integer.toHexString(hashCode()));
        sbA.append(": ");
        String string = sbA.toString();
        if (this.f3486c != -1) {
            string = a50.a.d(v.b(string, "dur("), this.f3486c, ") ");
        }
        if (this.f3485b != -1) {
            string = a50.a.d(v.b(string, "dly("), this.f3485b, ") ");
        }
        if (this.f3487d != null) {
            StringBuilder sbB = v.b(string, "interp(");
            sbB.append(this.f3487d);
            sbB.append(") ");
            string = sbB.toString();
        }
        ArrayList<Integer> arrayList = this.f3488e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f3489f;
        if (size <= 0 && arrayList2.size() <= 0) {
            return string;
        }
        String strB = android.taobao.windvane.jsbridge.api.d.b(string, "tgts(");
        if (arrayList.size() > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                if (i10 > 0) {
                    strB = android.taobao.windvane.jsbridge.api.d.b(strB, ", ");
                }
                StringBuilder sbA2 = m0.b.a(strB);
                sbA2.append(arrayList.get(i10));
                strB = sbA2.toString();
            }
        }
        if (arrayList2.size() > 0) {
            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                if (i11 > 0) {
                    strB = android.taobao.windvane.jsbridge.api.d.b(strB, ", ");
                }
                StringBuilder sbA3 = m0.b.a(strB);
                sbA3.append(arrayList2.get(i11));
                strB = sbA3.toString();
            }
        }
        return android.taobao.windvane.jsbridge.api.d.b(strB, ")");
    }

    @NonNull
    public void a(@NonNull d dVar) {
        if (this.f3500q == null) {
            this.f3500q = new ArrayList<>();
        }
        this.f3500q.add(dVar);
    }

    @NonNull
    public void b(@NonNull View view) {
        this.f3489f.add(view);
    }

    public abstract void d(@NonNull s2.g gVar);

    public final void e(View view, boolean z10) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            s2.g gVar = new s2.g(view);
            if (z10) {
                g(gVar);
            } else {
                d(gVar);
            }
            gVar.f15724c.add(this);
            f(gVar);
            if (z10) {
                c(this.f3490g, view, gVar);
            } else {
                c(this.f3491h, view, gVar);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                e(viewGroup.getChildAt(i10), z10);
            }
        }
    }

    public void f(s2.g gVar) {
        if (this.f3502s != null) {
            HashMap map = gVar.f15722a;
            if (map.isEmpty()) {
                return;
            }
            this.f3502s.getClass();
            String[] strArr = s2.b.f15714b;
            for (int i10 = 0; i10 < 2; i10++) {
                if (!map.containsKey(strArr[i10])) {
                    this.f3502s.getClass();
                    Integer numValueOf = (Integer) map.get("android:visibility:visibility");
                    View view = gVar.f15723b;
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(view.getVisibility());
                    }
                    map.put("android:visibilityPropagation:visibility", numValueOf);
                    int[] iArr = {iRound, 0};
                    view.getLocationOnScreen(iArr);
                    int iRound = Math.round(view.getTranslationX()) + iArr[0];
                    iArr[0] = (view.getWidth() / 2) + iRound;
                    int iRound2 = Math.round(view.getTranslationY()) + iArr[1];
                    iArr[1] = iRound2;
                    iArr[1] = (view.getHeight() / 2) + iRound2;
                    map.put("android:visibilityPropagation:center", iArr);
                    return;
                }
            }
        }
    }

    public abstract void g(@NonNull s2.g gVar);

    public final void i(ViewGroup viewGroup, boolean z10) {
        j(z10);
        ArrayList<Integer> arrayList = this.f3488e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f3489f;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z10);
            return;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            View viewFindViewById = viewGroup.findViewById(arrayList.get(i10).intValue());
            if (viewFindViewById != null) {
                s2.g gVar = new s2.g(viewFindViewById);
                if (z10) {
                    g(gVar);
                } else {
                    d(gVar);
                }
                gVar.f15724c.add(this);
                f(gVar);
                if (z10) {
                    c(this.f3490g, viewFindViewById, gVar);
                } else {
                    c(this.f3491h, viewFindViewById, gVar);
                }
            }
        }
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            View view = arrayList2.get(i11);
            s2.g gVar2 = new s2.g(view);
            if (z10) {
                g(gVar2);
            } else {
                d(gVar2);
            }
            gVar2.f15724c.add(this);
            f(gVar2);
            if (z10) {
                c(this.f3490g, view, gVar2);
            } else {
                c(this.f3491h, view, gVar2);
            }
        }
    }

    public final void j(boolean z10) {
        if (z10) {
            this.f3490g.f15725a.clear();
            this.f3490g.f15726b.clear();
            this.f3490g.f15727c.clear();
        } else {
            this.f3491h.f15725a.clear();
            this.f3491h.f15726b.clear();
            this.f3491h.f15727c.clear();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.f3501r = new ArrayList<>();
            transition.f3490g = new h();
            transition.f3491h = new h();
            transition.f3494k = null;
            transition.f3495l = null;
            return transition;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    @Nullable
    public Animator l(@NonNull ViewGroup viewGroup, @Nullable s2.g gVar, @Nullable s2.g gVar2) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01af  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:110:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:117:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:124:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:127:0x0209  */
    /* JADX WARN: Code duplicated, block: B:142:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:63:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x010f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0116  */
    /* JADX WARN: Code duplicated, block: B:70:0x011a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0122  */
    /* JADX WARN: Code duplicated, block: B:77:0x012c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0133  */
    /* JADX WARN: Code duplicated, block: B:83:0x013d  */
    /* JADX WARN: Code duplicated, block: B:87:0x016f  */
    /* JADX WARN: Code duplicated, block: B:89:0x017a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0190  */
    /* JADX WARN: Code duplicated, block: B:94:0x0199  */
    /* JADX WARN: Code duplicated, block: B:95:0x019b  */
    /* JADX WARN: Code duplicated, block: B:97:0x019e  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a3  */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void m(ViewGroup viewGroup, h hVar, h hVar2, ArrayList<s2.g> arrayList, ArrayList<s2.g> arrayList2) {
        Animator animatorL;
        int i10;
        char c10;
        View view;
        s2.g gVar;
        s2.b bVar;
        c cVar;
        Rect rectA;
        long j10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iRound;
        int iRound2;
        int width;
        int height;
        int iCenterY;
        int iCenterX;
        int i15;
        int i16;
        int i17;
        int iAbs;
        int iAbs2;
        int i18;
        int width2;
        long j11;
        long jRound;
        int[] iArr;
        int[] iArr2;
        int iIntValue;
        Integer num;
        androidx.collection.a<Animator, b> aVarQ = q();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long jMin = Long.MAX_VALUE;
        int i19 = 0;
        while (i19 < size) {
            s2.g gVar2 = arrayList.get(i19);
            s2.g gVar3 = arrayList2.get(i19);
            if (gVar2 != null && !gVar2.f15724c.contains(this)) {
                gVar2 = null;
            }
            if (gVar3 != null && !gVar3.f15724c.contains(this)) {
                gVar3 = null;
            }
            if (!(gVar2 == null && gVar3 == null) && ((gVar2 == null || gVar3 == null || v(gVar2, gVar3)) && (animatorL = l(viewGroup, gVar2, gVar3)) != null)) {
                String str = this.f3484a;
                if (gVar3 != null) {
                    String[] strArrT = t();
                    c10 = 1;
                    view = gVar3.f15723b;
                    i10 = size;
                    if (strArrT != null && strArrT.length > 0) {
                        gVar = new s2.g(view);
                        i19 = i19;
                        s2.g gVar4 = hVar2.f15725a.get(view);
                        if (gVar4 != null) {
                            int i20 = 0;
                            while (i20 < strArrT.length) {
                                HashMap map = gVar.f15722a;
                                int i21 = i20;
                                String str2 = strArrT[i21];
                                map.put(str2, gVar4.f15722a.get(str2));
                                i20 = i21 + 1;
                                gVar3 = gVar3;
                            }
                        }
                        gVar3 = gVar3;
                        int size2 = aVarQ.size();
                        for (int i22 = 0; i22 < size2; i22++) {
                            b bVar2 = aVarQ.get(aVarQ.keyAt(i22));
                            if (bVar2.f3507c != null && bVar2.f3505a == view && bVar2.f3506b.equals(str) && bVar2.f3507c.equals(gVar)) {
                                animatorL = null;
                                break;
                            }
                        }
                    }
                    if (animatorL == null) {
                        bVar = this.f3502s;
                        if (bVar != null) {
                            if (gVar2 == null || gVar3 != null) {
                                cVar = this.f3503t;
                                if (cVar == null) {
                                    rectA = null;
                                } else {
                                    rectA = cVar.a();
                                }
                                if (gVar3 != null) {
                                    iIntValue = 8;
                                    if (gVar2 == null) {
                                        j10 = 0;
                                    } else {
                                        j10 = 0;
                                        num = (Integer) gVar2.f15722a.get("android:visibilityPropagation:visibility");
                                        if (num != null) {
                                            iIntValue = num.intValue();
                                        }
                                    }
                                    if (iIntValue != 0) {
                                        gVar2 = gVar3;
                                        i11 = 1;
                                    }
                                    if (gVar2 == null && (iArr2 = (int[]) gVar2.f15722a.get("android:visibilityPropagation:center")) != null) {
                                        i12 = iArr2[0];
                                    } else {
                                        i12 = -1;
                                    }
                                    if (gVar2 == null && (iArr = (int[]) gVar2.f15722a.get("android:visibilityPropagation:center")) != null) {
                                        i13 = iArr[c10];
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = i13;
                                    int[] iArr3 = new int[2];
                                    viewGroup.getLocationOnScreen(iArr3);
                                    iRound = Math.round(viewGroup.getTranslationX()) + iArr3[0];
                                    iRound2 = Math.round(viewGroup.getTranslationY()) + iArr3[c10];
                                    width = viewGroup.getWidth() + iRound;
                                    height = viewGroup.getHeight() + iRound2;
                                    if (rectA != null) {
                                        iCenterX = rectA.centerX();
                                        iCenterY = rectA.centerY();
                                    } else {
                                        iCenterY = (iRound2 + height) / 2;
                                        iCenterX = (iRound + width) / 2;
                                    }
                                    i15 = bVar.f15715a;
                                    i16 = iCenterX;
                                    if (i15 == 8388611) {
                                        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                                        if (ViewCompat.e.d(viewGroup) == 1) {
                                            i15 = 5;
                                        } else {
                                            i15 = 3;
                                        }
                                    } else if (i15 == 8388613) {
                                        WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f1889a;
                                        if (ViewCompat.e.d(viewGroup) == 1) {
                                            i15 = 3;
                                        } else {
                                            i15 = 5;
                                        }
                                    }
                                    if (i15 != 3) {
                                        if (i15 != 5) {
                                            iAbs2 = Math.abs(iCenterY - i14) + (i12 - iRound);
                                        } else if (i15 != 48) {
                                            iAbs2 = Math.abs(i16 - i12) + (height - i14);
                                        } else if (i15 != 80) {
                                            iAbs2 = 0;
                                        } else {
                                            i17 = i14 - iRound2;
                                            iAbs = Math.abs(i16 - i12);
                                        }
                                        float f10 = iAbs2;
                                        i18 = bVar.f15715a;
                                        if (i18 != 3 || i18 == 5 || i18 == 8388611 || i18 == 8388613) {
                                            width2 = viewGroup.getWidth();
                                        } else {
                                            width2 = viewGroup.getHeight();
                                        }
                                        float f11 = f10 / width2;
                                        j11 = this.f3486c;
                                        if (j11 < j10) {
                                            j11 = 300;
                                        }
                                        jRound = Math.round(((j11 * ((long) i11)) / 3.0f) * f11);
                                    } else {
                                        i17 = width - i12;
                                        iAbs = Math.abs(iCenterY - i14);
                                    }
                                    iAbs2 = iAbs + i17;
                                    float f12 = iAbs2;
                                    i18 = bVar.f15715a;
                                    if (i18 != 3) {
                                        width2 = viewGroup.getWidth();
                                    } else {
                                        width2 = viewGroup.getWidth();
                                    }
                                    float f13 = f12 / width2;
                                    j11 = this.f3486c;
                                    if (j11 < j10) {
                                        j11 = 300;
                                    }
                                    jRound = Math.round(((j11 * ((long) i11)) / 3.0f) * f13);
                                } else {
                                    j10 = 0;
                                }
                                i11 = -1;
                                if (gVar2 == null) {
                                    i12 = -1;
                                } else {
                                    i12 = iArr2[0];
                                }
                                if (gVar2 == null) {
                                    i13 = -1;
                                } else {
                                    i13 = iArr[c10];
                                }
                                i14 = i13;
                                int[] iArr4 = new int[2];
                                viewGroup.getLocationOnScreen(iArr4);
                                iRound = Math.round(viewGroup.getTranslationX()) + iArr4[0];
                                iRound2 = Math.round(viewGroup.getTranslationY()) + iArr4[c10];
                                width = viewGroup.getWidth() + iRound;
                                height = viewGroup.getHeight() + iRound2;
                                if (rectA != null) {
                                    iCenterX = rectA.centerX();
                                    iCenterY = rectA.centerY();
                                } else {
                                    iCenterY = (iRound2 + height) / 2;
                                    iCenterX = (iRound + width) / 2;
                                }
                                i15 = bVar.f15715a;
                                i16 = iCenterX;
                                if (i15 == 8388611) {
                                    WeakHashMap<View, d1> weakHashMap3 = ViewCompat.f1889a;
                                    if (ViewCompat.e.d(viewGroup) == 1) {
                                        i15 = 5;
                                    } else {
                                        i15 = 3;
                                    }
                                } else if (i15 == 8388613) {
                                    WeakHashMap<View, d1> weakHashMap4 = ViewCompat.f1889a;
                                    if (ViewCompat.e.d(viewGroup) == 1) {
                                        i15 = 3;
                                    } else {
                                        i15 = 5;
                                    }
                                }
                                if (i15 != 3) {
                                    if (i15 != 5) {
                                        iAbs2 = Math.abs(iCenterY - i14) + (i12 - iRound);
                                    } else if (i15 != 48) {
                                        iAbs2 = Math.abs(i16 - i12) + (height - i14);
                                    } else if (i15 != 80) {
                                        iAbs2 = 0;
                                    } else {
                                        i17 = i14 - iRound2;
                                        iAbs = Math.abs(i16 - i12);
                                    }
                                    float f14 = iAbs2;
                                    i18 = bVar.f15715a;
                                    if (i18 != 3) {
                                        width2 = viewGroup.getWidth();
                                    } else {
                                        width2 = viewGroup.getWidth();
                                    }
                                    float f15 = f14 / width2;
                                    j11 = this.f3486c;
                                    if (j11 < j10) {
                                        j11 = 300;
                                    }
                                    jRound = Math.round(((j11 * ((long) i11)) / 3.0f) * f15);
                                } else {
                                    i17 = width - i12;
                                    iAbs = Math.abs(iCenterY - i14);
                                }
                                iAbs2 = iAbs + i17;
                                float f16 = iAbs2;
                                i18 = bVar.f15715a;
                                if (i18 != 3) {
                                    width2 = viewGroup.getWidth();
                                } else {
                                    width2 = viewGroup.getWidth();
                                }
                                float f17 = f16 / width2;
                                j11 = this.f3486c;
                                if (j11 < j10) {
                                    j11 = 300;
                                }
                                jRound = Math.round(((j11 * ((long) i11)) / 3.0f) * f17);
                            } else {
                                jRound = 0;
                            }
                            sparseIntArray.put(this.f3501r.size(), (int) jRound);
                            jMin = Math.min(jRound, jMin);
                        }
                        m mVar = k.f15730a;
                        q qVar = new q(viewGroup);
                        b bVar3 = new b();
                        bVar3.f3505a = view;
                        bVar3.f3506b = str;
                        bVar3.f3507c = gVar;
                        bVar3.f3508d = qVar;
                        bVar3.f3509e = this;
                        aVarQ.put(animatorL, bVar3);
                        this.f3501r.add(animatorL);
                    }
                } else {
                    i10 = size;
                    c10 = 1;
                    view = gVar2.f15723b;
                }
                gVar = null;
                if (animatorL == null) {
                    bVar = this.f3502s;
                    if (bVar != null) {
                        if (gVar2 == null) {
                            cVar = this.f3503t;
                            if (cVar == null) {
                                rectA = null;
                            } else {
                                rectA = cVar.a();
                            }
                            if (gVar3 != null) {
                                iIntValue = 8;
                                if (gVar2 == null) {
                                    j10 = 0;
                                } else {
                                    j10 = 0;
                                    num = (Integer) gVar2.f15722a.get("android:visibilityPropagation:visibility");
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    }
                                }
                                if (iIntValue != 0) {
                                    gVar2 = gVar3;
                                    i11 = 1;
                                }
                                if (gVar2 == null) {
                                    i12 = -1;
                                } else {
                                    i12 = iArr2[0];
                                }
                                if (gVar2 == null) {
                                    i13 = -1;
                                } else {
                                    i13 = iArr[c10];
                                }
                                i14 = i13;
                                int[] iArr5 = new int[2];
                                viewGroup.getLocationOnScreen(iArr5);
                                iRound = Math.round(viewGroup.getTranslationX()) + iArr5[0];
                                iRound2 = Math.round(viewGroup.getTranslationY()) + iArr5[c10];
                                width = viewGroup.getWidth() + iRound;
                                height = viewGroup.getHeight() + iRound2;
                                if (rectA != null) {
                                    iCenterX = rectA.centerX();
                                    iCenterY = rectA.centerY();
                                } else {
                                    iCenterY = (iRound2 + height) / 2;
                                    iCenterX = (iRound + width) / 2;
                                }
                                i15 = bVar.f15715a;
                                i16 = iCenterX;
                                if (i15 == 8388611) {
                                    WeakHashMap<View, d1> weakHashMap5 = ViewCompat.f1889a;
                                    if (ViewCompat.e.d(viewGroup) == 1) {
                                        i15 = 5;
                                    } else {
                                        i15 = 3;
                                    }
                                } else if (i15 == 8388613) {
                                    WeakHashMap<View, d1> weakHashMap6 = ViewCompat.f1889a;
                                    if (ViewCompat.e.d(viewGroup) == 1) {
                                        i15 = 3;
                                    } else {
                                        i15 = 5;
                                    }
                                }
                                if (i15 != 3) {
                                    if (i15 != 5) {
                                        iAbs2 = Math.abs(iCenterY - i14) + (i12 - iRound);
                                    } else if (i15 != 48) {
                                        iAbs2 = Math.abs(i16 - i12) + (height - i14);
                                    } else if (i15 != 80) {
                                        iAbs2 = 0;
                                    } else {
                                        i17 = i14 - iRound2;
                                        iAbs = Math.abs(i16 - i12);
                                    }
                                    float f18 = iAbs2;
                                    i18 = bVar.f15715a;
                                    if (i18 != 3) {
                                        width2 = viewGroup.getWidth();
                                    } else {
                                        width2 = viewGroup.getWidth();
                                    }
                                    float f19 = f18 / width2;
                                    j11 = this.f3486c;
                                    if (j11 < j10) {
                                        j11 = 300;
                                    }
                                    jRound = Math.round(((j11 * ((long) i11)) / 3.0f) * f19);
                                } else {
                                    i17 = width - i12;
                                    iAbs = Math.abs(iCenterY - i14);
                                }
                                iAbs2 = iAbs + i17;
                                float f110 = iAbs2;
                                i18 = bVar.f15715a;
                                if (i18 != 3) {
                                    width2 = viewGroup.getWidth();
                                } else {
                                    width2 = viewGroup.getWidth();
                                }
                                float f111 = f110 / width2;
                                j11 = this.f3486c;
                                if (j11 < j10) {
                                    j11 = 300;
                                }
                                jRound = Math.round(((j11 * ((long) i11)) / 3.0f) * f111);
                            } else {
                                j10 = 0;
                            }
                            i11 = -1;
                            if (gVar2 == null) {
                                i12 = -1;
                            } else {
                                i12 = iArr2[0];
                            }
                            if (gVar2 == null) {
                                i13 = -1;
                            } else {
                                i13 = iArr[c10];
                            }
                            i14 = i13;
                            int[] iArr6 = new int[2];
                            viewGroup.getLocationOnScreen(iArr6);
                            iRound = Math.round(viewGroup.getTranslationX()) + iArr6[0];
                            iRound2 = Math.round(viewGroup.getTranslationY()) + iArr6[c10];
                            width = viewGroup.getWidth() + iRound;
                            height = viewGroup.getHeight() + iRound2;
                            if (rectA != null) {
                                iCenterX = rectA.centerX();
                                iCenterY = rectA.centerY();
                            } else {
                                iCenterY = (iRound2 + height) / 2;
                                iCenterX = (iRound + width) / 2;
                            }
                            i15 = bVar.f15715a;
                            i16 = iCenterX;
                            if (i15 == 8388611) {
                                WeakHashMap<View, d1> weakHashMap7 = ViewCompat.f1889a;
                                if (ViewCompat.e.d(viewGroup) == 1) {
                                    i15 = 5;
                                } else {
                                    i15 = 3;
                                }
                            } else if (i15 == 8388613) {
                                WeakHashMap<View, d1> weakHashMap8 = ViewCompat.f1889a;
                                if (ViewCompat.e.d(viewGroup) == 1) {
                                    i15 = 3;
                                } else {
                                    i15 = 5;
                                }
                            }
                            if (i15 != 3) {
                                if (i15 != 5) {
                                    iAbs2 = Math.abs(iCenterY - i14) + (i12 - iRound);
                                } else if (i15 != 48) {
                                    iAbs2 = Math.abs(i16 - i12) + (height - i14);
                                } else if (i15 != 80) {
                                    iAbs2 = 0;
                                } else {
                                    i17 = i14 - iRound2;
                                    iAbs = Math.abs(i16 - i12);
                                }
                                float f112 = iAbs2;
                                i18 = bVar.f15715a;
                                if (i18 != 3) {
                                    width2 = viewGroup.getWidth();
                                } else {
                                    width2 = viewGroup.getWidth();
                                }
                                float f113 = f112 / width2;
                                j11 = this.f3486c;
                                if (j11 < j10) {
                                    j11 = 300;
                                }
                                jRound = Math.round(((j11 * ((long) i11)) / 3.0f) * f113);
                            } else {
                                i17 = width - i12;
                                iAbs = Math.abs(iCenterY - i14);
                            }
                            iAbs2 = iAbs + i17;
                            float f114 = iAbs2;
                            i18 = bVar.f15715a;
                            if (i18 != 3) {
                                width2 = viewGroup.getWidth();
                            } else {
                                width2 = viewGroup.getWidth();
                            }
                            float f115 = f114 / width2;
                            j11 = this.f3486c;
                            if (j11 < j10) {
                                j11 = 300;
                            }
                            jRound = Math.round(((j11 * ((long) i11)) / 3.0f) * f115);
                        } else {
                            cVar = this.f3503t;
                            if (cVar == null) {
                                rectA = null;
                            } else {
                                rectA = cVar.a();
                            }
                            if (gVar3 != null) {
                                iIntValue = 8;
                                if (gVar2 == null) {
                                    j10 = 0;
                                } else {
                                    j10 = 0;
                                    num = (Integer) gVar2.f15722a.get("android:visibilityPropagation:visibility");
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    }
                                }
                                if (iIntValue != 0) {
                                    gVar2 = gVar3;
                                    i11 = 1;
                                }
                                if (gVar2 == null) {
                                    i12 = -1;
                                } else {
                                    i12 = iArr2[0];
                                }
                                if (gVar2 == null) {
                                    i13 = -1;
                                } else {
                                    i13 = iArr[c10];
                                }
                                i14 = i13;
                                int[] iArr7 = new int[2];
                                viewGroup.getLocationOnScreen(iArr7);
                                iRound = Math.round(viewGroup.getTranslationX()) + iArr7[0];
                                iRound2 = Math.round(viewGroup.getTranslationY()) + iArr7[c10];
                                width = viewGroup.getWidth() + iRound;
                                height = viewGroup.getHeight() + iRound2;
                                if (rectA != null) {
                                    iCenterX = rectA.centerX();
                                    iCenterY = rectA.centerY();
                                } else {
                                    iCenterY = (iRound2 + height) / 2;
                                    iCenterX = (iRound + width) / 2;
                                }
                                i15 = bVar.f15715a;
                                i16 = iCenterX;
                                if (i15 == 8388611) {
                                    WeakHashMap<View, d1> weakHashMap9 = ViewCompat.f1889a;
                                    if (ViewCompat.e.d(viewGroup) == 1) {
                                        i15 = 5;
                                    } else {
                                        i15 = 3;
                                    }
                                } else if (i15 == 8388613) {
                                    WeakHashMap<View, d1> weakHashMap10 = ViewCompat.f1889a;
                                    if (ViewCompat.e.d(viewGroup) == 1) {
                                        i15 = 3;
                                    } else {
                                        i15 = 5;
                                    }
                                }
                                if (i15 != 3) {
                                    if (i15 != 5) {
                                        iAbs2 = Math.abs(iCenterY - i14) + (i12 - iRound);
                                    } else if (i15 != 48) {
                                        iAbs2 = Math.abs(i16 - i12) + (height - i14);
                                    } else if (i15 != 80) {
                                        iAbs2 = 0;
                                    } else {
                                        i17 = i14 - iRound2;
                                        iAbs = Math.abs(i16 - i12);
                                    }
                                    float f116 = iAbs2;
                                    i18 = bVar.f15715a;
                                    if (i18 != 3) {
                                        width2 = viewGroup.getWidth();
                                    } else {
                                        width2 = viewGroup.getWidth();
                                    }
                                    float f117 = f116 / width2;
                                    j11 = this.f3486c;
                                    if (j11 < j10) {
                                        j11 = 300;
                                    }
                                    jRound = Math.round(((j11 * ((long) i11)) / 3.0f) * f117);
                                } else {
                                    i17 = width - i12;
                                    iAbs = Math.abs(iCenterY - i14);
                                }
                                iAbs2 = iAbs + i17;
                                float f118 = iAbs2;
                                i18 = bVar.f15715a;
                                if (i18 != 3) {
                                    width2 = viewGroup.getWidth();
                                } else {
                                    width2 = viewGroup.getWidth();
                                }
                                float f119 = f118 / width2;
                                j11 = this.f3486c;
                                if (j11 < j10) {
                                    j11 = 300;
                                }
                                jRound = Math.round(((j11 * ((long) i11)) / 3.0f) * f119);
                            } else {
                                j10 = 0;
                            }
                            i11 = -1;
                            if (gVar2 == null) {
                                i12 = -1;
                            } else {
                                i12 = iArr2[0];
                            }
                            if (gVar2 == null) {
                                i13 = -1;
                            } else {
                                i13 = iArr[c10];
                            }
                            i14 = i13;
                            int[] iArr8 = new int[2];
                            viewGroup.getLocationOnScreen(iArr8);
                            iRound = Math.round(viewGroup.getTranslationX()) + iArr8[0];
                            iRound2 = Math.round(viewGroup.getTranslationY()) + iArr8[c10];
                            width = viewGroup.getWidth() + iRound;
                            height = viewGroup.getHeight() + iRound2;
                            if (rectA != null) {
                                iCenterX = rectA.centerX();
                                iCenterY = rectA.centerY();
                            } else {
                                iCenterY = (iRound2 + height) / 2;
                                iCenterX = (iRound + width) / 2;
                            }
                            i15 = bVar.f15715a;
                            i16 = iCenterX;
                            if (i15 == 8388611) {
                                WeakHashMap<View, d1> weakHashMap11 = ViewCompat.f1889a;
                                if (ViewCompat.e.d(viewGroup) == 1) {
                                    i15 = 5;
                                } else {
                                    i15 = 3;
                                }
                            } else if (i15 == 8388613) {
                                WeakHashMap<View, d1> weakHashMap12 = ViewCompat.f1889a;
                                if (ViewCompat.e.d(viewGroup) == 1) {
                                    i15 = 3;
                                } else {
                                    i15 = 5;
                                }
                            }
                            if (i15 != 3) {
                                if (i15 != 5) {
                                    iAbs2 = Math.abs(iCenterY - i14) + (i12 - iRound);
                                } else if (i15 != 48) {
                                    iAbs2 = Math.abs(i16 - i12) + (height - i14);
                                } else if (i15 != 80) {
                                    iAbs2 = 0;
                                } else {
                                    i17 = i14 - iRound2;
                                    iAbs = Math.abs(i16 - i12);
                                }
                                float f1110 = iAbs2;
                                i18 = bVar.f15715a;
                                if (i18 != 3) {
                                    width2 = viewGroup.getWidth();
                                } else {
                                    width2 = viewGroup.getWidth();
                                }
                                float f1111 = f1110 / width2;
                                j11 = this.f3486c;
                                if (j11 < j10) {
                                    j11 = 300;
                                }
                                jRound = Math.round(((j11 * ((long) i11)) / 3.0f) * f1111);
                            } else {
                                i17 = width - i12;
                                iAbs = Math.abs(iCenterY - i14);
                            }
                            iAbs2 = iAbs + i17;
                            float f1112 = iAbs2;
                            i18 = bVar.f15715a;
                            if (i18 != 3) {
                                width2 = viewGroup.getWidth();
                            } else {
                                width2 = viewGroup.getWidth();
                            }
                            float f1113 = f1112 / width2;
                            j11 = this.f3486c;
                            if (j11 < j10) {
                                j11 = 300;
                            }
                            jRound = Math.round(((j11 * ((long) i11)) / 3.0f) * f1113);
                        }
                        sparseIntArray.put(this.f3501r.size(), (int) jRound);
                        jMin = Math.min(jRound, jMin);
                    }
                    m mVar2 = k.f15730a;
                    q qVar2 = new q(viewGroup);
                    b bVar4 = new b();
                    bVar4.f3505a = view;
                    bVar4.f3506b = str;
                    bVar4.f3507c = gVar;
                    bVar4.f3508d = qVar2;
                    bVar4.f3509e = this;
                    aVarQ.put(animatorL, bVar4);
                    this.f3501r.add(animatorL);
                }
            } else {
                i10 = size;
                i19 = i19;
            }
            i19++;
            size = i10;
        }
        if (sparseIntArray.size() != 0) {
            for (int i23 = 0; i23 < sparseIntArray.size(); i23++) {
                Animator animator = this.f3501r.get(sparseIntArray.keyAt(i23));
                animator.setStartDelay(animator.getStartDelay() + (((long) sparseIntArray.valueAt(i23)) - jMin));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final void n() {
        int i10 = this.f3497n - 1;
        this.f3497n = i10;
        if (i10 == 0) {
            ArrayList<d> arrayList = this.f3500q;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f3500q.clone();
                int size = arrayList2.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((d) arrayList2.get(i11)).d(this);
                }
            }
            for (int i12 = 0; i12 < this.f3490g.f15727c.size(); i12++) {
                View viewValueAt = this.f3490g.f15727c.valueAt(i12);
                if (viewValueAt != null) {
                    WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                    ViewCompat.d.r(viewValueAt, false);
                }
            }
            for (int i13 = 0; i13 < this.f3491h.f15727c.size(); i13++) {
                View viewValueAt2 = this.f3491h.f15727c.valueAt(i13);
                if (viewValueAt2 != null) {
                    WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f1889a;
                    ViewCompat.d.r(viewValueAt2, false);
                }
            }
            this.f3499p = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void o(ViewGroup viewGroup) {
        androidx.collection.a<Animator, b> aVarQ = q();
        int size = aVarQ.size();
        if (viewGroup == null || size == 0) {
            return;
        }
        m mVar = k.f15730a;
        WindowId windowId = viewGroup.getWindowId();
        androidx.collection.a aVar = new androidx.collection.a(aVarQ);
        aVarQ.clear();
        for (int i10 = size - 1; i10 >= 0; i10--) {
            b bVar = (b) aVar.valueAt(i10);
            if (bVar.f3505a != null && bVar.f3508d.f15741a.equals(windowId)) {
                ((Animator) aVar.keyAt(i10)).end();
            }
        }
    }

    public final s2.g p(View view, boolean z10) {
        TransitionSet transitionSet = this.f3492i;
        if (transitionSet != null) {
            return transitionSet.p(view, z10);
        }
        ArrayList<s2.g> arrayList = z10 ? this.f3494k : this.f3495l;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            s2.g gVar = arrayList.get(i10);
            if (gVar == null) {
                return null;
            }
            if (gVar.f15723b == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (z10 ? this.f3495l : this.f3494k).get(i10);
        }
        return null;
    }

    @Nullable
    public String[] t() {
        return null;
    }

    public final String toString() {
        return M(CodeInputView.EMPTY_TEXT);
    }

    @Nullable
    public final s2.g u(@NonNull View view, boolean z10) {
        TransitionSet transitionSet = this.f3492i;
        if (transitionSet != null) {
            return transitionSet.u(view, z10);
        }
        return (z10 ? this.f3490g : this.f3491h).f15725a.get(view);
    }

    public boolean v(@Nullable s2.g gVar, @Nullable s2.g gVar2) {
        if (gVar != null && gVar2 != null) {
            String[] strArrT = t();
            HashMap map = gVar.f15722a;
            HashMap map2 = gVar2.f15722a;
            if (strArrT != null) {
                for (String str : strArrT) {
                    Object obj = map.get(str);
                    Object obj2 = map2.get(str);
                    if ((obj == null && obj2 == null) ? false : (obj == null || obj2 == null) ? true : !obj.equals(obj2)) {
                        return true;
                    }
                }
            } else {
                for (String str2 : map.keySet()) {
                    Object obj3 = map.get(str2);
                    Object obj4 = map2.get(str2);
                    if ((obj3 == null && obj4 == null) ? false : (obj3 == null || obj4 == null) ? true : !obj3.equals(obj4)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean w(View view) {
        int id = view.getId();
        ArrayList<Integer> arrayList = this.f3488e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f3489f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void x(ViewGroup viewGroup) {
        if (this.f3499p) {
            return;
        }
        androidx.collection.a<Animator, b> aVarQ = q();
        int size = aVarQ.size();
        m mVar = k.f15730a;
        WindowId windowId = viewGroup.getWindowId();
        for (int i10 = size - 1; i10 >= 0; i10--) {
            b bVarValueAt = aVarQ.valueAt(i10);
            if (bVarValueAt.f3505a != null && bVarValueAt.f3508d.f15741a.equals(windowId)) {
                aVarQ.keyAt(i10).pause();
            }
        }
        ArrayList<d> arrayList = this.f3500q;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f3500q.clone();
            int size2 = arrayList2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                ((d) arrayList2.get(i11)).c(this);
            }
        }
        this.f3498o = true;
    }

    @NonNull
    public void z(@NonNull d dVar) {
        ArrayList<d> arrayList = this.f3500q;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(dVar);
        if (this.f3500q.size() == 0) {
            this.f3500q = null;
        }
    }
}
