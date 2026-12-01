package com.aliexpress.android.downgrade.util;

import android.widget.Toast;
import androidx.recyclerview.widget.a;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.downgrade.AEDowngrade;
import com.aliexpress.android.downgrade.rule.BusinessRule;
import com.aliexpress.android.downgrade.rule.DefaultRule;
import com.aliexpress.android.downgrade.strategy.DowngradeStrategy;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i;
import m20.b;
import m20.d;
import m20.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class FilterHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final FilterHelper a = new FilterHelper();

    public final Map<String, String> a(int i, float f, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1219607598")) {
            return (Map) iSurgeon.surgeon$dispatch("-1219607598", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), str, str2});
        }
        HashMap map = new HashMap();
        try {
            map.put("upload_type", "AEDowngradeSDK.slave");
            map.put("device_runtime_sore", String.valueOf(i));
            map.put("hardware_sore", String.valueOf(f));
            AppStatesUtils.a aVar = AppStatesUtils.f;
            map.put("page_url", aVar.a().n());
            map.put("device_mem_left", String.valueOf(aVar.a().h()));
            map.put("device_mem_percent", String.valueOf(aVar.a().i()));
            map.put("cold_launch_time", String.valueOf(aVar.a().b()));
            map.put("percent", String.valueOf(aVar.a().o()));
            map.put("tactics_function", CyPrCtPickerV2ResultParams.TYPE_NORMAL);
            map.put("tactics_performance", str);
            b.a.a(str2, map);
            if (aVar.a().f()) {
                Toast.makeText(aVar.a().d(), "performanceType " + str, 1).show();
                return map;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }

    public final float b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1548329105") ? ((Float) iSurgeon.surgeon$dispatch("1548329105", new Object[]{this})).floatValue() : AppStatesUtils.f.a().c(c());
    }

    public final List<String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1933142519") ? (List) iSurgeon.surgeon$dispatch("1933142519", new Object[]{this}) : new ArrayList<String>() { // from class: com.aliexpress.android.downgrade.util.FilterHelper$getDefaultList$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                add("10");
                add("1");
                add("0.1");
                add("50");
                add("10");
            }

            @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ boolean contains(Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1243184618")) {
                    return ((Boolean) iSurgeon2.surgeon$dispatch("-1243184618", new Object[]{this, obj})).booleanValue();
                }
                if (obj instanceof String) {
                    return contains((String) obj);
                }
                return false;
            }

            public /* bridge */ int getSize() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-184795951") ? ((Integer) iSurgeon2.surgeon$dispatch("-184795951", new Object[]{this})).intValue() : super.size();
            }

            @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
            public final /* bridge */ int indexOf(Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1820448101")) {
                    return ((Integer) iSurgeon2.surgeon$dispatch("-1820448101", new Object[]{this, obj})).intValue();
                }
                if (obj instanceof String) {
                    return indexOf((String) obj);
                }
                return -1;
            }

            @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
            public final /* bridge */ int lastIndexOf(Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-699526063")) {
                    return ((Integer) iSurgeon2.surgeon$dispatch("-699526063", new Object[]{this, obj})).intValue();
                }
                if (obj instanceof String) {
                    return lastIndexOf((String) obj);
                }
                return -1;
            }

            @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
            public final /* bridge */ String remove(int i) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "327887086") ? (String) iSurgeon2.surgeon$dispatch("327887086", new Object[]{this, Integer.valueOf(i)}) : removeAt(i);
            }

            public /* bridge */ String removeAt(int i) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-992451717") ? (String) iSurgeon2.surgeon$dispatch("-992451717", new Object[]{this, Integer.valueOf(i)}) : remove(i);
            }

            @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ int size() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "1677911687") ? ((Integer) iSurgeon2.surgeon$dispatch("1677911687", new Object[]{this})).intValue() : getSize();
            }

            public /* bridge */ boolean contains(String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "57129988") ? ((Boolean) iSurgeon2.surgeon$dispatch("57129988", new Object[]{this, str})).booleanValue() : super.contains((Object) str);
            }

            public /* bridge */ int indexOf(String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-520133495") ? ((Integer) iSurgeon2.surgeon$dispatch("-520133495", new Object[]{this, str})).intValue() : super.indexOf((Object) str);
            }

            public /* bridge */ int lastIndexOf(String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "600788543") ? ((Integer) iSurgeon2.surgeon$dispatch("600788543", new Object[]{this, str})).intValue() : super.lastIndexOf((Object) str);
            }

            @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ boolean remove(Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "692818129")) {
                    return ((Boolean) iSurgeon2.surgeon$dispatch("692818129", new Object[]{this, obj})).booleanValue();
                }
                if (obj instanceof String) {
                    return remove((String) obj);
                }
                return false;
            }

            public /* bridge */ boolean remove(String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "1993132735") ? ((Boolean) iSurgeon2.surgeon$dispatch("1993132735", new Object[]{this, str})).booleanValue() : super.remove((Object) str);
            }
        };
    }

    @NotNull
    public final Map<String, Integer> d(@Nullable DefaultRule defaultRule) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "504893048")) {
            return (Map) iSurgeon.surgeon$dispatch("504893048", new Object[]{this, defaultRule});
        }
        HashMap map = new HashMap(4);
        if (defaultRule.getPerformanceWeights() == null) {
            a.b(0, 0, "cold_launch", "runtime_CPU", map);
            a.b(0, 100, "runtime_MEM", "hardware", map);
            return map;
        }
        e eVar = e.a;
        DefaultRule.PerformanceWeights performanceWeights = defaultRule.getPerformanceWeights();
        map.put("cold_launch", Integer.valueOf(eVar.c(0, performanceWeights != null ? performanceWeights.getColdLaunch() : null)));
        DefaultRule.PerformanceWeights performanceWeights2 = defaultRule.getPerformanceWeights();
        map.put("runtime_CPU", Integer.valueOf(eVar.c(0, performanceWeights2 != null ? performanceWeights2.getRuntimeCPU() : null)));
        DefaultRule.PerformanceWeights performanceWeights3 = defaultRule.getPerformanceWeights();
        map.put("runtime_MEM", Integer.valueOf(eVar.c(0, performanceWeights3 != null ? performanceWeights3.getRuntimeMEM() : null)));
        DefaultRule.PerformanceWeights performanceWeights4 = defaultRule.getPerformanceWeights();
        map.put("hardware", Integer.valueOf(eVar.c(100, performanceWeights4 != null ? performanceWeights4.getHardware() : null)));
        return map;
    }

    @Nullable
    public final DowngradeStrategy e(@NotNull DefaultRule defaultRule, @Nullable String str) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1389333391")) {
            return (DowngradeStrategy) iSurgeon.surgeon$dispatch("1389333391", new Object[]{this, defaultRule, str});
        }
        Map<String, Integer> mapD = d(defaultRule);
        float fB = b();
        float fG = g();
        float f = f(mapD.get("runtime_CPU"));
        d dVar = d.b;
        dVar.a("FilterHelper", "coldLaunchScore: " + fB);
        dVar.a("FilterHelper", "runtimeMemScore: " + fG);
        dVar.a("FilterHelper", "runtimeCpuScore: " + f);
        AppStatesUtils.a aVar = AppStatesUtils.f;
        float fJ = aVar.a().j();
        int iK = aVar.a().k(mapD, fB, f, fG, fJ);
        dVar.a("FilterHelper", "pureDeviceScore: " + fJ);
        dVar.a("FilterHelper", "runDeviceScore: " + iK);
        HashMap map = new HashMap(2);
        e eVar = e.a;
        DefaultRule.ScoreTacticsMapping scoreTacticsMapping = defaultRule.getScoreTacticsMapping();
        map.put("high", Integer.valueOf(eVar.c(40, scoreTacticsMapping != null ? scoreTacticsMapping.getHigh() : null)));
        DefaultRule.ScoreTacticsMapping scoreTacticsMapping2 = defaultRule.getScoreTacticsMapping();
        map.put("low", Integer.valueOf(eVar.c(20, scoreTacticsMapping2 != null ? scoreTacticsMapping2.getLow() : null)));
        Integer num = (Integer) map.get("high");
        if (iK > (num != null ? num.intValue() : 40)) {
            str2 = CyPrCtPickerV2ResultParams.TYPE_NORMAL;
        } else {
            Integer num2 = (Integer) map.get("low");
            str2 = iK > (num2 != null ? num2.intValue() : 20) ? "partDegrade" : "degrade";
        }
        return AEDowngrade.INSTANCE.b() ? new DowngradeStrategy.a().g(CyPrCtPickerV2ResultParams.TYPE_NORMAL).h(str2).i(a(iK, fJ, str2, str)).a() : new DowngradeStrategy.a().g(CyPrCtPickerV2ResultParams.TYPE_NORMAL).h(str2).a();
    }

    public final float f(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "949862938")) {
            return ((Float) iSurgeon.surgeon$dispatch("949862938", new Object[]{this, num})).floatValue();
        }
        return (num == null || num.intValue() == 0) ? CommonSearchBar.STYLE_ALPHA_TRANSPARENT : AppStatesUtils.f.a().q(c());
    }

    public final float g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "186437194") ? ((Float) iSurgeon.surgeon$dispatch("186437194", new Object[]{this})).floatValue() : AppStatesUtils.f.a().r(c());
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0396  */
    /* JADX WARN: Code duplicated, block: B:109:0x039e  */
    /* JADX WARN: Code duplicated, block: B:110:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:112:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:113:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:145:0x0436  */
    /* JADX WARN: Code duplicated, block: B:147:0x043e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0443  */
    /* JADX WARN: Code duplicated, block: B:14:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:150:0x0447  */
    /* JADX WARN: Code duplicated, block: B:151:0x044a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0294  */
    /* JADX WARN: Code duplicated, block: B:70:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:75:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x02fe  */
    @Nullable
    public final DowngradeStrategy h(@Nullable BusinessRule businessRule, @Nullable DefaultRule defaultRule) {
        char c;
        Map map;
        Object obj;
        String forceTactics;
        Map<String, String> paramMap;
        DowngradeStrategy downgradeStrategyA;
        Integer num;
        int iIntValue;
        Iterator it;
        Object obj2;
        boolean zBooleanValue;
        List<BusinessRule.Filter> percentFilters;
        String strValueOf;
        Integer num2;
        int iIntValue2;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1510858623")) {
            return (DowngradeStrategy) iSurgeon.surgeon$dispatch("1510858623", new Object[]{this, businessRule, defaultRule});
        }
        Map<String, Integer> mapD = d(defaultRule);
        float fB = b();
        float fG = g();
        float f = f(mapD.get("runtime_CPU"));
        AppStatesUtils.a aVar = AppStatesUtils.f;
        float fJ = aVar.a().j();
        int iK = aVar.a().k(mapD, fB, f, fG, fJ);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-850379827");
        d dVar = d.b;
        if (zSupport) {
            map = (Map) iSurgeon2.surgeon$dispatch("-850379827", new Object[]{this, businessRule, defaultRule});
            c = 3;
        } else {
            HashMap map2 = new HashMap(2);
            e eVar = e.a;
            List<BusinessRule.ScoreTacticsMappingFilter> scoreTacticsMappingFilters = businessRule.getScoreTacticsMappingFilters();
            if (scoreTacticsMappingFilters != null) {
                Iterator<BusinessRule.ScoreTacticsMappingFilter> it2 = scoreTacticsMappingFilters.iterator();
                if (it2.hasNext()) {
                    BusinessRule.ScoreTacticsMappingFilter next = it2.next();
                    c = 3;
                    map2.put("high", Integer.valueOf(eVar.c(40, next.getHigh())));
                    map2.put("low", Integer.valueOf(eVar.c(20, next.getLow())));
                    dVar.a("FilterHelper", "bizScoreTactics: " + ((Integer) map2.get("high")));
                } else {
                    c = 3;
                }
            } else {
                c = 3;
            }
            if (map2.isEmpty()) {
                DefaultRule.ScoreTacticsMapping scoreTacticsMapping = defaultRule.getScoreTacticsMapping();
                map2.put("high", Integer.valueOf(eVar.c(40, scoreTacticsMapping != null ? scoreTacticsMapping.getHigh() : null)));
                DefaultRule.ScoreTacticsMapping scoreTacticsMapping2 = defaultRule.getScoreTacticsMapping();
                map2.put("low", Integer.valueOf(eVar.c(20, scoreTacticsMapping2 != null ? scoreTacticsMapping2.getLow() : null)));
                dVar.a("FilterHelper", "globalScoreTactics: " + ((Integer) map2.get("high")));
            }
            map = map2;
        }
        if (map == null) {
            return null;
        }
        List<BusinessRule.Rule> bizDegradeFilters = businessRule.getBizDegradeFilters();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1201335779")) {
            Integer numValueOf = Integer.valueOf(iK);
            Object[] objArr = new Object[5];
            objArr[0] = this;
            objArr[1] = bizDegradeFilters;
            objArr[2] = numValueOf;
            objArr[c] = "bizDegrade";
            objArr[4] = map;
            downgradeStrategyA = (DowngradeStrategy) iSurgeon3.surgeon$dispatch("1201335779", objArr);
        } else if (bizDegradeFilters == null) {
            downgradeStrategyA = null;
        } else {
            Iterator it3 = bizDegradeFilters.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj = null;
                    break;
                }
                Object next2 = it3.next();
                BusinessRule.Rule rule = (BusinessRule.Rule) next2;
                FilterHelper filterHelper = a;
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1643523862")) {
                    Integer numValueOf2 = Integer.valueOf(iK);
                    it = it3;
                    obj2 = next2;
                    Object[] objArr2 = new Object[4];
                    objArr2[0] = filterHelper;
                    objArr2[1] = rule;
                    objArr2[2] = numValueOf2;
                    objArr2[c] = "bizDegrade";
                    zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("-1643523862", objArr2)).booleanValue();
                } else {
                    it = it3;
                    obj2 = next2;
                    boolean zI = filterHelper.i(rule.getAvailableTime());
                    m20.a aVar2 = m20.a.a;
                    if (zI && !aVar2.e(rule.getAvailableTime())) {
                        dVar.a("FilterHelper", "bizDegrade: availableTime not hit");
                    } else if (filterHelper.i(rule.getOsFilters()) && !aVar2.b(AppStatesUtils.f.a().p(), rule.getOsFilters())) {
                        dVar.a("FilterHelper", "bizDegrade: os not hit");
                    } else if (filterHelper.i(rule.getDeviceFilters()) && !aVar2.b(AppStatesUtils.f.a().m(), rule.getDeviceFilters())) {
                        dVar.a("FilterHelper", "bizDegrade: device not hit");
                    } else if (filterHelper.i(rule.getBrandFilters()) && !aVar2.b(AppStatesUtils.f.a().l(), rule.getBrandFilters())) {
                        dVar.a("FilterHelper", "bizDegrade: brand not hit");
                    } else if (filterHelper.i(rule.getMemFilters())) {
                        List<BusinessRule.Filter> memFilters = rule.getMemFilters();
                        String strValueOf2 = String.valueOf(AppStatesUtils.f.a().i() * 100);
                        i.b(strValueOf2, "java.lang.String.valueOf…e.deviceMemPercent * 100)");
                        if (!aVar2.c(strValueOf2, memFilters)) {
                            dVar.a("FilterHelper", "bizDegrade: men not hit");
                        } else if (!filterHelper.i(rule.getDeviceScoreFilters()) && !aVar2.c(String.valueOf(iK), rule.getDeviceScoreFilters())) {
                            dVar.a("FilterHelper", "bizDegrade: deviceScore not hit");
                        } else if (filterHelper.i(rule.getPercentFilters())) {
                            percentFilters = rule.getPercentFilters();
                            strValueOf = String.valueOf(AppStatesUtils.f.a().o());
                            i.b(strValueOf, "java.lang.String.valueOf…ls.instance.percentValue)");
                            if (!aVar2.c(strValueOf, percentFilters)) {
                                dVar.a("FilterHelper", "bizDegrade: percent not hit");
                            } else if (filterHelper.i(rule.getAppVersionFilters()) || aVar2.b(String.valueOf(AppStatesUtils.f.a().a()), rule.getAppVersionFilters())) {
                                zBooleanValue = true;
                            } else {
                                dVar.a("FilterHelper", "bizDegrade: appVersion not hit");
                            }
                        } else {
                            if (filterHelper.i(rule.getAppVersionFilters())) {
                            }
                            zBooleanValue = true;
                        }
                    } else if (!filterHelper.i(rule.getDeviceScoreFilters())) {
                        if (filterHelper.i(rule.getPercentFilters())) {
                            percentFilters = rule.getPercentFilters();
                            strValueOf = String.valueOf(AppStatesUtils.f.a().o());
                            i.b(strValueOf, "java.lang.String.valueOf…ls.instance.percentValue)");
                            if (!aVar2.c(strValueOf, percentFilters)) {
                                dVar.a("FilterHelper", "bizDegrade: percent not hit");
                            } else {
                                if (filterHelper.i(rule.getAppVersionFilters())) {
                                }
                                zBooleanValue = true;
                            }
                        } else {
                            if (filterHelper.i(rule.getAppVersionFilters())) {
                            }
                            zBooleanValue = true;
                        }
                    } else if (filterHelper.i(rule.getPercentFilters())) {
                        percentFilters = rule.getPercentFilters();
                        strValueOf = String.valueOf(AppStatesUtils.f.a().o());
                        i.b(strValueOf, "java.lang.String.valueOf…ls.instance.percentValue)");
                        if (!aVar2.c(strValueOf, percentFilters)) {
                            dVar.a("FilterHelper", "bizDegrade: percent not hit");
                        } else {
                            if (filterHelper.i(rule.getAppVersionFilters())) {
                            }
                            zBooleanValue = true;
                        }
                    } else {
                        if (filterHelper.i(rule.getAppVersionFilters())) {
                        }
                        zBooleanValue = true;
                    }
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    obj = obj2;
                    break;
                }
                it3 = it;
            }
            BusinessRule.Rule rule2 = (BusinessRule.Rule) obj;
            if (rule2 != null) {
                if (rule2.getForceTactics() != null) {
                    dVar.a("FilterHelper", "forceTactics is " + rule2.getForceTactics());
                    forceTactics = rule2.getForceTactics();
                } else {
                    Integer num3 = (Integer) map.get("high");
                    if (iK > (num3 != null ? num3.intValue() : 40)) {
                        forceTactics = CyPrCtPickerV2ResultParams.TYPE_NORMAL;
                    } else {
                        Integer num4 = (Integer) map.get("high");
                        if (iK > (num4 != null ? num4.intValue() : 40)) {
                            num = (Integer) map.get("low");
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 20;
                            }
                            if (iK <= iIntValue) {
                                forceTactics = "degrade";
                            } else {
                                forceTactics = null;
                            }
                        } else {
                            Integer num5 = (Integer) map.get("low");
                            if (iK > (num5 != null ? num5.intValue() : 20)) {
                                forceTactics = "partDegrade";
                            } else {
                                num = (Integer) map.get("low");
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 20;
                                }
                                if (iK <= iIntValue) {
                                    forceTactics = "degrade";
                                } else {
                                    forceTactics = null;
                                }
                            }
                        }
                    }
                }
                paramMap = rule2.getParamMap();
            } else {
                forceTactics = null;
                paramMap = null;
            }
            if (forceTactics == null) {
                downgradeStrategyA = null;
            } else {
                JSONObject jSONObject = new JSONObject();
                if (paramMap != null) {
                    for (String str2 : paramMap.keySet()) {
                        jSONObject.put(str2, paramMap.get(str2));
                    }
                }
                downgradeStrategyA = new DowngradeStrategy.a().g("bizDegrade").h(forceTactics).f(jSONObject).a();
            }
        }
        if (downgradeStrategyA != null) {
            a(iK, fJ, downgradeStrategyA.getTacticsPerformance(), businessRule.getBusinessRuleName());
            return downgradeStrategyA;
        }
        Integer num6 = (Integer) map.get("high");
        if (iK > (num6 != null ? num6.intValue() : 40)) {
            str = CyPrCtPickerV2ResultParams.TYPE_NORMAL;
        } else {
            Integer num7 = (Integer) map.get("high");
            if (iK > (num7 != null ? num7.intValue() : 40)) {
                num2 = (Integer) map.get("low");
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 20;
                }
                if (iK <= iIntValue2) {
                    str = "degrade";
                } else {
                    str = null;
                }
            } else {
                Integer num8 = (Integer) map.get("low");
                if (iK > (num8 != null ? num8.intValue() : 20)) {
                    str = "partDegrade";
                } else {
                    num2 = (Integer) map.get("low");
                    if (num2 != null) {
                        iIntValue2 = num2.intValue();
                    } else {
                        iIntValue2 = 20;
                    }
                    if (iK <= iIntValue2) {
                        str = "degrade";
                    } else {
                        str = null;
                    }
                }
            }
        }
        a(iK, fJ, str, businessRule.getBusinessRuleName());
        return new DowngradeStrategy.a().g(CyPrCtPickerV2ResultParams.TYPE_NORMAL).h(str).a();
    }

    public final <T> boolean i(@Nullable Collection<? extends T> collection) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2078705876")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2078705876", new Object[]{this, collection})).booleanValue();
        }
        return (collection == null || collection.isEmpty()) ? false : true;
    }

    public final boolean j(@NotNull BusinessRule businessRule) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "92816467")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("92816467", new Object[]{this, businessRule})).booleanValue();
        }
        boolean zD = m20.a.a.d(businessRule.getBizDegradeFilters());
        d dVar = d.b;
        if (zD) {
            dVar.a("FilterHelper", "rules hit, biz config need save");
            return true;
        }
        dVar.a("FilterHelper", "rules not hit, biz config do not need save");
        return false;
    }
}
