package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a3 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap a = new LinkedHashMap();

    public static q0 b(a3 a3Var, String str, AISkuPanelViewModel aISkuPanelViewModel, IGalaxyComponent iGalaxyComponent) {
        a3Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1456505362")) {
            return (q0) iSurgeon.surgeon$dispatch("-1456505362", new Object[]{a3Var, str, aISkuPanelViewModel, iGalaxyComponent, null});
        }
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVm");
        b3 b3VarA = a3Var.a(str);
        if (b3VarA != null) {
            return b3VarA.c(iGalaxyComponent, aISkuPanelViewModel, null);
        }
        return null;
    }

    public final b3 a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "125071650")) {
            return (b3) iSurgeon.surgeon$dispatch("125071650", new Object[]{this, str});
        }
        List list = (List) this.a.get(str);
        if (list != null) {
            return (b3) kotlin.collections.y.J(0, list);
        }
        return null;
    }

    @NotNull
    public final List c(@NotNull String str, @NotNull AISkuPanelViewModel aISkuPanelViewModel, @NotNull GalaxyComponent galaxyComponent, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1363457970")) {
            return (List) iSurgeon.surgeon$dispatch("1363457970", new Object[]{this, str, aISkuPanelViewModel, galaxyComponent, jSONObject});
        }
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVm");
        ArrayList arrayList = new ArrayList();
        b3 b3VarA = a(str);
        if (b3VarA != null) {
            q0 q0VarC = b3VarA.c(galaxyComponent, aISkuPanelViewModel, jSONObject);
            if (q0VarC != null) {
                arrayList.add(q0VarC);
                return arrayList;
            }
            try {
                Result.constructor-impl(Boolean.valueOf(arrayList.addAll(b3VarA.b(this, aISkuPanelViewModel, galaxyComponent))));
                return arrayList;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return arrayList;
    }

    public final void d(@NotNull b3 b3Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "228839133")) {
            iSurgeon.surgeon$dispatch("228839133", new Object[]{this, b3Var});
            return;
        }
        synchronized (this.a) {
            try {
                for (String str : b3Var.a()) {
                    LinkedHashMap linkedHashMap = this.a;
                    Object arrayList = linkedHashMap.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(str, arrayList);
                    }
                    ((List) arrayList).add(0, b3Var);
                }
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
