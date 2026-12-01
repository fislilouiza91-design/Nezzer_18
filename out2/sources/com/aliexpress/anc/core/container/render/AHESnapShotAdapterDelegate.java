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
import com.aliexpress.anc.core.container.render.AHESnapShotAdapterDelegate;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.snapshot.view.AHESnapshotImageView;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import kotlin.l;
import mt.d;
import nt.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHESnapShotAdapterDelegate extends AHEAdapterDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final WeakHashMap<AHERootView, IAncItemModel> k;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0096\u0004\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/anc/core/container/render/AHESnapShotAdapterDelegate$Holder;", "Lcom/aliexpress/anc/core/container/render/AHEAdapterDelegate$AHEHolder;", "a", "b", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public class Holder extends AHEAdapterDelegate.AHEHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int k;

        @NotNull
        public final a l;

        @Nullable
        public b m;
        public final /* synthetic */ AHESnapShotAdapterDelegate n;

        public final class a implements d {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public boolean a;

            @Nullable
            public AHESnapshotImageView b;
            public final /* synthetic */ Holder c;

            /* JADX INFO: renamed from: com.aliexpress.anc.core.container.render.AHESnapShotAdapterDelegate$Holder$a$a, reason: collision with other inner class name */
            public static final class C0027a implements ac0.a {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ AHESnapShotAdapterDelegate a;

                public C0027a(AHESnapShotAdapterDelegate aHESnapShotAdapterDelegate) {
                    this.a = aHESnapShotAdapterDelegate;
                }

                @Override // ac0.a
                public final void a(@Nullable AHESnapshotModel aHESnapshotModel) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1672566149")) {
                        iSurgeon.surgeon$dispatch("1672566149", new Object[]{this, aHESnapshotModel});
                    } else {
                        this.a.getClass();
                    }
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
                if (InstrumentAPI.support(iSurgeon, "-1099527326")) {
                    iSurgeon.surgeon$dispatch("-1099527326", new Object[]{aHESnapshotImageView, holder, aVar});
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
                if (InstrumentAPI.support(iSurgeon, "-1795363857")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1795363857", new Object[]{this})).booleanValue();
                }
                this.c.n.getClass();
                return false;
            }

            @Override // mt.d
            public final void h(boolean z) {
                AHESnapshotImageView aHESnapshotImageView;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-414978141")) {
                    iSurgeon.surgeon$dispatch("-414978141", new Object[]{this, Boolean.valueOf(z)});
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
                if (InstrumentAPI.support(iSurgeon, "-1988069504")) {
                    iSurgeon.surgeon$dispatch("-1988069504", new Object[]{this, viewGroup, jSONObject});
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
                    AHESnapShotAdapterDelegate aHESnapShotAdapterDelegate = holder.n;
                    aHESnapShotAdapterDelegate.getClass();
                    aHESnapshotImageView.setActionInterface(null);
                    AHESnapshotImageView aHESnapshotImageView2 = this.b;
                    i.c(aHESnapshotImageView2);
                    aHESnapShotAdapterDelegate.getClass();
                    aHESnapshotImageView2.setDisplayListener(null);
                    ((ViewGroup) ((RecyclerView.ViewHolder) holder).itemView).addView(this.b);
                    AHESnapshotImageView aHESnapshotImageView3 = this.b;
                    i.c(aHESnapshotImageView3);
                    aHESnapshotImageView3.setDisplayListener(new C0027a(aHESnapShotAdapterDelegate));
                }
                AHESnapshotImageView aHESnapshotImageView4 = this.b;
                i.c(aHESnapshotImageView4);
                aHESnapshotImageView4.setImageModel(jSONObject);
            }

            @Override // mt.d
            public final boolean isSnapShot() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1940405352")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1940405352", new Object[]{this})).booleanValue();
                }
                return this.a && g();
            }

            @Override // mt.d
            public final void j(boolean z) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1360351490")) {
                    iSurgeon.surgeon$dispatch("1360351490", new Object[]{this, Boolean.valueOf(z)});
                } else {
                    this.a = z;
                }
            }

            @Override // mt.d
            public final void k() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1466069269")) {
                    iSurgeon.surgeon$dispatch("-1466069269", new Object[]{this});
                }
            }

            @Override // mt.d
            public final void l() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1955665305")) {
                    iSurgeon.surgeon$dispatch("-1955665305", new Object[]{this});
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
                if (InstrumentAPI.support(iSurgeon, "-1066542824")) {
                    iSurgeon.surgeon$dispatch("-1066542824", new Object[]{this});
                    return;
                }
                final AHESnapshotImageView aHESnapshotImageView = this.b;
                if (aHESnapshotImageView == null) {
                    return;
                }
                final Holder holder = this.c;
                ((RecyclerView.ViewHolder) holder).itemView.post(new Runnable() { // from class: mt.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        AHESnapShotAdapterDelegate.Holder.a.a(aHESnapshotImageView, holder, this);
                    }
                });
            }
        }

        public final class b implements c {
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
                if (InstrumentAPI.support(iSurgeon, "-594208332")) {
                    return (String) iSurgeon.surgeon$dispatch("-594208332", new Object[]{this});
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
                if (InstrumentAPI.support(iSurgeon, "226740917")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("226740917", new Object[]{this})).booleanValue();
                }
                this.b.n.getClass();
                return false;
            }

            public final void c() {
                AHETemplateItem aHETemplateItem;
                String str;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "684860573")) {
                    iSurgeon.surgeon$dispatch("684860573", new Object[]{this});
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
                if (InstrumentAPI.support(iSurgeon, "564773084")) {
                    iSurgeon.surgeon$dispatch("564773084", new Object[]{this, jSONObject, Boolean.valueOf(z)});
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
                holder.n.getClass();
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
                return InstrumentAPI.support(iSurgeon, "-1369732692") ? (IAncItemModel) iSurgeon.surgeon$dispatch("-1369732692", new Object[]{this}) : this.a;
            }

            public final void f(@NotNull IAncItemModel iAncItemModel) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1293802996")) {
                    iSurgeon.surgeon$dispatch("-1293802996", new Object[]{this, iAncItemModel});
                } else {
                    i.f(iAncItemModel, "<set-?>");
                    this.a = iAncItemModel;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Holder(@NotNull AHESnapShotAdapterDelegate aHESnapShotAdapterDelegate, @NotNull FrameLayout frameLayout, @NotNull AHESnapShotAdapterDelegate aHESnapShotAdapterDelegate2, WeakHashMap weakHashMap) {
            super(frameLayout, aHESnapShotAdapterDelegate2);
            i.f(aHESnapShotAdapterDelegate, "this$0");
            i.f(aHESnapShotAdapterDelegate2, "engineRouter");
            i.f(weakHashMap, "boundViews");
            this.n = aHESnapShotAdapterDelegate;
            this.k = 2131363120;
            this.l = new a(this);
        }

        @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate.AHEHolder
        public void S(@NotNull AHERootView aHERootView, @Nullable IAncItemModel iAncItemModel, int i, @Nullable List<? extends Object> list) {
            ViewGroup.LayoutParams layoutParams;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1323515805")) {
                iSurgeon.surgeon$dispatch("1323515805", new Object[]{this, aHERootView, iAncItemModel, Integer.valueOf(i), list});
                return;
            }
            i.f(aHERootView, "aheRootView");
            l lVar = null;
            Object data = iAncItemModel == null ? null : iAncItemModel.getData();
            int i2 = this.k;
            if (data == null || gt.a.e(data) == 0) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1614585666")) {
                    iSurgeon2.surgeon$dispatch("1614585666", new Object[]{this, aHERootView, Integer.valueOf(i)});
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
            if (InstrumentAPI.support(iSurgeon3, "-1640477796")) {
                iSurgeon3.surgeon$dispatch("-1640477796", new Object[]{this, aHERootView});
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
                b bVar = this.m;
                if (bVar != null) {
                    if (!i.a(bVar.e(), iAncItemModel)) {
                        bVar.f(iAncItemModel);
                    }
                    lVar = l.a;
                }
                if (lVar == null) {
                    this.m = new b(this, iAncItemModel);
                }
            }
            p0(aHERootView, jSONObjectA);
        }

        @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate.AHEHolder
        @NotNull
        public final d c0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2107248311") ? (d) iSurgeon.surgeon$dispatch("-2107248311", new Object[]{this}) : this.l;
        }

        public void p0(@NotNull AHERootView aHERootView, @Nullable JSONObject jSONObject) {
            AHEngine aHEngineH;
            AHERootView aHERootView2;
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "504028251")) {
                iSurgeon.surgeon$dispatch("504028251", new Object[]{this, aHERootView, jSONObject});
                return;
            }
            i.f(aHERootView, "aheRootView");
            AHERenderOptions aHERenderOptionsA = new AHERenderOptions.a().k(o6.d.f()).c(o6.d.e()).j(d0()).a();
            if (c0().g()) {
                aHERenderOptionsA.o(this.m);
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

    public AHESnapShotAdapterDelegate(x0 x0Var) {
        super(x0Var);
        this.k = new WeakHashMap<>();
    }

    @NotNull
    public final WeakHashMap<AHERootView, IAncItemModel> A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "74178000") ? (WeakHashMap) iSurgeon.surgeon$dispatch("74178000", new Object[]{this}) : this.k;
    }

    @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate
    public final boolean t(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-492189095")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-492189095", new Object[]{this, str})).booleanValue();
        }
        return false;
    }
}
