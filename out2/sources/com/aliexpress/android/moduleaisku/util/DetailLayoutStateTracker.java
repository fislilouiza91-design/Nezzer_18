package com.aliexpress.android.moduleaisku.util;

import aa0.z0;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.credentials.d1;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DetailLayoutStateTracker {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean A;

    @NotNull
    public final d0 B;

    @NotNull
    public final j0 C;

    @NotNull
    public final h0 D;

    @NotNull
    public final f0 E;

    @NotNull
    public final FragmentActivity a;

    @NotNull
    public final ANCContainerView b;

    @NotNull
    public final String c;

    @NotNull
    public final kv1.a<Boolean> d;

    @NotNull
    public final Handler e;

    @Nullable
    public final RecyclerView f;

    @NotNull
    public final String g;

    @NotNull
    public List<? extends IAncItemModel> h;

    @NotNull
    public List<a> i;

    @NotNull
    public final LinkedHashSet j;

    @NotNull
    public final LinkedHashSet k;

    @NotNull
    public final LinkedHashMap l;
    public int m;
    public long n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;
        public final int c;

        @NotNull
        public final List<IAncItemModel> d;

        @NotNull
        public String e;

        public a() {
            throw null;
        }

        public a(String str, String str2, int i) {
            ArrayList arrayList = new ArrayList();
            kotlin.jvm.internal.i.f(str2, "componentType");
            this.a = str;
            this.b = str2;
            this.c = i;
            this.d = arrayList;
            this.e = "not_collapsible";
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1543955023") ? (String) iSurgeon.surgeon$dispatch("1543955023", new Object[]{this}) : this.e;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1292968349") ? (String) iSurgeon.surgeon$dispatch("-1292968349", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "657149890") ? (String) iSurgeon.surgeon$dispatch("657149890", new Object[]{this}) : this.b;
        }

        @NotNull
        public final List<IAncItemModel> d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1587573784") ? (List) iSurgeon.surgeon$dispatch("-1587573784", new Object[]{this}) : this.d;
        }

        public final int e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1322511460") ? ((Integer) iSurgeon.surgeon$dispatch("1322511460", new Object[]{this})).intValue() : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-582878560")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-582878560", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b) && this.c == aVar.c && kotlin.jvm.internal.i.a(this.d, aVar.d) && kotlin.jvm.internal.i.a(this.e, aVar.e);
        }

        public final void f(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1250698233")) {
                iSurgeon.surgeon$dispatch("-1250698233", new Object[]{this, str});
            } else {
                kotlin.jvm.internal.i.f(str, "<set-?>");
                this.e = str;
            }
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2035756631") ? ((Integer) iSurgeon.surgeon$dispatch("2035756631", new Object[]{this})).intValue() : this.e.hashCode() + android.taobao.windvane.embed.a.b((d1.a(this.a.hashCode() * 31, 31, this.b) + this.c) * 31, 31, this.d);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "222310029")) {
                return (String) iSurgeon.surgeon$dispatch("222310029", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ComponentRecord(componentId=");
            sb.append(this.a);
            sb.append(", componentType=");
            sb.append(this.b);
            sb.append(", orderIndex=");
            sb.append(this.c);
            sb.append(", floorModels=");
            sb.append(this.d);
            sb.append(", collapseState=");
            return z0.b(sb, this.e, ')');
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [android.view.View$OnLayoutChangeListener, com.aliexpress.android.moduleaisku.util.d0] */
    public DetailLayoutStateTracker(@NotNull FragmentActivity fragmentActivity, @NotNull ANCContainerView aNCContainerView, @NotNull String str, @NotNull kv1.a aVar) {
        kotlin.jvm.internal.i.f(aNCContainerView, "containerView");
        kotlin.jvm.internal.i.f(aVar, "canReportInitialSnapshot");
        this.a = fragmentActivity;
        this.b = aNCContainerView;
        this.c = str;
        this.d = aVar;
        this.e = new Handler(Looper.getMainLooper());
        RecyclerView recyclerView = aNCContainerView.getRecyclerView();
        this.f = recyclerView;
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.i.e(string, "randomUUID().toString()");
        this.g = string;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.h = emptyList;
        this.i = emptyList;
        this.j = new LinkedHashSet();
        this.k = new LinkedHashSet();
        this.l = new LinkedHashMap();
        ?? r7 = new View.OnLayoutChangeListener() { // from class: com.aliexpress.android.moduleaisku.util.d0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                DetailLayoutStateTracker.c(this.a, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        };
        this.B = r7;
        j0 j0Var = new j0(this);
        this.C = j0Var;
        h0 h0Var = new h0(this);
        this.D = h0Var;
        f0 f0Var = new f0(this);
        this.E = f0Var;
        aNCContainerView.addOnLayoutChangeListener(r7);
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(j0Var);
        }
        if (recyclerView != null) {
            recyclerView.addOnChildAttachStateChangeListener(h0Var);
        }
        fragmentActivity.getApplication().registerActivityLifecycleCallbacks(f0Var);
    }

    /* JADX WARN: Code duplicated, block: B:147:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00db  */
    /* JADX WARN: Code duplicated, block: B:55:0x00de  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:70:0x0103  */
    /* JADX WARN: Code duplicated, block: B:73:0x010a  */
    /* JADX WARN: Type inference failed for: r5v6, types: [android.view.View, com.aliexpress.anc.core.container.ANCContainerView] */
    public static void a(DetailLayoutStateTracker detailLayoutStateTracker, int i) {
        List<a> list;
        String str;
        View view;
        String strM;
        Object obj;
        String floorName;
        String compName;
        Object aVar;
        double dW;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1216295968")) {
            iSurgeon.surgeon$dispatch("-1216295968", new Object[]{detailLayoutStateTracker, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(detailLayoutStateTracker, "this$0");
        if (detailLayoutStateTracker.A || i != detailLayoutStateTracker.o) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1402350227")) {
            iSurgeon2.surgeon$dispatch("-1402350227", new Object[]{detailLayoutStateTracker});
            return;
        }
        RecyclerView recyclerView = detailLayoutStateTracker.f;
        if (recyclerView == null) {
            return;
        }
        if (!recyclerView.isComputingLayout()) {
            ?? r5 = detailLayoutStateTracker.b;
            if (!r5.isLayoutRequested()) {
                List<? extends IAncItemModel> list2 = detailLayoutStateTracker.h;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1160277768")) {
                    list = (List) iSurgeon3.surgeon$dispatch("1160277768", new Object[]{detailLayoutStateTracker, list2});
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (IAncItemModel iAncItemModel : list2) {
                        String str2 = null;
                        jt.b bVar = iAncItemModel instanceof jt.b ? (jt.b) iAncItemModel : null;
                        if (bVar != null) {
                            IGalaxyComponent data = bVar.getData();
                            Object obj2 = data.getExtMap().get("__layout_tracking_component_id");
                            String key = obj2 instanceof String ? (String) obj2 : null;
                            if (key == null) {
                                key = data.getKey();
                                kotlin.jvm.internal.i.e(key, "it");
                                if (kotlin.text.w.E(key)) {
                                    key = null;
                                }
                                if (key != null) {
                                    obj = data.getExtMap().get("__layout_tracking_component_type");
                                    if (obj instanceof String) {
                                        floorName = (String) obj;
                                    } else {
                                        floorName = null;
                                    }
                                    if (floorName == null) {
                                        compName = data.getCompName();
                                        if (compName != null && !kotlin.text.w.E(compName)) {
                                            str2 = compName;
                                        }
                                        if (str2 == null) {
                                            floorName = ((jt.b) iAncItemModel).getFloorName();
                                        } else {
                                            floorName = str2;
                                        }
                                    } else {
                                        if (kotlin.text.w.E(floorName)) {
                                            floorName = null;
                                        }
                                        if (floorName == null) {
                                            compName = data.getCompName();
                                            if (compName != null) {
                                                str2 = compName;
                                            }
                                            if (str2 == null) {
                                                floorName = ((jt.b) iAncItemModel).getFloorName();
                                            } else {
                                                floorName = str2;
                                            }
                                        }
                                    }
                                    aVar = linkedHashMap.get(key);
                                    if (aVar == null) {
                                        aVar = new a(key, floorName, linkedHashMap.size());
                                        linkedHashMap.put(key, aVar);
                                    }
                                    ((a) aVar).d().add(iAncItemModel);
                                }
                            } else {
                                if (kotlin.text.w.E(key)) {
                                    key = null;
                                }
                                if (key == null) {
                                    key = data.getKey();
                                    kotlin.jvm.internal.i.e(key, "it");
                                    if (kotlin.text.w.E(key)) {
                                        key = null;
                                    }
                                    if (key != null) {
                                    }
                                }
                                obj = data.getExtMap().get("__layout_tracking_component_type");
                                if (obj instanceof String) {
                                    floorName = (String) obj;
                                } else {
                                    floorName = null;
                                }
                                if (floorName == null) {
                                    compName = data.getCompName();
                                    if (compName != null) {
                                        str2 = compName;
                                    }
                                    if (str2 == null) {
                                        floorName = ((jt.b) iAncItemModel).getFloorName();
                                    } else {
                                        floorName = str2;
                                    }
                                } else {
                                    if (kotlin.text.w.E(floorName)) {
                                        floorName = null;
                                    }
                                    if (floorName == null) {
                                        compName = data.getCompName();
                                        if (compName != null) {
                                            str2 = compName;
                                        }
                                        if (str2 == null) {
                                            floorName = ((jt.b) iAncItemModel).getFloorName();
                                        } else {
                                            floorName = str2;
                                        }
                                    }
                                }
                                aVar = linkedHashMap.get(key);
                                if (aVar == null) {
                                    aVar = new a(key, floorName, linkedHashMap.size());
                                    linkedHashMap.put(key, aVar);
                                }
                                ((a) aVar).d().add(iAncItemModel);
                            }
                        }
                    }
                    Collection collectionValues = linkedHashMap.values();
                    kotlin.jvm.internal.i.e(collectionValues, "recordsById.values");
                    List<a> listI0 = kotlin.collections.y.i0(collectionValues);
                    for (a aVar2 : listI0) {
                        List<IAncItemModel> listD = aVar2.d();
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (!InstrumentAPI.support(iSurgeon4, "-1191541077")) {
                            List<IAncItemModel> list3 = listD;
                            Iterator<T> it = list3.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    RecyclerView.ViewHolder viewHolderByModel = r5.getViewHolderByModel((IAncItemModel) it.next());
                                    if (viewHolderByModel != null && (view = viewHolderByModel.itemView) != null && (strM = detailLayoutStateTracker.m(view)) != null) {
                                        str = strM;
                                        break;
                                    }
                                } else if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                    Iterator<T> it2 = list3.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (kotlin.jvm.internal.i.a(((IAncItemModel) it2.next()).getFloorName(), "descViewMore")) {
                                                str = "collapsed";
                                                break;
                                            }
                                        } else {
                                            str = "not_collapsible";
                                            break;
                                        }
                                    }
                                } else {
                                    str = "not_collapsible";
                                    break;
                                    break;
                                }
                            }
                        } else {
                            str = (String) iSurgeon4.surgeon$dispatch("-1191541077", new Object[]{detailLayoutStateTracker, listD});
                        }
                        aVar2.f(str);
                    }
                    list = listI0;
                }
                if (list.isEmpty()) {
                    return;
                }
                detailLayoutStateTracker.i = list;
                Set setKeySet = detailLayoutStateTracker.l.keySet();
                List<a> list4 = list;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<T> it3 = list4.iterator();
                while (it3.hasNext()) {
                    linkedHashSet.add(((a) it3.next()).b());
                }
                setKeySet.retainAll(linkedHashSet);
                detailLayoutStateTracker.v = true;
                if (!detailLayoutStateTracker.w && ((Boolean) detailLayoutStateTracker.d.invoke()).booleanValue()) {
                    detailLayoutStateTracker.w = true;
                    detailLayoutStateTracker.m = 1;
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-641331880")) {
                        iSurgeon5.surgeon$dispatch("-641331880", new Object[]{detailLayoutStateTracker, list});
                    } else {
                        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list4));
                        for (a aVar3 : list4) {
                            arrayList.add(kotlin.collections.i0.h(new Pair[]{new Pair("component_id", aVar3.b()), new Pair("component_type", aVar3.c()), new Pair("order_index", Integer.valueOf(aVar3.e())), new Pair("collapse_state", aVar3.a())}));
                        }
                        Pair pair = new Pair("detailBehaviorLogType", "PDPLayoutSnapshot");
                        Pair pair2 = new Pair("session_id", detailLayoutStateTracker.g);
                        Pair pair3 = new Pair("layout_version", String.valueOf(detailLayoutStateTracker.m));
                        Pair pair4 = new Pair("t", String.valueOf(System.currentTimeMillis()));
                        Pair pair5 = new Pair("components", JSON.toJSONString(arrayList));
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "1052472064")) {
                            dW = ((Double) iSurgeon6.surgeon$dispatch("1052472064", new Object[]{detailLayoutStateTracker})).doubleValue();
                        } else {
                            int iComputeVerticalScrollRange = recyclerView.computeVerticalScrollRange();
                            if (iComputeVerticalScrollRange < 0) {
                                iComputeVerticalScrollRange = 0;
                            }
                            dW = detailLayoutStateTracker.w(iComputeVerticalScrollRange);
                        }
                        LinkedHashMap linkedHashMapK = kotlin.collections.i0.k(new Pair[]{pair, pair2, pair3, pair4, pair5, new Pair("pageHeight", String.valueOf(dW))});
                        ISurgeon iSurgeon7 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon7, "-2132515477")) {
                            iSurgeon7.surgeon$dispatch("-2132515477", new Object[]{detailLayoutStateTracker, linkedHashMapK});
                        } else {
                            ke.i.t(detailLayoutStateTracker.c, "Page_Detail_Behavior", linkedHashMapK);
                        }
                    }
                }
                detailLayoutStateTracker.u();
                if (detailLayoutStateTracker.z) {
                    detailLayoutStateTracker.e.post(new com.aliexpress.android.globalhouyiadapter.i(detailLayoutStateTracker, 1));
                }
                detailLayoutStateTracker.t();
                return;
            }
        }
        detailLayoutStateTracker.y();
    }

    public static void b(DetailLayoutStateTracker detailLayoutStateTracker, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1361408938")) {
            iSurgeon.surgeon$dispatch("1361408938", new Object[]{detailLayoutStateTracker, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(detailLayoutStateTracker, "this$0");
        if (!detailLayoutStateTracker.A && i == detailLayoutStateTracker.p && detailLayoutStateTracker.t && detailLayoutStateTracker.r && !detailLayoutStateTracker.s) {
            detailLayoutStateTracker.y = false;
            detailLayoutStateTracker.v("scroll_idle", false);
        }
    }

    public static void c(DetailLayoutStateTracker detailLayoutStateTracker, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-360912036")) {
            iSurgeon.surgeon$dispatch("-360912036", new Object[]{detailLayoutStateTracker, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
            return;
        }
        kotlin.jvm.internal.i.f(detailLayoutStateTracker, "this$0");
        if (detailLayoutStateTracker.A) {
            return;
        }
        detailLayoutStateTracker.y();
    }

    public static void d(kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1968061692")) {
            iSurgeon.surgeon$dispatch("-1968061692", new Object[]{aVar});
        } else {
            aVar.invoke();
        }
    }

    public static void e(DetailLayoutStateTracker detailLayoutStateTracker) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1839336863")) {
            iSurgeon.surgeon$dispatch("-1839336863", new Object[]{detailLayoutStateTracker});
        } else {
            kotlin.jvm.internal.i.f(detailLayoutStateTracker, "this$0");
            detailLayoutStateTracker.u();
        }
    }

    public static final void f(DetailLayoutStateTracker detailLayoutStateTracker) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2057621994")) {
            iSurgeon.surgeon$dispatch("2057621994", new Object[]{detailLayoutStateTracker});
            return;
        }
        if (detailLayoutStateTracker.s) {
            return;
        }
        detailLayoutStateTracker.s = true;
        detailLayoutStateTracker.p++;
        detailLayoutStateTracker.y = false;
        detailLayoutStateTracker.x = false;
        if (detailLayoutStateTracker.r) {
            detailLayoutStateTracker.v("background", true);
        }
    }

    public static final void g(DetailLayoutStateTracker detailLayoutStateTracker) {
        detailLayoutStateTracker.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1818938987")) {
            iSurgeon.surgeon$dispatch("1818938987", new Object[]{detailLayoutStateTracker});
            return;
        }
        if (detailLayoutStateTracker.r) {
            detailLayoutStateTracker.p++;
            detailLayoutStateTracker.y = false;
            detailLayoutStateTracker.x = false;
            detailLayoutStateTracker.z = false;
            detailLayoutStateTracker.v("page_leave", false);
            detailLayoutStateTracker.r = false;
        }
    }

    public static final void h(DetailLayoutStateTracker detailLayoutStateTracker) {
        detailLayoutStateTracker.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1418616365")) {
            iSurgeon.surgeon$dispatch("1418616365", new Object[]{detailLayoutStateTracker});
            return;
        }
        detailLayoutStateTracker.q++;
        if (detailLayoutStateTracker.s) {
            detailLayoutStateTracker.s = false;
            if (detailLayoutStateTracker.r) {
                detailLayoutStateTracker.v("foreground", false);
            } else {
                detailLayoutStateTracker.r();
            }
        } else {
            detailLayoutStateTracker.r();
        }
        if (detailLayoutStateTracker.z || !detailLayoutStateTracker.j.isEmpty()) {
            detailLayoutStateTracker.y();
        }
    }

    public static final void i(final DetailLayoutStateTracker detailLayoutStateTracker) {
        detailLayoutStateTracker.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1605749460")) {
            iSurgeon.surgeon$dispatch("-1605749460", new Object[]{detailLayoutStateTracker});
        } else if (detailLayoutStateTracker.y) {
            final int i = detailLayoutStateTracker.p + 1;
            detailLayoutStateTracker.p = i;
            detailLayoutStateTracker.e.postDelayed(new Runnable() { // from class: com.aliexpress.android.moduleaisku.util.e0
                @Override // java.lang.Runnable
                public final void run() {
                    DetailLayoutStateTracker.b(this.a, i);
                }
            }, z.a.k0());
        }
    }

    public final void j(@NotNull final Set set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "659718107")) {
            iSurgeon.surgeon$dispatch("659718107", new Object[]{this, set});
        } else {
            kotlin.jvm.internal.i.f(set, "componentIds");
            x(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.util.DetailLayoutStateTracker$asyncComponentsLoaded$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m812invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m812invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1803712495")) {
                        iSurgeon2.surgeon$dispatch("-1803712495", new Object[]{this});
                        return;
                    }
                    DetailLayoutStateTracker detailLayoutStateTracker = this.this$0;
                    LinkedHashSet linkedHashSet = detailLayoutStateTracker.j;
                    Collection<String> collection = set;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : collection) {
                        String str = (String) obj;
                        if (!kotlin.text.w.E(str) && !detailLayoutStateTracker.k.contains(str)) {
                            arrayList.add(obj);
                        }
                    }
                    linkedHashSet.addAll(arrayList);
                    if (this.this$0.j.isEmpty()) {
                        return;
                    }
                    this.this$0.y();
                }
            });
        }
    }

    public final List<Map<String, Object>> k() {
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMapH;
        View view;
        int i = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "944342285")) {
            return (List) iSurgeon.surgeon$dispatch("944342285", new Object[]{this});
        }
        RecyclerView recyclerView = this.f;
        if (recyclerView == null) {
            return EmptyList.INSTANCE;
        }
        Rect rect = new Rect();
        if (!recyclerView.getGlobalVisibleRect(rect) || rect.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        double dComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        List<a> list = this.i;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Iterator<T> it2 = aVar.d().iterator();
            int i2 = 0;
            while (true) {
                boolean zHasNext = it2.hasNext();
                linkedHashMap = this.l;
                linkedHashMapH = null;
                if (zHasNext) {
                    Object next = it2.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        kotlin.collections.r.l();
                        throw null;
                    }
                    RecyclerView.ViewHolder viewHolderByModel = this.b.getViewHolderByModel((IAncItemModel) next);
                    if (viewHolderByModel != null && (view = viewHolderByModel.itemView) != null && view.isAttachedToWindow() && view.getWidth() > 0 && view.getHeight() > 0) {
                        int[] iArr = new int[i];
                        view.getLocationOnScreen(iArr);
                        int i4 = iArr[0];
                        Rect rect2 = new Rect(i4, iArr[1], view.getWidth() + i4, view.getHeight() + iArr[1]);
                        if (i2 == 0) {
                            linkedHashMap.put(aVar.b(), Double.valueOf((((double) rect2.top) + dComputeVerticalScrollOffset) - ((double) rect.top)));
                        }
                        Rect rect3 = (Rect) objectRef.element;
                        if (rect3 != null) {
                            rect3.union(rect2);
                            rect2 = rect3;
                        }
                        objectRef.element = rect2;
                    }
                    i2 = i3;
                    it = it;
                    i = 2;
                }
            }
            Iterator it3 = it;
            Rect rect4 = (Rect) objectRef.element;
            if (rect4 != null && Rect.intersects(rect4, rect)) {
                Double d = (Double) linkedHashMap.get(aVar.b());
                double dDoubleValue = d != null ? d.doubleValue() - dComputeVerticalScrollOffset : rect4.top - rect.top;
                Pair pair = new Pair("component_id", aVar.b());
                Pair pair2 = new Pair("top_in_viewport", Double.valueOf(w(dDoubleValue)));
                i = 2;
                linkedHashMapH = kotlin.collections.i0.h(new Pair[]{pair, pair2});
            } else {
                i = 2;
            }
            if (linkedHashMapH != null) {
                arrayList.add(linkedHashMapH);
            }
            it = it3;
        }
        return arrayList;
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708361433")) {
            iSurgeon.surgeon$dispatch("-1708361433", new Object[]{this});
        } else {
            x(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.util.DetailLayoutStateTracker$destroy$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m813invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m813invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-289418738")) {
                        iSurgeon2.surgeon$dispatch("-289418738", new Object[]{this});
                        return;
                    }
                    DetailLayoutStateTracker detailLayoutStateTracker = this.this$0;
                    if (detailLayoutStateTracker.A) {
                        return;
                    }
                    if (detailLayoutStateTracker.r && !detailLayoutStateTracker.s) {
                        DetailLayoutStateTracker.g(detailLayoutStateTracker);
                    }
                    DetailLayoutStateTracker detailLayoutStateTracker2 = this.this$0;
                    detailLayoutStateTracker2.A = true;
                    detailLayoutStateTracker2.o++;
                    detailLayoutStateTracker2.p++;
                    detailLayoutStateTracker2.q++;
                    detailLayoutStateTracker2.e.removeCallbacksAndMessages(null);
                    DetailLayoutStateTracker detailLayoutStateTracker3 = this.this$0;
                    detailLayoutStateTracker3.b.removeOnLayoutChangeListener(detailLayoutStateTracker3.B);
                    DetailLayoutStateTracker detailLayoutStateTracker4 = this.this$0;
                    RecyclerView recyclerView = detailLayoutStateTracker4.f;
                    if (recyclerView != null) {
                        recyclerView.removeOnScrollListener(detailLayoutStateTracker4.C);
                    }
                    DetailLayoutStateTracker detailLayoutStateTracker5 = this.this$0;
                    RecyclerView recyclerView2 = detailLayoutStateTracker5.f;
                    if (recyclerView2 != null) {
                        recyclerView2.removeOnChildAttachStateChangeListener(detailLayoutStateTracker5.D);
                    }
                    this.this$0.a.getApplication().unregisterActivityLifecycleCallbacks(this.this$0.E);
                }
            });
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final String m(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1024375790")) {
            return (String) iSurgeon.surgeon$dispatch("-1024375790", new Object[]{this, view});
        }
        if (view instanceof b0) {
            b0 b0Var = (b0) view;
            if (b0Var.isLayoutStateCollapsible()) {
                return b0Var.isLayoutStateExpanded() ? AHEHarnessHomeExpandCouponEventHandler.FIELD_EXPANDED : "collapsed";
            }
            return "not_collapsible";
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            kotlin.jvm.internal.i.e(childAt, "view.getChildAt(index)");
            String strM = m(childAt);
            if (strM != null) {
                return strM;
            }
        }
        return null;
    }

    public final void n(@Nullable final List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "403272868")) {
            iSurgeon.surgeon$dispatch("403272868", new Object[]{this, list});
        } else {
            x(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.util.DetailLayoutStateTracker$layoutDidReload$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m814invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m814invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1625335142")) {
                        iSurgeon2.surgeon$dispatch("-1625335142", new Object[]{this});
                        return;
                    }
                    DetailLayoutStateTracker detailLayoutStateTracker = this.this$0;
                    EmptyList emptyList = list;
                    if (emptyList == null) {
                        emptyList = EmptyList.INSTANCE;
                    }
                    detailLayoutStateTracker.h = emptyList;
                    detailLayoutStateTracker.y();
                }
            });
        }
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635060954")) {
            iSurgeon.surgeon$dispatch("-635060954", new Object[]{this});
        } else {
            x(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.util.DetailLayoutStateTracker$layoutExpanded$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m815invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m815invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "213037171")) {
                        iSurgeon2.surgeon$dispatch("213037171", new Object[]{this});
                        return;
                    }
                    DetailLayoutStateTracker detailLayoutStateTracker = this.this$0;
                    if (detailLayoutStateTracker.t && detailLayoutStateTracker.r && !detailLayoutStateTracker.s) {
                        detailLayoutStateTracker.x = true;
                        detailLayoutStateTracker.y();
                    }
                }
            });
        }
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-585624908")) {
            iSurgeon.surgeon$dispatch("-585624908", new Object[]{this});
        } else {
            x(new DetailLayoutStateTracker$onHostPaused$1(this));
        }
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1486284623")) {
            iSurgeon.surgeon$dispatch("-1486284623", new Object[]{this});
        } else {
            x(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaisku.util.DetailLayoutStateTracker$onHostResumed$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m818invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m818invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "343130968")) {
                        iSurgeon2.surgeon$dispatch("343130968", new Object[]{this});
                        return;
                    }
                    DetailLayoutStateTracker detailLayoutStateTracker = this.this$0;
                    if (detailLayoutStateTracker.A) {
                        return;
                    }
                    detailLayoutStateTracker.t = true;
                    detailLayoutStateTracker.u = true;
                    DetailLayoutStateTracker.h(detailLayoutStateTracker);
                }
            });
        }
    }

    public final void r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1184907457")) {
            iSurgeon.surgeon$dispatch("1184907457", new Object[]{this});
            return;
        }
        if (this.r) {
            return;
        }
        this.r = true;
        this.z = true;
        u();
        if (this.z || !this.j.isEmpty()) {
            y();
        }
    }

    public final void s(String str, List<? extends Map<String, ? extends Object>> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "449597416")) {
            iSurgeon.surgeon$dispatch("449597416", new Object[]{this, str, list});
            return;
        }
        this.n++;
        LinkedHashMap linkedHashMapK = kotlin.collections.i0.k(new Pair[]{new Pair("detailBehaviorLogType", "PDPStateFrame"), new Pair("session_id", this.g), new Pair("layout_version", String.valueOf(this.m)), new Pair("frame_id", String.valueOf(this.n)), new Pair("t", String.valueOf(System.currentTimeMillis())), new Pair("trigger_type", str), new Pair("visible", JSON.toJSONString(list))});
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2132515477")) {
            iSurgeon2.surgeon$dispatch("-2132515477", new Object[]{this, linkedHashMapK});
        } else {
            ke.i.t(this.c, "Page_Detail_Behavior", linkedHashMapK);
        }
    }

    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "682987218")) {
            iSurgeon.surgeon$dispatch("682987218", new Object[]{this});
            return;
        }
        if (this.v && this.t && this.r && !this.s) {
            boolean z = this.x;
            LinkedHashSet linkedHashSet = this.j;
            if (z || !linkedHashSet.isEmpty()) {
                List<Map<String, Object>> listK = k();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                Iterator<T> it = listK.iterator();
                while (it.hasNext()) {
                    linkedHashSet2.add(String.valueOf(((Map) it.next()).get("component_id")));
                }
                Set setK = kotlin.collections.y.K(linkedHashSet, linkedHashSet2);
                if (this.x || !setK.isEmpty()) {
                    this.x = false;
                    linkedHashSet.removeAll(setK);
                    this.k.addAll(setK);
                    v("layout_change", false);
                }
            }
        }
    }

    public final void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641724081")) {
            iSurgeon.surgeon$dispatch("641724081", new Object[]{this});
            return;
        }
        if (this.z && this.v && this.t && this.r && !this.s) {
            List<Map<String, Object>> listK = k();
            if (listK.isEmpty()) {
                return;
            }
            this.z = false;
            s("page_enter", listK);
        }
    }

    public final void v(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "734274129")) {
            iSurgeon.surgeon$dispatch("734274129", new Object[]{this, str, Boolean.valueOf(z)});
        } else {
            s(str, (z || !this.r || this.s) ? EmptyList.INSTANCE : k());
        }
    }

    public final double w(double d) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1710519304") ? ((Double) iSurgeon.surgeon$dispatch("1710519304", new Object[]{this, Double.valueOf(d)})).doubleValue() : Math.rint(d * 100.0d) / 100.0d;
    }

    public final void x(kv1.a<kotlin.l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1272319931")) {
            iSurgeon.surgeon$dispatch("-1272319931", new Object[]{this, aVar});
        } else if (kotlin.jvm.internal.i.a(Looper.myLooper(), Looper.getMainLooper())) {
            aVar.invoke();
        } else {
            this.e.post(new com.aliexpress.anc.core.container.g(aVar));
        }
    }

    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1693340915")) {
            iSurgeon.surgeon$dispatch("-1693340915", new Object[]{this});
            return;
        }
        this.v = false;
        if (this.h.isEmpty()) {
            return;
        }
        final int i = this.o + 1;
        this.o = i;
        this.e.postDelayed(new Runnable() { // from class: com.aliexpress.android.moduleaisku.util.c0
            @Override // java.lang.Runnable
            public final void run() {
                DetailLayoutStateTracker.a(this.a, i);
            }
        }, 200L);
    }
}
