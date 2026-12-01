package com.aliexpress.anc.core.container.render;

import android.content.Context;
import android.graphics.Outline;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.r0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.adapter.multitype.h;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.render.AHEAdapterDelegate;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import d5.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import kotlin.l;
import mt.c;
import mt.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class AHEAdapterDelegate extends h<IAncItemModel, AHEHolder> implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public x0 b;

    @Nullable
    public a g;

    @JvmField
    public boolean h;

    @NotNull
    public final mt.a i;

    @NotNull
    public final LinkedHashMap j;
    public int a = SecExceptionCode.SEC_ERROR_SIMULATORDETECT;

    @NotNull
    public final LinkedHashMap c = new LinkedHashMap();

    @NotNull
    public final LinkedHashMap d = new LinkedHashMap();

    @NotNull
    public final LinkedHashMap e = new LinkedHashMap();

    @NotNull
    public final LinkedHashMap f = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/anc/core/container/render/AHEAdapterDelegate$AHEHolder;", "Lcom/aliexpress/anc/adapter/base/AbstractANCViewHolder;", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class AHEHolder extends AbstractANCViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final /* synthetic */ int j = 0;

        @NotNull
        public final FrameLayout a;

        @NotNull
        public final c b;

        @Nullable
        public b c;
        public boolean d;

        @Nullable
        public AHERootView e;

        @Nullable
        public View f;

        @Nullable
        public IAncItemModel g;

        @Nullable
        public Integer h;
        public boolean i;

        public static final class a extends ViewOutlineProvider {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.view.ViewOutlineProvider
            public final void getOutline(@NotNull View view, @NotNull Outline outline) {
                Outline outline2;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1959760215")) {
                    iSurgeon.surgeon$dispatch("1959760215", new Object[]{this, view, outline});
                    return;
                }
                i.f(view, "view");
                i.f(outline, "outline");
                try {
                    outline2 = outline;
                    try {
                        outline2.setRoundRect(0, 0, view.getWidth(), view.getHeight(), CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                    } catch (IllegalArgumentException unused) {
                        outline2.setEmpty();
                    }
                } catch (IllegalArgumentException unused2) {
                    outline2 = outline;
                }
            }
        }

        public static final class b extends AHERootView.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ AHERootView b;

            public b(AHERootView aHERootView) {
                this.b = aHERootView;
            }

            public final void b() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-238752906")) {
                    iSurgeon.surgeon$dispatch("-238752906", new Object[]{this});
                } else {
                    AHEHolder.o0(AHEHolder.this, this.b, null, null, Boolean.TRUE, 6);
                }
            }

            public final void d() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1577139481")) {
                    iSurgeon.surgeon$dispatch("1577139481", new Object[]{this});
                } else {
                    AHEHolder.o0(AHEHolder.this, this.b, null, null, Boolean.FALSE, 6);
                }
            }

            public final void h(@NotNull View view, int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "428463476")) {
                    iSurgeon.surgeon$dispatch("428463476", new Object[]{this, view, Integer.valueOf(i)});
                    return;
                }
                i.f(view, "changedView");
                AHEHolder.o0(AHEHolder.this, this.b, Integer.valueOf(i), null, null, 12);
            }

            public final void i(int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-274999088")) {
                    iSurgeon.surgeon$dispatch("-274999088", new Object[]{this, Integer.valueOf(i)});
                } else {
                    AHEHolder.o0(AHEHolder.this, this.b, null, Integer.valueOf(i), null, 10);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public AHEHolder(@NotNull FrameLayout frameLayout, @NotNull c cVar) {
            super(frameLayout);
            i.f(frameLayout, "rootView");
            i.f(cVar, "engineDelegate");
            this.a = frameLayout;
            this.b = cVar;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        public static void o0(AHEHolder aHEHolder, AHERootView aHERootView, Integer num, Integer num2, Boolean bool, int i) {
            boolean z;
            boolean zBooleanValue;
            if ((i & 2) != 0) {
                num = null;
            }
            if ((i & 4) != 0) {
                num2 = null;
            }
            if ((i & 8) != 0) {
                bool = null;
            }
            aHEHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1040759478")) {
                iSurgeon.surgeon$dispatch("-1040759478", new Object[]{aHEHolder, aHERootView, num, num2, bool});
                return;
            }
            FrameLayout frameLayout = aHEHolder.a;
            if ((num == null ? frameLayout.getVisibility() : num.intValue()) == 0) {
                if ((num2 == null ? frameLayout.getWindowVisibility() : num2.intValue()) == 0) {
                    if (bool == null) {
                        WeakHashMap weakHashMap = ViewCompat.a;
                        zBooleanValue = ViewCompat.g.b(frameLayout);
                    } else {
                        zBooleanValue = bool.booleanValue();
                    }
                    z = zBooleanValue;
                }
            }
            aHEHolder.n0(aHERootView, z);
        }

        public abstract void S(@NotNull AHERootView aHERootView, @Nullable IAncItemModel iAncItemModel, int i, @Nullable List<? extends Object> list);

        public final AHERootView T(View view) {
            ViewGroup viewGroup;
            int childCount;
            int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1144466425")) {
                return (AHERootView) iSurgeon.surgeon$dispatch("1144466425", new Object[]{this, view});
            }
            if (view instanceof AHERootView) {
                return (AHERootView) view;
            }
            if (!(view instanceof ViewGroup) || (childCount = (viewGroup = (ViewGroup) view).getChildCount()) <= 0) {
                return null;
            }
            while (true) {
                int i2 = i + 1;
                View childAt = viewGroup.getChildAt(i);
                i.e(childAt, "view.getChildAt(i)");
                AHERootView aHERootViewT = T(childAt);
                if (aHERootViewT != null) {
                    return aHERootViewT;
                }
                if (i2 >= childCount) {
                    return null;
                }
                i = i2;
            }
        }

        @Nullable
        public final AHERootView U() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1962051364") ? (AHERootView) iSurgeon.surgeon$dispatch("-1962051364", new Object[]{this}) : this.e;
        }

        public final boolean V() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1117170335") ? ((Boolean) iSurgeon.surgeon$dispatch("1117170335", new Object[]{this})).booleanValue() : this.d;
        }

        @Nullable
        public final Integer W() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-592320741") ? (Integer) iSurgeon.surgeon$dispatch("-592320741", new Object[]{this}) : this.h;
        }

        @Nullable
        public final IAncItemModel X() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "998524264") ? (IAncItemModel) iSurgeon.surgeon$dispatch("998524264", new Object[]{this}) : this.g;
        }

        @NotNull
        public final String Y(@NotNull AHETemplateItem aHETemplateItem) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "112778521")) {
                return (String) iSurgeon.surgeon$dispatch("112778521", new Object[]{this, aHETemplateItem});
            }
            i.f(aHETemplateItem, "<this>");
            return "ahe:" + ((Object) aHETemplateItem.name) + ':' + aHETemplateItem.version;
        }

        @NotNull
        public final c Z() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1800956944") ? (c) iSurgeon.surgeon$dispatch("-1800956944", new Object[]{this}) : this.b;
        }

        public final boolean a0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "496151155") ? ((Boolean) iSurgeon.surgeon$dispatch("496151155", new Object[]{this})).booleanValue() : this.i;
        }

        @NotNull
        public final FrameLayout b0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "775094225") ? (FrameLayout) iSurgeon.surgeon$dispatch("775094225", new Object[]{this}) : this.a;
        }

        @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder
        public void bind(@Nullable dt.a aVar, int i, @Nullable List<? extends Object> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "441089262")) {
                iSurgeon.surgeon$dispatch("441089262", new Object[]{this, aVar, Integer.valueOf(i), list});
                return;
            }
            this.g = aVar instanceof IAncItemModel ? (IAncItemModel) aVar : null;
            this.h = Integer.valueOf(i);
            d dVarC0 = c0();
            IAncItemModel iAncItemModel = this.g;
            dVarC0.j((iAncItemModel == null || !iAncItemModel.isSnapShot() || this.i) ? false : true);
            if (c0().isSnapShot()) {
                IAncItemModel iAncItemModel2 = this.g;
                JSONObject jSONObjectA = gt.a.a(iAncItemModel2 != null ? iAncItemModel2.getData() : null);
                if (jSONObjectA == null) {
                    return;
                }
                c0().i((ViewGroup) ((RecyclerView.ViewHolder) this).itemView, jSONObjectA);
                return;
            }
            AHERootView aHERootView = this.e;
            if (aHERootView != null) {
                S(aHERootView, this.g, i, list);
                View view = this.f;
                if (view == null) {
                    return;
                }
                b0().removeView(view);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1504425174")) {
                    iSurgeon2.surgeon$dispatch("1504425174", new Object[]{this, null});
                    return;
                } else {
                    this.f = null;
                    return;
                }
            }
            b bVar = this.c;
            if (bVar == null) {
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if ((InstrumentAPI.support(iSurgeon3, "-842438838") ? (View) iSurgeon3.surgeon$dispatch("-842438838", new Object[]{this}) : this.f) == null) {
                b0();
                View viewA = bVar.a();
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1504425174")) {
                    iSurgeon4.surgeon$dispatch("1504425174", new Object[]{this, viewA});
                } else {
                    this.f = viewA;
                }
                FrameLayout frameLayoutB0 = b0();
                ISurgeon iSurgeon5 = $surgeonFlag;
                frameLayoutB0.addView(viewA, InstrumentAPI.support(iSurgeon5, "999460029") ? (FrameLayout.LayoutParams) iSurgeon5.surgeon$dispatch("999460029", new Object[]{this}) : new FrameLayout.LayoutParams(-1, -2));
            }
            X();
            bVar.b();
        }

        @NotNull
        public abstract d c0();

        @Nullable
        public r0 d0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1424609648")) {
                return (r0) iSurgeon.surgeon$dispatch("-1424609648", new Object[]{this});
            }
            return null;
        }

        public final boolean e0(@NotNull AHETemplateItem aHETemplateItem) {
            AHETemplateItem aHETemplateItem2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-151243466")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-151243466", new Object[]{this, aHETemplateItem})).booleanValue();
            }
            AHERootView aHERootView = this.e;
            long j2 = -1;
            if (aHERootView != null && (aHETemplateItem2 = aHERootView.getAHETemplateItem()) != null) {
                j2 = aHETemplateItem2.version;
            }
            return j2 < aHETemplateItem.version;
        }

        public void f0(@Nullable AHERootView aHERootView, @Nullable AHERootView aHERootView2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-614685745")) {
                iSurgeon.surgeon$dispatch("-614685745", new Object[]{this, aHERootView, aHERootView2});
            }
        }

        public final void g0(@NotNull AHERootView aHERootView, @Nullable JSONObject jSONObject, @Nullable UltronAHEAdapterDelegate.Holder holder) {
            f0 f0VarR;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-866458765")) {
                iSurgeon.surgeon$dispatch("-866458765", new Object[]{this, aHERootView, jSONObject, holder});
                return;
            }
            i.f(aHERootView, "aheRootView");
            x0 x0VarM = this.b.m();
            if (x0VarM == null || (f0VarR = x0VarM.r(((RecyclerView.ViewHolder) this).itemView.getContext(), jSONObject, aHERootView, o6.d.f(), o6.d.e(), holder)) == null || !f0VarR.c()) {
                return;
            }
            i.l(f0VarR.a(), "Render error: ");
        }

        public final void h0(@Nullable AHERootView aHERootView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-830078850")) {
                iSurgeon.surgeon$dispatch("-830078850", new Object[]{this, aHERootView});
            } else {
                this.e = aHERootView;
            }
        }

        public final void j0(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1183340197")) {
                iSurgeon.surgeon$dispatch("1183340197", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.d = z;
            }
        }

        public final void k0(@Nullable Integer num) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2905993")) {
                iSurgeon.surgeon$dispatch("-2905993", new Object[]{this, num});
            } else {
                this.h = num;
            }
        }

        public final void l0(@Nullable b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "129936963")) {
                iSurgeon.surgeon$dispatch("129936963", new Object[]{this, bVar});
            } else {
                this.c = bVar;
            }
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0054  */
        /* JADX WARN: Code duplicated, block: B:48:0x0131  */
        /* JADX WARN: Code duplicated, block: B:51:0x0138  */
        /* JADX WARN: Code duplicated, block: B:59:0x0159  */
        /* JADX WARN: Code duplicated, block: B:62:0x0167  */
        /* JADX WARN: Code duplicated, block: B:63:0x017c  */
        /* JADX WARN: Code duplicated, block: B:65:0x018a  */
        /* JADX WARN: Code duplicated, block: B:66:0x0195  */
        /* JADX WARN: Code duplicated, block: B:71:0x01a6  */
        /* JADX WARN: Code duplicated, block: B:75:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:80:0x013e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
        public final void m0(@NotNull AHETemplateItem aHETemplateItem, boolean z, @Nullable et.b bVar) {
            Object obj;
            View viewT;
            Object obj2;
            AHERootView aHERootView;
            AHERootView aHERootViewU;
            ISurgeon iSurgeon;
            FrameLayout.LayoutParams layoutParams;
            AHEngine aHEngineH;
            Integer numW;
            AHEngine aHEngineH2;
            Object objF;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-546307518")) {
                iSurgeon2.surgeon$dispatch("-546307518", new Object[]{this, aHETemplateItem, Boolean.valueOf(z), bVar});
                return;
            }
            i.f(aHETemplateItem, AHEWrapperView.TEMPLATE);
            c cVar = this.b;
            if (cVar.m() == null) {
                return;
            }
            this.i = true;
            c0().j(false);
            x0 x0VarM = cVar.m();
            if (x0VarM == null) {
                return;
            }
            if (bVar == null) {
                objF = null;
            } else {
                try {
                    View viewC = bVar.c(Y(aHETemplateItem));
                    if (viewC == null || (viewT = T(viewC)) == null) {
                        objF = null;
                    } else {
                        if (viewT.getParent() != null) {
                            ViewParent parent = viewT.getParent();
                            if (parent == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                            }
                            ((ViewGroup) parent).removeView(viewT);
                        }
                        l lVar = l.a;
                        objF = viewT;
                    }
                } catch (Throwable th) {
                    th = th;
                    obj = null;
                    Result.constructor-impl(g.a(th));
                    obj2 = obj;
                    aHERootView = (AHERootView) obj2;
                    if (aHERootView == null) {
                        return;
                    }
                    aHERootViewU = U();
                    if (aHERootViewU != null) {
                        if (Build.VERSION.SDK_INT <= 28) {
                            try {
                                aHERootViewU.setOutlineProvider(new a());
                                aHERootViewU.setClipToOutline(false);
                            } catch (Exception unused) {
                            }
                        }
                        b0().removeView(aHERootViewU);
                        aHEngineH2 = x0VarM.h();
                        if (aHEngineH2 != null) {
                            aHEngineH2.R(aHERootViewU, (AHERootView.a) null);
                        }
                    }
                    if (b0().getHeight() > 0) {
                        b0().addView((View) aHERootView, 0, new ViewGroup.LayoutParams(-1, b0().getHeight()));
                    } else {
                        FrameLayout frameLayoutB0 = b0();
                        iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "999460029")) {
                            layoutParams = (FrameLayout.LayoutParams) iSurgeon.surgeon$dispatch("999460029", new Object[]{this});
                        } else {
                            layoutParams = new FrameLayout.LayoutParams(-1, -2);
                        }
                        frameLayoutB0.addView((View) aHERootView, 0, (ViewGroup.LayoutParams) layoutParams);
                    }
                    aHEngineH = x0VarM.h();
                    if (aHEngineH != null) {
                        aHEngineH.R(aHERootView, new b(aHERootView));
                    }
                    h0(aHERootView);
                    numW = W();
                    if (numW != null) {
                        bind(X(), numW.intValue(), null);
                    }
                    f0(aHERootViewU, U());
                }
            }
            if (z && objF == null) {
                try {
                    objF = i4.d.d().f(b0().getContext(), aHETemplateItem, x0VarM.b());
                    if (wt.h.a.c()) {
                        StringBuilder sb = new StringBuilder("AHEAdapterDelegate: ");
                        sb.append("AncAheDelegate: " + ((Object) x0VarM.b()) + "_preCreate template " + ((Object) aHETemplateItem.name) + " --> " + objF);
                        System.out.println((Object) sb.toString());
                    }
                    if (objF != null) {
                        ke.i.u("AncPreRender", i0.k(new Pair[]{new Pair("type", "success"), new Pair("bizType", x0VarM.b()), new Pair("templateName", aHETemplateItem.name)}));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = objF;
                    Result.constructor-impl(g.a(th));
                    obj2 = obj;
                }
            }
            if (objF == null) {
                objF = x0VarM.d(b0().getContext(), b0(), aHETemplateItem).a;
            }
            Result.constructor-impl(l.a);
            obj2 = objF;
            aHERootView = (AHERootView) obj2;
            if (aHERootView == null) {
                return;
            }
            aHERootViewU = U();
            if (aHERootViewU != null) {
                if (Build.VERSION.SDK_INT <= 28) {
                    aHERootViewU.setOutlineProvider(new a());
                    aHERootViewU.setClipToOutline(false);
                }
                b0().removeView(aHERootViewU);
                aHEngineH2 = x0VarM.h();
                if (aHEngineH2 != null) {
                    aHEngineH2.R(aHERootViewU, (AHERootView.a) null);
                }
            }
            if (b0().getHeight() > 0) {
                b0().addView((View) aHERootView, 0, new ViewGroup.LayoutParams(-1, b0().getHeight()));
            } else {
                FrameLayout frameLayoutB1 = b0();
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "999460029")) {
                    layoutParams = (FrameLayout.LayoutParams) iSurgeon.surgeon$dispatch("999460029", new Object[]{this});
                } else {
                    layoutParams = new FrameLayout.LayoutParams(-1, -2);
                }
                frameLayoutB1.addView((View) aHERootView, 0, (ViewGroup.LayoutParams) layoutParams);
            }
            aHEngineH = x0VarM.h();
            if (aHEngineH != null) {
                aHEngineH.R(aHERootView, new b(aHERootView));
            }
            h0(aHERootView);
            numW = W();
            if (numW != null) {
                bind(X(), numW.intValue(), null);
            }
            f0(aHERootViewU, U());
        }

        public void n0(@NotNull AHERootView aHERootView, boolean z) {
            AHEngine aHEngineH;
            AHEngine aHEngineH2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "735825521")) {
                iSurgeon.surgeon$dispatch("735825521", new Object[]{this, aHERootView, Boolean.valueOf(z)});
                return;
            }
            if (z != this.d) {
                c cVar = this.b;
                if (z) {
                    x0 x0VarM = cVar.m();
                    if (x0VarM != null && (aHEngineH2 = x0VarM.h()) != null) {
                        aHEngineH2.F(aHERootView);
                    }
                } else {
                    x0 x0VarM2 = cVar.m();
                    if (x0VarM2 != null && (aHEngineH = x0VarM2.h()) != null) {
                        aHEngineH.H(aHERootView);
                    }
                }
                this.d = z;
            }
        }

        @Override // com.aliexpress.anc.adapter.base.AbstractVH
        public final void viewWillAppear() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1464174695")) {
                iSurgeon.surgeon$dispatch("-1464174695", new Object[]{this});
            } else if (c0().isSnapShot()) {
                c0().l();
            } else {
                onViewWillAppear();
            }
        }

        @Override // com.aliexpress.anc.adapter.base.AbstractVH
        public final void viewWillDisappear() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1012818823")) {
                iSurgeon.surgeon$dispatch("-1012818823", new Object[]{this});
            } else if (c0().isSnapShot()) {
                c0().k();
            } else {
                onViewWillDisappear();
            }
        }

        @Override // com.aliexpress.anc.adapter.base.AbstractVH
        public final void visibleChanged(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1936328881")) {
                iSurgeon.surgeon$dispatch("1936328881", new Object[]{this, Boolean.valueOf(z)});
            } else if (c0().isSnapShot()) {
                c0().h(z);
            } else {
                onVisibleChanged(z);
            }
        }
    }

    public interface a extends d5.g {
        void a(@NotNull ArrayList arrayList);

        void b(@Nullable AHETemplateItem aHETemplateItem);
    }

    public interface b {
        @NotNull
        View a();

        void b();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [d5.g, mt.a] */
    public AHEAdapterDelegate(@Nullable x0 x0Var) {
        ?? r0 = new d5.g() { // from class: mt.a
            public final void onNotificationListener(d5.c cVar) {
                AHEAdapterDelegate.s(this.a, cVar);
            }
        };
        this.i = r0;
        this.b = x0Var;
        if (x0Var != null) {
            x0Var.o((d5.g) r0);
            l lVar = l.a;
        }
        this.j = new LinkedHashMap();
    }

    public static void s(AHEAdapterDelegate aHEAdapterDelegate, d5.c cVar) {
        AHETemplateItem aHETemplateItem;
        AHETemplateItem aHETemplateItem2;
        AHEHolder aHEHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1835007429")) {
            iSurgeon.surgeon$dispatch("-1835007429", new Object[]{aHEAdapterDelegate, cVar});
            return;
        }
        i.f(aHEAdapterDelegate, "this$0");
        a aVar = aHEAdapterDelegate.g;
        if (aVar != null) {
            aVar.onNotificationListener(cVar);
        }
        ArrayList arrayList = cVar.a;
        LinkedHashMap linkedHashMap = aHEAdapterDelegate.f;
        LinkedHashMap linkedHashMap2 = aHEAdapterDelegate.c;
        if (arrayList != null) {
            for (AHETemplateItem aHETemplateItem3 : y.E(arrayList)) {
                x0 x0Var = aHEAdapterDelegate.b;
                AHETemplateItem aHETemplateItemF = x0Var == null ? null : x0Var.f(aHETemplateItem3);
                if (aHETemplateItemF != null && ((aHETemplateItem2 = (AHETemplateItem) linkedHashMap2.get(aHETemplateItem3.name)) == null || aHETemplateItem2.version <= aHETemplateItemF.version)) {
                    String str = aHETemplateItem3.name;
                    i.e(str, "it.name");
                    linkedHashMap2.put(str, aHETemplateItemF);
                    List<WeakReference> list = (List) linkedHashMap.get(aHETemplateItem3.name);
                    if (list != null) {
                        for (WeakReference weakReference : list) {
                            AHEHolder aHEHolder2 = (AHEHolder) weakReference.get();
                            if (aHEHolder2 != null && aHEHolder2.e0(aHETemplateItemF) && (aHEHolder = (AHEHolder) weakReference.get()) != null) {
                                aHEHolder.m0(aHETemplateItemF, aHEAdapterDelegate.h, null);
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList2 = cVar.c;
        if (arrayList2 == null) {
            return;
        }
        for (f fVar : y.E(arrayList2)) {
            if (fVar.c == 1000 && (aHETemplateItem = fVar.a) != null) {
                x0 x0Var2 = aHEAdapterDelegate.b;
                AHETemplateItem aHETemplateItemF2 = x0Var2 == null ? null : x0Var2.f(aHETemplateItem);
                if (aHETemplateItemF2 != null) {
                    String str2 = fVar.a.name;
                    i.e(str2, "request.item.name");
                    linkedHashMap2.put(str2, aHETemplateItemF2);
                    List list2 = (List) linkedHashMap.get(fVar.a.name);
                    if (list2 != null) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            AHEHolder aHEHolder3 = (AHEHolder) ((WeakReference) it.next()).get();
                            if (aHEHolder3 != null) {
                                boolean z = aHEAdapterDelegate.h;
                                int i = AHEHolder.j;
                                aHEHolder3.m0(aHETemplateItemF2, z, null);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final int getSubViewType(Object obj) {
        IAncItemModel iAncItemModel = (IAncItemModel) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1013758128")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1013758128", new Object[]{this, iAncItemModel})).intValue();
        }
        i.f(iAncItemModel, "item");
        if (i.a(iAncItemModel.getFloorType(), IGlobalHouyiService.Constant.TYPE_AHE) || v(iAncItemModel)) {
            String strY = y(iAncItemModel);
            LinkedHashMap linkedHashMap = this.e;
            if (!linkedHashMap.containsKey(strY)) {
                int i = this.a + 1;
                this.a = i;
                linkedHashMap.put(strY, Integer.valueOf(i));
                this.d.put(Integer.valueOf(this.a), strY);
                return this.a;
            }
            Integer num = (Integer) linkedHashMap.get(strY);
            if (num != null) {
                return num.intValue();
            }
        }
        return 0;
    }

    @Override // mt.c
    @Nullable
    public final x0 m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "349622548") ? (x0) iSurgeon.surgeon$dispatch("349622548", new Object[]{this}) : this.b;
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i) {
        AHEHolder aHEHolder = (AHEHolder) viewHolder;
        IAncItemModel iAncItemModel = (IAncItemModel) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-954856764")) {
            iSurgeon.surgeon$dispatch("-954856764", new Object[]{this, aHEHolder, iAncItemModel, Integer.valueOf(i)});
            return;
        }
        i.f(aHEHolder, "holder");
        i.f(iAncItemModel, "item");
        aHEHolder.bind(iAncItemModel, i, new ArrayList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    @Override // com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1756709123")) {
            return (AHEHolder) iSurgeon.surgeon$dispatch("-1756709123", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        String str = (String) this.d.get(Integer.valueOf(i));
        AHEHolder aHEHolder = null;
        Object obj = null;
        if (str != null) {
            AHEHolder aHEHolderW = w(new FrameLayout(t(str) ? com.aidc.immortal.a.a : viewGroup.getContext()));
            aHEHolderW.l0((b) this.j.get(str));
            AHETemplateItem aHETemplateItem = (AHETemplateItem) this.c.get(str);
            if (aHETemplateItem != null) {
                aHEHolderW.m0(aHETemplateItem, this.h, getAncViewPool());
            }
            LinkedHashMap linkedHashMap = this.f;
            Object obj2 = linkedHashMap.get(str);
            Object obj3 = obj2;
            if (obj2 == null) {
                ArrayList arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
                obj3 = arrayList;
            }
            List list = (List) obj3;
            for (Object obj4 : list) {
                if (i.a(((WeakReference) obj4).get(), aHEHolderW)) {
                    obj = obj4;
                    break;
                }
            }
            if (obj == null) {
                list.add(new WeakReference(aHEHolderW));
            }
            aHEHolder = aHEHolderW;
        }
        if (aHEHolder != null) {
            return aHEHolder;
        }
        throw new RuntimeException(androidx.core.os.l.c(i, "ViewType: ", " not recognized, make sure to call prepare with all template list before."));
    }

    public boolean t(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1963801635")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1963801635", new Object[]{this, str})).booleanValue();
        }
        return false;
    }

    public final void u(@NotNull x0 x0Var) {
        x0 x0Var2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "285960856")) {
            iSurgeon.surgeon$dispatch("285960856", new Object[]{this, x0Var});
            return;
        }
        i.f(x0Var, "aheEngine");
        boolean zEquals = x0Var.equals(this.b);
        mt.a aVar = this.i;
        if (!zEquals && (x0Var2 = this.b) != null) {
            x0Var2.w(aVar);
        }
        this.b = x0Var;
        x0Var.o(aVar);
    }

    public boolean v(@NotNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-117513622")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-117513622", new Object[]{this, iAncItemModel})).booleanValue();
        }
        i.f(iAncItemModel, "item");
        return false;
    }

    @NotNull
    public abstract AHEHolder w(@NotNull FrameLayout frameLayout);

    public final void x(@NotNull List<? extends AHETemplateItem> list) {
        LinkedHashMap linkedHashMap;
        AHEHolder aHEHolder;
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1039873175")) {
            iSurgeon.surgeon$dispatch("-1039873175", new Object[]{this, list});
            return;
        }
        i.f(list, "templateList");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedHashMap = this.c;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            AHETemplateItem aHETemplateItem = (AHETemplateItem) next;
            AHETemplateItem aHETemplateItem2 = (AHETemplateItem) linkedHashMap.get(aHETemplateItem.name);
            if (aHETemplateItem2 == null || aHETemplateItem2.version != aHETemplateItem.version) {
                x0 x0Var = this.b;
                AHETemplateItem aHETemplateItemF = x0Var != null ? x0Var.f(aHETemplateItem) : null;
                if (aHETemplateItemF == null && (aVar = this.g) != null) {
                    aVar.b(aHETemplateItem);
                }
                if (aHETemplateItemF != null) {
                    if (aHETemplateItem2 == null || aHETemplateItem2.version < aHETemplateItemF.version) {
                        String str = aHETemplateItemF.name;
                        i.e(str, "fetched.name");
                        linkedHashMap.put(str, aHETemplateItemF);
                    }
                    if (aHETemplateItem.version != aHETemplateItemF.version) {
                    }
                }
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            a aVar2 = this.g;
            if (aVar2 != null) {
                aVar2.a(arrayList);
            }
            x0 x0Var2 = this.b;
            if (x0Var2 != null) {
                x0Var2.e(arrayList);
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            List<WeakReference> list2 = (List) this.f.get(entry.getKey());
            if (list2 != null) {
                for (WeakReference weakReference : list2) {
                    AHEHolder aHEHolder2 = (AHEHolder) weakReference.get();
                    if ((aHEHolder2 != null && aHEHolder2.c0().isSnapShot()) || ((aHEHolder = (AHEHolder) weakReference.get()) != null && !aHEHolder.a0())) {
                        AHEHolder aHEHolder3 = (AHEHolder) weakReference.get();
                        if (aHEHolder3 != null) {
                            AHETemplateItem aHETemplateItem3 = (AHETemplateItem) entry.getValue();
                            int i = AHEHolder.j;
                            aHEHolder3.m0(aHETemplateItem3, false, null);
                        }
                    }
                }
            }
        }
    }

    @NotNull
    public String y(@NotNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574609797")) {
            return (String) iSurgeon.surgeon$dispatch("-1574609797", new Object[]{this, iAncItemModel});
        }
        i.f(iAncItemModel, "viewModel");
        return iAncItemModel.getFloorName();
    }

    public final void z(@Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1663289793")) {
            iSurgeon.surgeon$dispatch("-1663289793", new Object[]{this, aVar});
        } else {
            this.g = aVar;
        }
    }
}
