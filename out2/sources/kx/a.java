package kx;

import android.os.Looper;
import android.util.Log;
import anet.channel.session.h;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.featuremanager.o;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import d61.e;
import d61.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: kx.a$a, reason: collision with other inner class name */
    public static final class C0156a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Object a;

        @NotNull
        public final Object b;

        public C0156a(@NotNull Map<String, ? extends AHETemplateItem> map, @NotNull List<? extends AHETemplateItem> list) {
            i.f(list, "forceTemplateList");
            this.a = map;
            this.b = list;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, com.ahe.android.hybridengine.template.download.AHETemplateItem>] */
        @NotNull
        public final Map<String, AHETemplateItem> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-563949") ? (Map) iSurgeon.surgeon$dispatch("-563949", new Object[]{this}) : this.a;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<com.ahe.android.hybridengine.template.download.AHETemplateItem>] */
        @NotNull
        public final List<AHETemplateItem> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1601283554") ? (List) iSurgeon.surgeon$dispatch("1601283554", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "635344563")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("635344563", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof C0156a) {
                    C0156a c0156a = (C0156a) obj;
                    if (this.a.equals(c0156a.a) && i.a(this.b, c0156a.b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-539209622") ? ((Integer) iSurgeon.surgeon$dispatch("-539209622", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-667478822")) {
                return (String) iSurgeon.surgeon$dispatch("-667478822", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("FilterResult(aheTemplateMap=");
            sb.append(this.a);
            sb.append(", forceTemplateList=");
            return h.c(sb, this.b, ')');
        }
    }

    public static Object a(Map map, x0 x0Var, f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1892696604")) {
            return iSurgeon.surgeon$dispatch("1892696604", new Object[]{map, x0Var, eVar});
        }
        i.f(map, "$templateMap");
        i.f(x0Var, "$engine");
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                AHETemplateItem aHETemplateItem = (AHETemplateItem) ((Map.Entry) it.next()).getValue();
                AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
                if (aHETemplateItemF == null || aHETemplateItemF.version != aHETemplateItem.version) {
                    arrayList.add(aHETemplateItem);
                }
            }
            if (arrayList.isEmpty()) {
                return Integer.valueOf(Log.d("AHETemplateHelper", "downloadAheTemplate no need to download"));
            }
            AHEngine aHEngineH = x0Var.h();
            if (aHEngineH == null) {
                return null;
            }
            aHEngineH.k(arrayList);
            return l.a;
        } catch (Exception e) {
            return Integer.valueOf(Log.e("AHETemplateHelper", "downloadAheTemplate failed: " + e.getMessage()));
        }
    }

    public final void b(@Nullable x0 x0Var, @NotNull Map<String, ? extends AHETemplateItem> map, @NotNull List<? extends AHETemplateItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1929062762")) {
            iSurgeon.surgeon$dispatch("-1929062762", new Object[]{this, x0Var, map, list});
            return;
        }
        i.f(map, "templateMap");
        i.f(list, "forceTemplateList");
        if (map.isEmpty() || x0Var == null) {
            return;
        }
        if (!i.a(Thread.currentThread(), Looper.getMainLooper().getThread()) && !list.isEmpty()) {
            x0Var.u(list);
        }
        e.b().b(new o(map, x0Var));
    }

    @NotNull
    public final C0156a c(@Nullable JSONArray jSONArray, @Nullable b bVar) {
        String string;
        String string2;
        l lVar;
        char c = 2;
        char c2 = 3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1496895463")) {
            return (C0156a) iSurgeon.surgeon$dispatch("-1496895463", new Object[]{this, jSONArray, bVar});
        }
        if (jSONArray == null) {
            return new C0156a(i0.e(), EmptyList.INSTANCE);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        int size = jSONArray.size();
        int i = 0;
        while (i < size) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (jSONObject != null && (string = jSONObject.getString("templateName")) != null && t.t(string, "ahe_", false) && !linkedHashMap.containsKey(string) && (string2 = jSONObject.getString(DialogData.ActionBtn.ACTION_URL)) != null) {
                long longValue = jSONObject.getLongValue("version");
                AHETemplateItem aHETemplateItem = new AHETemplateItem();
                aHETemplateItem.name = string;
                aHETemplateItem.version = longValue;
                aHETemplateItem.templateUrl = string2;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "851971439")) {
                    Object[] objArr = new Object[5];
                    objArr[0] = this;
                    objArr[1] = jSONObject;
                    objArr[c] = aHETemplateItem;
                    objArr[c2] = bVar;
                    objArr[4] = arrayList;
                    iSurgeon2.surgeon$dispatch("851971439", objArr);
                } else if (bVar != null) {
                    try {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("extraInfo");
                        if (jSONObject2 != null) {
                            long longValue2 = jSONObject2.getLongValue("forceUpdateVersion");
                            String str = aHETemplateItem.name;
                            i.e(str, "template.name");
                            Long lB = bVar.b(aHETemplateItem.version, str);
                            if (lB == null || lB.longValue() < longValue2) {
                                arrayList.add(aHETemplateItem);
                            }
                            lVar = l.a;
                        } else {
                            lVar = null;
                        }
                        Result.constructor-impl(lVar);
                    } catch (Throwable th) {
                        Result.constructor-impl(g.a(th));
                    }
                }
                linkedHashMap.put(string, aHETemplateItem);
            }
            i++;
            c = 2;
            c2 = 3;
        }
        return new C0156a(linkedHashMap, arrayList);
    }
}
