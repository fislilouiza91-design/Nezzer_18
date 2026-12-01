package com.aliexpress.android.aeaicart.ui.floor;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.ui.CartPageFragment;
import com.aliexpress.android.aeaicart.ui.base.CartBaseComponent;
import com.aliexpress.android.aesearch.service.searchlist.ISearchListModuleService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SearchRecommendFloorComponent extends CartBaseComponent<com.aliexpress.android.aeaicart.viewmodel.floor.g> implements nz.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public SearchRecommendVH a;

    @Nullable
    public String b;

    @Nullable
    public nz.a c;

    @Nullable
    public lu.a d;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/floor/SearchRecommendFloorComponent$SearchRecommendVH;", "Lcom/aliexpress/android/aeaicart/ui/base/CartBaseComponent$CartBaseViewHolder;", "Lcom/aliexpress/android/aeaicart/viewmodel/floor/g;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SearchRecommendVH extends CartBaseComponent.CartBaseViewHolder<com.aliexpress.android.aeaicart.viewmodel.floor.g> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder
        public final void U(@Nullable String str, @Nullable View view, @Nullable String str2, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1261581356")) {
                iSurgeon.surgeon$dispatch("-1261581356", new Object[]{this, str, view, null, Boolean.valueOf(z)});
            } else if (view != null) {
                view.setBackgroundColor(Color.parseColor("#F5F5F5"));
            }
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder
        public final boolean W() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1562761978")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1562761978", new Object[]{this})).booleanValue();
            }
            return false;
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
        /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable com.aliexpress.android.aeaicart.viewmodel.floor.g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "724424846")) {
                iSurgeon.surgeon$dispatch("724424846", new Object[]{this, gVar});
            } else {
                super.onBind(gVar);
                ((RecyclerView.ViewHolder) this).itemView.setBackgroundColor(-1);
            }
        }

        @Override // com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
        public final void onVisibleChanged(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-40436688")) {
                iSurgeon.surgeon$dispatch("-40436688", new Object[]{this, Boolean.valueOf(z)});
            }
        }
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SearchRecommendQueryPolicy.Decision.values().length];
            iArr[SearchRecommendQueryPolicy.Decision.SKIP_EMPTY_QUERY.ordinal()] = 1;
            iArr[SearchRecommendQueryPolicy.Decision.CREATE.ordinal()] = 2;
            iArr[SearchRecommendQueryPolicy.Decision.REFRESH.ordinal()] = 3;
            iArr[SearchRecommendQueryPolicy.Decision.SKIP_SAME_QUERY.ordinal()] = 4;
            a = iArr;
        }
    }

    @Override // nz.c
    public final void b(int i, @NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1557593153")) {
            iSurgeon.surgeon$dispatch("1557593153", new Object[]{this, Integer.valueOf(i), str, Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(str, "errorMessage");
        s(n.a.b(i).a());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1386498330")) {
            iSurgeon2.surgeon$dispatch("1386498330", new Object[]{this});
            return;
        }
        lu.a aVar = this.d;
        if (aVar != null) {
            aVar.a("remove_search_recommend_floor", null);
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "684433482")) {
            return (CartBaseComponent.CartBaseViewHolder) iSurgeon.surgeon$dispatch("684433482", new Object[]{this, viewGroup});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        return t(viewGroup);
    }

    @Override // nz.c
    public final void f(int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1968154477")) {
            iSurgeon.surgeon$dispatch("1968154477", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
        }
    }

    @Override // nz.c
    public final boolean k(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1574948944")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1574948944", new Object[]{this, str, Integer.valueOf(i)})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, "productId");
        return false;
    }

    @Override // nz.c
    public final void o(@NotNull nz.d dVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594373347")) {
            iSurgeon.surgeon$dispatch("-1594373347", new Object[]{this, dVar, Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "state");
        n.a aVarA = n.a.a(dVar.b(), dVar.d(), dVar.f());
        s(aVarA.a());
        if (aVarA.a()) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1386498330")) {
            iSurgeon2.surgeon$dispatch("1386498330", new Object[]{this});
            return;
        }
        lu.a aVar = this.d;
        if (aVar != null) {
            aVar.a("remove_search_recommend_floor", null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:102:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:106:0x0204  */
    /* JADX WARN: Code duplicated, block: B:132:0x01bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0151 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:57:0x0120  */
    /* JADX WARN: Code duplicated, block: B:61:0x0126  */
    /* JADX WARN: Code duplicated, block: B:64:0x0157  */
    /* JADX WARN: Code duplicated, block: B:71:0x017d  */
    /* JADX WARN: Code duplicated, block: B:74:0x018d  */
    /* JADX WARN: Code duplicated, block: B:75:0x018f  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:93:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:99:0x01eb  */
    @Override // com.aliexpress.anc.adapter.multitype.h, com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder preInitHolder(ViewGroup viewGroup, Object obj) {
        Object next;
        AEBasicFragment aEBasicFragment;
        AEBasicFragment aEBasicFragment2;
        Object obj2;
        ISearchListModuleService iSearchListModuleService;
        LinkedHashMap linkedHashMap;
        Set setA;
        String strC;
        String strC1;
        String str;
        String str2;
        Object obj3;
        nz.a aVar;
        Object obj4;
        View view;
        ViewParent parent;
        ViewGroup viewGroup2;
        String strC2;
        SearchRecommendVH searchRecommendVH;
        String key;
        com.aliexpress.android.aeaicart.viewmodel.floor.g gVar = (com.aliexpress.android.aeaicart.viewmodel.floor.g) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1473239936")) {
            return (CartBaseComponent.CartBaseViewHolder) iSurgeon.surgeon$dispatch("-1473239936", new Object[]{this, viewGroup, gVar});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        kotlin.jvm.internal.i.f(gVar, AHEWrapperView.DATA);
        String strC3 = gVar.c1();
        SearchRecommendQueryPolicy searchRecommendQueryPolicy = SearchRecommendQueryPolicy.a;
        int i = a.a[searchRecommendQueryPolicy.a(this.b, strC3).ordinal()];
        if (i == 1) {
            SearchRecommendVH searchRecommendVH2 = this.a;
            return searchRecommendVH2 != null ? searchRecommendVH2 : t(viewGroup);
        }
        if (i != 2) {
            if (i == 3) {
                String strB = searchRecommendQueryPolicy.b(strC3);
                nz.a aVar2 = this.c;
                if (aVar2 == null) {
                    SearchRecommendVH searchRecommendVH3 = this.a;
                    return searchRecommendVH3 != null ? searchRecommendVH3 : t(viewGroup);
                }
                try {
                    Result.constructor-impl(Boolean.valueOf(nz.a.C0171a.a(aVar2, searchRecommendQueryPolicy.c(strB), 2)));
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
                this.b = strB;
            }
        } else if (this.a == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-337550193")) {
                searchRecommendVH = (SearchRecommendVH) iSurgeon2.surgeon$dispatch("-337550193", new Object[]{this, viewGroup, gVar});
            } else {
                FragmentActivity context = viewGroup.getContext();
                kotlin.jvm.internal.i.e(context, "parent.context");
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1360643353")) {
                    aEBasicFragment = (AEBasicFragment) iSurgeon3.surgeon$dispatch("-1360643353", new Object[]{this, context});
                } else {
                    FragmentActivity fragmentActivity = context instanceof FragmentActivity ? context : null;
                    if (fragmentActivity != null) {
                        List listF = fragmentActivity.getSupportFragmentManager().c.f();
                        kotlin.jvm.internal.i.e(listF, "activity.supportFragmentManager.fragments");
                        Iterator it = listF.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!(((Fragment) next) instanceof CartPageFragment));
                        if (next instanceof AEBasicFragment) {
                            aEBasicFragment = (AEBasicFragment) next;
                        }
                        if (aEBasicFragment2 == null) {
                            searchRecommendVH = null;
                        } else {
                            this.d = gVar.P0();
                            try {
                                obj2 = Result.constructor-impl((ISearchListModuleService) com.alibaba.droid.ripper.c.getServiceInstance(ISearchListModuleService.class));
                            } catch (Throwable th2) {
                                obj2 = Result.constructor-impl(kotlin.g.a(th2));
                            }
                            if (Result.isFailure-impl(obj2)) {
                                obj2 = null;
                            }
                            iSearchListModuleService = (ISearchListModuleService) obj2;
                            if (iSearchListModuleService == null) {
                                searchRecommendVH = null;
                            } else {
                                linkedHashMap = new LinkedHashMap();
                                setA = kotlin.collections.o.A(new String[]{"searchKeywords", "q", "osf", "siteType", "scene", "business"});
                                for (Map.Entry<String, Object> entry : gVar.b1().entrySet()) {
                                    key = entry.getKey();
                                    Object value = entry.getValue();
                                    if (setA.contains(key) && (value instanceof String)) {
                                        linkedHashMap.put(key, value);
                                    }
                                }
                                strC = wu.d.a.c(aEBasicFragment2);
                                if (strC != null) {
                                    linkedHashMap.put("cart_trace_id", strC);
                                }
                                strC1 = gVar.c1();
                                str = InitSecurityBridge.BLANK_STRING;
                                if (strC1 == null) {
                                    str2 = InitSecurityBridge.BLANK_STRING;
                                } else {
                                    str2 = strC1;
                                }
                                try {
                                    obj3 = Result.constructor-impl(iSearchListModuleService.createBridge(aEBasicFragment2, new nz.b(str2, "mycart", "cart", "Cart", linkedHashMap), this));
                                } catch (Throwable th3) {
                                    obj3 = Result.constructor-impl(kotlin.g.a(th3));
                                }
                                if (Result.isFailure-impl(obj3)) {
                                    obj3 = null;
                                }
                                aVar = (nz.a) obj3;
                                if (aVar == null) {
                                    searchRecommendVH = null;
                                } else {
                                    try {
                                        Context context2 = viewGroup.getContext();
                                        kotlin.jvm.internal.i.e(context2, "parent.context");
                                        obj4 = Result.constructor-impl(aVar.c(context2));
                                    } catch (Throwable th4) {
                                        obj4 = Result.constructor-impl(kotlin.g.a(th4));
                                    }
                                    if (Result.isFailure-impl(obj4)) {
                                        obj4 = null;
                                    }
                                    view = (View) obj4;
                                    if (view == null) {
                                        searchRecommendVH = null;
                                    } else {
                                        parent = view.getParent();
                                        if (parent instanceof ViewGroup) {
                                            viewGroup2 = (ViewGroup) parent;
                                        } else {
                                            viewGroup2 = null;
                                        }
                                        if (viewGroup2 != null) {
                                            viewGroup2.removeView(view);
                                        }
                                        SearchRecommendVH searchRecommendVH4 = new SearchRecommendVH(view);
                                        this.a = searchRecommendVH4;
                                        this.c = aVar;
                                        strC2 = gVar.c1();
                                        if (strC2 != null) {
                                            str = strC2;
                                        }
                                        this.b = str;
                                        try {
                                            Result.constructor-impl(Boolean.valueOf(nz.a.C0171a.a(aVar, null, 3)));
                                        } catch (Throwable th5) {
                                            Result.constructor-impl(kotlin.g.a(th5));
                                        }
                                        searchRecommendVH = searchRecommendVH4;
                                    }
                                }
                            }
                        }
                    }
                    aEBasicFragment2 = null;
                    if (aEBasicFragment2 == null) {
                        searchRecommendVH = null;
                    } else {
                        this.d = gVar.P0();
                        obj2 = Result.constructor-impl((ISearchListModuleService) com.alibaba.droid.ripper.c.getServiceInstance(ISearchListModuleService.class));
                        if (Result.isFailure-impl(obj2)) {
                            obj2 = null;
                        }
                        iSearchListModuleService = (ISearchListModuleService) obj2;
                        if (iSearchListModuleService == null) {
                            searchRecommendVH = null;
                        } else {
                            linkedHashMap = new LinkedHashMap();
                            setA = kotlin.collections.o.A(new String[]{"searchKeywords", "q", "osf", "siteType", "scene", "business"});
                            while (r9.hasNext()) {
                                key = entry.getKey();
                                Object value2 = entry.getValue();
                                if (setA.contains(key)) {
                                }
                            }
                            strC = wu.d.a.c(aEBasicFragment2);
                            if (strC != null) {
                                linkedHashMap.put("cart_trace_id", strC);
                            }
                            strC1 = gVar.c1();
                            str = InitSecurityBridge.BLANK_STRING;
                            if (strC1 == null) {
                                str2 = InitSecurityBridge.BLANK_STRING;
                            } else {
                                str2 = strC1;
                            }
                            obj3 = Result.constructor-impl(iSearchListModuleService.createBridge(aEBasicFragment2, new nz.b(str2, "mycart", "cart", "Cart", linkedHashMap), this));
                            if (Result.isFailure-impl(obj3)) {
                                obj3 = null;
                            }
                            aVar = (nz.a) obj3;
                            if (aVar == null) {
                                searchRecommendVH = null;
                            } else {
                                Context context3 = viewGroup.getContext();
                                kotlin.jvm.internal.i.e(context3, "parent.context");
                                obj4 = Result.constructor-impl(aVar.c(context3));
                                if (Result.isFailure-impl(obj4)) {
                                    obj4 = null;
                                }
                                view = (View) obj4;
                                if (view == null) {
                                    searchRecommendVH = null;
                                } else {
                                    parent = view.getParent();
                                    if (parent instanceof ViewGroup) {
                                        viewGroup2 = (ViewGroup) parent;
                                    } else {
                                        viewGroup2 = null;
                                    }
                                    if (viewGroup2 != null) {
                                        viewGroup2.removeView(view);
                                    }
                                    SearchRecommendVH searchRecommendVH5 = new SearchRecommendVH(view);
                                    this.a = searchRecommendVH5;
                                    this.c = aVar;
                                    strC2 = gVar.c1();
                                    if (strC2 != null) {
                                        str = strC2;
                                    }
                                    this.b = str;
                                    Result.constructor-impl(Boolean.valueOf(nz.a.C0171a.a(aVar, null, 3)));
                                    searchRecommendVH = searchRecommendVH5;
                                }
                            }
                        }
                    }
                }
                aEBasicFragment2 = aEBasicFragment;
                if (aEBasicFragment2 == null) {
                    searchRecommendVH = null;
                } else {
                    this.d = gVar.P0();
                    obj2 = Result.constructor-impl((ISearchListModuleService) com.alibaba.droid.ripper.c.getServiceInstance(ISearchListModuleService.class));
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    iSearchListModuleService = (ISearchListModuleService) obj2;
                    if (iSearchListModuleService == null) {
                        searchRecommendVH = null;
                    } else {
                        linkedHashMap = new LinkedHashMap();
                        setA = kotlin.collections.o.A(new String[]{"searchKeywords", "q", "osf", "siteType", "scene", "business"});
                        while (r9.hasNext()) {
                            key = entry.getKey();
                            Object value3 = entry.getValue();
                            if (setA.contains(key)) {
                            }
                        }
                        strC = wu.d.a.c(aEBasicFragment2);
                        if (strC != null) {
                            linkedHashMap.put("cart_trace_id", strC);
                        }
                        strC1 = gVar.c1();
                        str = InitSecurityBridge.BLANK_STRING;
                        if (strC1 == null) {
                            str2 = InitSecurityBridge.BLANK_STRING;
                        } else {
                            str2 = strC1;
                        }
                        obj3 = Result.constructor-impl(iSearchListModuleService.createBridge(aEBasicFragment2, new nz.b(str2, "mycart", "cart", "Cart", linkedHashMap), this));
                        if (Result.isFailure-impl(obj3)) {
                            obj3 = null;
                        }
                        aVar = (nz.a) obj3;
                        if (aVar == null) {
                            searchRecommendVH = null;
                        } else {
                            Context context4 = viewGroup.getContext();
                            kotlin.jvm.internal.i.e(context4, "parent.context");
                            obj4 = Result.constructor-impl(aVar.c(context4));
                            if (Result.isFailure-impl(obj4)) {
                                obj4 = null;
                            }
                            view = (View) obj4;
                            if (view == null) {
                                searchRecommendVH = null;
                            } else {
                                parent = view.getParent();
                                if (parent instanceof ViewGroup) {
                                    viewGroup2 = (ViewGroup) parent;
                                } else {
                                    viewGroup2 = null;
                                }
                                if (viewGroup2 != null) {
                                    viewGroup2.removeView(view);
                                }
                                SearchRecommendVH searchRecommendVH6 = new SearchRecommendVH(view);
                                this.a = searchRecommendVH6;
                                this.c = aVar;
                                strC2 = gVar.c1();
                                if (strC2 != null) {
                                    str = strC2;
                                }
                                this.b = str;
                                Result.constructor-impl(Boolean.valueOf(nz.a.C0171a.a(aVar, null, 3)));
                                searchRecommendVH = searchRecommendVH6;
                            }
                        }
                    }
                }
            }
            if (searchRecommendVH == null) {
                return t(viewGroup);
            }
            this.a = searchRecommendVH;
        }
        SearchRecommendVH searchRecommendVH7 = this.a;
        if (searchRecommendVH7 != null) {
            ((RecyclerView.ViewHolder) searchRecommendVH7).itemView.setBackgroundColor(-1);
            searchRecommendVH7.onBind(gVar);
        }
        return this.a;
    }

    public final void s(boolean z) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2023888753")) {
            iSurgeon.surgeon$dispatch("2023888753", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        try {
            SearchRecommendVH searchRecommendVH = this.a;
            View view = searchRecommendVH != null ? ((RecyclerView.ViewHolder) searchRecommendVH).itemView : null;
            if (view != null) {
                if (!z) {
                    i = 8;
                }
                view.setVisibility(i);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final SearchRecommendVH t(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "717269605")) {
            return (SearchRecommendVH) iSurgeon.surgeon$dispatch("717269605", new Object[]{this, viewGroup});
        }
        SearchRecommendVH searchRecommendVH = this.a;
        if (searchRecommendVH != null) {
            return searchRecommendVH;
        }
        View view = new View(viewGroup.getContext());
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, 1));
        return new SearchRecommendVH(view);
    }
}
