package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.summary.SummaryData;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.sequences.v;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SummaryUseCase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent a;

    @NotNull
    public final com.aliexpress.android.placeorder.viewmodel.g b;

    @NotNull
    public final List<SummaryData> c;

    @Nullable
    public Boolean d;

    @Nullable
    public Integer e;

    @Nullable
    public String f;
    public boolean g;

    /* JADX WARN: Multi-variable type inference failed */
    public SummaryUseCase(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull com.aliexpress.android.placeorder.viewmodel.g gVar, @NotNull List<? extends SummaryData> list) {
        kotlin.jvm.internal.i.f(iGalaxyComponent, AHEWrapperView.DATA);
        kotlin.jvm.internal.i.f(list, "summaryLines");
        this.a = iGalaxyComponent;
        this.b = gVar;
        this.c = list;
    }

    public final void a(String str, kv1.a<kotlin.l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156689996")) {
            iSurgeon.surgeon$dispatch("-1156689996", new Object[]{this, str, aVar});
            return;
        }
        IGalaxyComponent iGalaxyComponent = this.a;
        iGalaxyComponent.record();
        aVar.invoke();
        this.b.b().d(new e80.c.a(new f90.a(iGalaxyComponent, str)));
    }

    @Nullable
    public final Integer b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-642307358") ? (Integer) iSurgeon.surgeon$dispatch("-642307358", new Object[]{this}) : this.e;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-484687356") ? (String) iSurgeon.surgeon$dispatch("-484687356", new Object[]{this}) : this.f;
    }

    @Nullable
    public final Boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1502390047") ? (Boolean) iSurgeon.surgeon$dispatch("1502390047", new Object[]{this}) : this.d;
    }

    public final boolean e(int i, @NotNull JSONObject jSONObject) {
        SummaryData summaryData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1147339910")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1147339910", new Object[]{this, Integer.valueOf(i), jSONObject})).booleanValue();
        }
        if (!this.g || (summaryData = (SummaryData) y.J(i - 120000, this.c)) == null) {
            return false;
        }
        SummaryData.Content content = summaryData.content;
        if (content != null) {
            content.selectedPromotionInfo = jSONObject;
        }
        this.g = false;
        a("summary.selected", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.floors.SummaryUseCase$handlePageReturn$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m928invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m928invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "382790908")) {
                    iSurgeon2.surgeon$dispatch("382790908", new Object[]{this});
                } else {
                    SummaryUseCase summaryUseCase = this.this$0;
                    summaryUseCase.a.writeFields("summaryLines", JSON.toJSON(summaryUseCase.c));
                }
            }
        });
        return true;
    }

    public final boolean f(@NotNull e80.a.j jVar) {
        final JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1335047985")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1335047985", new Object[]{this, jVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(jVar, "event");
        String strC = jVar.c();
        int iHashCode = strC.hashCode();
        if (iHashCode != -1534030846) {
            if (iHashCode != -807570185) {
                if (iHashCode == -795850168 && strC.equals("po_shipping_select_event")) {
                    Object objA = jVar.a();
                    jSONObject = objA instanceof JSONObject ? (JSONObject) objA : null;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1509236444")) {
                        iSurgeon2.surgeon$dispatch("1509236444", new Object[]{this, jSONObject});
                    } else if (jSONObject != null) {
                        a("summary.selected", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.floors.SummaryUseCase$onShippingSelected$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m932invoke();
                                return kotlin.l.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m932invoke() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "856442907")) {
                                    iSurgeon3.surgeon$dispatch("856442907", new Object[]{this});
                                    return;
                                }
                                Set<Map.Entry> setEntrySet = jSONObject.entrySet();
                                kotlin.jvm.internal.i.e(setEntrySet, "param.entries");
                                SummaryUseCase summaryUseCase = this;
                                for (Map.Entry entry : setEntrySet) {
                                    kotlin.jvm.internal.i.e(entry, "(key, value)");
                                    summaryUseCase.a.writeFields((String) entry.getKey(), entry.getValue());
                                }
                            }
                        });
                    }
                    return true;
                }
            } else if (strC.equals("tax_dialog_event")) {
                Object objA2 = jVar.a();
                jSONObject = objA2 instanceof Boolean ? (Boolean) objA2 : null;
                if (jSONObject == null) {
                    return false;
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "676029628")) {
                    iSurgeon3.surgeon$dispatch("676029628", new Object[]{this, jSONObject});
                } else {
                    this.d = jSONObject;
                }
                return true;
            }
        } else if (strC.equals("po_all_discounts_select_event")) {
            Object objA3 = jVar.a();
            jSONObject = objA3 instanceof JSONObject ? (JSONObject) objA3 : null;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "476511071")) {
                iSurgeon4.surgeon$dispatch("476511071", new Object[]{this, jSONObject});
            } else if (jSONObject != null) {
                a("UseCoupon", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.floors.SummaryUseCase$onAllDiscountsSelected$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m929invoke();
                        return kotlin.l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m929invoke() {
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "-35472264")) {
                            iSurgeon5.surgeon$dispatch("-35472264", new Object[]{this});
                            return;
                        }
                        Set<Map.Entry> setEntrySet = jSONObject.entrySet();
                        kotlin.jvm.internal.i.e(setEntrySet, "param.entries");
                        SummaryUseCase summaryUseCase = this;
                        for (Map.Entry entry : setEntrySet) {
                            kotlin.jvm.internal.i.e(entry, "(key, value)");
                            summaryUseCase.a.writeFields((String) entry.getKey(), entry.getValue());
                        }
                    }
                });
            }
            return true;
        }
        return false;
    }

    public final void g() {
        Object next;
        SummaryData.PromoCodeApplyRet promoCodeApplyRet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1021004678")) {
            iSurgeon.surgeon$dispatch("-1021004678", new Object[]{this});
            return;
        }
        Iterator<T> it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((SummaryData) next).promoCodeApplyRetVO == null);
        SummaryData summaryData = (SummaryData) next;
        if (summaryData == null || (promoCodeApplyRet = summaryData.promoCodeApplyRetVO) == null) {
            return;
        }
        EventCenter.b().d(EventBean.build(EventType.build("code_dialog_event", 10086), promoCodeApplyRet));
    }

    public final void h() {
        String str;
        String str2;
        Object obj;
        final JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1432868186")) {
            iSurgeon.surgeon$dispatch("-1432868186", new Object[]{this});
            return;
        }
        int i = 0;
        for (Object obj2 : this.c) {
            int i2 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            SummaryData summaryData = (SummaryData) obj2;
            SummaryData.Title title = summaryData.title;
            if (title != null && (str = title.schema) != null && w.u(str, "popup/tax_us", false)) {
                this.e = Integer.valueOf(i);
                this.f = str;
                SummaryData.Title title2 = summaryData.title;
                if (title2 != null && (str2 = title2.data) != null) {
                    try {
                        obj = Result.constructor-impl(JSON.parseObject(str2));
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                    JSONObject jSONObject = (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
                    if (jSONObject != null && (jSONArray = jSONObject.getJSONArray("groupList")) != null) {
                        this.d = (Boolean) v.h(v.k(y.y(kotlin.ranges.h.e(0, jSONArray.size())), new kv1.l<Integer, Boolean>() { // from class: com.aliexpress.android.placeorder.usecase.floors.SummaryUseCase$initTaxState$1$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                return invoke(((Number) obj3).intValue());
                            }

                            @Nullable
                            public final Boolean invoke(int i3) {
                                JSONObject jSONObject2;
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "-796328640")) {
                                    return (Boolean) iSurgeon2.surgeon$dispatch("-796328640", new Object[]{this, Integer.valueOf(i3)});
                                }
                                JSONObject jSONObject3 = jSONArray.getJSONObject(i3);
                                if (jSONObject3 == null || (jSONObject2 = jSONObject3.getJSONObject("subDesc")) == null) {
                                    return null;
                                }
                                return jSONObject2.getBoolean("checked");
                            }
                        }));
                    }
                }
            }
            i = i2;
        }
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1115415833")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1115415833", new Object[]{this})).booleanValue();
        }
        Integer num = this.e;
        if (num != null) {
            int iIntValue = num.intValue();
            if (kotlin.jvm.internal.i.a(this.d, Boolean.FALSE) && iIntValue >= 0) {
                return true;
            }
        }
        return false;
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1748834802")) {
            iSurgeon.surgeon$dispatch("-1748834802", new Object[]{this});
        } else {
            a("summary.receiveHouyi", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.floors.SummaryUseCase$onHouyiReceived$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m931invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m931invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-823962053")) {
                        iSurgeon2.surgeon$dispatch("-823962053", new Object[]{this});
                    } else {
                        this.this$0.a.writeFields("actionType", "refresh");
                    }
                }
            });
        }
    }

    public final void k(@NotNull String str, @Nullable final Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-65644569")) {
            iSurgeon.surgeon$dispatch("-65644569", new Object[]{this, map, str});
        } else {
            kotlin.jvm.internal.i.f(str, CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
            a(str, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.usecase.floors.SummaryUseCase$onSummaryRefresh$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m933invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m933invoke() {
                    Set<Map.Entry<String, Object>> setEntrySet;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-720029969")) {
                        iSurgeon2.surgeon$dispatch("-720029969", new Object[]{this});
                        return;
                    }
                    Map<String, Object> map2 = map;
                    if (map2 == null || (setEntrySet = map2.entrySet()) == null) {
                        return;
                    }
                    SummaryUseCase summaryUseCase = this;
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        summaryUseCase.a.writeFields((String) entry.getKey(), entry.getValue());
                    }
                }
            });
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1451277407")) {
            iSurgeon.surgeon$dispatch("-1451277407", new Object[]{this, Boolean.TRUE});
        } else {
            this.g = true;
        }
    }
}
