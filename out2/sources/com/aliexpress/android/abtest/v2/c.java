package com.aliexpress.android.abtest.v2;

import android.text.TextUtils;
import au.f;
import au.g;
import au.h;
import au.i;
import au.j;
import au.k;
import au.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.v2.model.NewExperimentCondition;
import com.aliexpress.android.abtest.v2.model.NewExperimentItem;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a;

    @NotNull
    public static final Set<String> b;

    @NotNull
    public static final Map<String, au.a> c;

    static {
        c cVar = new c();
        a = cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        b = InstrumentAPI.support(iSurgeon, "2113052359") ? (Set) iSurgeon.surgeon$dispatch("2113052359", new Object[]{cVar}) : o.A(new String[]{"mtop.platform", "mtop.appVersion", "device.channel", "service.crowd"});
        ISurgeon iSurgeon2 = $surgeonFlag;
        c = InstrumentAPI.support(iSurgeon2, "-35876197") ? (Map) iSurgeon2.surgeon$dispatch("-35876197", new Object[]{cVar}) : i0.i(new Pair[]{new Pair(new au.c().b(), new au.c()), new Pair(new j().b(), new j()), new Pair(new au.e().b(), new au.e()), new Pair(new f().b(), new f()), new Pair(new h().b(), new h()), new Pair(new i().b(), new i()), new Pair(new au.b().b(), new au.b()), new Pair(new k().b(), new k()), new Pair(new g().b(), new g())});
    }

    public final boolean a(@Nullable NewExperimentItem newExperimentItem, @NotNull Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1408146053")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1408146053", new Object[]{this, newExperimentItem, map})).booleanValue();
        }
        List<NewExperimentCondition> list = newExperimentItem.conditions;
        if (list == null || list.isEmpty()) {
            return true;
        }
        if (TextUtils.isEmpty(newExperimentItem.operator)) {
            newExperimentItem.operator = "$and";
        }
        try {
            String str = newExperimentItem.operator;
            EmptyList emptyList = newExperimentItem.conditions;
            if (emptyList == null) {
                emptyList = EmptyList.INSTANCE;
            }
            return c(str, emptyList, map);
        } catch (Exception e) {
            bu.b.f("ExpressionEvaluator", e.getMessage(), e);
            return false;
        }
    }

    public final boolean b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-37083581")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-37083581", new Object[]{this, str})).booleanValue();
        }
        return "$and".equals(str) || "$or".equals(str);
    }

    public final boolean c(String str, List<? extends NewExperimentCondition> list, Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-225216137")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-225216137", new Object[]{this, str, list, map})).booleanValue();
        }
        List<? extends NewExperimentCondition> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            try {
                boolean zA = kotlin.jvm.internal.i.a(str, "$and");
                c cVar = a;
                if (zA) {
                    List<? extends NewExperimentCondition> list3 = list;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        for (NewExperimentCondition newExperimentCondition : list3) {
                            String str2 = newExperimentCondition.operator;
                            kotlin.jvm.internal.i.e(str2, "it.operator");
                            if (!(cVar.b(str2) ? cVar.c(newExperimentCondition.operator, null, map) : cVar.d(newExperimentCondition, map))) {
                            }
                        }
                    }
                    return true;
                }
                if (kotlin.jvm.internal.i.a(str, "$or")) {
                    List<? extends NewExperimentCondition> list4 = list;
                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                        for (NewExperimentCondition newExperimentCondition2 : list4) {
                            String str3 = newExperimentCondition2.operator;
                            kotlin.jvm.internal.i.e(str3, "it.operator");
                            if (cVar.b(str3) ? cVar.c(newExperimentCondition2.operator, null, map) : cVar.d(newExperimentCondition2, map)) {
                                return true;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                bu.b.f("ExpressionEvaluator", e.getMessage(), e);
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:67:0x0158 A[RETURN] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean d(NewExperimentCondition newExperimentCondition, Map<String, ? extends Object> map) {
        Object objB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1329722707")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1329722707", new Object[]{this, newExperimentCondition, map})).booleanValue();
        }
        if (!TextUtils.isEmpty(newExperimentCondition.name) && !TextUtils.isEmpty(newExperimentCondition.operator)) {
            if (b.contains(newExperimentCondition.name)) {
                String str = newExperimentCondition.name;
                kotlin.jvm.internal.i.e(str, "condition.name");
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "42650914")) {
                    objB = iSurgeon2.surgeon$dispatch("42650914", new Object[]{this, str});
                } else if (TextUtils.isEmpty(str)) {
                    objB = null;
                } else if ("mtop.platform".equals(str)) {
                    objB = "android";
                } else if ("mtop.appVersion".equals(str)) {
                    objB = bu.d.c().a();
                } else if ("device.channel".equals(str)) {
                    objB = bu.d.c().b();
                } else {
                    objB = null;
                }
            } else {
                objB = map.get(newExperimentCondition.name);
            }
            bu.b.d("ExpressionEvaluator", "relationalOperate (" + ((Object) newExperimentCondition.name) + (char) 65288 + objB + (char) 65289 + ((Object) newExperimentCondition.operator) + ' ' + ((Object) newExperimentCondition.value) + ')');
            if ("mtop.appVersion".equals(newExperimentCondition.name)) {
                String str2 = newExperimentCondition.operator;
                if (str2 != null) {
                    switch (str2.hashCode()) {
                        case 37905:
                            if (str2.equals("$gt")) {
                                return m.b(objB, newExperimentCondition.value);
                            }
                            break;
                        case 38060:
                            if (str2.equals("$lt")) {
                                return !m.b(objB, newExperimentCondition.value);
                            }
                            break;
                        case 1175156:
                            if (str2.equals("$gte")) {
                                if (m.a(objB, newExperimentCondition.value) || m.b(objB, newExperimentCondition.value)) {
                                    return true;
                                }
                            }
                            break;
                        case 1179961:
                            if (str2.equals("$lte")) {
                                if (m.a(objB, newExperimentCondition.value) || !m.b(objB, newExperimentCondition.value)) {
                                    return true;
                                }
                            }
                            break;
                    }
                }
            } else {
                "service.crowd".equals(newExperimentCondition.name);
            }
            au.a aVar = c.get(newExperimentCondition.operator);
            if (aVar != null && aVar.a(objB, newExperimentCondition.value)) {
                return true;
            }
        }
        return false;
    }
}
