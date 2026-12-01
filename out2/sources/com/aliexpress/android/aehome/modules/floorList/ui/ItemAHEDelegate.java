package com.aliexpress.android.aehome.modules.floorList.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.core.ahe.holder.o;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aehome.modules.floorList.FloorListModule$onCreate$delegate$1;
import com.aliexpress.android.aehome.modules.floorList.ui.ItemAHEDelegate;
import com.aliexpress.android.aehome.monitor.WhiteScreenMonitor;
import com.aliexpress.android.aehome.performance.MeasureFrameLayout;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.snapshot.view.AHESnapshotImageView;
import com.google.firebase.concurrent.j;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.s;
import kotlin.text.w;
import nt.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tw.d;
import vw.g;
import zv.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ItemAHEDelegate extends st.a<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final x0 a;

    @NotNull
    public final uv.a b;

    @Nullable
    public final com.aliexpress.component.ahe.event.a c;

    @Nullable
    public final c d;

    @Nullable
    public final FloorListModule$onCreate$delegate$1 e;
    public int f;
    public final boolean g;

    @NotNull
    public final LinkedHashMap h;

    @NotNull
    public final LinkedHashMap i;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aehome/modules/floorList/ui/ItemAHEDelegate$ItemAHEHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lzv/b;", InitSecurityBridge.BLANK_STRING, "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class ItemAHEHolder extends ANCHolder<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final /* synthetic */ int n = 0;

        @NotNull
        public final MeasureFrameLayout a;

        @NotNull
        public final e b;

        @NotNull
        public final e c;

        @Nullable
        public b d;

        @Nullable
        public AHERootView e;

        @NotNull
        public String f;
        public long g;
        public boolean h;
        public boolean i;
        public boolean j;

        @Nullable
        public AHESnapshotImageView k;
        public boolean l;

        public static final class a extends nt.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ JSONObject c;
            public final /* synthetic */ ItemAHEHolder d;
            public final /* synthetic */ int e;
            public final /* synthetic */ ItemAHEDelegate f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AHERootView aHERootView, JSONObject jSONObject, JSONObject jSONObject2, ItemAHEHolder itemAHEHolder, int i, ItemAHEDelegate itemAHEDelegate) {
                super(aHERootView, jSONObject);
                this.c = jSONObject2;
                this.d = itemAHEHolder;
                this.e = i;
                this.f = itemAHEDelegate;
            }

            public final boolean b() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "677819269")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("677819269", new Object[]{this})).booleanValue();
                }
                return (this.d.i || g.a(this.c.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS), "skipSnapShot") || this.e >= 8) ? false : true;
            }

            public final void c() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-747362963")) {
                    iSurgeon.surgeon$dispatch("-747362963", new Object[]{this});
                } else {
                    int i = ItemAHEHolder.n;
                    this.d.X();
                }
            }

            @Override // nt.a
            public final void e(@NotNull JSONObject jSONObject) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2129182856")) {
                    iSurgeon.surgeon$dispatch("2129182856", new Object[]{this, jSONObject});
                    return;
                }
                i.f(jSONObject, "jsonObject");
                JSONObject jSONObject2 = this.c;
                Object obj = jSONObject2 != null ? jSONObject2.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) : null;
                JSONObject jSONObject3 = obj instanceof JSONObject ? (JSONObject) obj : null;
                jSONObject.put("SP_REMOTE_DATA_TAG", jSONObject3 != null ? jSONObject3.getString("dataTag") : null);
                vw.e eVar = vw.e.a;
                if (eVar.f()) {
                    String str = "[AHEDelegate] onSaveSnapshot: " + jSONObject;
                    StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                    sb.append("[AHEDelegate] onSaveSnapshot: " + jSONObject);
                    System.out.println((Object) sb.toString());
                    if (eVar.g()) {
                        eVar.a().add(str);
                    }
                }
                this.f.d.c1(jSONObject, true, this.d.getBindingAdapterPosition());
            }
        }

        public ItemAHEHolder(MeasureFrameLayout measureFrameLayout) {
            super(measureFrameLayout);
            this.a = measureFrameLayout;
            this.b = f.b(new kv1.a<d>() { // from class: com.aliexpress.android.aehome.modules.floorList.ui.ItemAHEDelegate$ItemAHEHolder$cacheRenderListener$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final d invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "-1611230710") ? (d) iSurgeon.surgeon$dispatch("-1611230710", new Object[]{this}) : new d();
                }
            });
            this.c = f.b(new kv1.a<d>() { // from class: com.aliexpress.android.aehome.modules.floorList.ui.ItemAHEDelegate$ItemAHEHolder$netRenderListener$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final d invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "536291173") ? (d) iSurgeon.surgeon$dispatch("536291173", new Object[]{this}) : new d();
                }
            });
            this.f = InitSecurityBridge.BLANK_STRING;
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
        public static void S(AHESnapshotImageView aHESnapshotImageView, ItemAHEHolder itemAHEHolder) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "93350755")) {
                iSurgeon.surgeon$dispatch("93350755", new Object[]{aHESnapshotImageView, itemAHEHolder});
                return;
            }
            i.f(aHESnapshotImageView, "$iv");
            i.f(itemAHEHolder, "this$0");
            if (aHESnapshotImageView.getParent() != null) {
                itemAHEHolder.a.removeView(aHESnapshotImageView);
                itemAHEHolder.k = null;
            }
        }

        public static void T(ItemAHEHolder itemAHEHolder, AHERootView aHERootView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "850994031")) {
                iSurgeon.surgeon$dispatch("850994031", new Object[]{itemAHEHolder, aHERootView});
                return;
            }
            i.f(itemAHEHolder, "this$0");
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("[AHEDelegate] POST ");
                sb.append(itemAHEHolder.f);
                sb.append(" itemFrame=");
                MeasureFrameLayout measureFrameLayout = itemAHEHolder.a;
                sb.append(measureFrameLayout.getWidth());
                sb.append('x');
                sb.append(measureFrameLayout.getHeight());
                sb.append(" rootView=");
                sb.append(aHERootView.getWidth());
                sb.append('x');
                sb.append(aHERootView.getHeight());
                sb.append(" parent=");
                ViewParent parent = measureFrameLayout.getParent();
                sb.append(parent != null ? parent.getClass().getSimpleName() : null);
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                StringBuilder sb3 = new StringBuilder("[AHEDelegate] POST ");
                sb3.append(itemAHEHolder.f);
                sb3.append(" itemFrame=");
                sb3.append(measureFrameLayout.getWidth());
                sb3.append('x');
                sb3.append(measureFrameLayout.getHeight());
                sb3.append(" rootView=");
                sb3.append(aHERootView.getWidth());
                sb3.append('x');
                sb3.append(aHERootView.getHeight());
                sb3.append(" parent=");
                ViewParent parent2 = measureFrameLayout.getParent();
                sb3.append(parent2 != null ? parent2.getClass().getSimpleName() : null);
                sb2.append(sb3.toString());
                System.out.println((Object) sb2.toString());
                if (eVar.g()) {
                    eVar.a().add(string);
                }
            }
        }

        public static void U(ItemAHEHolder itemAHEHolder, AHEngine aHEngine, AHERootView aHERootView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1496602117")) {
                iSurgeon.surgeon$dispatch("1496602117", new Object[]{itemAHEHolder, aHEngine, aHERootView});
                return;
            }
            i.f(aHERootView, "$rootView");
            if (itemAHEHolder.a.isShown()) {
                aHEngine.F(aHERootView);
            }
        }

        public final void V() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1253165443")) {
                iSurgeon.surgeon$dispatch("-1253165443", new Object[]{this});
                return;
            }
            b bVar = this.d;
            if (bVar == null) {
                return;
            }
            W(bVar, true);
        }

        /* JADX WARN: Code duplicated, block: B:108:0x0348  */
        /* JADX WARN: Code duplicated, block: B:111:0x0359  */
        /* JADX WARN: Code duplicated, block: B:112:0x035c  */
        /* JADX WARN: Code duplicated, block: B:114:0x0360  */
        /* JADX WARN: Code duplicated, block: B:115:0x0368  */
        /* JADX WARN: Code duplicated, block: B:121:0x037b  */
        /* JADX WARN: Code duplicated, block: B:124:0x0383  */
        /* JADX WARN: Code duplicated, block: B:125:0x0386  */
        /* JADX WARN: Code duplicated, block: B:128:0x038d  */
        /* JADX WARN: Code duplicated, block: B:129:0x0390  */
        /* JADX WARN: Code duplicated, block: B:139:0x0411  */
        /* JADX WARN: Code duplicated, block: B:147:0x0457  */
        /* JADX WARN: Code duplicated, block: B:149:0x0469  */
        /* JADX WARN: Code duplicated, block: B:150:0x0472  */
        /* JADX WARN: Code duplicated, block: B:153:0x047c  */
        /* JADX WARN: Code duplicated, block: B:154:0x0481  */
        /* JADX WARN: Code duplicated, block: B:157:0x04bc  */
        /* JADX WARN: Code duplicated, block: B:158:0x04c5  */
        /* JADX WARN: Code duplicated, block: B:161:0x04cf  */
        /* JADX WARN: Code duplicated, block: B:164:0x0506  */
        /* JADX WARN: Instruction removed from duplicated block: B:139:0x0411, please report this as an issue */
        public final void W(b bVar, boolean z) {
            Throwable th;
            f0 f0VarD;
            AHERootView aHERootView;
            JSONObject jSONObject;
            ItemAHEHolder itemAHEHolder;
            String str;
            f0 f0VarX;
            String string;
            Object obj;
            JSONObject jSONObject2;
            String string2;
            boolean zEquals;
            WhiteScreenMonitor.SourceType sourceType;
            ViewGroup.LayoutParams layoutParams;
            int i;
            ViewGroup.LayoutParams layoutParams2;
            int i2;
            vw.e eVar;
            Boolean boolValueOf;
            h hVarA;
            String string3;
            Boolean boolValueOf2;
            FloorListModule$onCreate$delegate$1 floorListModule$onCreate$delegate$1;
            JSONObject fields;
            Object obj2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1895425050")) {
                iSurgeon.surgeon$dispatch("1895425050", new Object[]{this, bVar, Boolean.valueOf(z)});
                return;
            }
            if (this.j) {
                X();
            }
            JSONObject jSONObjectN0 = bVar.N0();
            if (jSONObjectN0 == null) {
                if (vw.e.a.f()) {
                    StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                    sb.append("[AHEDelegate] updateFlow ABORT cellData=null floor=" + bVar.getFloorName());
                    System.out.println((Object) sb.toString());
                    return;
                }
                return;
            }
            ItemAHEDelegate itemAHEDelegate = ItemAHEDelegate.this;
            x0 x0Var = itemAHEDelegate.a;
            AHEngine aHEngineH = x0Var.h();
            if (aHEngineH == null) {
                if (vw.e.a.f()) {
                    StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                    sb2.append("[AHEDelegate] updateFlow ABORT engine=null floor=" + bVar.getFloorName());
                    System.out.println((Object) sb2.toString());
                    return;
                }
                return;
            }
            this.f = bVar.getFloorName();
            IDMComponent iDMComponentO0 = bVar.O0();
            boolean zA = i.a((iDMComponentO0 == null || (fields = iDMComponentO0.getFields()) == null || (obj2 = fields.get("isFromCache")) == null) ? null : obj2.toString(), "true");
            this.i = zA;
            MeasureFrameLayout measureFrameLayout = this.a;
            if (zA) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                (InstrumentAPI.support(iSurgeon2, "-1565630670") ? (d) iSurgeon2.surgeon$dispatch("-1565630670", new Object[]{this}) : (d) this.b.getValue()).a(measureFrameLayout, bVar);
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                (InstrumentAPI.support(iSurgeon3, "433128973") ? (d) iSurgeon3.surgeon$dispatch("433128973", new Object[]{this}) : (d) this.c.getValue()).a(measureFrameLayout, bVar);
            }
            long jV = ItemAHEDelegate.v(itemAHEDelegate, bVar.U0());
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            aHETemplateItem.name = bVar.S0();
            aHETemplateItem.version = jV;
            aHETemplateItem.templateUrl = bVar.T0();
            l lVar = l.a;
            AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
            AHERootView aHERootView2 = this.e;
            ItemAHEDelegate.u(itemAHEDelegate, this, aHETemplateItem);
            if (aHERootView2 == null || z) {
                if (vw.e.a.f()) {
                    System.out.println((Object) "HomeFlowLog_New: [AHEDelegate] updateFlow createView new AHE view");
                }
                try {
                    f0VarD = x0Var.d(measureFrameLayout.getContext(), measureFrameLayout, aHETemplateItemF);
                    jSONObjectN0 = jSONObjectN0;
                } catch (Throwable th2) {
                    if (vw.e.a.f()) {
                        StringBuilder sb3 = new StringBuilder("HomeFlowLog_New: ");
                        th = th2;
                        sb3.append("[AHEDelegate] updateFlow createView THREW " + this.f + ": " + th.getClass().getSimpleName() + ": " + th.getMessage());
                        System.out.println((Object) sb3.toString());
                    } else {
                        th = th2;
                    }
                    th.printStackTrace();
                    f0VarD = null;
                }
                if ((f0VarD != null ? (AHERootView) f0VarD.a : null) == null) {
                    if (vw.e.a.f()) {
                        StringBuilder sb4 = new StringBuilder("HomeFlowLog_New: ");
                        StringBuilder sb5 = new StringBuilder("[AHEDelegate] updateFlow ABORT createView null !!! floor=");
                        sb5.append(this.f);
                        sb5.append(" hasError=");
                        sb5.append(f0VarD != null ? Boolean.valueOf(f0VarD.c()) : null);
                        sb5.append(" err=");
                        sb5.append(f0VarD != null ? f0VarD.a() : null);
                        sb4.append(sb5.toString());
                        System.out.println((Object) sb4.toString());
                        return;
                    }
                    return;
                }
                aHERootView2 = (AHERootView) f0VarD.a;
                this.e = aHERootView2;
                measureFrameLayout.removeAllViews();
                measureFrameLayout.addView((View) aHERootView2, new ViewGroup.LayoutParams(-1, -2));
            } else {
                jSONObjectN0 = jSONObjectN0;
            }
            AHERootView aHERootView3 = aHERootView2;
            if (aHERootView3 == null) {
                return;
            }
            AHERenderOptions aHERenderOptionsA = new AHERenderOptions.a().k(o6.d.f()).c(o6.d.e()).j(itemAHEDelegate.x()).a();
            LinkedHashMap linkedHashMap = itemAHEDelegate.i;
            String str2 = aHETemplateItem.name;
            i.e(str2, "templateItem.name");
            linkedHashMap.put(str2, aHETemplateItem);
            if (itemAHEDelegate.d == null || !vw.e.a.d()) {
                JSONObject jSONObject3 = jSONObjectN0;
                aHERootView = aHERootView3;
                jSONObject = jSONObject3;
                itemAHEHolder = this;
                str = " hasError=";
            } else {
                JSONObject jSONObject4 = jSONObjectN0;
                itemAHEHolder = this;
                str = " hasError=";
                jSONObject = jSONObjectN0;
                aHERootView = aHERootView3;
                aHERenderOptionsA.o(new a(aHERootView3, jSONObject, jSONObject4, itemAHEHolder, getBindingAdapterPosition(), itemAHEDelegate));
            }
            try {
                f0VarX = aHEngineH.X(measureFrameLayout.getContext(), aHERootView, aHETemplateItemF, "true".equals(jSONObject.getString("aheNeedRefresh")) ? new JSONObject(jSONObject) : jSONObject, itemAHEHolder.getBindingAdapterPosition(), aHERenderOptionsA);
            } catch (Throwable th3) {
                if (vw.e.a.f()) {
                    StringBuilder sb6 = new StringBuilder("HomeFlowLog_New: ");
                    sb6.append("[AHEDelegate] renderTemplate THREW " + itemAHEHolder.f + ": " + th3.getClass().getSimpleName() + ": " + th3.getMessage());
                    System.out.println((Object) sb6.toString());
                }
                th3.printStackTrace();
                f0VarX = null;
            }
            tw.a.a.a(aHERootView, jSONObject);
            l lVar2 = l.a;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon4, "523325910")) {
                JSONObject jSONObject5 = jSONObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                String string4 = jSONObject5 != null ? jSONObject5.getString("backgroundColor") : null;
                if (string4 == null || w.E(string4)) {
                    aHERootView.setBackgroundColor(0);
                } else {
                    aHERootView.setBackgroundColor(vw.a.a.a(string4));
                }
                mw.b bVar2 = mw.b.a;
                string = jSONObject.getString("id");
                if (string == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
                bVar2.a(aHERootView.getAHETemplateItem(), jSONObject, string);
                obj = jSONObject.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                if (obj instanceof JSONObject) {
                    jSONObject2 = (JSONObject) obj;
                } else {
                    jSONObject2 = null;
                }
                if (jSONObject2 != null) {
                    string2 = jSONObject2.getString("renderFlow");
                } else {
                    string2 = null;
                }
                zEquals = "snapShot".equals(string2);
                if (!itemAHEHolder.i || zEquals) {
                    sourceType = WhiteScreenMonitor.SourceType.CACHE;
                } else {
                    sourceType = WhiteScreenMonitor.SourceType.NETWORK;
                }
                layoutParams = aHERootView.getLayoutParams();
                if (layoutParams != null) {
                    i = layoutParams.width;
                } else {
                    i = 0;
                }
                layoutParams2 = aHERootView.getLayoutParams();
                if (layoutParams2 != null) {
                    i2 = layoutParams2.height;
                } else {
                    i2 = 0;
                }
                if (f0VarX == null && f0VarX.c()) {
                    yb0.a.a.e(aHERootView.getAHETemplateItem(), x0Var.b());
                    WhiteScreenMonitor.a.a(itemAHEHolder.f + '|' + i + '|' + i2 + '|' + itemAHEHolder.i, "Render error: " + f0VarX.a(), sourceType);
                    q40.b bVar3 = q40.b.a;
                    bVar3.a(zEquals ? bVar3.f() : bVar3.e(), "simpleBindRenderError", itemAHEHolder.f + ' ' + f0VarX.a());
                } else {
                    WhiteScreenMonitor.a.b(itemAHEHolder.f + '|' + i + '|' + i2 + '|' + itemAHEHolder.i + '|' + aHERootView.getChildCount(), sourceType);
                }
                itemAHEHolder.d = bVar;
                if (!itemAHEHolder.i && (floorListModule$onCreate$delegate$1 = itemAHEDelegate.e) != null) {
                    floorListModule$onCreate$delegate$1.invoke();
                }
                eVar = vw.e.a;
                if (eVar.f()) {
                    StringBuilder sb7 = new StringBuilder("[AHEDelegate] simpleBind OK floor=");
                    sb7.append(itemAHEHolder.f);
                    sb7.append(str);
                    if (f0VarX != null) {
                        boolValueOf = Boolean.valueOf(f0VarX.c());
                    } else {
                        boolValueOf = null;
                    }
                    sb7.append(boolValueOf);
                    sb7.append(" err=");
                    if (f0VarX != null) {
                        hVarA = f0VarX.a();
                    } else {
                        hVarA = null;
                    }
                    sb7.append(hVarA);
                    sb7.append(" isFromCache=");
                    sb7.append(itemAHEHolder.i);
                    sb7.append(" isSnapShowFlow=");
                    sb7.append(zEquals);
                    sb7.append(" itemFrameChildren=");
                    sb7.append(r17.getChildCount());
                    string3 = sb7.toString();
                    StringBuilder sb8 = new StringBuilder("HomeFlowLog_New: ");
                    StringBuilder sb9 = new StringBuilder("[AHEDelegate] simpleBind OK floor=");
                    sb9.append(itemAHEHolder.f);
                    sb9.append(str);
                    if (f0VarX != null) {
                        boolValueOf2 = Boolean.valueOf(f0VarX.c());
                    } else {
                        boolValueOf2 = null;
                    }
                    sb9.append(boolValueOf2);
                    sb9.append(" err=");
                    sb9.append(f0VarX != null ? f0VarX.a() : null);
                    sb9.append(" isFromCache=");
                    sb9.append(itemAHEHolder.i);
                    sb9.append(" isSnapShowFlow=");
                    sb9.append(zEquals);
                    sb9.append(" itemFrameChildren=");
                    sb9.append(r17.getChildCount());
                    sb8.append(sb9.toString());
                    System.out.println((Object) sb8.toString());
                    if (eVar.g()) {
                        eVar.a().add(string3);
                    }
                }
                r17.post(new j(itemAHEHolder, aHERootView, 2));
            }
            iSurgeon4.surgeon$dispatch("523325910", new Object[]{itemAHEHolder, jSONObject, aHERootView});
            mw.b bVar4 = mw.b.a;
            string = jSONObject.getString("id");
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            bVar4.a(aHERootView.getAHETemplateItem(), jSONObject, string);
            obj = jSONObject.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
            if (obj instanceof JSONObject) {
                jSONObject2 = (JSONObject) obj;
            } else {
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                string2 = jSONObject2.getString("renderFlow");
            } else {
                string2 = null;
            }
            zEquals = "snapShot".equals(string2);
            if (itemAHEHolder.i) {
                sourceType = WhiteScreenMonitor.SourceType.CACHE;
            } else {
                sourceType = WhiteScreenMonitor.SourceType.CACHE;
            }
            layoutParams = aHERootView.getLayoutParams();
            if (layoutParams != null) {
                i = layoutParams.width;
            } else {
                i = 0;
            }
            layoutParams2 = aHERootView.getLayoutParams();
            if (layoutParams2 != null) {
                i2 = layoutParams2.height;
            } else {
                i2 = 0;
            }
            if (f0VarX == null) {
                WhiteScreenMonitor.a.b(itemAHEHolder.f + '|' + i + '|' + i2 + '|' + itemAHEHolder.i + '|' + aHERootView.getChildCount(), sourceType);
            } else {
                WhiteScreenMonitor.a.b(itemAHEHolder.f + '|' + i + '|' + i2 + '|' + itemAHEHolder.i + '|' + aHERootView.getChildCount(), sourceType);
            }
            itemAHEHolder.d = bVar;
            if (!itemAHEHolder.i) {
                floorListModule$onCreate$delegate$1.invoke();
            }
            eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sb10 = new StringBuilder("[AHEDelegate] simpleBind OK floor=");
                sb10.append(itemAHEHolder.f);
                sb10.append(str);
                if (f0VarX != null) {
                    boolValueOf = Boolean.valueOf(f0VarX.c());
                } else {
                    boolValueOf = null;
                }
                sb10.append(boolValueOf);
                sb10.append(" err=");
                if (f0VarX != null) {
                    hVarA = f0VarX.a();
                } else {
                    hVarA = null;
                }
                sb10.append(hVarA);
                sb10.append(" isFromCache=");
                sb10.append(itemAHEHolder.i);
                sb10.append(" isSnapShowFlow=");
                sb10.append(zEquals);
                sb10.append(" itemFrameChildren=");
                sb10.append(r17.getChildCount());
                string3 = sb10.toString();
                StringBuilder sb11 = new StringBuilder("HomeFlowLog_New: ");
                StringBuilder sb12 = new StringBuilder("[AHEDelegate] simpleBind OK floor=");
                sb12.append(itemAHEHolder.f);
                sb12.append(str);
                if (f0VarX != null) {
                    boolValueOf2 = Boolean.valueOf(f0VarX.c());
                } else {
                    boolValueOf2 = null;
                }
                sb12.append(boolValueOf2);
                sb12.append(" err=");
                sb12.append(f0VarX != null ? f0VarX.a() : null);
                sb12.append(" isFromCache=");
                sb12.append(itemAHEHolder.i);
                sb12.append(" isSnapShowFlow=");
                sb12.append(zEquals);
                sb12.append(" itemFrameChildren=");
                sb12.append(r17.getChildCount());
                sb11.append(sb12.toString());
                System.out.println((Object) sb11.toString());
                if (eVar.g()) {
                    eVar.a().add(string3);
                }
            }
            r17.post(new j(itemAHEHolder, aHERootView, 2));
        }

        public final void X() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1813475047")) {
                iSurgeon.surgeon$dispatch("-1813475047", new Object[]{this});
                return;
            }
            AHESnapshotImageView aHESnapshotImageView = this.k;
            if (aHESnapshotImageView != null) {
                this.a.post(new androidx.lifecycle.j(aHESnapshotImageView, this, 5));
            }
            this.j = false;
        }

        public final void Y(AHERootView aHERootView, boolean z) {
            kv1.l<Boolean, l> lVarB;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-124839933")) {
                iSurgeon.surgeon$dispatch("-124839933", new Object[]{this, aHERootView, Boolean.valueOf(z)});
                return;
            }
            if (z == this.l) {
                return;
            }
            ItemAHEDelegate itemAHEDelegate = ItemAHEDelegate.this;
            AHEngine aHEngineH = itemAHEDelegate.a.h();
            if (aHEngineH == null) {
                return;
            }
            JSONObject data = aHERootView.getData();
            boolean zA = g.a(data != null ? data.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS) : null, "stickyFloorObserver");
            try {
                if (z) {
                    aHEngineH.F(aHERootView);
                } else {
                    aHEngineH.H(aHERootView);
                }
                b bVar = this.d;
                if (bVar != null) {
                    String strA = uv.a.b.a(bVar);
                    if (z) {
                        itemAHEDelegate.w().c(strA).a(aHERootView);
                    } else {
                        itemAHEDelegate.w().c(strA).c(aHERootView);
                    }
                }
                if (zA && (lVarB = itemAHEDelegate.w().b()) != null) {
                    lVarB.invoke(Boolean.valueOf(true ^ z));
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            this.l = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v10, types: [android.view.View, com.aliexpress.component.ahe.snapshot.view.AHESnapshotImageView] */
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
        @Override // com.aliexpress.anc.core.container.vh.ANCHolder
        public final void onBind(dt.a aVar) {
            JSONObject jSONObjectN0;
            Object obj;
            boolean zBooleanValue = true;
            b bVar = (b) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1810814780")) {
                iSurgeon.surgeon$dispatch("1810814780", new Object[]{this, bVar});
                return;
            }
            if (bVar == null) {
                return;
            }
            if (i.a(bVar.P0(), "snapShot")) {
                mw.b.a.b(bVar.isSnapShot() ? "SP" : "AHE");
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-447926783")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-447926783", new Object[]{this, bVar})).booleanValue();
            } else {
                String string = (!bVar.isSnapShot() || (jSONObjectN0 = bVar.N0()) == null) ? null : jSONObjectN0.getString("filePath");
                if (string == null || string.length() == 0) {
                    zBooleanValue = false;
                } else {
                    d dVar = new d();
                    MeasureFrameLayout measureFrameLayout = this.a;
                    dVar.a(measureFrameLayout, bVar);
                    this.j = true;
                    if (this.k == null) {
                        measureFrameLayout.removeAllViews();
                        Context context = measureFrameLayout.getContext();
                        i.e(context, "itemFrame.context");
                        ?? aHESnapshotImageView = new AHESnapshotImageView(context);
                        ItemAHEDelegate itemAHEDelegate = ItemAHEDelegate.this;
                        c cVar = itemAHEDelegate.d;
                        aHESnapshotImageView.setActionInterface(cVar != null ? cVar.l() : null);
                        aHESnapshotImageView.setDisplayListener(new com.aliexpress.android.aehome.modules.floorList.ui.a(itemAHEDelegate));
                        measureFrameLayout.addView(aHESnapshotImageView);
                        this.k = aHESnapshotImageView;
                    }
                    AHESnapshotImageView aHESnapshotImageView2 = this.k;
                    if (aHESnapshotImageView2 != null) {
                        aHESnapshotImageView2.setImageModel(bVar.N0());
                    }
                    vw.e eVar = vw.e.a;
                    if (eVar.f()) {
                        String str = "bind snapshot " + bVar.getFloorName() + ", filePath=" + string;
                        StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                        sb.append("bind snapshot " + bVar.getFloorName() + ", filePath=" + string);
                        System.out.println((Object) sb.toString());
                        if (eVar.g()) {
                            eVar.a().add(str);
                        }
                    }
                }
            }
            if (zBooleanValue) {
                return;
            }
            try {
                W(bVar, false);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                q40.b bVar2 = q40.b.a;
                bVar2.a(bVar2.g(), "aheBind", th2.getMessage());
            }
        }

        @Override // com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
        public final void onViewWillAppear() {
            final AHEngine aHEngineH;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1796974120")) {
                iSurgeon.surgeon$dispatch("1796974120", new Object[]{this});
                return;
            }
            super.onViewWillAppear();
            AHESnapshotImageView aHESnapshotImageView = this.k;
            if (aHESnapshotImageView != null) {
                aHESnapshotImageView.onAppear();
            }
            final AHERootView aHERootView = this.e;
            if (aHERootView == null || (aHEngineH = ItemAHEDelegate.this.a.h()) == null) {
                return;
            }
            this.a.post(new Runnable() { // from class: yv.a
                @Override // java.lang.Runnable
                public final void run() {
                    ItemAHEDelegate.ItemAHEHolder.U(this.a, aHEngineH, aHERootView);
                }
            });
        }

        @Override // com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
        public final void onViewWillDisappear() {
            AHEngine aHEngineH;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-288706678")) {
                iSurgeon.surgeon$dispatch("-288706678", new Object[]{this});
                return;
            }
            super.onViewWillDisappear();
            AHERootView aHERootView = this.e;
            if (aHERootView == null || (aHEngineH = ItemAHEDelegate.this.a.h()) == null) {
                return;
            }
            aHEngineH.H(aHERootView);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0084  */
        /* JADX WARN: Code duplicated, block: B:41:0x0087  */
        @Override // com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
        public final void onVisibleChanged(boolean z) {
            AHEngine aHEngineH;
            String floorVersion;
            AHESnapshotImageView aHESnapshotImageView;
            boolean zBooleanValue = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-47272958")) {
                iSurgeon.surgeon$dispatch("-47272958", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            super.onVisibleChanged(z);
            if (z && (aHESnapshotImageView = this.k) != null) {
                aHESnapshotImageView.onAppear();
            }
            AHERootView aHERootView = this.e;
            if (aHERootView == null || (aHEngineH = ItemAHEDelegate.this.a.h()) == null) {
                return;
            }
            if (z) {
                if (this.h) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1885293150")) {
                        zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1885293150", new Object[]{this})).booleanValue();
                    } else {
                        vw.i iVar = vw.i.a;
                        b bVar = this.d;
                        if (iVar.a(bVar != null ? bVar.getFloorVersion() : null)) {
                            b bVar2 = this.d;
                            if (bVar2 == null || (floorVersion = bVar2.getFloorVersion()) == null) {
                                zBooleanValue = true;
                            } else {
                                long j = this.g;
                                Long lI = s.i(floorVersion);
                                if (lI == null || j != lI.longValue()) {
                                    zBooleanValue = true;
                                }
                            }
                        }
                    }
                    if (zBooleanValue) {
                        this.h = true;
                        aHEngineH.F(aHERootView);
                    }
                } else {
                    this.h = true;
                    aHEngineH.F(aHERootView);
                }
                Y(aHERootView, true);
            } else {
                Y(aHERootView, false);
            }
            AHETemplateItem aHETemplateItem = aHERootView.getAHETemplateItem();
            this.g = aHETemplateItem != null ? aHETemplateItem.version : 0L;
        }
    }

    public ItemAHEDelegate(@NotNull x0 x0Var, @NotNull uv.a aVar, @Nullable com.aliexpress.component.ahe.event.a aVar2, @Nullable c cVar, @Nullable FloorListModule$onCreate$delegate$1 floorListModule$onCreate$delegate$1) {
        i.f(aVar, "holderDelegate");
        this.a = x0Var;
        this.b = aVar;
        this.c = aVar2;
        this.d = cVar;
        this.e = floorListModule$onCreate$delegate$1;
        this.g = x40.c.a.i("enableHolderRefresh", true);
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1698751796")) {
            iSurgeon.surgeon$dispatch("-1698751796", new Object[]{this});
        } else {
            x0Var.h().d(new yv.b(this));
        }
    }

    public static void s(ItemAHEHolder itemAHEHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-41505355")) {
            iSurgeon.surgeon$dispatch("-41505355", new Object[]{itemAHEHolder});
        } else {
            itemAHEHolder.V();
        }
    }

    public static final void t(ItemAHEDelegate itemAHEDelegate, List list) {
        itemAHEDelegate.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "878172589")) {
            iSurgeon.surgeon$dispatch("878172589", new Object[]{itemAHEDelegate, list});
            return;
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        LinkedHashSet<ItemAHEHolder> linkedHashSet = new LinkedHashSet();
        synchronized (itemAHEDelegate.h) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AHETemplateItem aHETemplateItem = (AHETemplateItem) it.next();
                    for (Map.Entry entry : itemAHEDelegate.h.entrySet()) {
                        List listM = w.M((CharSequence) entry.getKey(), new String[]{"_"}, 0, 6);
                        if (listM.size() > 1 && i.a(listM.get(0), aHETemplateItem.name) && aHETemplateItem.version >= Long.parseLong((String) listM.get(1))) {
                            Iterator it2 = ((Iterable) entry.getValue()).iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add((ItemAHEHolder) it2.next());
                            }
                        }
                    }
                }
                l lVar = l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        for (ItemAHEHolder itemAHEHolder : linkedHashSet) {
            View view = ((RecyclerView.ViewHolder) itemAHEHolder).itemView;
            if (view != null) {
                view.post(new o(itemAHEHolder, 9));
            }
        }
    }

    public static final void u(ItemAHEDelegate itemAHEDelegate, ItemAHEHolder itemAHEHolder, AHETemplateItem aHETemplateItem) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "941919152")) {
            iSurgeon.surgeon$dispatch("941919152", new Object[]{itemAHEDelegate, itemAHEHolder, aHETemplateItem});
            return;
        }
        String str = aHETemplateItem.name;
        long j = aHETemplateItem.version;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1418243154")) {
            string = (String) iSurgeon2.surgeon$dispatch("-1418243154", new Object[]{itemAHEDelegate, str, Long.valueOf(j)});
        } else {
            StringBuilder sb = new StringBuilder();
            if (str == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            sb.append(str);
            sb.append('_');
            sb.append(j);
            string = sb.toString();
        }
        synchronized (itemAHEDelegate.h) {
            try {
                LinkedHashMap linkedHashMap = itemAHEDelegate.h;
                Object linkedHashSet = linkedHashMap.get(string);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    linkedHashMap.put(string, linkedHashSet);
                }
                ((Set) linkedHashSet).add(itemAHEHolder);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final long v(ItemAHEDelegate itemAHEDelegate, String str) {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "44158975")) {
            return ((Long) iSurgeon.surgeon$dispatch("44158975", new Object[]{itemAHEDelegate, str})).longValue();
        }
        if (str.length() == 0 || (lI = s.i(w.T('.', str, str))) == null) {
            return 0L;
        }
        return lI.longValue();
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<b> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1820471873")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("1820471873", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        i.e(context, "parent.context");
        MeasureFrameLayout measureFrameLayout = new MeasureFrameLayout(context);
        measureFrameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            String str = "[AHEDelegate] create holder parent=" + viewGroup.getClass().getSimpleName() + '@' + viewGroup.getWidth() + 'x' + viewGroup.getHeight();
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[AHEDelegate] create holder parent=" + viewGroup.getClass().getSimpleName() + '@' + viewGroup.getWidth() + 'x' + viewGroup.getHeight());
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
        return new ItemAHEHolder(measureFrameLayout);
    }

    @NotNull
    public final uv.a w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1011448110") ? (uv.a) iSurgeon.surgeon$dispatch("1011448110", new Object[]{this}) : this.b;
    }

    @Nullable
    public final com.aliexpress.component.ahe.event.a x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1648435328") ? (com.aliexpress.component.ahe.event.a) iSurgeon.surgeon$dispatch("-1648435328", new Object[]{this}) : this.c;
    }
}
