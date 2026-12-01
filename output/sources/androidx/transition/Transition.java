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
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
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
    public static final int[] f4009v = {2, 1, 3, 4};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f4010w = new a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final ThreadLocal<androidx.collection.a<Animator, b>> f4011x = new ThreadLocal<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<s2.g> f4022k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList<s2.g> f4023l;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public s2.b f4030s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c f4031t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4012a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4013b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4014c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TimeInterpolator f4015d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<Integer> f4016e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<View> f4017f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f4018g = new h();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f4019h = new h();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TransitionSet f4020i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f4021j = f4009v;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<Animator> f4024m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4025n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4026o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4027p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList<d> f4028q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList<Animator> f4029r = new ArrayList<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a f4032u = f4010w;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public @interface MatchOrder {
    }

    public static class a extends PathMotion {
        public final Path a(float f12, float f13, float f14, float f15) {
            Path path = new Path();
            path.moveTo(f12, f13);
            path.lineTo(f14, f15);
            return path;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f4033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f4034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public s2.g f4035c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public q f4036d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Transition f4037e;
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
        hVar.f67823a.put(view, gVar);
        int id = view.getId();
        if (id >= 0) {
            SparseArray<View> sparseArray = hVar.f67824b;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
        String strK = ViewCompat.i.k(view);
        if (strK != null) {
            androidx.collection.a<String, View> aVar = hVar.f67826d;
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
                androidx.collection.e<View> eVar = hVar.f67825c;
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
        ThreadLocal<androidx.collection.a<Animator, b>> threadLocal = f4011x;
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
        this.f4017f.remove(view);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void B(View view) {
        if (this.f4026o) {
            if (!this.f4027p) {
                androidx.collection.a<Animator, b> aVarQ = q();
                int size = aVarQ.size();
                m mVar = k.f67828a;
                WindowId windowId = view.getWindowId();
                for (int i12 = size - 1; i12 >= 0; i12--) {
                    b bVarValueAt = aVarQ.valueAt(i12);
                    if (bVarValueAt.f4033a != null && bVarValueAt.f4036d.f67839a.equals(windowId)) {
                        aVarQ.keyAt(i12).resume();
                    }
                }
                ArrayList<d> arrayList = this.f4028q;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f4028q.clone();
                    int size2 = arrayList2.size();
                    for (int i13 = 0; i13 < size2; i13++) {
                        ((d) arrayList2.get(i13)).a(this);
                    }
                }
            }
            this.f4026o = false;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void D() {
        L();
        androidx.collection.a<Animator, b> aVarQ = q();
        for (Animator animator : this.f4029r) {
            if (aVarQ.containsKey(animator)) {
                L();
                if (animator != null) {
                    animator.addListener(new s2.c(this, aVarQ));
                    long j12 = this.f4014c;
                    if (j12 >= 0) {
                        animator.setDuration(j12);
                    }
                    long j13 = this.f4013b;
                    if (j13 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j13);
                    }
                    TimeInterpolator timeInterpolator = this.f4015d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new s2.d(this));
                    animator.start();
                }
            }
        }
        this.f4029r.clear();
        n();
    }

    @NonNull
    public void F(long j12) {
        this.f4014c = j12;
    }

    public void G(@Nullable c cVar) {
        this.f4031t = cVar;
    }

    @NonNull
    public void H(@Nullable TimeInterpolator timeInterpolator) {
        this.f4015d = timeInterpolator;
    }

    public void I(@Nullable a aVar) {
        if (aVar == null) {
            this.f4032u = f4010w;
        } else {
            this.f4032u = aVar;
        }
    }

    public void J(@Nullable s2.b bVar) {
        this.f4030s = bVar;
    }

    @NonNull
    public void K(long j12) {
        this.f4013b = j12;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final void L() {
        if (this.f4025n == 0) {
            ArrayList<d> arrayList = this.f4028q;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f4028q.clone();
                int size = arrayList2.size();
                for (int i12 = 0; i12 < size; i12++) {
                    ((d) arrayList2.get(i12)).b(this);
                }
            }
            this.f4027p = false;
        }
        this.f4025n++;
    }

    public String M(String str) {
        StringBuilder sbA = m0.b.a(str);
        sbA.append(getClass().getSimpleName());
        sbA.append("@");
        sbA.append(Integer.toHexString(hashCode()));
        sbA.append(": ");
        String string = sbA.toString();
        if (this.f4014c != -1) {
            string = a50.a.d(v.b(string, "dur("), this.f4014c, ") ");
        }
        if (this.f4013b != -1) {
            string = a50.a.d(v.b(string, "dly("), this.f4013b, ") ");
        }
        if (this.f4015d != null) {
            StringBuilder sbB = v.b(string, "interp(");
            sbB.append(this.f4015d);
            sbB.append(") ");
            string = sbB.toString();
        }
        ArrayList<Integer> arrayList = this.f4016e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f4017f;
        if (size <= 0 && arrayList2.size() <= 0) {
            return string;
        }
        String strB = android.taobao.windvane.jsbridge.api.d.b(string, "tgts(");
        if (arrayList.size() > 0) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                if (i12 > 0) {
                    strB = android.taobao.windvane.jsbridge.api.d.b(strB, AVFSCacheConstants.COMMA_SEP);
                }
                StringBuilder sbA2 = m0.b.a(strB);
                sbA2.append(arrayList.get(i12));
                strB = sbA2.toString();
            }
        }
        if (arrayList2.size() > 0) {
            for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                if (i13 > 0) {
                    strB = android.taobao.windvane.jsbridge.api.d.b(strB, AVFSCacheConstants.COMMA_SEP);
                }
                StringBuilder sbA3 = m0.b.a(strB);
                sbA3.append(arrayList2.get(i13));
                strB = sbA3.toString();
            }
        }
        return android.taobao.windvane.jsbridge.api.d.b(strB, ")");
    }

    @NonNull
    public void a(@NonNull d dVar) {
        if (this.f4028q == null) {
            this.f4028q = new ArrayList<>();
        }
        this.f4028q.add(dVar);
    }

    @NonNull
    public void b(@NonNull View view) {
        this.f4017f.add(view);
    }

    public abstract void d(@NonNull s2.g gVar);

    public final void e(View view, boolean z12) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            s2.g gVar = new s2.g(view);
            if (z12) {
                g(gVar);
            } else {
                d(gVar);
            }
            gVar.f67822c.add(this);
            f(gVar);
            if (z12) {
                c(this.f4018g, view, gVar);
            } else {
                c(this.f4019h, view, gVar);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                e(viewGroup.getChildAt(i12), z12);
            }
        }
    }

    public void f(s2.g gVar) {
        if (this.f4030s != null) {
            HashMap map = gVar.f67820a;
            if (map.isEmpty()) {
                return;
            }
            this.f4030s.getClass();
            String[] strArr = s2.b.f67812b;
            for (int i12 = 0; i12 < 2; i12++) {
                if (!map.containsKey(strArr[i12])) {
                    this.f4030s.getClass();
                    Integer numValueOf = (Integer) map.get("android:visibility:visibility");
                    View view = gVar.f67821b;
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

    public final void i(ViewGroup viewGroup, boolean z12) {
        j(z12);
        ArrayList<Integer> arrayList = this.f4016e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f4017f;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z12);
            return;
        }
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            View viewFindViewById = viewGroup.findViewById(arrayList.get(i12).intValue());
            if (viewFindViewById != null) {
                s2.g gVar = new s2.g(viewFindViewById);
                if (z12) {
                    g(gVar);
                } else {
                    d(gVar);
                }
                gVar.f67822c.add(this);
                f(gVar);
                if (z12) {
                    c(this.f4018g, viewFindViewById, gVar);
                } else {
                    c(this.f4019h, viewFindViewById, gVar);
                }
            }
        }
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            View view = arrayList2.get(i13);
            s2.g gVar2 = new s2.g(view);
            if (z12) {
                g(gVar2);
            } else {
                d(gVar2);
            }
            gVar2.f67822c.add(this);
            f(gVar2);
            if (z12) {
                c(this.f4018g, view, gVar2);
            } else {
                c(this.f4019h, view, gVar2);
            }
        }
    }

    public final void j(boolean z12) {
        if (z12) {
            this.f4018g.f67823a.clear();
            this.f4018g.f67824b.clear();
            this.f4018g.f67825c.clear();
        } else {
            this.f4019h.f67823a.clear();
            this.f4019h.f67824b.clear();
            this.f4019h.f67825c.clear();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.f4029r = new ArrayList<>();
            transition.f4018g = new h();
            transition.f4019h = new h();
            transition.f4022k = null;
            transition.f4023l = null;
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
        int i12;
        char c12;
        View view;
        s2.g gVar;
        s2.b bVar;
        c cVar;
        Rect rectA;
        long j12;
        int i13;
        int i14;
        int i15;
        int i16;
        int iRound;
        int iRound2;
        int width;
        int height;
        int iCenterY;
        int iCenterX;
        int i17;
        int i18;
        int i19;
        int iAbs;
        int iAbs2;
        int i22;
        int width2;
        long j13;
        long jRound;
        int[] iArr;
        int[] iArr2;
        int iIntValue;
        Integer num;
        androidx.collection.a<Animator, b> aVarQ = q();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long jMin = Long.MAX_VALUE;
        int i23 = 0;
        while (i23 < size) {
            s2.g gVar2 = arrayList.get(i23);
            s2.g gVar3 = arrayList2.get(i23);
            if (gVar2 != null && !gVar2.f67822c.contains(this)) {
                gVar2 = null;
            }
            if (gVar3 != null && !gVar3.f67822c.contains(this)) {
                gVar3 = null;
            }
            if (!(gVar2 == null && gVar3 == null) && ((gVar2 == null || gVar3 == null || v(gVar2, gVar3)) && (animatorL = l(viewGroup, gVar2, gVar3)) != null)) {
                String str = this.f4012a;
                if (gVar3 != null) {
                    String[] strArrT = t();
                    c12 = 1;
                    view = gVar3.f67821b;
                    i12 = size;
                    if (strArrT != null && strArrT.length > 0) {
                        gVar = new s2.g(view);
                        i23 = i23;
                        s2.g gVar4 = hVar2.f67823a.get(view);
                        if (gVar4 != null) {
                            int i24 = 0;
                            while (i24 < strArrT.length) {
                                HashMap map = gVar.f67820a;
                                int i25 = i24;
                                String str2 = strArrT[i25];
                                map.put(str2, gVar4.f67820a.get(str2));
                                i24 = i25 + 1;
                                gVar3 = gVar3;
                            }
                        }
                        gVar3 = gVar3;
                        int size2 = aVarQ.size();
                        for (int i26 = 0; i26 < size2; i26++) {
                            b bVar2 = aVarQ.get(aVarQ.keyAt(i26));
                            if (bVar2.f4035c != null && bVar2.f4033a == view && bVar2.f4034b.equals(str) && bVar2.f4035c.equals(gVar)) {
                                animatorL = null;
                                break;
                            }
                        }
                    }
                    if (animatorL == null) {
                        bVar = this.f4030s;
                        if (bVar != null) {
                            if (gVar2 == null || gVar3 != null) {
                                cVar = this.f4031t;
                                if (cVar == null) {
                                    rectA = null;
                                } else {
                                    rectA = cVar.a();
                                }
                                if (gVar3 != null) {
                                    iIntValue = 8;
                                    if (gVar2 == null) {
                                        j12 = 0;
                                    } else {
                                        j12 = 0;
                                        num = (Integer) gVar2.f67820a.get("android:visibilityPropagation:visibility");
                                        if (num != null) {
                                            iIntValue = num.intValue();
                                        }
                                    }
                                    if (iIntValue != 0) {
                                        gVar2 = gVar3;
                                        i13 = 1;
                                    }
                                    if (gVar2 == null && (iArr2 = (int[]) gVar2.f67820a.get("android:visibilityPropagation:center")) != null) {
                                        i14 = iArr2[0];
                                    } else {
                                        i14 = -1;
                                    }
                                    if (gVar2 == null && (iArr = (int[]) gVar2.f67820a.get("android:visibilityPropagation:center")) != null) {
                                        i15 = iArr[c12];
                                    } else {
                                        i15 = -1;
                                    }
                                    i16 = i15;
                                    int[] iArr3 = new int[2];
                                    viewGroup.getLocationOnScreen(iArr3);
                                    iRound = Math.round(viewGroup.getTranslationX()) + iArr3[0];
                                    iRound2 = Math.round(viewGroup.getTranslationY()) + iArr3[c12];
                                    width = viewGroup.getWidth() + iRound;
                                    height = viewGroup.getHeight() + iRound2;
                                    if (rectA != null) {
                                        iCenterX = rectA.centerX();
                                        iCenterY = rectA.centerY();
                                    } else {
                                        iCenterY = (iRound2 + height) / 2;
                                        iCenterX = (iRound + width) / 2;
                                    }
                                    i17 = bVar.f67813a;
                                    i18 = iCenterX;
                                    if (i17 == 8388611) {
                                        WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                                        if (ViewCompat.e.d(viewGroup) == 1) {
                                            i17 = 5;
                                        } else {
                                            i17 = 3;
                                        }
                                    } else if (i17 == 8388613) {
                                        WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f2417a;
                                        if (ViewCompat.e.d(viewGroup) == 1) {
                                            i17 = 3;
                                        } else {
                                            i17 = 5;
                                        }
                                    }
                                    if (i17 != 3) {
                                        if (i17 != 5) {
                                            iAbs2 = Math.abs(iCenterY - i16) + (i14 - iRound);
                                        } else if (i17 != 48) {
                                            iAbs2 = Math.abs(i18 - i14) + (height - i16);
                                        } else if (i17 != 80) {
                                            iAbs2 = 0;
                                        } else {
                                            i19 = i16 - iRound2;
                                            iAbs = Math.abs(i18 - i14);
                                        }
                                        float f12 = iAbs2;
                                        i22 = bVar.f67813a;
                                        if (i22 != 3 || i22 == 5 || i22 == 8388611 || i22 == 8388613) {
                                            width2 = viewGroup.getWidth();
                                        } else {
                                            width2 = viewGroup.getHeight();
                                        }
                                        float f13 = f12 / width2;
                                        j13 = this.f4014c;
                                        if (j13 < j12) {
                                            j13 = 300;
                                        }
                                        jRound = Math.round(((j13 * ((long) i13)) / 3.0f) * f13);
                                    } else {
                                        i19 = width - i14;
                                        iAbs = Math.abs(iCenterY - i16);
                                    }
                                    iAbs2 = iAbs + i19;
                                    float f14 = iAbs2;
                                    i22 = bVar.f67813a;
                                    if (i22 != 3) {
                                        width2 = viewGroup.getWidth();
                                    } else {
                                        width2 = viewGroup.getWidth();
                                    }
                                    float f15 = f14 / width2;
                                    j13 = this.f4014c;
                                    if (j13 < j12) {
                                        j13 = 300;
                                    }
                                    jRound = Math.round(((j13 * ((long) i13)) / 3.0f) * f15);
                                } else {
                                    j12 = 0;
                                }
                                i13 = -1;
                                if (gVar2 == null) {
                                    i14 = -1;
                                } else {
                                    i14 = iArr2[0];
                                }
                                if (gVar2 == null) {
                                    i15 = -1;
                                } else {
                                    i15 = iArr[c12];
                                }
                                i16 = i15;
                                int[] iArr4 = new int[2];
                                viewGroup.getLocationOnScreen(iArr4);
                                iRound = Math.round(viewGroup.getTranslationX()) + iArr4[0];
                                iRound2 = Math.round(viewGroup.getTranslationY()) + iArr4[c12];
                                width = viewGroup.getWidth() + iRound;
                                height = viewGroup.getHeight() + iRound2;
                                if (rectA != null) {
                                    iCenterX = rectA.centerX();
                                    iCenterY = rectA.centerY();
                                } else {
                                    iCenterY = (iRound2 + height) / 2;
                                    iCenterX = (iRound + width) / 2;
                                }
                                i17 = bVar.f67813a;
                                i18 = iCenterX;
                                if (i17 == 8388611) {
                                    WeakHashMap<View, d1> weakHashMap3 = ViewCompat.f2417a;
                                    if (ViewCompat.e.d(viewGroup) == 1) {
                                        i17 = 5;
                                    } else {
                                        i17 = 3;
                                    }
                                } else if (i17 == 8388613) {
                                    WeakHashMap<View, d1> weakHashMap4 = ViewCompat.f2417a;
                                    if (ViewCompat.e.d(viewGroup) == 1) {
                                        i17 = 3;
                                    } else {
                                        i17 = 5;
                                    }
                                }
                                if (i17 != 3) {
                                    if (i17 != 5) {
                                        iAbs2 = Math.abs(iCenterY - i16) + (i14 - iRound);
                                    } else if (i17 != 48) {
                                        iAbs2 = Math.abs(i18 - i14) + (height - i16);
                                    } else if (i17 != 80) {
                                        iAbs2 = 0;
                                    } else {
                                        i19 = i16 - iRound2;
                                        iAbs = Math.abs(i18 - i14);
                                    }
                                    float f16 = iAbs2;
                                    i22 = bVar.f67813a;
                                    if (i22 != 3) {
                                        width2 = viewGroup.getWidth();
                                    } else {
                                        width2 = viewGroup.getWidth();
                                    }
                                    float f17 = f16 / width2;
                                    j13 = this.f4014c;
                                    if (j13 < j12) {
                                        j13 = 300;
                                    }
                                    jRound = Math.round(((j13 * ((long) i13)) / 3.0f) * f17);
                                } else {
                                    i19 = width - i14;
                                    iAbs = Math.abs(iCenterY - i16);
                                }
                                iAbs2 = iAbs + i19;
                                float f18 = iAbs2;
                                i22 = bVar.f67813a;
                                if (i22 != 3) {
                                    width2 = viewGroup.getWidth();
                                } else {
                                    width2 = viewGroup.getWidth();
                                }
                                float f19 = f18 / width2;
                                j13 = this.f4014c;
                                if (j13 < j12) {
                                    j13 = 300;
                                }
                                jRound = Math.round(((j13 * ((long) i13)) / 3.0f) * f19);
                            } else {
                                jRound = 0;
                            }
                            sparseIntArray.put(this.f4029r.size(), (int) jRound);
                            jMin = Math.min(jRound, jMin);
                        }
                        m mVar = k.f67828a;
                        q qVar = new q(viewGroup);
                        b bVar3 = new b();
                        bVar3.f4033a = view;
                        bVar3.f4034b = str;
                        bVar3.f4035c = gVar;
                        bVar3.f4036d = qVar;
                        bVar3.f4037e = this;
                        aVarQ.put(animatorL, bVar3);
                        this.f4029r.add(animatorL);
                    }
                } else {
                    i12 = size;
                    c12 = 1;
                    view = gVar2.f67821b;
                }
                gVar = null;
                if (animatorL == null) {
                    bVar = this.f4030s;
                    if (bVar != null) {
                        if (gVar2 == null) {
                            cVar = this.f4031t;
                            if (cVar == null) {
                                rectA = null;
                            } else {
                                rectA = cVar.a();
                            }
                            if (gVar3 != null) {
                                iIntValue = 8;
                                if (gVar2 == null) {
                                    j12 = 0;
                                } else {
                                    j12 = 0;
                                    num = (Integer) gVar2.f67820a.get("android:visibilityPropagation:visibility");
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    }
                                }
                                if (iIntValue != 0) {
                                    gVar2 = gVar3;
                                    i13 = 1;
                                }
                                if (gVar2 == null) {
                                    i14 = -1;
                                } else {
                                    i14 = iArr2[0];
                                }
                                if (gVar2 == null) {
                                    i15 = -1;
                                } else {
                                    i15 = iArr[c12];
                                }
                                i16 = i15;
                                int[] iArr5 = new int[2];
                                viewGroup.getLocationOnScreen(iArr5);
                                iRound = Math.round(viewGroup.getTranslationX()) + iArr5[0];
                                iRound2 = Math.round(viewGroup.getTranslationY()) + iArr5[c12];
                                width = viewGroup.getWidth() + iRound;
                                height = viewGroup.getHeight() + iRound2;
                                if (rectA != null) {
                                    iCenterX = rectA.centerX();
                                    iCenterY = rectA.centerY();
                                } else {
                                    iCenterY = (iRound2 + height) / 2;
                                    iCenterX = (iRound + width) / 2;
                                }
                                i17 = bVar.f67813a;
                                i18 = iCenterX;
                                if (i17 == 8388611) {
                                    WeakHashMap<View, d1> weakHashMap5 = ViewCompat.f2417a;
                                    if (ViewCompat.e.d(viewGroup) == 1) {
                                        i17 = 5;
                                    } else {
                                        i17 = 3;
                                    }
                                } else if (i17 == 8388613) {
                                    WeakHashMap<View, d1> weakHashMap6 = ViewCompat.f2417a;
                                    if (ViewCompat.e.d(viewGroup) == 1) {
                                        i17 = 3;
                                    } else {
                                        i17 = 5;
                                    }
                                }
                                if (i17 != 3) {
                                    if (i17 != 5) {
                                        iAbs2 = Math.abs(iCenterY - i16) + (i14 - iRound);
                                    } else if (i17 != 48) {
                                        iAbs2 = Math.abs(i18 - i14) + (height - i16);
                                    } else if (i17 != 80) {
                                        iAbs2 = 0;
                                    } else {
                                        i19 = i16 - iRound2;
                                        iAbs = Math.abs(i18 - i14);
                                    }
                                    float f110 = iAbs2;
                                    i22 = bVar.f67813a;
                                    if (i22 != 3) {
                                        width2 = viewGroup.getWidth();
                                    } else {
                                        width2 = viewGroup.getWidth();
                                    }
                                    float f111 = f110 / width2;
                                    j13 = this.f4014c;
                                    if (j13 < j12) {
                                        j13 = 300;
                                    }
                                    jRound = Math.round(((j13 * ((long) i13)) / 3.0f) * f111);
                                } else {
                                    i19 = width - i14;
                                    iAbs = Math.abs(iCenterY - i16);
                                }
                                iAbs2 = iAbs + i19;
                                float f112 = iAbs2;
                                i22 = bVar.f67813a;
                                if (i22 != 3) {
                                    width2 = viewGroup.getWidth();
                                } else {
                                    width2 = viewGroup.getWidth();
                                }
                                float f113 = f112 / width2;
                                j13 = this.f4014c;
                                if (j13 < j12) {
                                    j13 = 300;
                                }
                                jRound = Math.round(((j13 * ((long) i13)) / 3.0f) * f113);
                            } else {
                                j12 = 0;
                            }
                            i13 = -1;
                            if (gVar2 == null) {
                                i14 = -1;
                            } else {
                                i14 = iArr2[0];
                            }
                            if (gVar2 == null) {
                                i15 = -1;
                            } else {
                                i15 = iArr[c12];
                            }
                            i16 = i15;
                            int[] iArr6 = new int[2];
                            viewGroup.getLocationOnScreen(iArr6);
                            iRound = Math.round(viewGroup.getTranslationX()) + iArr6[0];
                            iRound2 = Math.round(viewGroup.getTranslationY()) + iArr6[c12];
                            width = viewGroup.getWidth() + iRound;
                            height = viewGroup.getHeight() + iRound2;
                            if (rectA != null) {
                                iCenterX = rectA.centerX();
                                iCenterY = rectA.centerY();
                            } else {
                                iCenterY = (iRound2 + height) / 2;
                                iCenterX = (iRound + width) / 2;
                            }
                            i17 = bVar.f67813a;
                            i18 = iCenterX;
                            if (i17 == 8388611) {
                                WeakHashMap<View, d1> weakHashMap7 = ViewCompat.f2417a;
                                if (ViewCompat.e.d(viewGroup) == 1) {
                                    i17 = 5;
                                } else {
                                    i17 = 3;
                                }
                            } else if (i17 == 8388613) {
                                WeakHashMap<View, d1> weakHashMap8 = ViewCompat.f2417a;
                                if (ViewCompat.e.d(viewGroup) == 1) {
                                    i17 = 3;
                                } else {
                                    i17 = 5;
                                }
                            }
                            if (i17 != 3) {
                                if (i17 != 5) {
                                    iAbs2 = Math.abs(iCenterY - i16) + (i14 - iRound);
                                } else if (i17 != 48) {
                                    iAbs2 = Math.abs(i18 - i14) + (height - i16);
                                } else if (i17 != 80) {
                                    iAbs2 = 0;
                                } else {
                                    i19 = i16 - iRound2;
                                    iAbs = Math.abs(i18 - i14);
                                }
                                float f114 = iAbs2;
                                i22 = bVar.f67813a;
                                if (i22 != 3) {
                                    width2 = viewGroup.getWidth();
                                } else {
                                    width2 = viewGroup.getWidth();
                                }
                                float f115 = f114 / width2;
                                j13 = this.f4014c;
                                if (j13 < j12) {
                                    j13 = 300;
                                }
                                jRound = Math.round(((j13 * ((long) i13)) / 3.0f) * f115);
                            } else {
                                i19 = width - i14;
                                iAbs = Math.abs(iCenterY - i16);
                            }
                            iAbs2 = iAbs + i19;
                            float f116 = iAbs2;
                            i22 = bVar.f67813a;
                            if (i22 != 3) {
                                width2 = viewGroup.getWidth();
                            } else {
                                width2 = viewGroup.getWidth();
                            }
                            float f117 = f116 / width2;
                            j13 = this.f4014c;
                            if (j13 < j12) {
                                j13 = 300;
                            }
                            jRound = Math.round(((j13 * ((long) i13)) / 3.0f) * f117);
                        } else {
                            cVar = this.f4031t;
                            if (cVar == null) {
                                rectA = null;
                            } else {
                                rectA = cVar.a();
                            }
                            if (gVar3 != null) {
                                iIntValue = 8;
                                if (gVar2 == null) {
                                    j12 = 0;
                                } else {
                                    j12 = 0;
                                    num = (Integer) gVar2.f67820a.get("android:visibilityPropagation:visibility");
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    }
                                }
                                if (iIntValue != 0) {
                                    gVar2 = gVar3;
                                    i13 = 1;
                                }
                                if (gVar2 == null) {
                                    i14 = -1;
                                } else {
                                    i14 = iArr2[0];
                                }
                                if (gVar2 == null) {
                                    i15 = -1;
                                } else {
                                    i15 = iArr[c12];
                                }
                                i16 = i15;
                                int[] iArr7 = new int[2];
                                viewGroup.getLocationOnScreen(iArr7);
                                iRound = Math.round(viewGroup.getTranslationX()) + iArr7[0];
                                iRound2 = Math.round(viewGroup.getTranslationY()) + iArr7[c12];
                                width = viewGroup.getWidth() + iRound;
                                height = viewGroup.getHeight() + iRound2;
                                if (rectA != null) {
                                    iCenterX = rectA.centerX();
                                    iCenterY = rectA.centerY();
                                } else {
                                    iCenterY = (iRound2 + height) / 2;
                                    iCenterX = (iRound + width) / 2;
                                }
                                i17 = bVar.f67813a;
                                i18 = iCenterX;
                                if (i17 == 8388611) {
                                    WeakHashMap<View, d1> weakHashMap9 = ViewCompat.f2417a;
                                    if (ViewCompat.e.d(viewGroup) == 1) {
                                        i17 = 5;
                                    } else {
                                        i17 = 3;
                                    }
                                } else if (i17 == 8388613) {
                                    WeakHashMap<View, d1> weakHashMap10 = ViewCompat.f2417a;
                                    if (ViewCompat.e.d(viewGroup) == 1) {
                                        i17 = 3;
                                    } else {
                                        i17 = 5;
                                    }
                                }
                                if (i17 != 3) {
                                    if (i17 != 5) {
                                        iAbs2 = Math.abs(iCenterY - i16) + (i14 - iRound);
                                    } else if (i17 != 48) {
                                        iAbs2 = Math.abs(i18 - i14) + (height - i16);
                                    } else if (i17 != 80) {
                                        iAbs2 = 0;
                                    } else {
                                        i19 = i16 - iRound2;
                                        iAbs = Math.abs(i18 - i14);
                                    }
                                    float f118 = iAbs2;
                                    i22 = bVar.f67813a;
                                    if (i22 != 3) {
                                        width2 = viewGroup.getWidth();
                                    } else {
                                        width2 = viewGroup.getWidth();
                                    }
                                    float f119 = f118 / width2;
                                    j13 = this.f4014c;
                                    if (j13 < j12) {
                                        j13 = 300;
                                    }
                                    jRound = Math.round(((j13 * ((long) i13)) / 3.0f) * f119);
                                } else {
                                    i19 = width - i14;
                                    iAbs = Math.abs(iCenterY - i16);
                                }
                                iAbs2 = iAbs + i19;
                                float f1110 = iAbs2;
                                i22 = bVar.f67813a;
                                if (i22 != 3) {
                                    width2 = viewGroup.getWidth();
                                } else {
                                    width2 = viewGroup.getWidth();
                                }
                                float f1111 = f1110 / width2;
                                j13 = this.f4014c;
                                if (j13 < j12) {
                                    j13 = 300;
                                }
                                jRound = Math.round(((j13 * ((long) i13)) / 3.0f) * f1111);
                            } else {
                                j12 = 0;
                            }
                            i13 = -1;
                            if (gVar2 == null) {
                                i14 = -1;
                            } else {
                                i14 = iArr2[0];
                            }
                            if (gVar2 == null) {
                                i15 = -1;
                            } else {
                                i15 = iArr[c12];
                            }
                            i16 = i15;
                            int[] iArr8 = new int[2];
                            viewGroup.getLocationOnScreen(iArr8);
                            iRound = Math.round(viewGroup.getTranslationX()) + iArr8[0];
                            iRound2 = Math.round(viewGroup.getTranslationY()) + iArr8[c12];
                            width = viewGroup.getWidth() + iRound;
                            height = viewGroup.getHeight() + iRound2;
                            if (rectA != null) {
                                iCenterX = rectA.centerX();
                                iCenterY = rectA.centerY();
                            } else {
                                iCenterY = (iRound2 + height) / 2;
                                iCenterX = (iRound + width) / 2;
                            }
                            i17 = bVar.f67813a;
                            i18 = iCenterX;
                            if (i17 == 8388611) {
                                WeakHashMap<View, d1> weakHashMap11 = ViewCompat.f2417a;
                                if (ViewCompat.e.d(viewGroup) == 1) {
                                    i17 = 5;
                                } else {
                                    i17 = 3;
                                }
                            } else if (i17 == 8388613) {
                                WeakHashMap<View, d1> weakHashMap12 = ViewCompat.f2417a;
                                if (ViewCompat.e.d(viewGroup) == 1) {
                                    i17 = 3;
                                } else {
                                    i17 = 5;
                                }
                            }
                            if (i17 != 3) {
                                if (i17 != 5) {
                                    iAbs2 = Math.abs(iCenterY - i16) + (i14 - iRound);
                                } else if (i17 != 48) {
                                    iAbs2 = Math.abs(i18 - i14) + (height - i16);
                                } else if (i17 != 80) {
                                    iAbs2 = 0;
                                } else {
                                    i19 = i16 - iRound2;
                                    iAbs = Math.abs(i18 - i14);
                                }
                                float f1112 = iAbs2;
                                i22 = bVar.f67813a;
                                if (i22 != 3) {
                                    width2 = viewGroup.getWidth();
                                } else {
                                    width2 = viewGroup.getWidth();
                                }
                                float f1113 = f1112 / width2;
                                j13 = this.f4014c;
                                if (j13 < j12) {
                                    j13 = 300;
                                }
                                jRound = Math.round(((j13 * ((long) i13)) / 3.0f) * f1113);
                            } else {
                                i19 = width - i14;
                                iAbs = Math.abs(iCenterY - i16);
                            }
                            iAbs2 = iAbs + i19;
                            float f1114 = iAbs2;
                            i22 = bVar.f67813a;
                            if (i22 != 3) {
                                width2 = viewGroup.getWidth();
                            } else {
                                width2 = viewGroup.getWidth();
                            }
                            float f1115 = f1114 / width2;
                            j13 = this.f4014c;
                            if (j13 < j12) {
                                j13 = 300;
                            }
                            jRound = Math.round(((j13 * ((long) i13)) / 3.0f) * f1115);
                        }
                        sparseIntArray.put(this.f4029r.size(), (int) jRound);
                        jMin = Math.min(jRound, jMin);
                    }
                    m mVar2 = k.f67828a;
                    q qVar2 = new q(viewGroup);
                    b bVar4 = new b();
                    bVar4.f4033a = view;
                    bVar4.f4034b = str;
                    bVar4.f4035c = gVar;
                    bVar4.f4036d = qVar2;
                    bVar4.f4037e = this;
                    aVarQ.put(animatorL, bVar4);
                    this.f4029r.add(animatorL);
                }
            } else {
                i12 = size;
                i23 = i23;
            }
            i23++;
            size = i12;
        }
        if (sparseIntArray.size() != 0) {
            for (int i27 = 0; i27 < sparseIntArray.size(); i27++) {
                Animator animator = this.f4029r.get(sparseIntArray.keyAt(i27));
                animator.setStartDelay(animator.getStartDelay() + (((long) sparseIntArray.valueAt(i27)) - jMin));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final void n() {
        int i12 = this.f4025n - 1;
        this.f4025n = i12;
        if (i12 == 0) {
            ArrayList<d> arrayList = this.f4028q;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f4028q.clone();
                int size = arrayList2.size();
                for (int i13 = 0; i13 < size; i13++) {
                    ((d) arrayList2.get(i13)).d(this);
                }
            }
            for (int i14 = 0; i14 < this.f4018g.f67825c.size(); i14++) {
                View viewValueAt = this.f4018g.f67825c.valueAt(i14);
                if (viewValueAt != null) {
                    WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                    ViewCompat.d.r(viewValueAt, false);
                }
            }
            for (int i15 = 0; i15 < this.f4019h.f67825c.size(); i15++) {
                View viewValueAt2 = this.f4019h.f67825c.valueAt(i15);
                if (viewValueAt2 != null) {
                    WeakHashMap<View, d1> weakHashMap2 = ViewCompat.f2417a;
                    ViewCompat.d.r(viewValueAt2, false);
                }
            }
            this.f4027p = true;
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
        m mVar = k.f67828a;
        WindowId windowId = viewGroup.getWindowId();
        androidx.collection.a aVar = new androidx.collection.a(aVarQ);
        aVarQ.clear();
        for (int i12 = size - 1; i12 >= 0; i12--) {
            b bVar = (b) aVar.valueAt(i12);
            if (bVar.f4033a != null && bVar.f4036d.f67839a.equals(windowId)) {
                ((Animator) aVar.keyAt(i12)).end();
            }
        }
    }

    public final s2.g p(View view, boolean z12) {
        TransitionSet transitionSet = this.f4020i;
        if (transitionSet != null) {
            return transitionSet.p(view, z12);
        }
        ArrayList<s2.g> arrayList = z12 ? this.f4022k : this.f4023l;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                i12 = -1;
                break;
            }
            s2.g gVar = arrayList.get(i12);
            if (gVar == null) {
                return null;
            }
            if (gVar.f67821b == view) {
                break;
            }
            i12++;
        }
        if (i12 >= 0) {
            return (z12 ? this.f4023l : this.f4022k).get(i12);
        }
        return null;
    }

    @Nullable
    public String[] t() {
        return null;
    }

    public final String toString() {
        return M("");
    }

    @Nullable
    public final s2.g u(@NonNull View view, boolean z12) {
        TransitionSet transitionSet = this.f4020i;
        if (transitionSet != null) {
            return transitionSet.u(view, z12);
        }
        return (z12 ? this.f4018g : this.f4019h).f67823a.get(view);
    }

    public boolean v(@Nullable s2.g gVar, @Nullable s2.g gVar2) {
        if (gVar != null && gVar2 != null) {
            String[] strArrT = t();
            HashMap map = gVar.f67820a;
            HashMap map2 = gVar2.f67820a;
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
        ArrayList<Integer> arrayList = this.f4016e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f4017f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void x(ViewGroup viewGroup) {
        if (this.f4027p) {
            return;
        }
        androidx.collection.a<Animator, b> aVarQ = q();
        int size = aVarQ.size();
        m mVar = k.f67828a;
        WindowId windowId = viewGroup.getWindowId();
        for (int i12 = size - 1; i12 >= 0; i12--) {
            b bVarValueAt = aVarQ.valueAt(i12);
            if (bVarValueAt.f4033a != null && bVarValueAt.f4036d.f67839a.equals(windowId)) {
                aVarQ.keyAt(i12).pause();
            }
        }
        ArrayList<d> arrayList = this.f4028q;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f4028q.clone();
            int size2 = arrayList2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                ((d) arrayList2.get(i13)).c(this);
            }
        }
        this.f4026o = true;
    }

    @NonNull
    public void z(@NonNull d dVar) {
        ArrayList<d> arrayList = this.f4028q;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(dVar);
        if (this.f4028q.size() == 0) {
            this.f4028q = null;
        }
    }
}
