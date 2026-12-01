package com.aliexpress.android.aeaicart.viewmodel.floor;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean f;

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
    public final void b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-942070475")) {
            iSurgeon.surgeon$dispatch("-942070475", new Object[]{this});
            return;
        }
        try {
            HashMap map = new HashMap();
            JSONObject fields = getData().getFields();
            map.put("group_type", fields != null ? fields.getString("ceilingTag") : null);
            V0();
            map.put("filter_type", InitSecurityBridge.BLANK_STRING);
            map.put("spmc", "addon_cart_bundle");
            String strW0 = W0();
            if (strW0 == null) {
                strW0 = "app_cart_filter_item_recommend_component";
            }
            N0(strW0, "addon", "addon_cart_bundle", map);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Nullable
    public final JSONObject c1() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1934637546")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1934637546", new Object[]{this});
        }
        try {
            JSONObject fields = getData().getFields();
            obj = Result.constructor-impl(fields != null ? fields.getJSONObject("cart2FusionParams") : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final boolean d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "351564775") ? ((Boolean) iSurgeon.surgeon$dispatch("351564775", new Object[]{this})).booleanValue() : this.f;
    }

    public final void e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "65923677")) {
            iSurgeon.surgeon$dispatch("65923677", new Object[]{this, Boolean.FALSE});
        } else {
            this.f = false;
        }
    }

    @Nullable
    public final String getTitle() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-470846190")) {
            return (String) iSurgeon.surgeon$dispatch("-470846190", new Object[]{this});
        }
        try {
            JSONObject fields = getData().getFields();
            obj = Result.constructor-impl(fields != null ? fields.getString("title") : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Override // com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final boolean isScrollable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460361309")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1460361309", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
