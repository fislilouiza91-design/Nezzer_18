package com.aliexpress.android.moduleaidetail.ui.liftbar;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.google.android.material.tabs.TabLayout;
import dh0.c0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kv1.a;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 92\u00020\u0001:\u0001:B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR?\u0010'\u001a\u001f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\r\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R:\u00100\u001a\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010)\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/liftbar/AILiftBarView;", "Lcom/google/android/material/tabs/TabLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", InitSecurityBridge.BLANK_STRING, "Lk60/a$a;", "tabList", "Lkotlin/l;", "updateTabs", "(Ljava/util/List;)V", InitSecurityBridge.BLANK_STRING, "tagName", "scrollByTabName", "(Ljava/lang/String;)V", "position", "selectTabByPosition", "(I)V", "Lcom/aliexpress/anc/core/container/ANCContainerView;", "ancContainer", "Lk60/a;", "positionManager", "bindScrollListener", "(Lcom/aliexpress/anc/core/container/ANCContainerView;Lk60/a;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "floorName", "u", "Lkv1/l;", "getOnTabClickListener", "()Lkv1/l;", "setOnTabClickListener", "(Lkv1/l;)V", "onTabClickListener", "Lkotlin/Function0;", InitSecurityBridge.BLANK_STRING, "v", "Lkv1/a;", "getCommonParamsProvider", "()Lkv1/a;", "setCommonParamsProvider", "(Lkv1/a;)V", "commonParamsProvider", InitSecurityBridge.BLANK_STRING, "w", "Z", "getUseRealDataRender", "()Z", "setUseRealDataRender", "(Z)V", "useRealDataRender", "Companion", "a", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AILiftBarView extends TabLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String A;
    public boolean B;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @Nullable
    public l<? super String, kotlin.l> onTabClickListener;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @Nullable
    public a<? extends Map<String, String>> commonParamsProvider;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public boolean useRealDataRender;
    public boolean x;

    @NotNull
    public final LinkedHashMap y;
    public boolean z;

    public static final class b extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "620475154")) {
                iSurgeon.surgeon$dispatch("620475154", new Object[]{this, recyclerView, Integer.valueOf(i)});
            } else {
                i.f(recyclerView, "recyclerView");
                AILiftBarView.this.z = i == 1;
            }
        }
    }

    public static final class c implements ANCContainerView.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ANCContainerView b;
        public final /* synthetic */ k60.a c;

        public c(ANCContainerView aNCContainerView, k60.a aVar) {
            this.b = aNCContainerView;
            this.c = aVar;
        }

        /* JADX WARN: Type inference failed for: r6v1, types: [android.view.View, com.aliexpress.android.moduleaidetail.ui.liftbar.AILiftBarView, com.google.android.material.tabs.TabLayout] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.aliexpress.anc.core.container.ANCContainerView.b
        public final void p(@NotNull ViewGroup viewGroup, int i, int i2, int i3, int i4, int i5) {
            int iFindFirstVisibleItemPosWithOffset;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "603369808")) {
                iSurgeon.surgeon$dispatch("603369808", new Object[]{this, viewGroup, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)});
                return;
            }
            i.f(viewGroup, "view");
            ?? r6 = AILiftBarView.this;
            if (r6.z) {
                return;
            }
            if (!z.l0() && i4 < 0 && r6.getTabCount() > 0) {
                r6.selectTabByPosition(r6.getTabCount() - 1);
                return;
            }
            ANCContainerView aNCContainerView = this.b;
            if (aNCContainerView.getRecyclerView() != null && (iFindFirstVisibleItemPosWithOffset = aNCContainerView.findFirstVisibleItemPosWithOffset(com.aliexpress.service.utils.a.a(r6.getContext(), 92.0f) + c0.g(r6.getContext()))) > -1) {
                i5 = iFindFirstVisibleItemPosWithOffset;
            }
            String strB = this.c.b(i5);
            if (strB == null || strB.equals(r6.A)) {
                return;
            }
            r6.A = strB;
            r6.scrollByTabName(strB);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AILiftBarView(@NotNull Context context) {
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
    public static final void access$applyTabStyle(AILiftBarView aILiftBarView, TabLayout.h hVar, boolean z) {
        TextView textView;
        View viewFindViewById;
        Object obj;
        aILiftBarView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1985921160")) {
            iSurgeon.surgeon$dispatch("1985921160", new Object[]{aILiftBarView, hVar, Boolean.valueOf(z)});
            return;
        }
        View view = hVar.f;
        if (view == null || (textView = (TextView) view.findViewById(2131367543)) == null || (viewFindViewById = view.findViewById(2131363940)) == null) {
            return;
        }
        if (!z) {
            textView.setTypeface(Typeface.DEFAULT);
            viewFindViewById.setVisibility(4);
            return;
        }
        try {
            v7.a.a aVar = v7.a.c;
            Context context = aILiftBarView.getContext();
            i.e(context, "context");
            aVar.getClass();
            obj = Result.constructor-impl(v7.a.a.b(1, context));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Typeface typeface = (Typeface) obj;
        if (typeface == null) {
            typeface = Typeface.DEFAULT_BOLD;
        }
        textView.setTypeface(typeface);
        viewFindViewById.setVisibility(0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void access$commitElevatorClick(AILiftBarView aILiftBarView, String str) {
        String str2;
        Map map;
        aILiftBarView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662655283")) {
            iSurgeon.surgeon$dispatch("-1662655283", new Object[]{aILiftBarView, str});
            return;
        }
        try {
            ke.i.D("Page_Detail", "TopTab-" + str);
            String str3 = (String) aILiftBarView.y.get(str);
            if (str3 == null) {
                return;
            }
            switch (str3.hashCode()) {
                case -1588516271:
                    if (!str3.equals("detail_top_overview")) {
                        return;
                    } else {
                        str2 = "TopTab-Overview";
                    }
                    break;
                case -281373546:
                    if (!str3.equals("detail_top_recom")) {
                        return;
                    } else {
                        str2 = "TopTab-RecommendedItems";
                    }
                    break;
                case 200326211:
                    if (!str3.equals("detail_top_reviews")) {
                        return;
                    } else {
                        str2 = "TopTab-Reviews";
                    }
                    break;
                case 544696169:
                    if (!str3.equals("detail_top_desc")) {
                        return;
                    } else {
                        str2 = "TopTab-Description";
                    }
                    break;
                default:
                    return;
            }
            a<? extends Map<String, String>> aVar = aILiftBarView.commonParamsProvider;
            LinkedHashMap linkedHashMap = (aVar == null || (map = (Map) aVar.invoke()) == null) ? new LinkedHashMap() : i0.s(map);
            linkedHashMap.put("elevatorKey", str2);
            ke.i.E("Page_Detail", "Page_Detail_BDG_Elevator_GoTo_Click", "a1z65.detail.anchor.overview", linkedHashMap);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void bindScrollListener(@NotNull ANCContainerView ancContainer, @NotNull k60.a positionManager) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1459051367")) {
            iSurgeon.surgeon$dispatch("1459051367", new Object[]{this, ancContainer, positionManager});
            return;
        }
        i.f(ancContainer, "ancContainer");
        i.f(positionManager, "positionManager");
        RecyclerView recyclerView = ancContainer.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new b());
        }
        ancContainer.addOffsetListener(new c(ancContainer, positionManager));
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
    public final void g(String str, String str2, String str3) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848817880")) {
            iSurgeon.surgeon$dispatch("-848817880", new Object[]{this, str, str2, str3});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1369183998")) {
            str3 = (String) iSurgeon2.surgeon$dispatch("1369183998", new Object[]{this, str2, str3});
        } else if (str3 == null || str3.length() == 0) {
            try {
                int identifier = getContext().getResources().getIdentifier(str2, "string", getContext().getPackageName());
                obj = Result.constructor-impl(identifier == 0 ? null : getContext().getResources().getString(identifier));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            str3 = (String) (Result.isFailure-impl(obj) ? null : obj);
        }
        if (str3 == null) {
            return;
        }
        TabLayout.h hVarNewTab = newTab();
        i.e(hVarNewTab, "newTab()");
        hVarNewTab.a = str;
        View viewInflate = LayoutInflater.from(getContext()).inflate(2131558685, (ViewGroup) this, false);
        ((TextView) viewInflate.findViewById(2131367543)).setText(str3);
        hVarNewTab.f = viewInflate;
        hVarNewTab.d();
        addTab(hVarNewTab);
    }

    @Nullable
    public final a<Map<String, String>> getCommonParamsProvider() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1527728879") ? (a) iSurgeon.surgeon$dispatch("1527728879", new Object[]{this}) : this.commonParamsProvider;
    }

    @Nullable
    public final l<String, kotlin.l> getOnTabClickListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "405417906") ? (l) iSurgeon.surgeon$dispatch("405417906", new Object[]{this}) : this.onTabClickListener;
    }

    public final boolean getUseRealDataRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1018989063") ? ((Boolean) iSurgeon.surgeon$dispatch("-1018989063", new Object[]{this})).booleanValue() : this.useRealDataRender;
    }

    public final void scrollByTabName(@Nullable String tagName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1273194220")) {
            iSurgeon.surgeon$dispatch("-1273194220", new Object[]{this, tagName});
            return;
        }
        if (tagName == null || tagName.length() == 0) {
            return;
        }
        int tabCount = getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.h tabAt = getTabAt(i);
            if (tabAt != null && i.a(tabAt.a, tagName)) {
                selectTabByPosition(i);
                return;
            }
        }
    }

    public final void selectTabByPosition(int position) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-111583786")) {
            iSurgeon.surgeon$dispatch("-111583786", new Object[]{this, Integer.valueOf(position)});
            return;
        }
        this.x = false;
        TabLayout.h tabAt = getTabAt(position);
        if (tabAt != null) {
            tabAt.a();
        }
        this.x = true;
    }

    public final void setCommonParamsProvider(@Nullable a<? extends Map<String, String>> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1465931881")) {
            iSurgeon.surgeon$dispatch("1465931881", new Object[]{this, aVar});
        } else {
            this.commonParamsProvider = aVar;
        }
    }

    public final void setOnTabClickListener(@Nullable l<? super String, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1324267100")) {
            iSurgeon.surgeon$dispatch("-1324267100", new Object[]{this, lVar});
        } else {
            this.onTabClickListener = lVar;
        }
    }

    public final void setUseRealDataRender(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1967042035")) {
            iSurgeon.surgeon$dispatch("1967042035", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.useRealDataRender = z;
        }
    }

    public final void updateTabs(@NotNull List<k60.a.C0151a> tabList) {
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "521960334")) {
            iSurgeon.surgeon$dispatch("521960334", new Object[]{this, tabList});
            return;
        }
        i.f(tabList, "tabList");
        if (tabList.isEmpty()) {
            removeAllTabs();
            return;
        }
        this.x = false;
        LinkedHashMap linkedHashMap = this.y;
        linkedHashMap.clear();
        for (k60.a.C0151a c0151a : tabList) {
            linkedHashMap.put(c0151a.a(), c0151a.c());
        }
        if (getTabCount() == 0) {
            for (k60.a.C0151a c0151a2 : tabList) {
                g(c0151a2.a(), c0151a2.c(), c0151a2.b());
            }
        } else if (getTabCount() < tabList.size()) {
            for (int tabCount = getTabCount() - 1; tabCount > 0; tabCount--) {
                removeTabAt(tabCount);
            }
            int size = tabList.size();
            for (int i = 1; i < size; i++) {
                g(tabList.get(i).a(), tabList.get(i).c(), tabList.get(i).b());
            }
        }
        this.x = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1550448760")) {
            iSurgeon2.surgeon$dispatch("1550448760", new Object[]{this});
            return;
        }
        if (!this.B && this.useRealDataRender) {
            this.B = true;
            try {
                a<? extends Map<String, String>> aVar = this.commonParamsProvider;
                ke.i.e("Page_Detail", "Page_Detail_BDG_Elevator_GoTo_Exposure", "a1z65.detail.anchor.0", (aVar == null || (map = (Map) aVar.invoke()) == null) ? new LinkedHashMap() : i0.s(map));
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AILiftBarView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ AILiftBarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AILiftBarView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        this.x = true;
        this.y = new LinkedHashMap();
        setTabMode(0);
        setSelectedTabIndicatorHeight(0);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1193077368")) {
            iSurgeon.surgeon$dispatch("1193077368", new Object[]{this});
        } else {
            addOnTabSelectedListener(new k60.b(this));
        }
    }
}
