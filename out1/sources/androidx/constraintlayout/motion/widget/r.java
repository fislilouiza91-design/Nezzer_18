package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MotionLayout f1073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.constraintlayout.widget.e f1074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f1075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<b> f1077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f1078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<b> f1079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseArray<androidx.constraintlayout.widget.b> f1080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap<String, Integer> f1081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SparseIntArray f1082j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public MotionEvent f1085m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1086n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1087o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MotionLayout.f f1088p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1089q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f1090r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f1091s;

    public class a implements Interpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j1.c f1092a;

        public a(j1.c cVar) {
            this.f1092a = cVar;
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            return (float) this.f1092a.a(f10);
        }
    }

    public r(MotionLayout motionLayout) {
        this.f1074b = null;
        this.f1075c = null;
        this.f1076d = false;
        this.f1077e = new ArrayList<>();
        this.f1078f = null;
        this.f1079g = new ArrayList<>();
        this.f1080h = new SparseArray<>();
        this.f1081i = new HashMap<>();
        this.f1082j = new SparseIntArray();
        this.f1083k = 400;
        this.f1084l = 0;
        this.f1086n = false;
        this.f1087o = false;
        this.f1073a = motionLayout;
    }

    public final void a(b bVar) {
        ArrayList<b> arrayList;
        int i10 = bVar.f1093a;
        if (i10 == -1) {
            throw new IllegalArgumentException("The transition must have an id");
        }
        int i11 = 0;
        while (true) {
            arrayList = this.f1077e;
            if (i11 >= arrayList.size()) {
                i11 = -1;
                break;
            } else if (arrayList.get(i11).f1093a == i10) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 == -1) {
            arrayList.add(bVar);
        } else {
            arrayList.set(i11, bVar);
        }
    }

    public final boolean b(MotionLayout motionLayout, int i10) {
        if (this.f1088p != null || this.f1076d) {
            return false;
        }
        for (b bVar : this.f1077e) {
            int i11 = bVar.f1105m;
            if (i11 != 0 && this.f1075c != bVar) {
                if (i10 == bVar.f1096d && (i11 == 4 || i11 == 2)) {
                    MotionLayout.TransitionState transitionState = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState);
                    motionLayout.setTransition(bVar);
                    if (bVar.f1105m == 4) {
                        motionLayout.transitionToEnd();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        return true;
                    }
                    motionLayout.setProgress(1.0f);
                    motionLayout.evaluate(true);
                    motionLayout.setState(MotionLayout.TransitionState.SETUP);
                    motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    motionLayout.setState(transitionState);
                    motionLayout.onNewStateAttachHandlers();
                    return true;
                }
                if (i10 == bVar.f1095c && (i11 == 3 || i11 == 1)) {
                    MotionLayout.TransitionState transitionState2 = MotionLayout.TransitionState.FINISHED;
                    motionLayout.setState(transitionState2);
                    motionLayout.setTransition(bVar);
                    if (bVar.f1105m == 3) {
                        motionLayout.transitionToStart();
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        return true;
                    }
                    motionLayout.setProgress(0.0f);
                    motionLayout.evaluate(true);
                    motionLayout.setState(MotionLayout.TransitionState.SETUP);
                    motionLayout.setState(MotionLayout.TransitionState.MOVING);
                    motionLayout.setState(transitionState2);
                    motionLayout.onNewStateAttachHandlers();
                    return true;
                }
            }
        }
        return false;
    }

    public final androidx.constraintlayout.widget.b c(int i10) {
        int iA;
        SparseArray<androidx.constraintlayout.widget.b> sparseArray = this.f1080h;
        androidx.constraintlayout.widget.e eVar = this.f1074b;
        if (eVar != null && (iA = eVar.a(i10)) != -1) {
            i10 = iA;
        }
        if (sparseArray.get(i10) != null) {
            return sparseArray.get(i10);
        }
        androidx.constraintlayout.motion.widget.a.b(i10, this.f1073a.getContext());
        return sparseArray.get(sparseArray.keyAt(0));
    }

    public final int d(Context context, String str) {
        int identifier;
        if (str.contains("/")) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            identifier = -1;
        }
        return (identifier != -1 || str.length() <= 1) ? identifier : Integer.parseInt(str.substring(1));
    }

    public final Interpolator e() {
        b bVar = this.f1075c;
        int i10 = bVar.f1097e;
        if (i10 == -2) {
            return AnimationUtils.loadInterpolator(this.f1073a.getContext(), this.f1075c.f1099g);
        }
        if (i10 == -1) {
            return new a(j1.c.c(bVar.f1098f));
        }
        if (i10 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i10 == 1) {
            return new AccelerateInterpolator();
        }
        if (i10 == 2) {
            return new DecelerateInterpolator();
        }
        if (i10 == 4) {
            return new AnticipateInterpolator();
        }
        if (i10 != 5) {
            return null;
        }
        return new BounceInterpolator();
    }

    public final void f(o oVar) {
        b bVar = this.f1075c;
        if (bVar != null) {
            Iterator it = bVar.mKeyFramesList.iterator();
            while (it.hasNext()) {
                ((i) it.next()).a(oVar);
            }
        } else {
            b bVar2 = this.f1078f;
            if (bVar2 != null) {
                Iterator it2 = bVar2.mKeyFramesList.iterator();
                while (it2.hasNext()) {
                    ((i) it2.next()).a(oVar);
                }
            }
        }
    }

    public final float g() {
        w wVar;
        b bVar = this.f1075c;
        if (bVar == null || (wVar = bVar.f1103k) == null) {
            return 0.0f;
        }
        return wVar.f1155q;
    }

    public final int h() {
        b bVar = this.f1075c;
        if (bVar == null) {
            return -1;
        }
        return bVar.f1096d;
    }

    public final ArrayList i(int i10) {
        int iA;
        androidx.constraintlayout.widget.e eVar = this.f1074b;
        if (eVar != null && (iA = eVar.a(i10)) != -1) {
            i10 = iA;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar : this.f1077e) {
            if (bVar.f1096d == i10 || bVar.f1095c == i10) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public final void j(Context context, XmlResourceParser xmlResourceParser) {
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        bVar.f1535b = false;
        int attributeCount = xmlResourceParser.getAttributeCount();
        int iD = -1;
        int iD2 = -1;
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlResourceParser.getAttributeName(i10);
            String attributeValue = xmlResourceParser.getAttributeValue(i10);
            attributeName.getClass();
            if (attributeName.equals("deriveConstraintsFrom")) {
                iD2 = d(context, attributeValue);
            } else if (attributeName.equals("id")) {
                iD = d(context, attributeValue);
                int iIndexOf = attributeValue.indexOf(47);
                if (iIndexOf >= 0) {
                    attributeValue = attributeValue.substring(iIndexOf + 1);
                }
                this.f1081i.put(attributeValue, Integer.valueOf(iD));
            }
        }
        if (iD != -1) {
            int i11 = this.f1073a.mDebugPath;
            bVar.k(context, xmlResourceParser);
            if (iD2 != -1) {
                this.f1082j.put(iD, iD2);
            }
            this.f1080h.put(iD, bVar);
        }
    }

    public final void k(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), com.aliexpress.app.d.D2);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                this.f1083k = typedArrayObtainStyledAttributes.getInt(index, this.f1083k);
            } else if (index == 1) {
                this.f1084l = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void l(int i10) {
        SparseIntArray sparseIntArray = this.f1082j;
        int i11 = sparseIntArray.get(i10);
        if (i11 > 0) {
            l(sparseIntArray.get(i10));
            SparseArray<androidx.constraintlayout.widget.b> sparseArray = this.f1080h;
            androidx.constraintlayout.widget.b bVar = sparseArray.get(i10);
            androidx.constraintlayout.widget.b bVar2 = sparseArray.get(i11);
            if (bVar2 == null) {
                androidx.constraintlayout.motion.widget.a.b(i11, this.f1073a.getContext());
                return;
            }
            bVar.getClass();
            HashMap<Integer, androidx.constraintlayout.widget.b.a> map = bVar2.f1536c;
            for (Integer num : map.keySet()) {
                num.getClass();
                androidx.constraintlayout.widget.b.a aVar = map.get(num);
                HashMap<Integer, androidx.constraintlayout.widget.b.a> map2 = bVar.f1536c;
                if (!map2.containsKey(num)) {
                    map2.put(num, new androidx.constraintlayout.widget.b.a());
                }
                androidx.constraintlayout.widget.b.a aVar2 = map2.get(num);
                androidx.constraintlayout.widget.b.C0012b c0012b = aVar2.f1540d;
                if (!c0012b.f1546b) {
                    c0012b.a(aVar.f1540d);
                }
                androidx.constraintlayout.widget.b.d dVar = aVar2.f1538b;
                if (!dVar.f1588a) {
                    androidx.constraintlayout.widget.b.d dVar2 = aVar.f1538b;
                    dVar.f1588a = dVar2.f1588a;
                    dVar.f1589b = dVar2.f1589b;
                    dVar.f1591d = dVar2.f1591d;
                    dVar.f1592e = dVar2.f1592e;
                    dVar.f1590c = dVar2.f1590c;
                }
                androidx.constraintlayout.widget.b.e eVar = aVar2.f1541e;
                if (!eVar.f1594a) {
                    eVar.a(aVar.f1541e);
                }
                androidx.constraintlayout.widget.b.c cVar = aVar2.f1539c;
                if (!cVar.f1581a) {
                    cVar.a(aVar.f1539c);
                }
                for (String str : aVar.f1542f.keySet()) {
                    if (!aVar2.f1542f.containsKey(str)) {
                        aVar2.f1542f.put(str, aVar.f1542f.get(str));
                    }
                }
            }
            sparseIntArray.put(i10, -1);
        }
    }

    public final void m(MotionLayout motionLayout) {
        int i10 = 0;
        while (true) {
            SparseArray<androidx.constraintlayout.widget.b> sparseArray = this.f1080h;
            if (i10 >= sparseArray.size()) {
                for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                    androidx.constraintlayout.widget.b bVarValueAt = sparseArray.valueAt(i11);
                    bVarValueAt.getClass();
                    int childCount = motionLayout.getChildCount();
                    for (int i12 = 0; i12 < childCount; i12++) {
                        View childAt = motionLayout.getChildAt(i12);
                        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                        int id = childAt.getId();
                        if (bVarValueAt.f1535b && id == -1) {
                            throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                        }
                        HashMap<Integer, androidx.constraintlayout.widget.b.a> map = bVarValueAt.f1536c;
                        if (!map.containsKey(Integer.valueOf(id))) {
                            map.put(Integer.valueOf(id), new androidx.constraintlayout.widget.b.a());
                        }
                        androidx.constraintlayout.widget.b.a aVar = map.get(Integer.valueOf(id));
                        if (!aVar.f1540d.f1546b) {
                            aVar.b(id, layoutParams);
                            boolean z10 = childAt instanceof ConstraintHelper;
                            androidx.constraintlayout.widget.b.C0012b c0012b = aVar.f1540d;
                            if (z10) {
                                c0012b.f1553e0 = ((ConstraintHelper) childAt).getReferencedIds();
                                if (childAt instanceof Barrier) {
                                    Barrier barrier = (Barrier) childAt;
                                    c0012b.f1563j0 = barrier.allowsGoneWidget();
                                    c0012b.f1547b0 = barrier.getType();
                                    c0012b.f1549c0 = barrier.getMargin();
                                }
                            }
                            c0012b.f1546b = true;
                        }
                        androidx.constraintlayout.widget.b.d dVar = aVar.f1538b;
                        if (!dVar.f1588a) {
                            dVar.f1589b = childAt.getVisibility();
                            dVar.f1591d = childAt.getAlpha();
                            dVar.f1588a = true;
                        }
                        androidx.constraintlayout.widget.b.e eVar = aVar.f1541e;
                        if (!eVar.f1594a) {
                            eVar.f1594a = true;
                            eVar.f1595b = childAt.getRotation();
                            eVar.f1596c = childAt.getRotationX();
                            eVar.f1597d = childAt.getRotationY();
                            eVar.f1598e = childAt.getScaleX();
                            eVar.f1599f = childAt.getScaleY();
                            float pivotX = childAt.getPivotX();
                            float pivotY = childAt.getPivotY();
                            if (pivotX != 0.0d || pivotY != 0.0d) {
                                eVar.f1600g = pivotX;
                                eVar.f1601h = pivotY;
                            }
                            eVar.f1602i = childAt.getTranslationX();
                            eVar.f1603j = childAt.getTranslationY();
                            eVar.f1604k = childAt.getTranslationZ();
                            if (eVar.f1605l) {
                                eVar.f1606m = childAt.getElevation();
                            }
                        }
                    }
                }
                return;
            }
            int iKeyAt = sparseArray.keyAt(i10);
            SparseIntArray sparseIntArray = this.f1082j;
            int i13 = sparseIntArray.get(iKeyAt);
            int size = sparseIntArray.size();
            while (i13 > 0) {
                if (i13 == iKeyAt) {
                    return;
                }
                int i14 = size - 1;
                if (size < 0) {
                    return;
                }
                i13 = sparseIntArray.get(i13);
                size = i14;
            }
            l(iKeyAt);
            i10++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x004e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    public final void n(int i10, int i11) {
        int iA;
        int iA2;
        ArrayList<b> arrayList;
        Iterator<b> it;
        b bVar;
        b bVar2;
        b next;
        int i12;
        w wVar;
        androidx.constraintlayout.widget.e eVar = this.f1074b;
        if (eVar != null) {
            iA = eVar.a(i10);
            if (iA == -1) {
                iA = i10;
            }
            iA2 = this.f1074b.a(i11);
            if (iA2 == -1) {
            }
            arrayList = this.f1077e;
            it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    bVar = this.f1078f;
                    for (b bVar3 : this.f1079g) {
                        if (bVar3.f1095c == i11) {
                            bVar = bVar3;
                        }
                    }
                    bVar2 = new b(this, bVar);
                    bVar2.f1096d = iA;
                    bVar2.f1095c = iA2;
                    if (iA != -1) {
                        arrayList.add(bVar2);
                    }
                    this.f1075c = bVar2;
                    return;
                }
                next = it.next();
                i12 = next.f1095c;
                if ((i12 != iA2 && next.f1096d == iA) || (i12 == i11 && next.f1096d == i10)) {
                    break;
                }
            }
            this.f1075c = next;
            wVar = next.f1103k;
            if (wVar != null) {
                wVar.b(this.f1089q);
            }
        }
        iA = i10;
        iA2 = i11;
        arrayList = this.f1077e;
        it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                bVar = this.f1078f;
                while (r4.hasNext()) {
                    if (bVar3.f1095c == i11) {
                        bVar = bVar3;
                    }
                }
                bVar2 = new b(this, bVar);
                bVar2.f1096d = iA;
                bVar2.f1095c = iA2;
                if (iA != -1) {
                    arrayList.add(bVar2);
                }
                this.f1075c = bVar2;
                return;
            }
            next = it.next();
            i12 = next.f1095c;
            if (i12 != iA2) {
            }
        }
        this.f1075c = next;
        wVar = next.f1103k;
        if (wVar != null) {
            wVar.b(this.f1089q);
        }
    }

    public final boolean o() {
        Iterator<b> it = this.f1077e.iterator();
        while (it.hasNext()) {
            if (it.next().f1103k != null) {
                return true;
            }
        }
        b bVar = this.f1075c;
        return (bVar == null || bVar.f1103k == null) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    public r(Context context, MotionLayout motionLayout, int i10) {
        b bVar = null;
        this.f1074b = null;
        this.f1075c = null;
        this.f1076d = false;
        ArrayList<b> arrayList = new ArrayList<>();
        this.f1077e = arrayList;
        this.f1078f = null;
        this.f1079g = new ArrayList<>();
        this.f1080h = new SparseArray<>();
        this.f1081i = new HashMap<>();
        this.f1082j = new SparseIntArray();
        this.f1083k = 400;
        this.f1084l = 0;
        this.f1086n = false;
        this.f1087o = false;
        this.f1073a = motionLayout;
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            int eventType = xml.getEventType();
            while (true) {
                if (eventType != 1) {
                    if (eventType == 0) {
                        xml.getName();
                    } else if (eventType == 2) {
                        switch (xml.getName()) {
                            case "MotionScene":
                                k(context, xml);
                                break;
                            case "Transition":
                                bVar = new b(this, context, xml);
                                arrayList.add(bVar);
                                if (this.f1075c == null && !bVar.f1094b) {
                                    this.f1075c = bVar;
                                    w wVar = bVar.f1103k;
                                    if (wVar != null) {
                                        wVar.b(this.f1089q);
                                    }
                                }
                                if (!bVar.f1094b) {
                                    break;
                                } else {
                                    if (bVar.f1095c == -1) {
                                        this.f1078f = bVar;
                                    } else {
                                        this.f1079g.add(bVar);
                                    }
                                    arrayList.remove(bVar);
                                    break;
                                }
                                break;
                            case "OnSwipe":
                                if (bVar == null) {
                                    context.getResources().getResourceEntryName(i10);
                                    xml.getLineNumber();
                                }
                                bVar.f1103k = new w(context, this.f1073a, xml);
                                break;
                            case "OnClick":
                                bVar.getClass();
                                bVar.f1104l.add(new b.a(context, bVar, xml));
                                break;
                            case "StateSet":
                                this.f1074b = new androidx.constraintlayout.widget.e(context, xml);
                                break;
                            case "ConstraintSet":
                                j(context, xml);
                                break;
                            case "KeyFrameSet":
                                bVar.mKeyFramesList.add(new i(context, xml));
                                break;
                        }
                    }
                    eventType = xml.next();
                }
                this.f1080h.put(2131365082, new androidx.constraintlayout.widget.b());
                this.f1081i.put("motion_base", 2131365082);
                return;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f1094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1095c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1096d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f1097e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f1098f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f1099g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1100h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float f1101i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final r f1102j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public w f1103k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final ArrayList<a> f1104l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f1105m;
        private ArrayList<i> mKeyFramesList;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f1106n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f1107o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final int f1108p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f1109q;

        public static class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final b f1110a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f1111b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final int f1112c;

            public a(Context context, b bVar, XmlResourceParser xmlResourceParser) {
                this.f1111b = -1;
                this.f1112c = 17;
                this.f1110a = bVar;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), com.aliexpress.app.d.I2);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i10 = 0; i10 < indexCount; i10++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i10);
                    if (index == 1) {
                        this.f1111b = typedArrayObtainStyledAttributes.getResourceId(index, this.f1111b);
                    } else if (index == 0) {
                        this.f1112c = typedArrayObtainStyledAttributes.getInt(index, this.f1112c);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            public final void a(MotionLayout motionLayout, int i10, b bVar) {
                boolean z10;
                View viewFindViewById;
                int i11 = this.f1111b;
                View view = motionLayout;
                if (i11 != -1) {
                    viewFindViewById = motionLayout.findViewById(i11);
                }
                if (view == null) {
                    view = viewFindViewById;
                    return;
                }
                int i12 = bVar.f1096d;
                int i13 = bVar.f1095c;
                if (i12 == -1) {
                    view = viewFindViewById;
                    view.setOnClickListener(this);
                    return;
                }
                int i14 = this.f1112c;
                int i15 = i14 & 1;
                if (i15 == 0 || i10 != i12) {
                    view = viewFindViewById;
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (((i15 != 0 && i10 == i12) | z10 | ((i14 & 256) != 0 && i10 == i12) | ((i14 & 16) != 0 && i10 == i13)) || ((i14 & 4096) != 0 && i10 == i13)) {
                    view.setOnClickListener(this);
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b bVar = this.f1110a;
                MotionLayout motionLayout = bVar.f1102j.f1073a;
                if (motionLayout.isInteractionEnabled()) {
                    if (bVar.f1096d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.transitionToState(bVar.f1095c);
                            return;
                        }
                        b bVar2 = new b(bVar.f1102j, bVar);
                        bVar2.f1096d = currentState;
                        bVar2.f1095c = bVar.f1095c;
                        motionLayout.setTransition(bVar2);
                        motionLayout.transitionToEnd();
                        return;
                    }
                    b bVar3 = bVar.f1102j.f1075c;
                    int i10 = this.f1112c;
                    boolean z10 = false;
                    boolean z11 = true;
                    boolean z12 = ((i10 & 1) == 0 && (i10 & 256) == 0) ? false : true;
                    if ((i10 & 16) == 0 && (i10 & 4096) == 0) {
                        z11 = false;
                    }
                    if (z12 && z11) {
                        if (bVar3 != bVar) {
                            motionLayout.setTransition(bVar);
                        }
                        if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                            z10 = z12;
                            z11 = false;
                        }
                    } else {
                        z10 = z12;
                    }
                    if (bVar != bVar3) {
                        int i11 = bVar.f1095c;
                        int i12 = bVar.f1096d;
                        if (i12 != -1) {
                            int i13 = motionLayout.mCurrentState;
                            if (i13 != i12 && i13 != i11) {
                                return;
                            }
                        } else if (motionLayout.mCurrentState == i11) {
                            return;
                        }
                    }
                    if (z10 && (i10 & 1) != 0) {
                        motionLayout.setTransition(bVar);
                        motionLayout.transitionToEnd();
                        return;
                    }
                    if (z11 && (i10 & 16) != 0) {
                        motionLayout.setTransition(bVar);
                        motionLayout.transitionToStart();
                    } else if (z10 && (i10 & 256) != 0) {
                        motionLayout.setTransition(bVar);
                        motionLayout.setProgress(1.0f);
                    } else {
                        if (!z11 || (i10 & 4096) == 0) {
                            return;
                        }
                        motionLayout.setTransition(bVar);
                        motionLayout.setProgress(0.0f);
                    }
                }
            }
        }

        public b(r rVar, b bVar) {
            this.f1093a = -1;
            this.f1094b = false;
            this.f1095c = -1;
            this.f1096d = -1;
            this.f1097e = 0;
            this.f1098f = null;
            this.f1099g = -1;
            this.f1100h = 400;
            this.f1101i = 0.0f;
            this.mKeyFramesList = new ArrayList<>();
            this.f1103k = null;
            this.f1104l = new ArrayList<>();
            this.f1105m = 0;
            this.f1106n = false;
            this.f1107o = -1;
            this.f1108p = 0;
            this.f1109q = 0;
            this.f1102j = rVar;
            if (bVar != null) {
                this.f1107o = bVar.f1107o;
                this.f1097e = bVar.f1097e;
                this.f1098f = bVar.f1098f;
                this.f1099g = bVar.f1099g;
                this.f1100h = bVar.f1100h;
                this.mKeyFramesList = bVar.mKeyFramesList;
                this.f1101i = bVar.f1101i;
                this.f1108p = bVar.f1108p;
            }
        }

        public b(int i10, r rVar, int i11, int i12) {
            this.f1093a = -1;
            this.f1094b = false;
            this.f1095c = -1;
            this.f1096d = -1;
            this.f1097e = 0;
            this.f1098f = null;
            this.f1099g = -1;
            this.f1100h = 400;
            this.f1101i = 0.0f;
            this.mKeyFramesList = new ArrayList<>();
            this.f1103k = null;
            this.f1104l = new ArrayList<>();
            this.f1105m = 0;
            this.f1106n = false;
            this.f1107o = -1;
            this.f1109q = 0;
            this.f1093a = i10;
            this.f1102j = rVar;
            this.f1096d = i11;
            this.f1095c = i12;
            this.f1100h = rVar.f1083k;
            this.f1108p = rVar.f1084l;
        }

        public b(r rVar, Context context, XmlResourceParser xmlResourceParser) {
            this.f1093a = -1;
            this.f1094b = false;
            this.f1095c = -1;
            this.f1096d = -1;
            this.f1097e = 0;
            this.f1098f = null;
            this.f1099g = -1;
            this.f1100h = 400;
            this.f1101i = 0.0f;
            this.mKeyFramesList = new ArrayList<>();
            this.f1103k = null;
            this.f1104l = new ArrayList<>();
            this.f1105m = 0;
            this.f1106n = false;
            this.f1107o = -1;
            this.f1108p = 0;
            this.f1109q = 0;
            this.f1100h = rVar.f1083k;
            this.f1108p = rVar.f1084l;
            this.f1102j = rVar;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), com.aliexpress.app.d.S3);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                SparseArray<androidx.constraintlayout.widget.b> sparseArray = rVar.f1080h;
                if (index == 2) {
                    this.f1095c = typedArrayObtainStyledAttributes.getResourceId(index, this.f1095c);
                    if ("layout".equals(context.getResources().getResourceTypeName(this.f1095c))) {
                        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
                        bVar.j(this.f1095c, context);
                        sparseArray.append(this.f1095c, bVar);
                    }
                } else if (index == 3) {
                    this.f1096d = typedArrayObtainStyledAttributes.getResourceId(index, this.f1096d);
                    if ("layout".equals(context.getResources().getResourceTypeName(this.f1096d))) {
                        androidx.constraintlayout.widget.b bVar2 = new androidx.constraintlayout.widget.b();
                        bVar2.j(this.f1096d, context);
                        sparseArray.append(this.f1096d, bVar2);
                    }
                } else if (index == 6) {
                    int i11 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i11 == 1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f1099g = resourceId;
                        if (resourceId != -1) {
                            this.f1097e = -2;
                        }
                    } else if (i11 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.f1098f = string;
                        if (string.indexOf("/") > 0) {
                            this.f1099g = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f1097e = -2;
                        } else {
                            this.f1097e = -1;
                        }
                    } else {
                        this.f1097e = typedArrayObtainStyledAttributes.getInteger(index, this.f1097e);
                    }
                } else if (index == 4) {
                    this.f1100h = typedArrayObtainStyledAttributes.getInt(index, this.f1100h);
                } else if (index == 8) {
                    this.f1101i = typedArrayObtainStyledAttributes.getFloat(index, this.f1101i);
                } else if (index == 1) {
                    this.f1105m = typedArrayObtainStyledAttributes.getInteger(index, this.f1105m);
                } else if (index == 0) {
                    this.f1093a = typedArrayObtainStyledAttributes.getResourceId(index, this.f1093a);
                } else if (index == 9) {
                    this.f1106n = typedArrayObtainStyledAttributes.getBoolean(index, this.f1106n);
                } else if (index == 7) {
                    this.f1107o = typedArrayObtainStyledAttributes.getInteger(index, -1);
                } else if (index == 5) {
                    this.f1108p = typedArrayObtainStyledAttributes.getInteger(index, 0);
                } else if (index == 10) {
                    this.f1109q = typedArrayObtainStyledAttributes.getInteger(index, 0);
                }
            }
            if (this.f1096d == -1) {
                this.f1094b = true;
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
