package com.aliexpress.android.aesearch.srp.module.appbar.filter;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.buildin.types.BuildInFilterType;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import kv1.p;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\u00020\u0001:\u0002\u0014\u0015B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/filter/RapidFilterBarView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/aliexpress/android/aesearch/srp/module/appbar/filter/g;", "vm", "Lcom/aliexpress/android/aesearch/srp/module/appbar/filter/f;", "callbacks", "Lkotlin/l;", "setData", "(Lcom/aliexpress/android/aesearch/srp/module/appbar/filter/g;Lcom/aliexpress/android/aesearch/srp/module/appbar/filter/f;)V", "getAbsoluteLocationY", "()I", "Companion", "a", "LockableLinearLayoutManager", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RapidFilterBarView extends ConstraintLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RecyclerView m;

    @NotNull
    public final FilterIndicatorView n;

    @NotNull
    public final LockableLinearLayoutManager o;

    @Nullable
    public g p;

    @Nullable
    public RapidFilterAdapter q;

    @Nullable
    public f r;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/filter/RapidFilterBarView$LockableLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class LockableLinearLayoutManager extends LinearLayoutManager {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public boolean a;

        public final boolean canScrollHorizontally() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1832477664") ? ((Boolean) iSurgeon.surgeon$dispatch("1832477664", new Object[]{this})).booleanValue() : true ^ this.a;
        }

        public final void k(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1007700253")) {
                iSurgeon.surgeon$dispatch("-1007700253", new Object[]{this, Boolean.valueOf(z)});
            } else {
                this.a = z;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RapidFilterBarView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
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
    public static final void access$handleDropdownClick(final RapidFilterBarView rapidFilterBarView, int i) {
        d00.a aVar;
        kv1.a<l> aVarA;
        kv1.l<n00.a, l> lVarB;
        Map<String, AHETemplateItem> mapE;
        JSONObject jSONObjectE;
        String string;
        int width;
        rapidFilterBarView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-684015779")) {
            iSurgeon.surgeon$dispatch("-684015779", new Object[]{rapidFilterBarView, Integer.valueOf(i)});
            return;
        }
        g gVar = rapidFilterBarView.p;
        if (gVar == null || (aVar = (d00.a) y.J(i, gVar.X0())) == null || aVar.f()) {
            return;
        }
        rapidFilterBarView.i(i, 0, true);
        if (gVar.a1()) {
            rapidFilterBarView.f();
        }
        boolean zE1 = gVar.e1(i);
        RapidFilterAdapter rapidFilterAdapter = rapidFilterBarView.q;
        if (rapidFilterAdapter != null) {
            rapidFilterAdapter.s(gVar.Z0(), gVar.W0(), gVar.a1());
        }
        LockableLinearLayoutManager lockableLinearLayoutManager = rapidFilterBarView.o;
        if (zE1) {
            RapidFilterAdapter rapidFilterAdapter2 = rapidFilterBarView.q;
            if (rapidFilterAdapter2 != null) {
                int iP = rapidFilterAdapter2.p(i);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1186533392")) {
                    iSurgeon2.surgeon$dispatch("1186533392", new Object[]{rapidFilterBarView, Integer.valueOf(iP)});
                } else {
                    RecyclerView recyclerView = rapidFilterBarView.m;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iP);
                    View view = viewHolderFindViewHolderForAdapterPosition != null ? viewHolderFindViewHolderForAdapterPosition.itemView : null;
                    if (view == null) {
                        lockableLinearLayoutManager.scrollToPosition(iP);
                        lockableLinearLayoutManager.k(true);
                        rapidFilterBarView.j(iP);
                    } else {
                        int i2 = (int) (6 * rapidFilterBarView.getResources().getDisplayMetrics().density);
                        int left = view.getLeft() - recyclerView.getPaddingStart();
                        int paddingEnd = recyclerView.getPaddingEnd() + view.getRight();
                        if (left < i2) {
                            width = -(i2 - left);
                        } else {
                            width = recyclerView.getWidth() - paddingEnd < i2 ? i2 - (recyclerView.getWidth() - paddingEnd) : 0;
                        }
                        recyclerView.scrollBy(width, 0);
                        lockableLinearLayoutManager.k(true);
                        rapidFilterBarView.j(iP);
                    }
                }
            }
            f fVar = rapidFilterBarView.r;
            if (fVar != null && (lVarB = fVar.b()) != null) {
                BuildInFilterType buildInFilterType = BuildInFilterType.DROPDOWN;
                JSONObject jSONObjectY0 = gVar.y0();
                int absoluteLocationY = rapidFilterBarView.getAbsoluteLocationY();
                int height = rapidFilterBarView.getHeight();
                fy.a aVarO0 = gVar.O0();
                if (aVarO0 == null || (mapE = aVarO0.a()) == null) {
                    mapE = i0.e();
                }
                fy.a aVarO1 = gVar.O0();
                lVarB.invoke(new n00.a(buildInFilterType, jSONObjectY0, i, aVar, absoluteLocationY, height, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterBarView$handleDropdownClick$1$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m508invoke();
                        return l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m508invoke() {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-837729226")) {
                            iSurgeon3.surgeon$dispatch("-837729226", new Object[]{this});
                        } else {
                            this.this$0.e();
                        }
                    }
                }, mapE, (aVarO1 == null || (jSONObjectE = aVarO1.e()) == null || (string = jSONObjectE.getString("refineAssetLink")) == null || w.E(string)) ? null : string, 64));
            }
        } else {
            lockableLinearLayoutManager.k(false);
            rapidFilterBarView.n.hide();
            f fVar2 = rapidFilterBarView.r;
            if (fVar2 != null && (aVarA = fVar2.a()) != null) {
                aVarA.invoke();
            }
        }
        RapidFilterAdapter rapidFilterAdapter3 = rapidFilterBarView.q;
        if (rapidFilterAdapter3 != null) {
            rapidFilterAdapter3.notifyDataSetChanged();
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
    public static final void access$handleEntranceClick(final RapidFilterBarView rapidFilterBarView) {
        kv1.a<l> aVarA;
        kv1.l<n00.a, l> lVarB;
        Map<String, AHETemplateItem> mapE;
        JSONObject jSONObjectE;
        String string;
        rapidFilterBarView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "14586379")) {
            iSurgeon.surgeon$dispatch("14586379", new Object[]{rapidFilterBarView});
            return;
        }
        g gVar = rapidFilterBarView.p;
        if (gVar == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-894168274")) {
            iSurgeon2.surgeon$dispatch("-894168274", new Object[]{rapidFilterBarView});
        } else {
            g gVar2 = rapidFilterBarView.p;
            if (gVar2 != null) {
                ke.i.F("Page_ProductList", "Page_ProductList_Refine_button", rapidFilterBarView.d(gVar2.Y0()));
            }
        }
        if (gVar.W0() != -1) {
            rapidFilterBarView.e();
        }
        boolean zD1 = gVar.d1();
        RapidFilterAdapter rapidFilterAdapter = rapidFilterBarView.q;
        if (rapidFilterAdapter != null) {
            rapidFilterAdapter.s(gVar.Z0(), gVar.W0(), gVar.a1());
        }
        LockableLinearLayoutManager lockableLinearLayoutManager = rapidFilterBarView.o;
        if (!zD1) {
            lockableLinearLayoutManager.k(false);
            rapidFilterBarView.n.hide();
            RapidFilterAdapter rapidFilterAdapter2 = rapidFilterBarView.q;
            if (rapidFilterAdapter2 != null) {
                rapidFilterAdapter2.notifyDataSetChanged();
            }
            f fVar = rapidFilterBarView.r;
            if (fVar == null || (aVarA = fVar.a()) == null) {
                return;
            }
            aVarA.invoke();
            return;
        }
        RapidFilterAdapter rapidFilterAdapter3 = rapidFilterBarView.q;
        if (rapidFilterAdapter3 != null) {
            rapidFilterAdapter3.notifyItemChanged(0);
        }
        lockableLinearLayoutManager.k(true);
        rapidFilterBarView.j(0);
        f fVar2 = rapidFilterBarView.r;
        if (fVar2 == null || (lVarB = fVar2.b()) == null) {
            return;
        }
        BuildInFilterType buildInFilterType = BuildInFilterType.MAIN_FILTER;
        int absoluteLocationY = rapidFilterBarView.getAbsoluteLocationY();
        int height = rapidFilterBarView.getHeight();
        fy.a aVarO0 = gVar.O0();
        if (aVarO0 == null || (mapE = aVarO0.a()) == null) {
            mapE = i0.e();
        }
        Map<String, AHETemplateItem> map = mapE;
        fy.a aVarO1 = gVar.O0();
        lVarB.invoke(new n00.a(buildInFilterType, null, 0, null, absoluteLocationY, height, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterBarView$handleEntranceClick$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m509invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m509invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "530067241")) {
                    iSurgeon3.surgeon$dispatch("530067241", new Object[]{this});
                } else {
                    this.this$0.f();
                }
            }
        }, map, (aVarO1 == null || (jSONObjectE = aVarO1.e()) == null || (string = jSONObjectE.getString("refineAssetLink")) == null || w.E(string)) ? null : string, 78));
    }

    public static final void access$handleNormalItemClick(RapidFilterBarView rapidFilterBarView, int i, int i2) {
        d00.a aVar;
        d00.b bVar;
        kv1.l<d00.d, l> lVarC;
        kv1.a<l> aVarA;
        rapidFilterBarView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-189042033")) {
            iSurgeon.surgeon$dispatch("-189042033", new Object[]{rapidFilterBarView, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        g gVar = rapidFilterBarView.p;
        if (gVar == null || (aVar = (d00.a) y.J(i, gVar.X0())) == null || (bVar = (d00.b) y.J(i2, aVar.b())) == null) {
            return;
        }
        rapidFilterBarView.i(i, i2, false);
        if (gVar.W0() != -1) {
            rapidFilterBarView.e();
            f fVar = rapidFilterBarView.r;
            if (fVar != null && (aVarA = fVar.a()) != null) {
                aVarA.invoke();
            }
        }
        if (gVar.a1()) {
            rapidFilterBarView.f();
        }
        f fVar2 = rapidFilterBarView.r;
        if (fVar2 == null || (lVarC = fVar2.c()) == null) {
            return;
        }
        String strC = aVar.c();
        String strH = bVar.h();
        boolean zG = bVar.g();
        String str = aVar.i().a().get("mod_name");
        String str2 = str == null ? InitSecurityBridge.BLANK_STRING : str;
        String str3 = aVar.i().a().get("type");
        String str4 = str3 == null ? InitSecurityBridge.BLANK_STRING : str3;
        String str5 = bVar.j().a().get("term_id");
        lVarC.invoke(new d00.d(strC, strH, zG, str2, str4, str5 == null ? InitSecurityBridge.BLANK_STRING : str5, aVar.g(), bVar.f()));
    }

    public static final void access$trackEntranceExpose(RapidFilterBarView rapidFilterBarView) {
        rapidFilterBarView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "439844624")) {
            iSurgeon.surgeon$dispatch("439844624", new Object[]{rapidFilterBarView});
            return;
        }
        g gVar = rapidFilterBarView.p;
        if (gVar == null) {
            return;
        }
        ke.i.f("Page_ProductList", "refine_entrance_expo", rapidFilterBarView.d(gVar.Y0()));
    }

    public static final void access$trackFilterItemExpose(RapidFilterBarView rapidFilterBarView, int i, int i2, boolean z) {
        d00.a aVar;
        Map linkedHashMap;
        rapidFilterBarView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1046995737")) {
            iSurgeon.surgeon$dispatch("1046995737", new Object[]{rapidFilterBarView, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)});
            return;
        }
        g gVar = rapidFilterBarView.p;
        if (gVar == null || (aVar = (d00.a) y.J(i, gVar.X0())) == null) {
            return;
        }
        d00.b bVar = !z ? (d00.b) y.J(i2, aVar.b()) : null;
        Map<String, String> mapH = rapidFilterBarView.h(gVar.Y0(), gVar.V0(), aVar, bVar);
        int iG = rapidFilterBarView.g(i, i2, gVar.X0());
        String strJ = aVar.j();
        boolean zG = bVar != null ? bVar.g() : aVar.a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1896333219")) {
            linkedHashMap = (Map) iSurgeon2.surgeon$dispatch("-1896333219", new Object[]{rapidFilterBarView, Boolean.valueOf(z), strJ, Integer.valueOf(iG), Boolean.valueOf(zG), mapH});
        } else {
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("unfold", z ? "true" : "false");
            linkedHashMap.put("type", strJ);
            linkedHashMap.put("position", String.valueOf(iG));
            linkedHashMap.put("selectedStatus", zG ? "0" : "1");
            linkedHashMap.put("spm-cnt", "a1z65.productlist.outsideRefine");
            if (!mapH.isEmpty()) {
                String jSONString = JSON.toJSONString(mapH);
                i.e(jSONString, "toJSONString(mergedUtLogMap)");
                linkedHashMap.put("utLogMap", jSONString);
            }
        }
        ke.i.f("Page_ProductList", "filter_outer_expo", linkedHashMap);
    }

    public static void c(RapidFilterBarView rapidFilterBarView, int i) {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "87181557")) {
            iSurgeon.surgeon$dispatch("87181557", new Object[]{rapidFilterBarView, Integer.valueOf(i)});
            return;
        }
        i.f(rapidFilterBarView, "this$0");
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = rapidFilterBarView.m.findViewHolderForAdapterPosition(i);
        if (viewHolderFindViewHolderForAdapterPosition == null || (view = viewHolderFindViewHolderForAdapterPosition.itemView) == null) {
            return;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        float f = iArr[0];
        rapidFilterBarView.n.show(f, view.getWidth() + f, view.getHeight());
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
    private final int getAbsoluteLocationY() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1398104881")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1398104881", new Object[]{this})).intValue();
        }
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        return iArr[1];
    }

    public final Map<String, String> d(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1682747506")) {
            return (Map) iSurgeon.surgeon$dispatch("1682747506", new Object[]{this, map});
        }
        return map.isEmpty() ? new HashMap() : i0.g(new Pair[]{new Pair("utLogMap", JSON.toJSONString(map))});
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "569633239")) {
            iSurgeon.surgeon$dispatch("569633239", new Object[]{this});
            return;
        }
        g gVar = this.p;
        if (gVar != null) {
            gVar.U0();
            RapidFilterAdapter rapidFilterAdapter = this.q;
            if (rapidFilterAdapter != null) {
                rapidFilterAdapter.s(gVar.Z0(), gVar.W0(), gVar.a1());
            }
        }
        this.o.k(false);
        this.n.hide();
        RapidFilterAdapter rapidFilterAdapter2 = this.q;
        if (rapidFilterAdapter2 != null) {
            rapidFilterAdapter2.notifyDataSetChanged();
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-112859886")) {
            iSurgeon.surgeon$dispatch("-112859886", new Object[]{this});
            return;
        }
        g gVar = this.p;
        if (gVar != null) {
            gVar.T0();
            RapidFilterAdapter rapidFilterAdapter = this.q;
            if (rapidFilterAdapter != null) {
                rapidFilterAdapter.s(gVar.Z0(), gVar.W0(), gVar.a1());
            }
        }
        this.o.k(false);
        this.n.hide();
        RapidFilterAdapter rapidFilterAdapter2 = this.q;
        if (rapidFilterAdapter2 != null) {
            rapidFilterAdapter2.notifyDataSetChanged();
        }
    }

    public final int g(int i, int i2, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-812564672")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-812564672", new Object[]{this, list, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
        }
        int size = 0;
        for (int i3 = 0; i3 < i; i3++) {
            d00.a aVar = (d00.a) y.J(i3, list);
            if (aVar != null) {
                size += aVar.d() ? aVar.b().size() : 1;
            }
        }
        return size + i2;
    }

    public final Map<String, String> h(Map<String, String> map, Map<String, String> map2, d00.a aVar, d00.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177728288")) {
            return (Map) iSurgeon.surgeon$dispatch("-177728288", new Object[]{this, map, map2, aVar, bVar});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.putAll(map2);
        linkedHashMap.putAll(aVar.i().a());
        if (bVar != null && bVar.g()) {
            linkedHashMap.putAll(bVar.j().a());
        }
        return i0.q(linkedHashMap);
    }

    public final void i(int i, int i2, boolean z) {
        d00.a aVar;
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1516186673")) {
            iSurgeon.surgeon$dispatch("1516186673", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)});
            return;
        }
        g gVar = this.p;
        if (gVar == null || (aVar = (d00.a) y.J(i, gVar.X0())) == null) {
            return;
        }
        d00.b bVar = !z ? (d00.b) y.J(i2, aVar.b()) : null;
        Map<String, String> mapH = h(gVar.Y0(), gVar.V0(), aVar, bVar);
        int iG = g(i, i2, gVar.X0());
        String strJ = aVar.j();
        boolean zG = bVar != null ? bVar.g() : aVar.a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "128820395")) {
            map = (Map) iSurgeon2.surgeon$dispatch("128820395", new Object[]{this, Boolean.valueOf(z), strJ, Integer.valueOf(iG), Boolean.valueOf(zG), mapH});
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("unfold", z ? "true" : "false");
            linkedHashMap.put("type", strJ);
            linkedHashMap.put("position", String.valueOf(iG));
            linkedHashMap.put("selectedStatus", zG ? "0" : "1");
            if (!mapH.isEmpty()) {
                String jSONString = JSON.toJSONString(mapH);
                i.e(jSONString, "toJSONString(mergedUtLogMap)");
                linkedHashMap.put("utLogMap", jSONString);
            }
            map = linkedHashMap;
        }
        ke.i.F("Page_ProductList", "filter_outer_clk", map);
    }

    public final void j(final int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1962501004")) {
            iSurgeon.surgeon$dispatch("-1962501004", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.m.post(new Runnable() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.e
                @Override // java.lang.Runnable
                public final void run() {
                    RapidFilterBarView.c(this.a, i);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterBarView$setData$newAdapter$1] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterBarView$setData$newAdapter$2] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterBarView$setData$newAdapter$3] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterBarView$setData$newAdapter$4] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterBarView$setData$newAdapter$5] */
    public final void setData(@NotNull g vm2, @NotNull f callbacks) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1221496923")) {
            iSurgeon.surgeon$dispatch("-1221496923", new Object[]{this, vm2, callbacks});
            return;
        }
        i.f(vm2, "vm");
        i.f(callbacks, "callbacks");
        this.p = vm2;
        this.r = callbacks;
        vm2.T0();
        RapidFilterAdapter rapidFilterAdapter = new RapidFilterAdapter(new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterBarView$setData$newAdapter$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m510invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-659453053")) {
                    iSurgeon2.surgeon$dispatch("-659453053", new Object[]{this});
                } else {
                    RapidFilterBarView.access$handleEntranceClick(this.this$0);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m510invoke();
                return l.a;
            }
        }, new p<Integer, Integer, l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterBarView$setData$newAdapter$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public final void invoke(int i, int i2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1416159426")) {
                    iSurgeon2.surgeon$dispatch("1416159426", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
                } else {
                    RapidFilterBarView.access$handleNormalItemClick(this.this$0, i, i2);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
                return l.a;
            }
        }, new kv1.l<Integer, l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterBarView$setData$newAdapter$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public final void invoke(int i) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "445015266")) {
                    iSurgeon2.surgeon$dispatch("445015266", new Object[]{this, Integer.valueOf(i)});
                } else {
                    RapidFilterBarView.access$handleDropdownClick(this.this$0, i);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return l.a;
            }
        }, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterBarView$setData$newAdapter$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m511invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-272204896")) {
                    iSurgeon2.surgeon$dispatch("-272204896", new Object[]{this});
                } else {
                    RapidFilterBarView.access$trackEntranceExpose(this.this$0);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m511invoke();
                return l.a;
            }
        }, new q<Integer, Integer, Boolean, l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterBarView$setData$newAdapter$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(3);
            }

            public final void invoke(int i, int i2, boolean z) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1179003157")) {
                    iSurgeon2.surgeon$dispatch("1179003157", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)});
                } else {
                    RapidFilterBarView.access$trackFilterItemExpose(this.this$0, i, i2, z);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Boolean) obj3).booleanValue());
                return l.a;
            }
        });
        rapidFilterAdapter.s(vm2.Z0(), vm2.W0(), vm2.a1());
        this.q = rapidFilterAdapter;
        this.m.setAdapter(rapidFilterAdapter);
        rapidFilterAdapter.q(vm2.X0());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RapidFilterBarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ RapidFilterBarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public RapidFilterBarView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        LockableLinearLayoutManager lockableLinearLayoutManager = new LockableLinearLayoutManager(context, 0, false);
        this.o = lockableLinearLayoutManager;
        LayoutInflater.from(context).inflate(2131560944, (ViewGroup) this, true);
        iy.a aVar = new iy.a(this);
        RecyclerView recyclerViewB = aVar.b(2131366163);
        i.c(recyclerViewB);
        RecyclerView recyclerView = recyclerViewB;
        this.m = recyclerView;
        View viewB = aVar.b(2131368362);
        i.c(viewB);
        this.n = (FilterIndicatorView) viewB;
        recyclerView.setLayoutManager(lockableLinearLayoutManager);
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        recyclerView.setItemViewCacheSize(0);
    }
}
