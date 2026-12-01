package com.aliexpress.sky.user.manager;

import android.content.ContextWrapper;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final i a = new i();

    @Nullable
    public static AHEngine b;

    @Nullable
    public static ArrayList<n61.b> c;

    public static void a(d5.c cVar) {
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1493469603")) {
            iSurgeon.surgeon$dispatch("-1493469603", new Object[]{cVar});
            return;
        }
        ArrayList<n61.b> arrayList2 = c;
        if (arrayList2 == null || arrayList2.isEmpty() || (arrayList = cVar.a) == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList(c);
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            n61.b bVar = (n61.b) arrayList3.get(i);
            if (bVar != null) {
                bVar.a(arrayList);
            }
        }
    }

    public final void b(@Nullable String str, @Nullable Long l, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "383015149")) {
            iSurgeon.surgeon$dispatch("383015149", new Object[]{this, str, l, str2});
            return;
        }
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return;
        }
        AHETemplateItem aHETemplateItem = new AHETemplateItem();
        aHETemplateItem.name = str;
        aHETemplateItem.version = l.longValue();
        aHETemplateItem.templateUrl = str2;
        AHEngine aHEngineC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(aHETemplateItem);
        aHEngineC.k(arrayList);
    }

    @NotNull
    public final AHEngine c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2117930341")) {
            return (AHEngine) iSurgeon.surgeon$dispatch("2117930341", new Object[]{this});
        }
        if (b == null) {
            synchronized (this) {
                try {
                    if (b == null) {
                        b = a.e();
                    }
                    kotlin.l lVar = kotlin.l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        AHEngine aHEngine = b;
        kotlin.jvm.internal.i.c(aHEngine);
        return aHEngine;
    }

    public final void d(@Nullable AEApp aEApp, @Nullable String str, @Nullable Long l, @Nullable String str2, @Nullable JSONObject jSONObject, @Nullable n61.b bVar, @Nullable n61.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1555879582")) {
            iSurgeon.surgeon$dispatch("1555879582", new Object[]{this, aEApp, str, l, str2, jSONObject, bVar, cVar});
            return;
        }
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return;
        }
        AHETemplateItem aHETemplateItem = new AHETemplateItem();
        aHETemplateItem.name = str;
        aHETemplateItem.version = l.longValue();
        aHETemplateItem.templateUrl = str2;
        AHEngine aHEngineC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(aHETemplateItem);
        aHEngineC.k(arrayList);
        AHETemplateItem aHETemplateItemM = aHEngineC.m(aHETemplateItem);
        if (aHETemplateItemM != null) {
            g(aEApp, jSONObject, aHEngineC, aHETemplateItemM, cVar);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1217470320")) {
            iSurgeon2.surgeon$dispatch("-1217470320", new Object[]{this, bVar});
        } else {
            if (c == null) {
                c = new ArrayList<>();
            }
            ArrayList<n61.b> arrayList2 = c;
            if (arrayList2 != null && !arrayList2.contains(bVar)) {
                arrayList2.add(bVar);
            }
        }
        cVar.c();
    }

    public final AHEngine e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1025716455")) {
            return (AHEngine) iSurgeon.surgeon$dispatch("-1025716455", new Object[]{this});
        }
        x0 x0Var = new x0(com.lazada.msg.ui.component.translationpanel.i.a("AESky", true));
        x0Var.o(new h());
        AHEngine aHEngineH = x0Var.h();
        kotlin.jvm.internal.i.e(aHEngineH, "aheEngineRouter.engine");
        return aHEngineH;
    }

    public final void f(@Nullable n61.b bVar) {
        ArrayList<n61.b> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "254399557")) {
            iSurgeon.surgeon$dispatch("254399557", new Object[]{this, bVar});
        } else {
            if (bVar == null || (arrayList = c) == null || arrayList == null) {
                return;
            }
            arrayList.remove(bVar);
        }
    }

    public final void g(@Nullable ContextWrapper contextWrapper, @Nullable JSONObject jSONObject, @NotNull AHEngine aHEngine, @NotNull AHETemplateItem aHETemplateItem, @Nullable n61.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-583239156")) {
            iSurgeon.surgeon$dispatch("-583239156", new Object[]{this, contextWrapper, jSONObject, aHEngine, aHETemplateItem, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(aHEngine, "engine");
        f0 f0VarJ = aHEngine.j(contextWrapper, aHETemplateItem);
        kotlin.jvm.internal.i.e(f0VarJ, "engine.createView(context, resultItem)");
        if (f0VarJ.a == null || f0VarJ.c()) {
            if (cVar != null) {
                cVar.b();
            }
            HashMap map = new HashMap();
            if (f0VarJ.a() != null) {
                String string = f0VarJ.a().toString();
                kotlin.jvm.internal.i.e(string, "createAHEResult.aheError.toString()");
                map.put("reason", string);
            }
            com.aliexpress.sky.user.util.c0.f("SkyRenderTemplateFailed", map);
            Objects.toString(f0VarJ.a());
            return;
        }
        f0 f0VarX = aHEngine.X(contextWrapper, (AHERootView) f0VarJ.a, aHETemplateItem, jSONObject, -1, new AHERenderOptions.a().c(o6.d.e()).k(o6.d.f()).a());
        if (f0VarX.a != null && !f0VarX.c()) {
            if (cVar != null) {
                cVar.a((AHERootView) f0VarX.a);
                return;
            }
            return;
        }
        if (cVar != null) {
            cVar.b();
        }
        HashMap map2 = new HashMap();
        if (f0VarX.a() != null) {
            String string2 = f0VarX.a().toString();
            kotlin.jvm.internal.i.e(string2, "aheResult.aheError.toString()");
            map2.put("reason", string2);
        }
        com.aliexpress.sky.user.util.c0.f("SkyRenderTemplateFailed", map2);
        Objects.toString(f0VarJ.a());
    }
}
