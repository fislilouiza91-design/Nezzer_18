package com.aliexpress.android.moduleaidetail.ui;

import android.content.Context;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AIDetailPageSource extends pt.b<IAncItemModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a H = new a();

    @NotNull
    public final jt.c A;

    @NotNull
    public final b0 B;

    @Nullable
    public JSONObject C;

    @Nullable
    public AIProductDetailFragment$observeViewModel$2$1 D;

    @Nullable
    public List<? extends jt.b> E;

    @Nullable
    public List<? extends jt.b> F;

    @NotNull
    public final r60.a G;

    @NotNull
    public final AIProductDetailViewModel x;

    @NotNull
    public final kotlin.e y;

    @NotNull
    public final com.aliexpress.android.galaxy.datamodel.imp.a z;

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0001\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public final class AnonymousClass1 extends Lambda implements kv1.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @Nullable
        public final Void invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1053724480")) {
                return (Void) iSurgeon.surgeon$dispatch("-1053724480", new Object[]{this});
            }
            return null;
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a(@NotNull JSONObject jSONObject, @NotNull ArrayList arrayList) {
            boolean zBooleanValue;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1658165971")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1658165971", new Object[]{this, jSONObject, arrayList})).booleanValue();
            }
            Iterator it = arrayList.iterator();
            boolean z = false;
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                String str = (String) pair.component1();
                Object objComponent2 = pair.component2();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1957797766")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1957797766", new Object[]{this, jSONObject, str, objComponent2})).booleanValue();
                } else {
                    kotlin.jvm.internal.i.f(str, "path");
                    if (str.length() == 0) {
                        zBooleanValue = false;
                    } else {
                        List listM = kotlin.text.w.M(str, new String[]{"."}, 0, 6);
                        if (listM.size() == 1) {
                            jSONObject.put(str, objComponent2);
                        } else {
                            int iF = kotlin.collections.r.f(listM);
                            JSONObject jSONObject2 = jSONObject;
                            int i = 0;
                            while (true) {
                                if (i >= iF) {
                                    jSONObject2.put((String) kotlin.collections.y.P(listM), objComponent2);
                                } else {
                                    jSONObject2 = jSONObject2.getJSONObject((String) listM.get(i));
                                    if (jSONObject2 == null) {
                                        zBooleanValue = false;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                        }
                        zBooleanValue = true;
                    }
                }
                if (zBooleanValue) {
                    z = true;
                }
            }
            return z;
        }

        public final String b(JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "53097492")) {
                return (String) iSurgeon.surgeon$dispatch("53097492", new Object[]{this, jSONObject, "galaxy_main_header_pic"});
            }
            Iterator it = jSONObject.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    return null;
                }
                Map.Entry entry = (Map.Entry) it.next();
                Object value = entry.getValue();
                JSONObject jSONObject2 = value instanceof JSONObject ? (JSONObject) value : null;
                if (jSONObject2 != null && kotlin.jvm.internal.i.a(jSONObject2.getString("compName"), "galaxy_main_header_pic")) {
                    return (String) entry.getKey();
                }
            }
        }

        public final boolean c(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1302040683")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1302040683", new Object[]{this, str})).booleanValue();
            }
            try {
                if (!(!kotlin.text.w.E(str))) {
                    Result.constructor-impl(kotlin.l.a);
                    return true;
                }
                LinkedList<Character> linkedList = new LinkedList<>();
                char[] charArray = str.toCharArray();
                kotlin.jvm.internal.i.e(charArray, "this as java.lang.String).toCharArray()");
                for (char c : charArray) {
                    if (c != ',') {
                        if (c == ')') {
                            d(linkedList);
                        } else {
                            linkedList.push(Character.valueOf(c));
                        }
                    }
                }
                Character first = linkedList.getFirst();
                if (first != null && first.charValue() == '1') {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public final void d(@NotNull LinkedList<Character> linkedList) {
            boolean z = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1175150879")) {
                iSurgeon.surgeon$dispatch("1175150879", new Object[]{this, linkedList});
                return;
            }
            boolean z2 = false;
            while (true) {
                Character first = linkedList.getFirst();
                if (first != null && first.charValue() == '(') {
                    break;
                }
                Character chPop = linkedList.pop();
                if (chPop != null && chPop.charValue() == '0') {
                    z = true;
                }
                if (chPop != null && chPop.charValue() == '1') {
                    z2 = true;
                }
            }
            linkedList.pop();
            Character chPop2 = linkedList.pop();
            if (chPop2 != null && chPop2.charValue() == '!') {
                linkedList.push(Character.valueOf(z ? '1' : '0'));
                return;
            }
            if (chPop2 != null && chPop2.charValue() == '&') {
                linkedList.push(Character.valueOf(z ? '0' : '1'));
            } else if (chPop2 != null && chPop2.charValue() == '|') {
                linkedList.push(Character.valueOf(z2 ? '1' : '0'));
            }
        }

        public final void e(@NotNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
            String strB;
            JSONObject jSONObject3;
            JSONObject jSONObject4;
            String strB2;
            JSONObject jSONObject5;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1184845598")) {
                ((Boolean) iSurgeon.surgeon$dispatch("-1184845598", new Object[]{this, jSONObject, jSONObject2, "galaxy_main_header_pic"})).getClass();
                return;
            }
            kotlin.jvm.internal.i.f(jSONObject, "targetResultJson");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1621086825")) {
                jSONObject3 = (JSONObject) iSurgeon2.surgeon$dispatch("1621086825", new Object[]{this, jSONObject2, "galaxy_main_header_pic"});
            } else {
                JSONObject jSONObject6 = jSONObject2 != null ? jSONObject2.getJSONObject(AHEWrapperView.DATA) : null;
                jSONObject3 = (jSONObject6 == null || (strB = b(jSONObject6)) == null) ? null : jSONObject6.getJSONObject(strB);
            }
            if (jSONObject3 == null || (jSONObject4 = jSONObject.getJSONObject(AHEWrapperView.DATA)) == null || (strB2 = b(jSONObject4)) == null) {
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1923545408")) {
                jSONObject5 = (JSONObject) iSurgeon3.surgeon$dispatch("1923545408", new Object[]{this, jSONObject3});
            } else {
                Object objClone = jSONObject3.clone();
                kotlin.jvm.internal.i.d(objClone, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                JSONObject jSONObject7 = (JSONObject) objClone;
                JSONObject jSONObject8 = jSONObject3.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                if (jSONObject8 != null) {
                    Object objClone2 = jSONObject8.clone();
                    kotlin.jvm.internal.i.d(objClone2, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                    jSONObject7.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, (JSONObject) objClone2);
                }
                jSONObject5 = jSONObject7;
            }
            jSONObject4.put(strB2, jSONObject5);
        }

        @NotNull
        public final List f(@NotNull List list, @NotNull com.aliexpress.android.moduleaidetail.ui.headerimage.b bVar) {
            boolean z = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-378559820")) {
                return (List) iSurgeon.surgeon$dispatch("-378559820", new Object[]{this, list, bVar, "galaxy_main_header_pic"});
            }
            List<jt.b> list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list2));
            for (jt.b bVar2 : list2) {
                if (kotlin.jvm.internal.i.a(bVar2.getData().getCompName(), "galaxy_main_header_pic")) {
                    bVar2 = bVar;
                    z = true;
                }
                arrayList.add(bVar2);
            }
            return z ? arrayList : list;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$asyncDispatcher$1] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$asyncDispatcher$2] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$asyncDispatcher$3] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$asyncDispatcher$4] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$asyncDispatcher$5] */
    public AIDetailPageSource(@NotNull Context context, @NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull AIProductDetailFragment.AnonymousClass1 anonymousClass1) {
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "detailVm");
        this.x = aIProductDetailViewModel;
        this.y = kotlin.f.b(new kv1.a<com.aliexpress.service.task.task.async.a>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$taskManager$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final com.aliexpress.service.task.task.async.a m660invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "921847073") ? (com.aliexpress.service.task.task.async.a) iSurgeon.surgeon$dispatch("921847073", new Object[]{this}) : new com.aliexpress.service.task.task.async.a();
            }
        });
        context.getApplicationContext();
        com.aliexpress.android.galaxy.datamodel.imp.a aVar = new com.aliexpress.android.galaxy.datamodel.imp.a();
        this.z = aVar;
        jt.c cVar = new jt.c(aVar, new jt.c.InterfaceC0150c[0]);
        this.A = cVar;
        b0 b0Var = new b0(aIProductDetailViewModel);
        this.B = b0Var;
        this.G = new r60.a(new kv1.a<JSONObject>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$asyncDispatcher$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final JSONObject m656invoke() {
                JSONObject jSONObject;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1483211390")) {
                    return (JSONObject) iSurgeon.surgeon$dispatch("1483211390", new Object[]{this});
                }
                JSONObject jSONObject2 = this.this$0.C;
                if (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("global")) == null) {
                    return null;
                }
                return jSONObject.getJSONObject("bizContext");
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$asyncDispatcher$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m657invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m657invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-677382979")) {
                    iSurgeon.surgeon$dispatch("-677382979", new Object[]{this});
                } else {
                    this.this$0.T();
                }
            }
        }, new kv1.l<Set<? extends String>, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$asyncDispatcher$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Set<String>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull Set<String> set) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "583305507")) {
                    iSurgeon.surgeon$dispatch("583305507", new Object[]{this, set});
                } else {
                    kotlin.jvm.internal.i.f(set, "it");
                    this.this$0.x.v3(set);
                }
            }
        }, new kv1.a<String>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$asyncDispatcher$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1096039045")) {
                    return (String) iSurgeon.surgeon$dispatch("1096039045", new Object[]{this});
                }
                y50.i iVarN2 = this.this$0.x.N2();
                if (iVarN2 != null) {
                    return iVarN2.W();
                }
                return null;
            }
        }, anonymousClass1, new kv1.a<com.aliexpress.service.task.task.async.a>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$asyncDispatcher$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final com.aliexpress.service.task.task.async.a m659invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1823963581") ? (com.aliexpress.service.task.task.async.a) iSurgeon.surgeon$dispatch("-1823963581", new Object[]{this}) : AIDetailPageSource.L(this.this$0);
            }
        });
        cVar.f(b0Var);
    }

    public static final com.aliexpress.service.task.task.async.a L(AIDetailPageSource aIDetailPageSource) {
        aIDetailPageSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-257682375") ? (com.aliexpress.service.task.task.async.a) iSurgeon.surgeon$dispatch("-257682375", new Object[]{aIDetailPageSource}) : (com.aliexpress.service.task.task.async.a) aIDetailPageSource.y.getValue();
    }

    public static final List M(AIDetailPageSource aIDetailPageSource, List list) {
        Object next;
        JSONObject fields;
        aIDetailPageSource.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1812367073")) {
            return (List) iSurgeon.surgeon$dispatch("-1812367073", new Object[]{aIDetailPageSource, list});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1518152633")) {
            list = (List) iSurgeon2.surgeon$dispatch("1518152633", new Object[]{aIDetailPageSource, list});
        } else {
            List<List<IAncItemModel>> listH = aIDetailPageSource.H();
            if (listH != null) {
                ArrayList arrayListN = kotlin.collections.s.n(listH);
                ArrayList arrayList = new ArrayList();
                for (Object obj : arrayListN) {
                    if (obj instanceof com.aliexpress.android.moduleaidetail.ui.headerimage.b) {
                        arrayList.add(obj);
                    }
                }
                com.aliexpress.android.moduleaidetail.ui.headerimage.b bVar = (com.aliexpress.android.moduleaidetail.ui.headerimage.b) kotlin.collections.y.I(arrayList);
                if (bVar != null) {
                    list = H.f(list, bVar);
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-399352261")) {
            iSurgeon3.surgeon$dispatch("-399352261", new Object[]{aIDetailPageSource, list});
            return list;
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIDetailPageSource.x;
        if (aIProductDetailViewModel.u4()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String compName = ((jt.b) next).getData().getCompName();
                if (compName != null && kotlin.text.w.u(compName, "galaxy_main_price_banner", false)) {
                    break;
                }
            }
            jt.b bVar2 = (jt.b) next;
            if (bVar2 != null && (fields = bVar2.getData().getFields()) != null) {
                fields.put("_local_force_update_price_tag_", String.valueOf(aIProductDetailViewModel.q2()));
            }
        }
        return list;
    }

    @Nullable
    public final JSONObject N() {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1301397403")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1301397403", new Object[]{this});
        }
        JSONObject jSONObject2 = this.C;
        if (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("global")) == null) {
            return null;
        }
        return jSONObject.getJSONObject("bizContext");
    }

    public final boolean O(jt.b bVar) {
        String floorName;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1363167002")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1363167002", new Object[]{this, bVar})).booleanValue();
        }
        if (bVar == null || (floorName = bVar.getFloorName()) == null) {
            return false;
        }
        return floorName.equals("gop_divider") || floorName.equals("ultron_euus_divider");
    }

    public final boolean P(jt.b bVar, jt.b bVar2) {
        String string;
        Float fG;
        String string2;
        Float fG2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1868866109")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1868866109", new Object[]{this, bVar, bVar2})).booleanValue();
        }
        if ((bVar != null ? bVar.getData() : null) != null && bVar2.getData() != null) {
            try {
                JSONObject fields = bVar.getData().getFields();
                float fFloatValue = CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                float fFloatValue2 = (fields == null || (string2 = fields.getString("height")) == null || (fG2 = kotlin.text.s.g(string2)) == null) ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : fG2.floatValue();
                JSONObject fields2 = bVar2.getData().getFields();
                if (fields2 != null && (string = fields2.getString("height")) != null && (fG = kotlin.text.s.g(string)) != null) {
                    fFloatValue = fG.floatValue();
                }
                if (fFloatValue2 >= fFloatValue) {
                    return true;
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return false;
    }

    public final void Q() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "145126738")) {
            iSurgeon.surgeon$dispatch("145126738", new Object[]{this});
            return;
        }
        List<List<IAncItemModel>> listH = H();
        if (listH == null) {
            return;
        }
        Iterator<List<IAncItemModel>> it = listH.iterator();
        while (it.hasNext()) {
            for (IAncItemModel iAncItemModel : it.next()) {
                if (iAncItemModel instanceof c) {
                    c cVar = (c) iAncItemModel;
                    if (kotlin.jvm.internal.i.a(cVar.getFloorName(), "galaxy_store_recommend") || kotlin.jvm.internal.i.a(cVar.getFloorName(), "galaxy_brand_recommend")) {
                        cVar.S0(true);
                        z = true;
                    }
                }
            }
        }
        if (z) {
            T();
        }
    }

    public final void R(List<? extends jt.b> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380774617")) {
            iSurgeon.surgeon$dispatch("380774617", new Object[]{this, list});
            return;
        }
        for (jt.b bVar : list) {
            if (bVar instanceof com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d) {
                ((com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d) bVar).f1(bVar.getData().getFields());
            }
        }
    }

    public final void S(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "296200645")) {
            iSurgeon.surgeon$dispatch("296200645", new Object[]{this, jSONObject});
        } else {
            Y(this.B.g(), jSONObject, this.E, this.F);
        }
    }

    public final void T() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1124006706")) {
            iSurgeon.surgeon$dispatch("1124006706", new Object[]{this});
            return;
        }
        JSONObject jSONObject = this.C;
        if (jSONObject == null) {
            return;
        }
        S(jSONObject);
    }

    public final void U(@NotNull String str, @NotNull j1 j1Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1233599386")) {
            iSurgeon.surgeon$dispatch("-1233599386", new Object[]{this, str, j1Var});
            return;
        }
        kotlin.jvm.internal.i.f(str, "compName");
        kotlin.jvm.internal.i.f(j1Var, "factory");
        this.B.h(str, j1Var);
    }

    public final void V() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-609247519")) {
            iSurgeon.surgeon$dispatch("-609247519", new Object[]{this});
        } else {
            this.A.g();
            this.G.c();
        }
    }

    public final void W(@NotNull JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1557673260")) {
            iSurgeon.surgeon$dispatch("-1557673260", new Object[]{this, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "resultJson");
        H.e(jSONObject, this.C);
        this.C = jSONObject;
        AIProductDetailViewModel aIProductDetailViewModel = this.x;
        JSONObject jSONObject3 = (JSONObject) aIProductDetailViewModel.r2().d();
        if (jSONObject3 != null) {
            JSONObject jSONObject4 = this.C;
            if (jSONObject4 != null && (jSONObject2 = jSONObject4.getJSONObject("global")) != null) {
                jSONObject2.put("bizContext", jSONObject3);
            }
            aIProductDetailViewModel.X2().Z(jSONObject3);
        }
        JSONObject jSONObject5 = this.C;
        kotlin.jvm.internal.i.c(jSONObject5);
        X(jSONObject5, RenderDataType.REAL_DATA, this.D, new AIDetailPageSource$renderAdjustResponse$1(this));
    }

    public final void X(JSONObject jSONObject, RenderDataType renderDataType, AIProductDetailFragment$observeViewModel$2$1 aIProductDetailFragment$observeViewModel$2$1, AIDetailPageSource$renderAdjustResponse$1 aIDetailPageSource$renderAdjustResponse$1) {
        EmptyList emptyList;
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-475695119")) {
            iSurgeon.surgeon$dispatch("-475695119", new Object[]{this, jSONObject, renderDataType, aIProductDetailFragment$observeViewModel$2$1, aIDetailPageSource$renderAdjustResponse$1});
            return;
        }
        if (this.x.h2().d(renderDataType)) {
            jt.a aVarE = this.A.e(jSONObject);
            this.B.d(this.z);
            this.E = aVarE.e();
            this.F = aVarE.d();
            List<GalaxyTemplate> listF = aVarE.f();
            if (listF != null) {
                ArrayList arrayList = new ArrayList();
                for (GalaxyTemplate galaxyTemplate : listF) {
                    AHETemplateItem aHETemplateItem = new AHETemplateItem();
                    String str = galaxyTemplate.compName;
                    if (str == null && (str = ((DynamicTemplate) galaxyTemplate).name) == null) {
                        str = InitSecurityBridge.BLANK_STRING;
                    }
                    aHETemplateItem.name = str;
                    String str2 = galaxyTemplate.version;
                    aHETemplateItem.version = (str2 == null || (lI = kotlin.text.s.i(str2)) == null) ? -1L : lI.longValue();
                    aHETemplateItem.templateUrl = galaxyTemplate.url;
                    arrayList.add(aHETemplateItem);
                }
                if (aIProductDetailFragment$observeViewModel$2$1 != null) {
                    aIProductDetailFragment$observeViewModel$2$1.invoke(arrayList);
                }
            }
            EmptyList emptyListC = aVarE.c();
            if (emptyListC == null) {
                emptyListC = EmptyList.INSTANCE;
            }
            if (aIDetailPageSource$renderAdjustResponse$1 != null && (emptyList = (List) aIDetailPageSource$renderAdjustResponse$1.invoke(emptyListC)) != null) {
                emptyListC = emptyList;
            }
            Y(emptyListC, jSONObject, aVarE.e(), aVarE.d());
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0222  */
    public final void Y(List<? extends jt.b> list, JSONObject jSONObject, List<? extends jt.b> list2, List<? extends jt.b> list3) {
        List list4;
        boolean z;
        boolean zC;
        boolean z2;
        boolean zBooleanValue;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970784951")) {
            iSurgeon.surgeon$dispatch("-1970784951", new Object[]{this, list, jSONObject, list2, list3});
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("global");
        JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("bizContext") : null;
        b0(jSONObject3, list);
        if (list2 != null) {
            b0(jSONObject3, list2);
        }
        if (list3 != null) {
            b0(jSONObject3, list3);
        }
        List<? extends jt.b> list5 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list5) {
            if (obj instanceof c0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((c0) it.next()).setDataRoot(jSONObject3);
        }
        R(list);
        if (list2 != null) {
            R(list2);
        }
        if (list3 != null) {
            R(list3);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1848581538")) {
            list4 = (List) iSurgeon2.surgeon$dispatch("1848581538", new Object[]{this, list, jSONObject3});
        } else {
            boolean zL2 = this.x.l2();
            ArrayList<jt.b> arrayList2 = new ArrayList();
            for (Object obj2 : list5) {
                jt.b bVar = (jt.b) obj2;
                JSONObject fields = bVar.getData().getFields();
                Boolean bool = fields != null ? fields.getBoolean("hide") : null;
                boolean zA = zL2 ? kotlin.jvm.internal.i.a(bool, Boolean.FALSE) : kotlin.jvm.internal.i.a(bool, Boolean.TRUE);
                String string2 = fields != null ? fields.getString("filter") : null;
                boolean z3 = ((fields == null || (string = fields.getString("needParse")) == null) ? true : string.equals("true")) && string2 != null && string2.length() != 0 && pe0.b.a(com.aidc.immortal.a.a, string2, jSONObject3);
                IGalaxyComponent data = bVar.getData();
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-703733966")) {
                    z = z3;
                    zC = ((Boolean) iSurgeon3.surgeon$dispatch("-703733966", new Object[]{this, data, jSONObject3})).booleanValue();
                } else {
                    z = z3;
                    JSONObject fields2 = data.getFields();
                    String string3 = fields2 != null ? fields2.getString("filterX") : null;
                    if (string3 == null || string3.length() == 0 || jSONObject3 == null) {
                        zC = false;
                    } else {
                        try {
                            Object objB = pe0.b.b(jSONObject3, string3);
                            if (objB instanceof String) {
                                zC = H.c(kotlin.text.t.p(kotlin.text.t.p((String) objB, "false", "0"), "true", "1"));
                            } else {
                                Result.constructor-impl(kotlin.l.a);
                                zC = false;
                            }
                        } catch (Throwable th) {
                            Result.constructor-impl(kotlin.g.a(th));
                        }
                    }
                }
                boolean z4 = z || zC;
                if (zA || z4) {
                    z2 = true;
                } else {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1497541112")) {
                        zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("1497541112", new Object[]{this, bVar})).booleanValue();
                    } else if (kotlin.jvm.internal.i.a(bVar.getFloorName(), "galaxy_main_sku_nonselectable")) {
                        JSONObject fields3 = bVar.getData().getFields();
                        JSONArray jSONArray = fields3 != null ? fields3.getJSONArray("skuProperties") : null;
                        if (jSONArray != null) {
                            Collection collectionE = kotlin.ranges.h.e(0, jSONArray.size());
                            if (!(collectionE instanceof Collection) || !collectionE.isEmpty()) {
                                kotlin.collections.d0 it2 = collectionE.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        JSONObject jSONObject4 = jSONArray.getJSONObject(it2.c());
                                        String string4 = jSONObject4 != null ? jSONObject4.getString("skuPropertyId") : null;
                                        if (string4 != null && !string4.equals("200007763")) {
                                            zBooleanValue = false;
                                        }
                                    }
                                }
                            }
                        }
                        zBooleanValue = true;
                    } else {
                        zBooleanValue = false;
                    }
                    if (zBooleanValue) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (!z2) {
                    arrayList2.add(obj2);
                }
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "242832306")) {
                list4 = (List) iSurgeon5.surgeon$dispatch("242832306", new Object[]{this, arrayList2});
            } else {
                ArrayList arrayList3 = new ArrayList();
                jt.b bVar2 = null;
                for (jt.b bVar3 : arrayList2) {
                    if (O(bVar3) && O(bVar2)) {
                        if (kotlin.jvm.internal.i.a(bVar3.getFloorName(), bVar2 != null ? bVar2.getFloorName() : null)) {
                            try {
                                if (!P(bVar2, bVar3)) {
                                    arrayList3.remove(arrayList3.size() - 1);
                                    arrayList3.add(bVar3);
                                    bVar2 = bVar3;
                                }
                                Result.constructor-impl(kotlin.l.a);
                            } catch (Throwable th2) {
                                Result.constructor-impl(kotlin.g.a(th2));
                            }
                        }
                    }
                    arrayList3.add(bVar3);
                    bVar2 = bVar3;
                }
                list4 = arrayList3;
            }
        }
        JSONObject jSONObject5 = jSONObject2 != null ? jSONObject2.getJSONObject("_extend_") : null;
        if (jSONObject5 != null) {
            F(jSONObject5);
        }
        z(list4, list2, list3);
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
    public final void Z(@NotNull List list, @Nullable AIProductDetailFragment$startCacheLookup$1.AnonymousClass1 anonymousClass1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2146027496")) {
            iSurgeon.surgeon$dispatch("2146027496", new Object[]{this, list, anonymousClass1});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.x;
        if (aIProductDetailViewModel.h2().d(RenderDataType.LOCAL_FAKE)) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EmptyList emptyListB = this.B.b((IGalaxyComponent) it.next());
                if (emptyListB == null) {
                    emptyListB = EmptyList.INSTANCE;
                }
                kotlin.collections.v.q(arrayList, (Iterable) emptyListB);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof com.aliexpress.android.moduleaidetail.ui.a) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (true) {
                AHETemplateItem aHETemplateItem = null;
                if (!it2.hasNext()) {
                    break;
                }
                JSONObject engineInfo = ((com.aliexpress.android.moduleaidetail.ui.a) it2.next()).getData().getEngineInfo();
                if (engineInfo != null) {
                    aHETemplateItem = new AHETemplateItem();
                    String string = engineInfo.getString("compName");
                    String str = InitSecurityBridge.BLANK_STRING;
                    if (string == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    aHETemplateItem.name = string;
                    String string2 = engineInfo.getString(DialogData.ActionBtn.ACTION_URL);
                    if (string2 != null) {
                        str = string2;
                    }
                    aHETemplateItem.templateUrl = str;
                    Long l = engineInfo.getLong("version");
                    aHETemplateItem.version = l == null ? 0L : l.longValue();
                }
                if (aHETemplateItem != null) {
                    arrayList3.add(aHETemplateItem);
                }
            }
            if (!arrayList3.isEmpty()) {
                anonymousClass1.invoke(arrayList3);
            }
            com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a aVar = com.aliexpress.android.moduleaidetail.legacy.detailbase.data.pageflash.b.a;
            JSONObject jSONObjectO = aVar.o(aVar.l(), aIProductDetailViewModel.a2().d().c());
            if (jSONObjectO != null) {
                F(jSONObjectO);
            }
            z(arrayList, null, null);
        }
    }

    @Override // pt.e, pt.g
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1191746105")) {
            iSurgeon.surgeon$dispatch("-1191746105", new Object[]{this});
        } else {
            this.x.C3();
        }
    }

    public final void a0(@NotNull JSONObject jSONObject, @NotNull RenderDataType renderDataType, @Nullable AIProductDetailFragment$observeViewModel$2$1 aIProductDetailFragment$observeViewModel$2$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-803855441")) {
            iSurgeon.surgeon$dispatch("-803855441", new Object[]{this, jSONObject, renderDataType, aIProductDetailFragment$observeViewModel$2$1});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "resultJson");
        kotlin.jvm.internal.i.f(renderDataType, "renderDataType");
        this.C = jSONObject;
        this.D = aIProductDetailFragment$observeViewModel$2$1;
        X(jSONObject, renderDataType, aIProductDetailFragment$observeViewModel$2$1, null);
    }

    public final void b0(JSONObject jSONObject, List list) {
        JSONObject jSONObject2;
        Object objB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1667080100")) {
            iSurgeon.surgeon$dispatch("1667080100", new Object[]{this, list, jSONObject});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IGalaxyComponent data = ((jt.b) it.next()).getData();
            JSONObject fields = data.getFields();
            if (kotlin.jvm.internal.i.a(fields != null ? fields.getString("needParse") : null, "true")) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "684193952")) {
                    iSurgeon2.surgeon$dispatch("684193952", new Object[]{this, data, jSONObject});
                } else {
                    JSONObject fields2 = data.getFields();
                    if (fields2 != null) {
                        for (Map.Entry entry : fields2.entrySet()) {
                            String str = (String) entry.getKey();
                            Object value = entry.getValue();
                            if (str != null) {
                                int iHashCode = str.hashCode();
                                if (iHashCode != -1274492040) {
                                    if (iHashCode != -854547488) {
                                        if (iHashCode == 93127292 && str.equals("async")) {
                                        }
                                    } else if (!str.equals("filterX")) {
                                    }
                                } else if (!str.equals("filter")) {
                                }
                            }
                            if ((value instanceof String) && kotlin.text.w.u((CharSequence) value, "$", false)) {
                                entry.setValue(pe0.b.b(jSONObject, value));
                            }
                        }
                    }
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1113138624")) {
                iSurgeon3.surgeon$dispatch("-1113138624", new Object[]{this, data, jSONObject});
            } else {
                JSONObject events = data.getEvents();
                if (events != null) {
                    try {
                        Iterator it2 = events.keySet().iterator();
                        while (it2.hasNext()) {
                            Object obj = events.get((String) it2.next());
                            JSONArray jSONArray = obj instanceof JSONArray ? (JSONArray) obj : null;
                            if (jSONArray != null) {
                                for (Object obj2 : jSONArray) {
                                    if ((obj2 instanceof JSONObject) && (jSONObject2 = ((JSONObject) obj2).getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS)) != null) {
                                        String string = jSONObject2.getString(DialogData.ActionBtn.ACTION_URL);
                                        if (string != null && (objB = pe0.b.b(jSONObject, string)) != null) {
                                            jSONObject2.put(DialogData.ActionBtn.ACTION_URL, objB);
                                        }
                                        JSONObject jSONObject3 = jSONObject2.getJSONObject("params");
                                        if (jSONObject3 != null) {
                                            for (Map.Entry entry2 : jSONObject3.entrySet()) {
                                                Object objB2 = pe0.b.b(jSONObject, entry2.getValue());
                                                if (objB2 != null) {
                                                    entry2.setValue(objB2.toString());
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
            }
        }
    }

    public final void c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-604548956")) {
            iSurgeon.surgeon$dispatch("-604548956", new Object[]{this});
        } else {
            this.G.e();
        }
    }

    public final void d0(@NotNull a0 a0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-573737539")) {
            iSurgeon.surgeon$dispatch("-573737539", new Object[]{this, a0Var});
        } else {
            kotlin.jvm.internal.i.f(a0Var, "registry");
            this.B.i(a0Var);
        }
    }

    public final void e0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "587037314")) {
            iSurgeon.surgeon$dispatch("587037314", new Object[]{this});
        } else {
            this.G.f(this.B.e());
        }
    }

    public final void f0() {
        Object next;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-99658179")) {
            iSurgeon.surgeon$dispatch("-99658179", new Object[]{this});
            return;
        }
        List<List<IAncItemModel>> listH = H();
        if (listH == null) {
            return;
        }
        ArrayList arrayListN = kotlin.collections.s.n(listH);
        Iterator it = arrayListN.iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (((IAncItemModel) it.next()) instanceof com.aliexpress.android.moduleaidetail.ui.description.l) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        Iterator it2 = arrayListN.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            IAncItemModel iAncItemModel = (IAncItemModel) next;
            if ((iAncItemModel instanceof com.aliexpress.android.moduleaidetail.ui.description.j) && ((com.aliexpress.android.moduleaidetail.ui.description.j) iAncItemModel).T0() != null) {
                break;
            }
        }
        com.aliexpress.android.moduleaidetail.ui.description.j jVar = next instanceof com.aliexpress.android.moduleaidetail.ui.description.j ? (com.aliexpress.android.moduleaidetail.ui.description.j) next : null;
        if (jVar == null) {
            return;
        }
        EmptyList emptyListT0 = jVar.T0();
        if (emptyListT0 == null) {
            emptyListT0 = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListN) {
            if (!(((IAncItemModel) obj) instanceof com.aliexpress.android.moduleaidetail.ui.description.l)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayListJ0 = kotlin.collections.y.j0(arrayList);
        kotlin.jvm.internal.i.d(emptyListT0, "null cannot be cast to non-null type kotlin.collections.List<com.aliexpress.anc.core.container.pojo.IAncItemModel>");
        arrayListJ0.addAll(i, (Collection) emptyListT0);
        z(arrayListJ0, this.E, this.F);
    }

    public final void g0(@NotNull ArrayList arrayList) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827872411")) {
            iSurgeon.surgeon$dispatch("-1827872411", new Object[]{this, arrayList});
            return;
        }
        JSONObject jSONObject2 = this.C;
        if (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("global")) == null || !H.a(jSONObject, arrayList)) {
            return;
        }
        S(jSONObject2);
    }

    public final void h0(@NotNull com.alibaba.arch.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1546882458")) {
            iSurgeon.surgeon$dispatch("-1546882458", new Object[]{this, hVar});
        } else {
            kotlin.jvm.internal.i.f(hVar, "state");
            E(hVar);
        }
    }

    public final void i0(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        String string;
        Object next;
        IGalaxyComponent data;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1072393531")) {
            iSurgeon.surgeon$dispatch("-1072393531", new Object[]{this, jSONObject, jSONObject2});
            return;
        }
        if (jSONObject == null || (string = jSONObject.getString("treeKey")) == null) {
            return;
        }
        JSONObject fields = null;
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return;
        }
        e60.c cVar = e60.c.a;
        boolean zA = cVar.a(jSONObject2, string);
        List<List<IAncItemModel>> listH = H();
        if (listH != null) {
            kotlin.sequences.e.a aVar = new kotlin.sequences.e.a(kotlin.sequences.v.f(kotlin.collections.y.y(listH), new kv1.l<Object, Boolean>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIDetailPageSource$updateVehicleFloorSelection$$inlined$filterIsInstance$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m661invoke(@Nullable Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "800376519") ? (Boolean) iSurgeon2.surgeon$dispatch("800376519", new Object[]{this, obj}) : Boolean.valueOf(obj instanceof jt.b);
                }
            }));
            do {
                if (!aVar.hasNext()) {
                    next = null;
                    break;
                }
                next = aVar.next();
            } while (!cVar.b(((jt.b) next).getData()));
            jt.b bVar = (jt.b) next;
            if (bVar != null && (data = bVar.getData()) != null) {
                fields = data.getFields();
            }
        }
        if (fields != null && fields != jSONObject2) {
            zA = cVar.a(fields, string) || zA;
        }
        for (IGalaxyComponent iGalaxyComponent : this.B.e()) {
            if (cVar.b(iGalaxyComponent)) {
                zA = cVar.a(iGalaxyComponent.getFields(), string) || zA;
            }
        }
    }

    @Override // pt.e
    public final void x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "789598428")) {
            iSurgeon.surgeon$dispatch("789598428", new Object[]{this});
        }
    }
}
