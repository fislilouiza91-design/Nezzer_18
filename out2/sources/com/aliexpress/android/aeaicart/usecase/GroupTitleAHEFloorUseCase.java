package com.aliexpress.android.aeaicart.usecase;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.beans.DialogBean;
import com.aliexpress.android.aeaicart.ui.widget.combineorder.CombineProgressBar;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class GroupTitleAHEFloorUseCase extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent b;

    @NotNull
    public final GroupTitleAHEFloorUseCase$dialogFactory$1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupTitleAHEFloorUseCase(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull lu.b bVar) {
        super(bVar);
        kotlin.jvm.internal.i.f(iGalaxyComponent, "component");
        this.b = iGalaxyComponent;
        this.c = GroupTitleAHEFloorUseCase$dialogFactory$1.INSTANCE;
    }

    public final void b(@NotNull String str, @Nullable JSONObject jSONObject, @Nullable Context context, @Nullable ke.f fVar) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1146151858")) {
            iSurgeon.surgeon$dispatch("1146151858", new Object[]{this, str, jSONObject, context, fVar});
            return;
        }
        int iHashCode = str.hashCode();
        IGalaxyComponent iGalaxyComponent = this.b;
        if (iHashCode == 92660288) {
            if (str.equals("addon")) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "313170976")) {
                    iSurgeon2.surgeon$dispatch("313170976", new Object[]{this, jSONObject, context, fVar});
                    return;
                }
                if (context == null) {
                    return;
                }
                String string2 = jSONObject != null ? jSONObject.getString("actionUrl") : null;
                if (string2 == null || string2.length() == 0) {
                    return;
                }
                JSONObject fields = iGalaxyComponent.getFields();
                wu.d.j(wu.d.a, fVar, "Click_group_title_atmosphere", i0.k(new Pair[]{new Pair("group_type", fields != null ? fields.getString("ceilingTag") : null)}), null, 24);
                Nav.d(context).z(string2);
                return;
            }
            return;
        }
        if (iHashCode != 193236707) {
            if (iHashCode == 408480801 && str.equals("titleCommentary")) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "2020769153")) {
                    iSurgeon3.surgeon$dispatch("2020769153", new Object[]{this, jSONObject, context, fVar});
                    return;
                }
                if (context == null) {
                    return;
                }
                String string3 = jSONObject != null ? jSONObject.getString("title") : null;
                String string4 = jSONObject != null ? jSONObject.getString("content") : null;
                if ((string3 == null || string3.length() == 0) && (string4 == null || string4.length() == 0)) {
                    return;
                }
                DialogBean dialogBean = new DialogBean();
                dialogBean.tittle = string3;
                dialogBean.contentText = string4;
                dialogBean.buttonText = jSONObject != null ? jSONObject.getString("confirmText") : null;
                if (jSONObject == null || (string = jSONObject.getString("confirmColor")) == null) {
                    string = CombineProgressBar.END_COLOR;
                }
                dialogBean.buttonColor = string;
                ((com.aliexpress.android.aeaicart.ui.dialog.d) this.c.invoke(context, dialogBean)).a();
                JSONObject fields2 = iGalaxyComponent.getFields();
                wu.d.j(wu.d.a, fVar, "Click_group_title_explanation", i0.k(new Pair[]{new Pair("group_type", fields2 != null ? fields2.getString("ceilingTag") : null)}), null, 24);
                return;
            }
            return;
        }
        if (str.equals("selectGroup")) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "677461259")) {
                iSurgeon4.surgeon$dispatch("677461259", new Object[]{this, jSONObject, fVar});
                return;
            }
            lu.b bVarA = a();
            if (bVarA == null) {
                return;
            }
            Boolean bool = jSONObject != null ? jSONObject.getBoolean("isSelected") : null;
            if (bool == null) {
                return;
            }
            iGalaxyComponent.record();
            iGalaxyComponent.writeFields("operationType", "CHECKBOX");
            JSONObject fields3 = iGalaxyComponent.getFields();
            JSONObject jSONObject2 = fields3 != null ? fields3.getJSONObject("checkbox") : null;
            if (jSONObject2 != null) {
                jSONObject2.put("selected", bool);
            }
            iGalaxyComponent.writeFields("checkbox", jSONObject2);
            bVarA.c().a("async", i0.k(new Pair[]{new Pair("action", "select_group"), new Pair("asyncObject", iGalaxyComponent), new Pair("asyncParam", i0.k(new Pair[]{new Pair("checkbox", jSONObject2), new Pair("operationType", "CHECKBOX")}))}));
            EventCenter eventCenterB = EventCenter.b();
            EventType eventTypeBuild = EventType.build("AHE_PRODUCT_REFRESH_EVENT", 10000001);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("groupTitle", Boolean.TRUE);
            kotlin.l lVar = kotlin.l.a;
            eventCenterB.d(EventBean.build(eventTypeBuild, jSONObject3));
            bVarA.c().a("refresh_summary", null);
        }
    }
}
