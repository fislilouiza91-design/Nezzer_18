package com.aliexpress.anc.core.container.render;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.render.UltronAHEAdapterDelegate;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.snapshot.view.AHESnapshotImageView;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import kotlin.l;
import mt.d;
import nt.c;
import nt.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Deprecated(message = "UltronAHEAdapterDelegate is deprecated, use AHESnapShotAdapterDelegate instead")
public class UltronAHEAdapterDelegate extends AHEAdapterDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final c k;

    @NotNull
    public final WeakHashMap<AHERootView, IAncItemModel> l;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0096\u0004\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/anc/core/container/render/UltronAHEAdapterDelegate$Holder;", "Lcom/aliexpress/anc/core/container/render/AHEAdapterDelegate$AHEHolder;", "a", "b", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public class Holder extends AHEAdapterDelegate.AHEHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<AHERootView, IAncItemModel> k;
        public final int l;

        @NotNull
        public final a m;

        @Nullable
        public b n;
        public final /* synthetic */ UltronAHEAdapterDelegate o;

        public final class a implements d {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public boolean a;

            @Nullable
            public AHESnapshotImageView b;
            public final /* synthetic */ Holder c;

            /* JADX INFO: renamed from: com.aliexpress.anc.core.container.render.UltronAHEAdapterDelegate$Holder$a$a, reason: collision with other inner class name */
            public static final class C0028a implements ac0.a {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ UltronAHEAdapterDelegate a;

                public C0028a(UltronAHEAdapterDelegate ultronAHEAdapterDelegate) {
                    this.a = ultronAHEAdapterDelegate;
                }

                @Override // ac0.a
                public final void a(@Nullable AHESnapshotModel aHESnapshotModel) {
                    ac0.a aVarO;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-41813459")) {
                        iSurgeon.surgeon$dispatch("-41813459", new Object[]{this, aHESnapshotModel});
                        return;
                    }
                    c cVar = this.a.k;
                    if (cVar == null || (aVarO = cVar.o()) == null) {
                        return;
                    }
                    aVarO.a(aHESnapshotModel);
                }
            }

            public a(Holder holder) {
                i.f(holder, "this$0");
                this.c = holder;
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
            public static void a(AHESnapshotImageView aHESnapshotImageView, Holder holder, a aVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1019721126")) {
                    iSurgeon.surgeon$dispatch("-1019721126", new Object[]{aHESnapshotImageView, holder, aVar});
                    return;
                }
                i.f(aHESnapshotImageView, "$it");
                i.f(holder, "this$0");
                i.f(aVar, "this$1");
                if (aHESnapshotImageView.getParent() != null) {
                    ((ViewGroup) ((RecyclerView.ViewHolder) holder).itemView).removeView(aHESnapshotImageView);
                    aVar.b = null;
                }
            }

            @Override // mt.d
            public final boolean g() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1773478039")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1773478039", new Object[]{this})).booleanValue();
                }
                c cVar = this.c.o.k;
                if (cVar == null) {
                    return false;
                }
                return cVar.g();
            }

            @Override // mt.d
            public final void h(boolean z) {
                AHESnapshotImageView aHESnapshotImageView;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1333500411")) {
                    iSurgeon.surgeon$dispatch("1333500411", new Object[]{this, Boolean.valueOf(z)});
                } else {
                    if (!z || (aHESnapshotImageView = this.b) == null) {
                        return;
                    }
                    aHESnapshotImageView.onAppear();
                }
            }

            @Override // mt.d
            public final void i(@NotNull ViewGroup viewGroup, @NotNull JSONObject jSONObject) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1706809896")) {
                    iSurgeon.surgeon$dispatch("-1706809896", new Object[]{this, viewGroup, jSONObject});
                    return;
                }
                i.f(viewGroup, "root");
                if (this.b == null) {
                    Holder holder = this.c;
                    View view = ((RecyclerView.ViewHolder) holder).itemView;
                    ViewGroup viewGroup2 = view instanceof ViewGroup ? (ViewGroup) view : null;
                    if (viewGroup2 != null) {
                        viewGroup2.removeAllViews();
                    }
                    Context context = ((RecyclerView.ViewHolder) holder).itemView.getContext();
                    i.e(context, "itemView.context");
                    AHESnapshotImageView aHESnapshotImageView = new AHESnapshotImageView(context);
                    this.b = aHESnapshotImageView;
                    UltronAHEAdapterDelegate ultronAHEAdapterDelegate = holder.o;
                    c cVar = ultronAHEAdapterDelegate.k;
                    aHESnapshotImageView.setActionInterface(cVar == null ? null : cVar.l());
                    AHESnapshotImageView aHESnapshotImageView2 = this.b;
                    i.c(aHESnapshotImageView2);
                    c cVar2 = ultronAHEAdapterDelegate.k;
                    aHESnapshotImageView2.setDisplayListener(cVar2 != null ? cVar2.o() : null);
                    ((ViewGroup) ((RecyclerView.ViewHolder) holder).itemView).addView(this.b);
                    AHESnapshotImageView aHESnapshotImageView3 = this.b;
                    i.c(aHESnapshotImageView3);
                    aHESnapshotImageView3.setDisplayListener(new C0028a(ultronAHEAdapterDelegate));
                }
                AHESnapshotImageView aHESnapshotImageView4 = this.b;
                i.c(aHESnapshotImageView4);
                aHESnapshotImageView4.setImageModel(jSONObject);
            }

            @Override // mt.d
            public final boolean isSnapShot() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "717554960")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("717554960", new Object[]{this})).booleanValue();
                }
                return this.a && g();
            }

            @Override // mt.d
            public final void j(boolean z) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1272803414")) {
                    iSurgeon.surgeon$dispatch("-1272803414", new Object[]{this, Boolean.valueOf(z)});
                } else {
                    this.a = z;
                }
            }

            @Override // mt.d
            public final void k() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-510393533")) {
                    iSurgeon.surgeon$dispatch("-510393533", new Object[]{this});
                }
            }

            @Override // mt.d
            public final void l() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "317494543")) {
                    iSurgeon.surgeon$dispatch("317494543", new Object[]{this});
                    return;
                }
                AHESnapshotImageView aHESnapshotImageView = this.b;
                if (aHESnapshotImageView == null) {
                    return;
                }
                aHESnapshotImageView.onAppear();
            }

            @Override // mt.d
            public final void m() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1792668224")) {
                    iSurgeon.surgeon$dispatch("-1792668224", new Object[]{this});
                    return;
                }
                final AHESnapshotImageView aHESnapshotImageView = this.b;
                if (aHESnapshotImageView == null) {
                    return;
                }
                final Holder holder = this.c;
                ((RecyclerView.ViewHolder) holder).itemView.post(new Runnable() { // from class: mt.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        UltronAHEAdapterDelegate.Holder.a.a(aHESnapshotImageView, holder, this);
                    }
                });
            }
        }

        public final class b implements x4.c {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public IAncItemModel a;
            public final /* synthetic */ Holder b;

            public b(@NotNull Holder holder, IAncItemModel iAncItemModel) {
                i.f(holder, "this$0");
                i.f(iAncItemModel, "model");
                this.b = holder;
                this.a = iAncItemModel;
            }

            @NotNull
            public final String a() {
                AHETemplateItem aHETemplateItem;
                String str;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1401502732")) {
                    return (String) iSurgeon.surgeon$dispatch("1401502732", new Object[]{this});
                }
                StringBuilder sb = new StringBuilder();
                AHERootView aHERootViewU = this.b.U();
                String string = null;
                if (aHERootViewU != null && (aHETemplateItem = aHERootViewU.getAHETemplateItem()) != null && (str = aHETemplateItem.name) != null) {
                    string = str.toString();
                }
                sb.append((Object) string);
                sb.append('_');
                sb.append(gt.a.d(this.a.getData()));
                return sb.toString();
            }

            public final boolean b() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1182416653")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1182416653", new Object[]{this})).booleanValue();
                }
                c cVar = this.b.o.k;
                if (cVar == null) {
                    return false;
                }
                return cVar.Q1(this.a);
            }

            public final void c() {
                AHETemplateItem aHETemplateItem;
                String str;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1581690101")) {
                    iSurgeon.surgeon$dispatch("1581690101", new Object[]{this});
                    return;
                }
                Holder holder = this.b;
                holder.c0().m();
                e eVar = e.a;
                AHERootView aHERootViewU = holder.U();
                String str2 = InitSecurityBridge.BLANK_STRING;
                if (aHERootViewU != null && (aHETemplateItem = aHERootViewU.getAHETemplateItem()) != null && (str = aHETemplateItem.name) != null) {
                    str2 = str;
                }
                eVar.j(1, str2);
            }

            public final void d(@Nullable JSONObject jSONObject, boolean z) {
                AHETemplateItem aHETemplateItem;
                String str;
                String string;
                String string2;
                AHETemplateItem aHETemplateItem2;
                String str2;
                String string3;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1697048884")) {
                    iSurgeon.surgeon$dispatch("1697048884", new Object[]{this, jSONObject, Boolean.valueOf(z)});
                    return;
                }
                JSONObject jSONObjectA = gt.a.a(this.a.getData());
                Holder holder = this.b;
                String str3 = InitSecurityBridge.BLANK_STRING;
                if (jSONObject != null) {
                    if (jSONObjectA == null || (string = jSONObjectA.getString("id")) == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    jSONObject.put("id", string);
                    if (jSONObjectA == null || (string2 = jSONObjectA.getString("floor_version")) == null) {
                        string2 = InitSecurityBridge.BLANK_STRING;
                    }
                    jSONObject.put("floor_version", string2);
                    AHERootView aHERootViewU = holder.U();
                    if (aHERootViewU == null || (aHETemplateItem2 = aHERootViewU.getAHETemplateItem()) == null || (str2 = aHETemplateItem2.name) == null || (string3 = str2.toString()) == null) {
                        string3 = InitSecurityBridge.BLANK_STRING;
                    }
                    jSONObject.put("floorName", string3);
                    jSONObject.put("isAHESP", Boolean.TRUE);
                }
                c cVar = holder.o.k;
                if (cVar != null) {
                    cVar.c1(jSONObject, z, holder.getAdapterPosition());
                }
                e eVar = e.a;
                AHERootView aHERootViewU2 = holder.U();
                if (aHERootViewU2 != null && (aHETemplateItem = aHERootViewU2.getAHETemplateItem()) != null && (str = aHETemplateItem.name) != null) {
                    str3 = str;
                }
                eVar.j(2, str3);
            }

            @NotNull
            public final IAncItemModel e() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1314506156") ? (IAncItemModel) iSurgeon.surgeon$dispatch("-1314506156", new Object[]{this}) : this.a;
            }

            public final void f(@NotNull IAncItemModel iAncItemModel) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "418219620")) {
                    iSurgeon.surgeon$dispatch("418219620", new Object[]{this, iAncItemModel});
                } else {
                    i.f(iAncItemModel, "<set-?>");
                    this.a = iAncItemModel;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Holder(@NotNull UltronAHEAdapterDelegate ultronAHEAdapterDelegate, @NotNull FrameLayout frameLayout, @NotNull mt.c cVar, Map<AHERootView, IAncItemModel> map) {
            super(frameLayout, cVar);
            i.f(ultronAHEAdapterDelegate, "this$0");
            i.f(frameLayout, "itemView");
            i.f(cVar, "engineRouter");
            i.f(map, "boundViews");
            this.o = ultronAHEAdapterDelegate;
            this.k = map;
            this.l = 2131363120;
            this.m = new a(this);
        }

        @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate.AHEHolder
        public void S(@NotNull AHERootView aHERootView, @Nullable IAncItemModel iAncItemModel, int i, @Nullable List<? extends Object> list) {
            ViewGroup.LayoutParams layoutParams;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "465393653")) {
                iSurgeon.surgeon$dispatch("465393653", new Object[]{this, aHERootView, iAncItemModel, Integer.valueOf(i), list});
                return;
            }
            i.f(aHERootView, "aheRootView");
            l lVar = null;
            Object data = iAncItemModel == null ? null : iAncItemModel.getData();
            int i2 = this.l;
            if (data == null || gt.a.e(data) == 0) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "38050202")) {
                    iSurgeon2.surgeon$dispatch("38050202", new Object[]{this, aHERootView, Integer.valueOf(i)});
                    return;
                }
                if (aHERootView.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams2 = aHERootView.getLayoutParams();
                    if (layoutParams2 == null) {
                        layoutParams2 = new ViewGroup.LayoutParams(-1, -2);
                        aHERootView.setLayoutParams(layoutParams2);
                    }
                    if (aHERootView.getTag(i2) == null) {
                        aHERootView.setTag(i2, Integer.valueOf(layoutParams2.height));
                    }
                    aHERootView.getLayoutParams().height = i != 0 ? 0 : 1;
                    aHERootView.setVisibility(8);
                    return;
                }
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1218160196")) {
                iSurgeon3.surgeon$dispatch("1218160196", new Object[]{this, aHERootView});
            } else if (aHERootView.getVisibility() != 0) {
                Object tag = aHERootView.getTag(i2);
                if ((tag instanceof Integer) && (layoutParams = aHERootView.getLayoutParams()) != null) {
                    layoutParams.height = ((Number) tag).intValue();
                }
                aHERootView.setVisibility(0);
            }
            JSONObject jSONObjectA = gt.a.a(data);
            if (jSONObjectA == null) {
                jSONObjectA = new JSONObject();
            }
            if (c0().g()) {
                jSONObjectA.put("floor_version", gt.a.g(data));
                b bVar = this.n;
                if (bVar != null) {
                    if (!i.a(bVar.e(), iAncItemModel)) {
                        bVar.f(iAncItemModel);
                    }
                    lVar = l.a;
                }
                if (lVar == null) {
                    this.n = new b(this, iAncItemModel);
                }
            }
            p0(aHERootView, jSONObjectA);
        }

        @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate.AHEHolder
        @NotNull
        public final d c0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "284581361") ? (d) iSurgeon.surgeon$dispatch("284581361", new Object[]{this}) : this.m;
        }

        public void p0(@NotNull AHERootView aHERootView, @Nullable JSONObject jSONObject) {
            AHEngine aHEngineH;
            AHERootView aHERootView2;
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2078916429")) {
                iSurgeon.surgeon$dispatch("-2078916429", new Object[]{this, aHERootView, jSONObject});
                return;
            }
            i.f(aHERootView, "aheRootView");
            AHERenderOptions aHERenderOptionsA = new AHERenderOptions.a().k(o6.d.f()).c(o6.d.e()).j(d0()).a();
            if (c0().g()) {
                aHERenderOptionsA.o(this.n);
            }
            x0 x0VarM = Z().m();
            if (x0VarM == null || (aHEngineH = x0VarM.h()) == null) {
                aHERootView2 = aHERootView;
            } else {
                Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                AHETemplateItem aHETemplateItem = aHERootView.getAHETemplateItem();
                Integer numW = W();
                aHERootView2 = aHERootView;
                aHEngineH.X(context, aHERootView2, aHETemplateItem, jSONObject, numW == null ? -1 : numW.intValue(), aHERenderOptionsA);
            }
            e eVar = e.a;
            AHETemplateItem aHETemplateItem2 = aHERootView2.getAHETemplateItem();
            String str2 = InitSecurityBridge.BLANK_STRING;
            if (aHETemplateItem2 != null && (str = aHETemplateItem2.name) != null) {
                str2 = str;
            }
            eVar.j(0, str2);
        }
    }

    public UltronAHEAdapterDelegate(@Nullable x0 x0Var, @Nullable c cVar) {
        super(x0Var);
        this.k = cVar;
        this.l = new WeakHashMap<>();
    }

    @NotNull
    public final WeakHashMap<AHERootView, IAncItemModel> A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "820521512") ? (WeakHashMap) iSurgeon.surgeon$dispatch("820521512", new Object[]{this}) : this.l;
    }

    @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate
    public final boolean t(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "891945649")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("891945649", new Object[]{this, str})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate
    @NotNull
    public AHEAdapterDelegate.AHEHolder w(@NotNull FrameLayout frameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1262531904") ? (AHEAdapterDelegate.AHEHolder) iSurgeon.surgeon$dispatch("-1262531904", new Object[]{this, frameLayout}) : new Holder(this, frameLayout, this, this.l);
    }
}
