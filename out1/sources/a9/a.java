package a9;

import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nAENSearchEventCenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AENSearchEventCenter.kt\ncom/alibaba/aliexpress/android/search/core/event/AENSearchEventCenter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,335:1\n13579#2,2:336\n13579#2,2:338\n1855#3,2:340\n*S KotlinDebug\n*F\n+ 1 AENSearchEventCenter.kt\ncom/alibaba/aliexpress/android/search/core/event/AENSearchEventCenter\n*L\n78#1:336,2\n96#1:338,2\n110#1:340,2\n*E\n"})
public final class a implements rb.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String[] f64b = {SearchEventType.BUS_CARD_REFRESH_DATA, SearchEventType.BUS_CARD_SEARCH_CLICK, SearchEventType.BUS_CARD_COMMIT_TAP, "appear", "disappear", SearchEventType.BUS_CARD_SHOW_DSA, SearchEventType.BUS_CARD_ON_CLICK, SearchEventType.BUS_CARD_ON_P4P_REQUEST, SearchEventType.BUS_CARD_ON_TROI_REQUEST, SearchEventType.BUS_CARD_GO_TO_SIMILAR, SearchEventType.BUS_CARD_FEEDBACK, "feedbackV2", SearchEventType.BUS_CARD_UPDATE_FEEDBACK, SearchEventType.BUS_CARD_ADD_WISH_LIST_PRO, SearchEventType.BUS_CARD_ADD_PRIVACY_DIALOG, SearchEventType.BUS_CARD_UPDATE_ATTR_SEARCH, SearchEventType.BUS_CARD_REMOVE_ITEM_2_QUERY, SearchEventType.BUS_CARD_SHOW_CARD_MODAL, SearchEventType.BUS_CARD_CLOSE_CARD_MODAL, SearchEventType.AHE_UT_EVENT_HANDLER, SearchEventType.BUS_CARD_RESET_ANIM};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<String, ArrayList<rb.c>> f65a = new ConcurrentHashMap<>();

    public a() {
        d((String[]) Arrays.copyOf(f64b, 21), this);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2130360158")) {
            iSurgeon.surgeon$dispatch("-2130360158", new Object[]{this});
        } else {
            f((String[]) Arrays.copyOf(f64b, 21), this);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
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
    @Override // rb.c
    public final void b(@NotNull rb.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "266786142")) {
            iSurgeon.surgeon$dispatch("266786142", new Object[]{this, dVar});
        }
        kotlin.jvm.internal.i.f(dVar, "event");
        String strB = dVar.b();
        int iHashCode = strB.hashCode();
        g gVar = g.f76a;
        switch (iHashCode) {
            case -1491173652:
                if (strB.equals(SearchEventType.BUS_CARD_COMMIT_TAP)) {
                    try {
                        if (dVar.c() instanceof rb.b) {
                            Object objC = dVar.c();
                            kotlin.jvm.internal.i.d(objC, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            gVar.j((rb.b) objC);
                        }
                        Result.constructor-impl(l.a);
                    } catch (Throwable th2) {
                        Result.constructor-impl(kotlin.g.a(th2));
                        return;
                    }
                    break;
                }
                break;
            case -1411068523:
                if (strB.equals("appear")) {
                    try {
                        if (dVar.c() instanceof rb.b) {
                            Object objC2 = dVar.c();
                            kotlin.jvm.internal.i.d(objC2, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            gVar.y((rb.b) objC2);
                        }
                        Result.constructor-impl(l.a);
                    } catch (Throwable th3) {
                        Result.constructor-impl(kotlin.g.a(th3));
                        return;
                    }
                    break;
                }
                break;
            case -1363141114:
                if (strB.equals(SearchEventType.AHE_UT_EVENT_HANDLER)) {
                    try {
                        e(dVar);
                        Result.constructor-impl(l.a);
                    } catch (Throwable th4) {
                        Result.constructor-impl(kotlin.g.a(th4));
                        return;
                    }
                    break;
                }
                break;
            case -1351902487:
                if (strB.equals(SearchEventType.BUS_CARD_ON_CLICK)) {
                    try {
                        if (dVar.c() instanceof rb.b) {
                            Object objC3 = dVar.c();
                            kotlin.jvm.internal.i.d(objC3, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            AHERootView aHERootViewT = ((rb.b) objC3).c().T();
                            Object objC4 = dVar.c();
                            kotlin.jvm.internal.i.d(objC4, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            JSONObject jSONObjectA = ((rb.b) objC4).a();
                            String string = jSONObjectA != null ? jSONObjectA.getString("spmC") : null;
                            Object objC5 = dVar.c();
                            kotlin.jvm.internal.i.d(objC5, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            JSONObject jSONObjectA2 = ((rb.b) objC5).a();
                            String string2 = jSONObjectA2 != null ? jSONObjectA2.getString("spmD") : null;
                            if (string2 == null) {
                                string2 = SplashScreen.track.spmD;
                            }
                            Object objC6 = dVar.c();
                            kotlin.jvm.internal.i.d(objC6, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            gVar.o((rb.b) objC6, aHERootViewT, string, string2);
                        }
                        Result.constructor-impl(l.a);
                    } catch (Throwable th5) {
                        Result.constructor-impl(kotlin.g.a(th5));
                        return;
                    }
                    break;
                }
                break;
            case -910312665:
                if (strB.equals(SearchEventType.BUS_CARD_ADD_WISH_LIST_PRO) && (dVar.c() instanceof rb.b)) {
                    Object objC7 = dVar.c();
                    kotlin.jvm.internal.i.d(objC7, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                    JSONObject jSONObjectA3 = ((rb.b) objC7).a();
                    Boolean bool = jSONObjectA3 != null ? jSONObjectA3.getBoolean("isAddWish") : null;
                    if (bool != null) {
                        boolean zBooleanValue = bool.booleanValue();
                        Object objC8 = dVar.c();
                        kotlin.jvm.internal.i.d(objC8, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                        gVar.g(zBooleanValue, jSONObjectA3, (rb.b) objC8);
                        break;
                    }
                }
                break;
            case -903132416:
                if (strB.equals(SearchEventType.BUS_CARD_SHOW_CARD_MODAL) && (dVar.c() instanceof rb.b)) {
                    Object objC9 = dVar.c();
                    kotlin.jvm.internal.i.d(objC9, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                    AHERootView aHERootViewT2 = ((rb.b) objC9).c().T();
                    Object objC10 = dVar.c();
                    kotlin.jvm.internal.i.d(objC10, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                    gVar.w(aHERootViewT2, ((rb.b) objC10).a());
                }
                break;
            case -565331776:
                if (strB.equals(SearchEventType.BUS_CARD_SEARCH_CLICK)) {
                    try {
                        if (dVar.c() instanceof rb.b) {
                            Object objC11 = dVar.c();
                            kotlin.jvm.internal.i.d(objC11, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            gVar.s((rb.b) objC11);
                        }
                        Result.constructor-impl(l.a);
                    } catch (Throwable th6) {
                        Result.constructor-impl(kotlin.g.a(th6));
                        return;
                    }
                    break;
                }
                break;
            case -536151774:
                if (strB.equals(SearchEventType.BUS_CARD_ON_P4P_REQUEST)) {
                    try {
                        if (dVar.c() instanceof rb.b) {
                            Object objC12 = dVar.c();
                            kotlin.jvm.internal.i.d(objC12, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            gVar.p(((rb.b) objC12).c().T());
                        }
                        Result.constructor-impl(l.a);
                    } catch (Throwable th7) {
                        Result.constructor-impl(kotlin.g.a(th7));
                        return;
                    }
                    break;
                }
                break;
            case -526061371:
                if (strB.equals(SearchEventType.BUS_CARD_RESET_ANIM)) {
                    try {
                        if (dVar.c() instanceof rb.b) {
                            Object objC13 = dVar.c();
                            kotlin.jvm.internal.i.d(objC13, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            gVar.C((rb.b) objC13);
                        }
                        Result.constructor-impl(l.a);
                    } catch (Throwable th8) {
                        Result.constructor-impl(kotlin.g.a(th8));
                        return;
                    }
                    break;
                }
                break;
            case -428672200:
                if (strB.equals(SearchEventType.BUS_CARD_ON_TROI_REQUEST)) {
                    try {
                        if (dVar.c() instanceof rb.b) {
                            Object objC14 = dVar.c();
                            kotlin.jvm.internal.i.d(objC14, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            gVar.q(((rb.b) objC14).c().T());
                        }
                        Result.constructor-impl(l.a);
                    } catch (Throwable th9) {
                        Result.constructor-impl(kotlin.g.a(th9));
                        return;
                    }
                    break;
                }
                break;
            case -310106360:
                if (strB.equals(SearchEventType.BUS_CARD_GO_TO_SIMILAR)) {
                    try {
                        if (dVar.c() instanceof rb.b) {
                            Object objC15 = dVar.c();
                            kotlin.jvm.internal.i.d(objC15, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            AHERootView aHERootViewT3 = ((rb.b) objC15).c().T();
                            Object objC16 = dVar.c();
                            kotlin.jvm.internal.i.d(objC16, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            JSONObject jSONObjectA4 = ((rb.b) objC16).a();
                            JSONObject jSONObject = jSONObjectA4 != null ? jSONObjectA4.getJSONObject("imageData") : null;
                            Object objC17 = dVar.c();
                            kotlin.jvm.internal.i.d(objC17, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            JSONObject jSONObjectA5 = ((rb.b) objC17).a();
                            gVar.n(aHERootViewT3, jSONObject, jSONObjectA5 != null ? jSONObjectA5.getString("url") : null);
                        }
                        Result.constructor-impl(l.a);
                    } catch (Throwable th10) {
                        Result.constructor-impl(kotlin.g.a(th10));
                        return;
                    }
                    break;
                }
                break;
            case -191501435:
                if (strB.equals(SearchEventType.BUS_CARD_FEEDBACK)) {
                    try {
                        if (dVar.c() instanceof rb.b) {
                            Object objC18 = dVar.c();
                            kotlin.jvm.internal.i.d(objC18, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            gVar.l((rb.b) objC18);
                        }
                        Result.constructor-impl(l.a);
                    } catch (Throwable th11) {
                        Result.constructor-impl(kotlin.g.a(th11));
                        return;
                    }
                    break;
                }
                break;
            case -177721437:
                if (strB.equals("disappear")) {
                    try {
                        if (dVar.c() instanceof rb.b) {
                            Object objC19 = dVar.c();
                            kotlin.jvm.internal.i.d(objC19, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            gVar.z((rb.b) objC19);
                        }
                        Result.constructor-impl(l.a);
                    } catch (Throwable th12) {
                        Result.constructor-impl(kotlin.g.a(th12));
                        return;
                    }
                    break;
                }
                break;
            case -106991003:
                if (strB.equals(SearchEventType.BUS_CARD_CLOSE_CARD_MODAL) && (dVar.c() instanceof rb.b)) {
                    Object objC20 = dVar.c();
                    kotlin.jvm.internal.i.d(objC20, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                    gVar.i(((rb.b) objC20).c().T());
                }
                break;
            case 650717409:
                if (strB.equals("feedbackV2")) {
                    try {
                        if (dVar.c() instanceof rb.b) {
                            Object objC21 = dVar.c();
                            kotlin.jvm.internal.i.d(objC21, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            gVar.m((rb.b) objC21);
                        }
                        Result.constructor-impl(l.a);
                    } catch (Throwable th13) {
                        Result.constructor-impl(kotlin.g.a(th13));
                        return;
                    }
                    break;
                }
                break;
            case 678670190:
                if (strB.equals(SearchEventType.BUS_CARD_UPDATE_FEEDBACK) && (dVar.c() instanceof rb.b)) {
                    Object objC22 = dVar.c();
                    kotlin.jvm.internal.i.d(objC22, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                    gVar.A((rb.b) objC22);
                }
                break;
            case 1126550479:
                if (strB.equals(SearchEventType.BUS_CARD_ADD_PRIVACY_DIALOG) && (dVar.c() instanceof rb.b)) {
                    Object objC23 = dVar.c();
                    kotlin.jvm.internal.i.d(objC23, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                    JSONObject jSONObjectA6 = ((rb.b) objC23).a();
                    Object objC24 = dVar.c();
                    kotlin.jvm.internal.i.d(objC24, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                    gVar.f(((rb.b) objC24).c(), jSONObjectA6);
                }
                break;
            case 1314011265:
                if (strB.equals(SearchEventType.BUS_CARD_UPDATE_ATTR_SEARCH) && (dVar.c() instanceof rb.b)) {
                    Object objC25 = dVar.c();
                    kotlin.jvm.internal.i.d(objC25, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                    gVar.B(((rb.b) objC25).a());
                }
                break;
            case 1403275422:
                if (strB.equals(SearchEventType.BUS_CARD_REFRESH_DATA) && (dVar.c() instanceof rb.b)) {
                    Object objC26 = dVar.c();
                    kotlin.jvm.internal.i.d(objC26, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                    gVar.t((rb.b) objC26);
                }
                break;
            case 2058426413:
                if (strB.equals(SearchEventType.BUS_CARD_REMOVE_ITEM_2_QUERY) && (dVar.c() instanceof rb.b)) {
                    Object objC27 = dVar.c();
                    kotlin.jvm.internal.i.d(objC27, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                    AHERootView aHERootViewT4 = ((rb.b) objC27).c().T();
                    Object objC28 = dVar.c();
                    kotlin.jvm.internal.i.d(objC28, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                    JSONObject jSONObjectA7 = ((rb.b) objC28).a();
                    String string3 = jSONObjectA7 != null ? jSONObjectA7.getString("animate") : null;
                    if (string3 == null) {
                        string3 = "false";
                    }
                    gVar.v(aHERootViewT4, string3);
                }
                break;
            case 2067264885:
                if (strB.equals(SearchEventType.BUS_CARD_SHOW_DSA)) {
                    try {
                        if (dVar.c() instanceof rb.b) {
                            Object objC29 = dVar.c();
                            kotlin.jvm.internal.i.d(objC29, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.util.event.AHEInnerEvent");
                            gVar.x(((rb.b) objC29).a());
                        }
                        Result.constructor-impl(l.a);
                    } catch (Throwable th14) {
                        Result.constructor-impl(kotlin.g.a(th14));
                        return;
                    }
                    break;
                }
                break;
        }
    }

    public final void c(@NotNull rb.d dVar) {
        ArrayList<rb.c> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1772895338")) {
            iSurgeon.surgeon$dispatch("-1772895338", new Object[]{this, dVar});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "event");
        ConcurrentHashMap<String, ArrayList<rb.c>> concurrentHashMap = this.f65a;
        if (!concurrentHashMap.containsKey(dVar.b()) || (arrayList = concurrentHashMap.get(dVar.b())) == null) {
            return;
        }
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            ((rb.c) it.next()).b(dVar);
            kv1.l<Object, l> lVarA = dVar.a();
            if (lVarA != null) {
                lVarA.invoke(new Object());
            }
        }
    }

    public final void d(@NotNull String[] strArr, @NotNull rb.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2022499879")) {
            iSurgeon.surgeon$dispatch("2022499879", new Object[]{this, strArr, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(strArr, "eventName");
        kotlin.jvm.internal.i.f(cVar, "iSearchEvent");
        for (String str : strArr) {
            ConcurrentHashMap<String, ArrayList<rb.c>> concurrentHashMap = this.f65a;
            if (concurrentHashMap.contains(strArr)) {
                ArrayList<rb.c> arrayList = concurrentHashMap.get(str);
                if (arrayList != null) {
                    arrayList.add(cVar);
                }
            } else {
                ArrayList<rb.c> arrayList2 = new ArrayList<>();
                arrayList2.add(cVar);
                concurrentHashMap.put(str, arrayList2);
            }
        }
    }

    public final void e(rb.d dVar) {
        AHEListBean aHEListBeanD0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1508760452")) {
            iSurgeon.surgeon$dispatch("1508760452", new Object[]{this, dVar});
            return;
        }
        if (dVar.d().length != 0 && dVar.d().length == 5) {
            Object obj = dVar.d()[0];
            Object obj2 = dVar.d()[1];
            Object obj3 = dVar.d()[2];
            Object obj4 = dVar.d()[3];
            Object obj5 = dVar.d()[4];
            if (obj == null || !(obj instanceof BaseAHEViewHolder)) {
                return;
            }
            HashMap map = new HashMap();
            map.put("pageName", obj3);
            map.put("eventId", obj4);
            map.put("arg1", obj2);
            map.put("params", obj5);
            ((BaseAHEViewHolder) obj).z0(map);
            try {
                if ("2101".equals(obj4) && (obj5 instanceof JSONObject) && (aHEListBeanD0 = ((BaseAHEViewHolder) obj).d0()) != null) {
                    ((JSONObject) obj5).put("isAlreadyExpose", (Object) String.valueOf(aHEListBeanD0.isExposed()));
                    ((JSONObject) obj5).put("isAlreadyRealExpose", (Object) String.valueOf(aHEListBeanD0.isNewExposed()));
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            xa.a.f16882a.c(obj, String.valueOf(obj2 instanceof String ? (String) obj2 : null));
        }
    }

    public final void f(@NotNull String[] strArr, @NotNull rb.c cVar) {
        ArrayList<rb.c> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-946715424")) {
            iSurgeon.surgeon$dispatch("-946715424", new Object[]{this, strArr, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(strArr, "eventName");
        kotlin.jvm.internal.i.f(cVar, "iSearchEvent");
        for (String str : strArr) {
            ConcurrentHashMap<String, ArrayList<rb.c>> concurrentHashMap = this.f65a;
            if (concurrentHashMap.contains(strArr) && (arrayList = concurrentHashMap.get(str)) != null) {
                arrayList.remove(cVar);
            }
        }
    }
}
