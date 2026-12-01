package gs;

import aa0.z0;
import android.graphics.Rect;
import android.taobao.windvane.extra.uc.WVUCWebView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ahe.android.hybridengine.view.AHENativeFastText;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import com.aliexpress.module.cart.biz.components.uni_productitem.widget.ProductCardView;
import com.aliexpress.module.cart.biz.components.uni_productitem.widget.ShoppingCartCounterView;
import com.taobao.monitor.procedure.ViewToken;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nDetectAlgorithm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetectAlgorithm.kt\ncom/aliexpress/adc/white/DetectAlgorithm\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,577:1\n1855#2,2:578\n766#2:581\n857#2,2:582\n1655#2,8:584\n1045#2:592\n1#3:580\n*S KotlinDebug\n*F\n+ 1 DetectAlgorithm.kt\ncom/aliexpress/adc/white/DetectAlgorithm\n*L\n167#1:578,2\n407#1:581\n407#1:582,2\n422#1:584,8\n486#1:592\n*E\n"})
public final class b implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public WeakReference<View> a;

    @Nullable
    public d b;

    @NotNull
    public AtomicBoolean c;
    public boolean d;

    @Nullable
    public m e;
    public int f;
    public int g;
    public int h;

    public static final class a<A, B, C, D> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final Integer a;
        public final Integer b;
        public final Integer c;
        public final Integer d;

        public a(Integer num, Integer num2, Integer num3, Integer num4) {
            this.a = num;
            this.b = num2;
            this.c = num3;
            this.d = num4;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "142893088")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("142893088", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.a.equals(aVar.a) && this.b.equals(aVar.b) && this.c.equals(aVar.c) && this.d.equals(aVar.d)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1695847383") ? ((Integer) iSurgeon.surgeon$dispatch("1695847383", new Object[]{this})).intValue() : this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1246394637")) {
                return (String) iSurgeon.surgeon$dispatch("1246394637", new Object[]{this});
            }
            return "Quadruple(first=" + this.a + ", second=" + this.b + ", third=" + this.c + ", fourth=" + this.d + ')';
        }
    }

    /* JADX INFO: renamed from: gs.b$b, reason: collision with other inner class name */
    public static final class C0123b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;

        @NotNull
        public final String i;

        public C0123b(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, @NotNull String str) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = i8;
            this.i = str;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1975587643") ? ((Integer) iSurgeon.surgeon$dispatch("-1975587643", new Object[]{this})).intValue() : this.b;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "815039337") ? ((Integer) iSurgeon.surgeon$dispatch("815039337", new Object[]{this})).intValue() : this.c;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "789639140") ? ((Integer) iSurgeon.surgeon$dispatch("789639140", new Object[]{this})).intValue() : this.f;
        }

        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1778728376") ? ((Integer) iSurgeon.surgeon$dispatch("-1778728376", new Object[]{this})).intValue() : this.g;
        }

        public final int e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1835779173") ? ((Integer) iSurgeon.surgeon$dispatch("1835779173", new Object[]{this})).intValue() : this.h;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-112023592")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-112023592", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0123b)) {
                return false;
            }
            C0123b c0123b = (C0123b) obj;
            return this.a == c0123b.a && this.b == c0123b.b && this.c == c0123b.c && this.d == c0123b.d && this.e == c0123b.e && this.f == c0123b.f && this.g == c0123b.g && this.h == c0123b.h && kotlin.jvm.internal.i.a(this.i, c0123b.i);
        }

        public final int f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1897094964") ? ((Integer) iSurgeon.surgeon$dispatch("-1897094964", new Object[]{this})).intValue() : this.e;
        }

        public final int g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "638199652") ? ((Integer) iSurgeon.surgeon$dispatch("638199652", new Object[]{this})).intValue() : this.d;
        }

        public final int h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-982141045") ? ((Integer) iSurgeon.surgeon$dispatch("-982141045", new Object[]{this})).intValue() : this.a;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1981369231") ? ((Integer) iSurgeon.surgeon$dispatch("1981369231", new Object[]{this})).intValue() : this.i.hashCode() + (((((((((((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31);
        }

        @NotNull
        public final String i() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1850288286") ? (String) iSurgeon.surgeon$dispatch("-1850288286", new Object[]{this}) : this.i;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1933912149")) {
                return (String) iSurgeon.surgeon$dispatch("1933912149", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ViewInfo(top=");
            sb.append(this.a);
            sb.append(", bottom=");
            sb.append(this.b);
            sb.append(", left=");
            sb.append(this.c);
            sb.append(", right=");
            sb.append(this.d);
            sb.append(", paddingTop=");
            sb.append(this.e);
            sb.append(", paddingBottom=");
            sb.append(this.f);
            sb.append(", paddingLeft=");
            sb.append(this.g);
            sb.append(", paddingRight=");
            sb.append(this.h);
            sb.append(", viewType=");
            return z0.b(sb, this.i, ')');
        }
    }

    public static void c(b bVar, List list, int i, int i2, long j, long j2, String str) {
        char c;
        char c2;
        char c3;
        m mVar;
        String jSONString;
        int i3 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1304343190")) {
            iSurgeon.surgeon$dispatch("1304343190", new Object[]{bVar, list, Integer.valueOf(i), Integer.valueOf(i2), Long.valueOf(j), Long.valueOf(j2), str});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "this$0");
        kotlin.jvm.internal.i.f(list, "$validViews");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "378387056")) {
            mVar = (m) iSurgeon2.surgeon$dispatch("378387056", new Object[]{bVar, list, Integer.valueOf(i), Integer.valueOf(i2)});
            c = 2;
            c2 = 3;
            c3 = 1;
        } else if (i2 <= 0 || i <= 0) {
            c = 2;
            c2 = 3;
            c3 = 1;
            mVar = new m(0.0d, 0.0d, 0, 0);
        } else {
            int i4 = i2 / 2;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0123b c0123b = (C0123b) it.next();
                int iF = c0123b.f() + c0123b.h();
                int iA = c0123b.a() - c0123b.c();
                int iD = c0123b.d() + c0123b.b();
                int iG = c0123b.g() - c0123b.e();
                if (Math.max(i3, iA - iF) * Math.max(i3, iG - iD) > 0) {
                    if (iF < i4) {
                        arrayList.add(new Rect(Math.max(i3, iD), Math.max(i3, iF), Math.min(i, iG), Math.min(i4, iA)));
                    }
                    if (iA > i4) {
                        arrayList2.add(new Rect(Math.max(0, iD), Math.max(i4, iF), Math.min(i, iG), Math.min(i2, iA)));
                    }
                    it = it;
                    i3 = 0;
                }
            }
            c = 2;
            c2 = 3;
            c3 = 1;
            int i5 = i4 * i;
            int iD2 = bVar.d(arrayList);
            int iD3 = bVar.d(arrayList2);
            double d = 100;
            double d2 = (i5 > 0 ? ((double) iD2) / ((double) i5) : 0.0d) * d;
            double d3 = (i5 > 0 ? ((double) iD3) / ((double) i5) : 0.0d) * d;
            mVar = new m(d2 > 100.0d ? 100.0d : d2, d3 > 100.0d ? 100.0d : d3, arrayList.size(), arrayList2.size());
        }
        mVar.v((int) j);
        mVar.t(j2);
        mVar.u(str);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-649948440")) {
            Integer numValueOf = Integer.valueOf(i);
            Integer numValueOf2 = Integer.valueOf(i2);
            Object[] objArr = new Object[4];
            objArr[0] = bVar;
            objArr[c3] = list;
            objArr[c] = numValueOf;
            objArr[c2] = numValueOf2;
            jSONString = (String) iSurgeon3.surgeon$dispatch("-649948440", objArr);
        } else {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    C0123b c0123b2 = (C0123b) it2.next();
                    JSONObject jSONObject2 = new JSONObject();
                    int iG2 = c0123b2.g() - c0123b2.b();
                    int iA2 = c0123b2.a() - c0123b2.h();
                    StringBuilder sb = new StringBuilder();
                    sb.append(c0123b2.b());
                    sb.append(',');
                    sb.append(c0123b2.h());
                    sb.append(',');
                    sb.append(iG2);
                    sb.append(',');
                    sb.append(iA2);
                    jSONObject2.put(c0123b2.i(), sb.toString());
                    jSONArray.add(jSONObject2);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i);
                sb2.append(',');
                sb2.append(i2);
                jSONObject.put("containerSize", sb2.toString());
                jSONObject.put("subviewRects", jSONArray);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            jSONString = jSONObject.toJSONString();
            kotlin.jvm.internal.i.e(jSONString, "result.toJSONString()");
        }
        mVar.s(jSONString);
        mVar.x(bVar.f);
        mVar.z(bVar.g);
        mVar.y(bVar.h);
        d dVar = bVar.b;
        if (dVar != null) {
            dVar.a(mVar);
        }
        bVar.e = mVar;
        bVar.c.set(false);
    }

    @Override // gs.e
    public final void a(@NotNull String str) {
        View view;
        m mVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-797194688")) {
            iSurgeon.surgeon$dispatch("-797194688", new Object[]{this, str});
            return;
        }
        if (this.d) {
            com.aliexpress.adc.utils.d.a.g("isDestroyed = true, detect finish");
            return;
        }
        AtomicBoolean atomicBoolean = this.c;
        if (atomicBoolean.get()) {
            com.aliexpress.adc.utils.d.a.g("isDetectionRunning = true, ignore");
            return;
        }
        m mVar2 = this.e;
        if (kotlin.jvm.internal.i.a(mVar2 != null ? mVar2.f() : null, "leavePage") && ((mVar = this.e) == null || !mVar.q())) {
            com.aliexpress.adc.utils.d.a.g("already detect: Lifecycle end");
            return;
        }
        m mVar3 = this.e;
        if (mVar3 != null && mVar3.r()) {
            com.aliexpress.adc.utils.d.a.g("already detect: isNotWhite");
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1627511165")) {
            iSurgeon2.surgeon$dispatch("-1627511165", new Object[]{this, str});
            return;
        }
        com.aliexpress.adc.utils.d.a.g("performDetectionInternal");
        try {
            atomicBoolean.set(true);
            WeakReference<View> weakReference = this.a;
            if (weakReference != null && (view = weakReference.get()) != null) {
                f(view, str);
                Result.constructor-impl(kotlin.l.a);
            }
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // gs.e
    @Nullable
    public final m b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "248619133") ? (m) iSurgeon.surgeon$dispatch("248619133", new Object[]{this}) : this.e;
    }

    public final int d(ArrayList arrayList) {
        int iIntValue;
        int i = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "232302581")) {
            return ((Integer) iSurgeon.surgeon$dispatch("232302581", new Object[]{this, arrayList})).intValue();
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                Rect rect = (Rect) obj;
                if (rect.width() > 0 && rect.height() > 0) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                if (arrayList2.size() == 1) {
                    Rect rect2 = (Rect) arrayList2.get(0);
                    return rect2.height() * rect2.width();
                }
                HashSet hashSet = new HashSet();
                ArrayList<Rect> arrayList3 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    Rect rect3 = (Rect) obj2;
                    if (hashSet.add(new a(Integer.valueOf(rect3.left), Integer.valueOf(rect3.top), Integer.valueOf(rect3.right), Integer.valueOf(rect3.bottom)))) {
                        arrayList3.add(obj2);
                    }
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2116705332")) {
                    return ((Integer) iSurgeon2.surgeon$dispatch("-2116705332", new Object[]{this, arrayList3})).intValue();
                }
                if (!arrayList3.isEmpty()) {
                    if (arrayList3.size() == 1) {
                        Rect rect4 = (Rect) arrayList3.get(0);
                        return rect4.height() * rect4.width();
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    for (Rect rect5 : arrayList3) {
                        linkedHashSet.add(Integer.valueOf(rect5.left));
                        linkedHashSet.add(Integer.valueOf(rect5.right));
                    }
                    List listD0 = y.d0(linkedHashSet);
                    int size = listD0.size() - 1;
                    int i2 = 0;
                    int i3 = 0;
                    while (i2 < size) {
                        int iIntValue2 = ((Number) listD0.get(i2)).intValue();
                        i2++;
                        int iIntValue3 = ((Number) listD0.get(i2)).intValue();
                        int i4 = iIntValue3 - iIntValue2;
                        ArrayList arrayList4 = new ArrayList();
                        for (Rect rect6 : arrayList3) {
                            if (rect6.left <= iIntValue2 && rect6.right >= iIntValue3) {
                                arrayList4.add(new Pair(Integer.valueOf(rect6.top), Integer.valueOf(rect6.bottom)));
                            }
                        }
                        if (!arrayList4.isEmpty()) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "988767047")) {
                                Object[] objArr = new Object[i];
                                objArr[0] = this;
                                objArr[1] = arrayList4;
                                iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("988767047", objArr)).intValue();
                            } else if (arrayList4.isEmpty()) {
                                iIntValue = 0;
                            } else {
                                List listE0 = y.e0(arrayList4, new c());
                                ArrayList<Pair> arrayList5 = new ArrayList();
                                Pair pair = (Pair) listE0.get(0);
                                int size2 = listE0.size();
                                for (int i5 = 1; i5 < size2; i5++) {
                                    Pair pair2 = (Pair) listE0.get(i5);
                                    if (((Number) pair.getSecond()).intValue() >= ((Number) pair2.getFirst()).intValue()) {
                                        pair = new Pair(pair.getFirst(), Integer.valueOf(Math.max(((Number) pair.getSecond()).intValue(), ((Number) pair2.getSecond()).intValue())));
                                    } else {
                                        arrayList5.add(pair);
                                        pair = pair2;
                                    }
                                }
                                arrayList5.add(pair);
                                iIntValue = 0;
                                for (Pair pair3 : arrayList5) {
                                    iIntValue += ((Number) pair3.getSecond()).intValue() - ((Number) pair3.getFirst()).intValue();
                                }
                            }
                            i3 += i4 * iIntValue;
                        }
                        i = 2;
                    }
                    return i3;
                }
            }
        }
        return 0;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1482473866")) {
            iSurgeon.surgeon$dispatch("-1482473866", new Object[]{this});
            return;
        }
        com.aliexpress.adc.utils.d.a.g("DetectAlgorithm destroy");
        WeakReference<View> weakReference = this.a;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.b = null;
        this.d = true;
    }

    public final void f(View view, final String str) {
        final List list;
        Rect rect;
        int[] iArr;
        Rect rect2;
        int[] iArr2;
        View view2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-557422978")) {
            iSurgeon.surgeon$dispatch("-557422978", new Object[]{this, view, str});
            return;
        }
        final int width = view.getWidth();
        final int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        if (!view.getGlobalVisibleRect(new Rect())) {
            com.aliexpress.adc.utils.d.a.g("rootView is not visible, skip detection");
            this.c.set(false);
            return;
        }
        d dVar = this.b;
        if (dVar != null) {
            dVar.b();
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1304312549")) {
            list = (List) iSurgeon2.surgeon$dispatch("1304312549", new Object[]{this, view});
        } else {
            ArrayList arrayList = new ArrayList(128);
            try {
                kotlin.collections.j jVar = new kotlin.collections.j();
                jVar.b = new Object[128];
                jVar.addLast(view);
                Rect rect3 = new Rect();
                view.getGlobalVisibleRect(rect3);
                int[] iArr3 = new int[2];
                view.getLocationInWindow(iArr3);
                Rect rect4 = new Rect();
                int[] iArr4 = new int[2];
                com.aliexpress.adc.utils.d.a.g("getViewInfos start, rootView: " + view.getClass().getSimpleName() + ", width=" + view.getWidth() + ", height=" + view.getHeight() + ", rootRect=" + rect3);
                this.f = 0;
                this.g = 0;
                this.h = 0;
                while (!jVar.isEmpty()) {
                    View view3 = (View) jVar.removeLast();
                    this.f++;
                    if (h(view3)) {
                        this.g++;
                        rect = rect3;
                        iArr = iArr3;
                        rect2 = rect4;
                        iArr2 = iArr4;
                        view2 = view3;
                        C0123b c0123bG = g(view2, rect, iArr, rect2, iArr2);
                        if (c0123bG != null) {
                            this.h++;
                            arrayList.add(c0123bG);
                        }
                    } else {
                        rect = rect3;
                        iArr = iArr3;
                        rect2 = rect4;
                        iArr2 = iArr4;
                        view2 = view3;
                    }
                    if (view2 instanceof ViewGroup) {
                        for (int childCount = ((ViewGroup) view2).getChildCount() - 1; -1 < childCount; childCount--) {
                            View childAt = ((ViewGroup) view2).getChildAt(childCount);
                            if (childAt != null) {
                                jVar.addLast(childAt);
                            }
                        }
                    }
                    rect4 = rect2;
                    iArr4 = iArr2;
                    rect3 = rect;
                    iArr3 = iArr;
                }
                com.aliexpress.adc.utils.d.a.g("getViewInfos end, totalViewCount=" + this.f + ", validTypeCount=" + this.g + ", validInfoCount=" + this.h);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            list = arrayList;
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        com.aliexpress.adc.utils.d.a.g("getViewInfos duration: " + jCurrentTimeMillis2);
        TaskUtil.a.g(new Runnable() { // from class: gs.a
            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                b.c(this.a, list, width, height, jCurrentTimeMillis2, jCurrentTimeMillis, str2);
            }
        }, "calculateElementRates");
    }

    public final C0123b g(View view, Rect rect, int[] iArr, Rect rect2, int[] iArr2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "391058157")) {
            return (C0123b) iSurgeon.surgeon$dispatch("391058157", new Object[]{this, view, rect, iArr, rect2, iArr2});
        }
        if (view.getWidth() <= 0 || view.getHeight() <= 0 || !view.getGlobalVisibleRect(rect2) || !Rect.intersects(rect2, rect)) {
            return null;
        }
        view.getLocationInWindow(iArr2);
        int i = iArr2[0] - iArr[0];
        int i2 = iArr2[1] - iArr[1];
        String str = "b";
        if (!(view instanceof Button) && !(view instanceof ShoppingCartCounterView)) {
            str = "t";
            if (!(view instanceof TextView) && !(view instanceof AHENativeFastText)) {
                str = "i";
                if (!(view instanceof ImageView) && !(view instanceof ProductCardView)) {
                    str = view instanceof AEVideoPlayerView ? "v" : "o";
                }
            }
        }
        return new C0123b(i2, view.getHeight() + i2, i, view.getWidth() + i, view.getPaddingTop(), view.getPaddingBottom(), view.getPaddingLeft(), view.getPaddingRight(), str);
    }

    public final boolean h(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1862464265")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1862464265", new Object[]{this, view})).booleanValue();
        }
        if (view.getVisibility() == 0 && view.getWidth() != 0 && view.getHeight() != 0) {
            int i = ViewToken.APM_VIEW_TOKEN;
            if (view.getTag(i) != null && "ignore_view".equals(view.getTag(i))) {
                return false;
            }
            if (view instanceof Button) {
                return true;
            }
            if (view instanceof TextView) {
                CharSequence text = ((TextView) view).getText();
                return text != null && (w.E(text) ^ true);
            }
            if ((view instanceof AHENativeFastText) || (view instanceof ImageView) || (view instanceof AEVideoPlayerView) || (view instanceof ProductCardView) || (view instanceof ShoppingCartCounterView) || (view instanceof ProgressBar) || (view instanceof WebView) || (view instanceof WVUCWebView)) {
                return true;
            }
        }
        return false;
    }

    public final void i(@NotNull View view, @NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "420366493")) {
            iSurgeon.surgeon$dispatch("420366493", new Object[]{this, view, dVar});
            return;
        }
        com.aliexpress.adc.utils.d.a.g("startDetection");
        this.a = new WeakReference<>(view);
        this.b = dVar;
    }
}
