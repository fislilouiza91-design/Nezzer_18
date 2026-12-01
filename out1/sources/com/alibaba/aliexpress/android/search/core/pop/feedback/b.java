package com.alibaba.aliexpress.android.search.core.pop.feedback;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.module.service.IAdcService;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f7124a = new b();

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
    public final void a(@NotNull rb.b bVar) {
        AHEWidgetNode aHEWidgetNodeQueryWidgetNodeByUserId;
        WeakReference<View> wRView;
        View view;
        Object tag;
        ViewGroup viewGroupD;
        Object tag2;
        w8.a<?> aVarK0;
        w9.b searchResult;
        CopyOnWriteArrayList<com.aliexpress.anc.core.container.vm.n> cellsAllData;
        w8.a<?> aVarK1;
        w9.b searchResult2;
        CopyOnWriteArrayList<com.aliexpress.anc.core.container.vm.n> cellsAllData2;
        int dimensionPixelSize = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-599548406")) {
            iSurgeon.surgeon$dispatch("-599548406", new Object[]{this, bVar});
            return;
        }
        try {
            JSONObject jSONObjectA = bVar.a();
            String string = jSONObjectA != null ? jSONObjectA.getString("feedbackType") : null;
            String string2 = jSONObjectA != null ? jSONObjectA.getString("productId") : null;
            if (!kotlin.text.t.m(string, "LikeItem", false)) {
                AHERootView aHERootViewT = bVar.c().T();
                if (aHERootViewT != null && (tag = aHERootViewT.getTag(2131365169)) != null) {
                    if ((tag instanceof BaseAHEViewHolder) && (aVarK1 = ((BaseAHEViewHolder) tag).k0()) != null && (searchResult2 = aVarK1.getSearchResult()) != null && (cellsAllData2 = searchResult2.getCellsAllData()) != null && jSONObjectA != null) {
                        w8.a<?> aVarK2 = ((BaseAHEViewHolder) tag).k0();
                        kotlin.jvm.internal.i.d(aVarK2, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.core.net.bean.AENSearchBaseViewModel");
                        jSONObjectA.put("index", (Object) Integer.valueOf(cellsAllData2.indexOf(aVarK2)));
                    }
                    if ((tag instanceof com.alibaba.aliexpress.android.search.core.ahe.holder.e) && (viewGroupD = ((com.alibaba.aliexpress.android.search.core.ahe.holder.e) tag).d()) != null && (tag2 = viewGroupD.getTag(2131365169)) != null && (tag2 instanceof BaseAHEViewHolder)) {
                        if ((((BaseAHEViewHolder) tag2).k0() != null) && (aVarK0 = ((BaseAHEViewHolder) tag2).k0()) != null && (searchResult = aVarK0.getSearchResult()) != null && (cellsAllData = searchResult.getCellsAllData()) != null && jSONObjectA != null) {
                            w8.a<?> aVarK3 = ((BaseAHEViewHolder) tag2).k0();
                            kotlin.jvm.internal.i.d(aVarK3, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.core.net.bean.AENSearchBaseViewModel");
                            jSONObjectA.put("index", (Object) Integer.valueOf(cellsAllData.indexOf(aVarK3)));
                        }
                    }
                }
                AHERootView aHERootViewT2 = bVar.c().T();
                if (aHERootViewT2 != null) {
                    int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 5.0f);
                    int iA2 = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 42.0f);
                    AHEWidgetNode flattenWidgetNode = aHERootViewT2.getFlattenWidgetNode();
                    if (flattenWidgetNode != null && (aHEWidgetNodeQueryWidgetNodeByUserId = flattenWidgetNode.queryWidgetNodeByUserId("dislikeWrapperIcon")) != null && (wRView = aHEWidgetNodeQueryWidgetNodeByUserId.getWRView()) != null && (view = wRView.get()) != null) {
                        int[] iArr = new int[2];
                        float[] fArr = new float[2];
                        view.getLocationOnScreen(iArr);
                        fArr[0] = (iArr[0] + (view.getMeasuredWidth() / 2)) / wa0.c.d();
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "176865404")) {
                            dimensionPixelSize = ((Integer) iSurgeon2.surgeon$dispatch("176865404", new Object[]{f7124a})).intValue();
                        } else {
                            Resources system = Resources.getSystem();
                            int identifier = system.getIdentifier("navigation_bar_height", Constants.DefType.DEF_TYPE_DIMEN, "android");
                            if (identifier != 0) {
                                dimensionPixelSize = system.getDimensionPixelSize(identifier);
                            }
                        }
                        if (iArr[1] < wa0.c.a() / 2) {
                            fArr[1] = ((iArr[1] + iA) + view.getMeasuredHeight()) / wa0.c.a();
                            if (jSONObjectA != null) {
                                jSONObjectA.put("direction", (Object) "bottom");
                            }
                        } else {
                            fArr[1] = ((iArr[1] - iA2) - dimensionPixelSize) / wa0.c.a();
                            if (jSONObjectA != null) {
                                jSONObjectA.put("direction", (Object) "top");
                            }
                        }
                        if (jSONObjectA != null) {
                            jSONObjectA.put("position", (Object) fArr);
                        }
                    }
                    return;
                }
            }
            if (jSONObjectA != null) {
                jSONObjectA.put("action", (Object) SearchEventType.BUS_CARD_UPDATE_FEEDBACK);
            }
            com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class).postGlobalEvent("mainSearchEvent", jSONObjectA);
            if (kotlin.jvm.internal.i.a(string, AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN)) {
                a.f7122a.f(string2);
            } else {
                a.f7122a.a(jSONObjectA, string2);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
