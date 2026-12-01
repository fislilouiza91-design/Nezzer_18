package com.aliexpress.android.aeaicart.ui.recommend.repo;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.recommend.AddOnRecommendListPage;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qu.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AddOnPageSource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a = 1;

    @NotNull
    public final e b = f.b(new a<d>() { // from class: com.aliexpress.android.aeaicart.ui.recommend.repo.AddOnPageSource$addOnRepo$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final d invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1330417444") ? (d) iSurgeon.surgeon$dispatch("1330417444", new Object[]{this}) : new d();
        }
    });

    @NotNull
    public final ArrayList c = new ArrayList();

    @Nullable
    public AHETemplateItem d;

    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5 A[LOOP:0: B:44:0x00df->B:46:0x00e5, LOOP_END] */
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
    public static void a(AddOnPageSource addOnPageSource, AddOnRecommendListPage.a aVar, BusinessResult businessResult) {
        JSONArray jSONArray;
        AHETemplateItem aHETemplateItem;
        ISurgeon iSurgeon;
        pu.a.C0184a c0184a;
        EmptyList arrayList;
        Iterator it;
        EmptyList emptyList;
        Long lI;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "716909202")) {
            iSurgeon2.surgeon$dispatch("716909202", new Object[]{addOnPageSource, aVar, businessResult});
            return;
        }
        i.f(addOnPageSource, "this$0");
        Object data = businessResult != null ? businessResult.getData() : null;
        JSONObject jSONObject = data instanceof JSONObject ? (JSONObject) data : null;
        if (businessResult == null || !businessResult.isSuccessful()) {
            aVar.a(businessResult != null ? businessResult.getResultMsg() : null);
            return;
        }
        addOnPageSource.a++;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1979935531")) {
            emptyList = (List) iSurgeon3.surgeon$dispatch("-1979935531", new Object[]{addOnPageSource, jSONObject});
        } else if (addOnPageSource.d != null) {
            jSONArray = jSONObject.getJSONArray("fusionItems");
            if (jSONArray == null) {
                emptyList = EmptyList.INSTANCE;
            } else {
                aHETemplateItem = addOnPageSource.d;
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1375618939")) {
                    emptyList = (List) iSurgeon.surgeon$dispatch("1375618939", new Object[]{addOnPageSource, jSONArray, aHETemplateItem});
                } else if (aHETemplateItem == null) {
                    emptyList = EmptyList.INSTANCE;
                } else {
                    c0184a = new pu.a.C0184a(aHETemplateItem.name);
                    arrayList = new ArrayList(s.m(jSONArray));
                    it = jSONArray.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new pu.a(it.next(), c0184a));
                    }
                    emptyList = arrayList;
                }
            }
        } else {
            JSONObject jSONObject2 = jSONObject.getJSONObject("dxTemplate");
            if (jSONObject2 == null) {
                emptyList = EmptyList.INSTANCE;
            } else {
                AHETemplateItem aHETemplateItem2 = new AHETemplateItem();
                aHETemplateItem2.name = jSONObject2.getString("name");
                String string = jSONObject2.getString("version");
                aHETemplateItem2.version = (string == null || (lI = kotlin.text.s.i(string)) == null) ? 1L : lI.longValue();
                aHETemplateItem2.templateUrl = jSONObject2.getString(DialogData.ActionBtn.ACTION_URL);
                addOnPageSource.d = aHETemplateItem2;
                jSONArray = jSONObject.getJSONArray("fusionItems");
                if (jSONArray == null) {
                    emptyList = EmptyList.INSTANCE;
                } else {
                    aHETemplateItem = addOnPageSource.d;
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1375618939")) {
                        emptyList = (List) iSurgeon.surgeon$dispatch("1375618939", new Object[]{addOnPageSource, jSONArray, aHETemplateItem});
                    } else if (aHETemplateItem == null) {
                        emptyList = EmptyList.INSTANCE;
                    } else {
                        c0184a = new pu.a.C0184a(aHETemplateItem.name);
                        arrayList = new ArrayList(s.m(jSONArray));
                        it = jSONArray.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new pu.a(it.next(), c0184a));
                        }
                        emptyList = arrayList;
                    }
                }
            }
        }
        addOnPageSource.c.addAll((Collection) emptyList);
        aVar.b(emptyList, addOnPageSource.d, jSONObject);
    }

    @NotNull
    public final List<pu.a> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1635069617") ? (List) iSurgeon.surgeon$dispatch("-1635069617", new Object[]{this}) : this.c;
    }

    public final void c(boolean z, @Nullable Map map, @NotNull AddOnRecommendListPage.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "13317756")) {
            iSurgeon.surgeon$dispatch("13317756", new Object[]{this, Boolean.valueOf(z), map, aVar});
            return;
        }
        if (!z) {
            this.a = 1;
            this.c.clear();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        (InstrumentAPI.support(iSurgeon2, "1270694652") ? (d) iSurgeon2.surgeon$dispatch("1270694652", new Object[]{this}) : (d) this.b.getValue()).b(this.a, map, new qu.a(this, aVar));
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "596166781")) {
            iSurgeon.surgeon$dispatch("596166781", new Object[]{this});
        } else {
            this.c.clear();
            this.a = 1;
        }
    }
}
