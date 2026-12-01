package hc0;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.AREA_LEVEL;
import com.aliexpress.component.countrypickerv2.HierarchyNode;
import com.aliexpress.component.countrypickerv2.SelectedAddress;
import com.aliexpress.component.countrypickerv2.SelectedNodeInfo;
import com.aliexpress.component.countrypickerv2.pojo.AreaSearchItem;
import com.aliexpress.component.countrypickerv2.pojo.PostcodeAutoCompleteItem;
import com.aliexpress.component.countrypickerv2.pojo.SearchItemData;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final a b = new a();
    public final LinkedHashMap a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final m a(@NotNull String str, @NotNull String str2, @NotNull AreaSearchItem areaSearchItem) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1445414735")) {
                return (m) iSurgeon.surgeon$dispatch("1445414735", new Object[]{this, str, str2, areaSearchItem});
            }
            kotlin.jvm.internal.i.g(str, "countryCode");
            kotlin.jvm.internal.i.g(str2, "countryName");
            kotlin.jvm.internal.i.g(areaSearchItem, "areaSearchItem");
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return null;
            }
            AREA_LEVEL area_level = AREA_LEVEL.FIRST_LEVEL;
            HierarchyNode hierarchyNode = new HierarchyNode(str, str2, area_level);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(area_level, hierarchyNode);
            SearchItemData data = areaSearchItem.getData();
            if (data != null && !TextUtils.isEmpty(data.getProvinceId()) && !TextUtils.isEmpty(data.getProvinceName())) {
                String provinceId = data.getProvinceId();
                if (provinceId == null) {
                    kotlin.jvm.internal.i.m();
                    throw null;
                }
                String provinceName = data.getProvinceName();
                if (provinceName == null) {
                    kotlin.jvm.internal.i.m();
                    throw null;
                }
                AREA_LEVEL area_level2 = AREA_LEVEL.SECOND_LEVEL;
                linkedHashMap.put(area_level2, new HierarchyNode(provinceId, provinceName, area_level2));
                if (!TextUtils.isEmpty(data.getCityId()) && !TextUtils.isEmpty(data.getCityName())) {
                    String cityId = data.getCityId();
                    if (cityId == null) {
                        kotlin.jvm.internal.i.m();
                        throw null;
                    }
                    String cityName = data.getCityName();
                    if (cityName == null) {
                        kotlin.jvm.internal.i.m();
                        throw null;
                    }
                    AREA_LEVEL area_level3 = AREA_LEVEL.THIRD_LEVEL;
                    linkedHashMap.put(area_level3, new HierarchyNode(cityId, cityName, area_level3));
                    if (!TextUtils.isEmpty(data.getDistrictId()) && !TextUtils.isEmpty(data.getDistrictName())) {
                        String districtId = data.getDistrictId();
                        if (districtId == null) {
                            kotlin.jvm.internal.i.m();
                            throw null;
                        }
                        String districtName = data.getDistrictName();
                        if (districtName == null) {
                            kotlin.jvm.internal.i.m();
                            throw null;
                        }
                        AREA_LEVEL area_level4 = AREA_LEVEL.FOUTH_LEVEL;
                        linkedHashMap.put(area_level4, new HierarchyNode(districtId, districtName, area_level4));
                    }
                }
            }
            return new m(linkedHashMap);
        }

        @Nullable
        public final m b(@Nullable String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1014006677")) {
                return (m) iSurgeon.surgeon$dispatch("1014006677", new Object[]{this, str, str2});
            }
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (TextUtils.isEmpty(str2)) {
                if (str == null) {
                    kotlin.jvm.internal.i.m();
                    throw null;
                }
                str2 = str;
            } else if (str2 == null) {
                kotlin.jvm.internal.i.m();
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            AREA_LEVEL area_level = AREA_LEVEL.FIRST_LEVEL;
            if (str != null) {
                linkedHashMap.put(area_level, new HierarchyNode(str, str2, area_level));
                return new m(linkedHashMap);
            }
            kotlin.jvm.internal.i.m();
            throw null;
        }

        @Nullable
        public final m c(@Nullable String str, @Nullable String str2, @NotNull PostcodeAutoCompleteItem postcodeAutoCompleteItem) {
            String provinceName;
            String cityName;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1683874777")) {
                return (m) iSurgeon.surgeon$dispatch("-1683874777", new Object[]{this, str, str2, postcodeAutoCompleteItem});
            }
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (TextUtils.isEmpty(str2)) {
                if (str == null) {
                    kotlin.jvm.internal.i.m();
                    throw null;
                }
                str2 = str;
            } else if (str2 == null) {
                kotlin.jvm.internal.i.m();
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            AREA_LEVEL area_level = AREA_LEVEL.FIRST_LEVEL;
            if (str == null) {
                kotlin.jvm.internal.i.m();
                throw null;
            }
            linkedHashMap.put(area_level, new HierarchyNode(str, str2, area_level));
            String provinceId = postcodeAutoCompleteItem.getProvinceId();
            if (provinceId != null && provinceId.length() != 0 && (provinceName = postcodeAutoCompleteItem.getProvinceName()) != null && provinceName.length() != 0) {
                AREA_LEVEL area_level2 = AREA_LEVEL.SECOND_LEVEL;
                String provinceId2 = postcodeAutoCompleteItem.getProvinceId();
                if (provinceId2 == null) {
                    kotlin.jvm.internal.i.m();
                    throw null;
                }
                String provinceName2 = postcodeAutoCompleteItem.getProvinceName();
                if (provinceName2 == null) {
                    kotlin.jvm.internal.i.m();
                    throw null;
                }
                linkedHashMap.put(area_level2, new HierarchyNode(provinceId2, provinceName2, area_level2));
                String cityId = postcodeAutoCompleteItem.getCityId();
                if (cityId != null && cityId.length() != 0 && (cityName = postcodeAutoCompleteItem.getCityName()) != null && cityName.length() != 0) {
                    AREA_LEVEL area_level3 = AREA_LEVEL.THIRD_LEVEL;
                    String cityId2 = postcodeAutoCompleteItem.getCityId();
                    if (cityId2 == null) {
                        kotlin.jvm.internal.i.m();
                        throw null;
                    }
                    String cityName2 = postcodeAutoCompleteItem.getCityName();
                    if (cityName2 == null) {
                        kotlin.jvm.internal.i.m();
                        throw null;
                    }
                    linkedHashMap.put(area_level3, new HierarchyNode(cityId2, cityName2, area_level3));
                }
            }
            return new m(linkedHashMap);
        }

        @Nullable
        public final m d(@Nullable SelectedAddress selectedAddress) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "602547302")) {
                return (m) iSurgeon.surgeon$dispatch("602547302", new Object[]{this, selectedAddress});
            }
            if (selectedAddress == null) {
                return null;
            }
            SelectedNodeInfo firstLevel = selectedAddress.getFirstLevel();
            AREA_LEVEL area_level = AREA_LEVEL.FIRST_LEVEL;
            HierarchyNode hierarchyNodeE = e(firstLevel, area_level);
            if (hierarchyNodeE == null) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(area_level, hierarchyNodeE);
            SelectedNodeInfo secondLevel = selectedAddress.getSecondLevel();
            AREA_LEVEL area_level2 = AREA_LEVEL.SECOND_LEVEL;
            HierarchyNode hierarchyNodeE2 = e(secondLevel, area_level2);
            if (hierarchyNodeE2 == null) {
                return new m(linkedHashMap);
            }
            linkedHashMap.put(area_level2, hierarchyNodeE2);
            SelectedNodeInfo thirdLevel = selectedAddress.getThirdLevel();
            AREA_LEVEL area_level3 = AREA_LEVEL.THIRD_LEVEL;
            HierarchyNode hierarchyNodeE3 = e(thirdLevel, area_level3);
            if (hierarchyNodeE3 == null) {
                return new m(linkedHashMap);
            }
            linkedHashMap.put(area_level3, hierarchyNodeE3);
            SelectedNodeInfo fouthLevel = selectedAddress.getFouthLevel();
            AREA_LEVEL area_level4 = AREA_LEVEL.FOUTH_LEVEL;
            HierarchyNode hierarchyNodeE4 = e(fouthLevel, area_level4);
            if (hierarchyNodeE4 == null) {
                return new m(linkedHashMap);
            }
            linkedHashMap.put(area_level4, hierarchyNodeE4);
            return new m(linkedHashMap);
        }

        public final HierarchyNode e(SelectedNodeInfo selectedNodeInfo, AREA_LEVEL area_level) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1327724704")) {
                return (HierarchyNode) iSurgeon.surgeon$dispatch("1327724704", new Object[]{this, selectedNodeInfo, area_level});
            }
            if (selectedNodeInfo == null || !selectedNodeInfo.isValid()) {
                return null;
            }
            String code = selectedNodeInfo.getCode();
            if (code == null) {
                kotlin.jvm.internal.i.m();
                throw null;
            }
            String name = selectedNodeInfo.getName();
            if (name != null) {
                return new HierarchyNode(code, name, area_level);
            }
            kotlin.jvm.internal.i.m();
            throw null;
        }
    }

    public m(@NotNull LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.a = linkedHashMap2;
        linkedHashMap2.putAll(linkedHashMap);
    }

    @Nullable
    public final SelectedAddress a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1850218613")) {
            return (SelectedAddress) iSurgeon.surgeon$dispatch("1850218613", new Object[]{this});
        }
        if (!h()) {
            return null;
        }
        SelectedAddress selectedAddress = new SelectedAddress();
        AREA_LEVEL area_levelB = AREA_LEVEL.FIRST_LEVEL;
        while (b(area_levelB) != null) {
            HierarchyNode hierarchyNodeB = b(area_levelB);
            if (hierarchyNodeB == null) {
                kotlin.jvm.internal.i.m();
                throw null;
            }
            if (area_levelB == AREA_LEVEL.FIRST_LEVEL) {
                selectedAddress.setFirstLevel(hierarchyNodeB.convert2SelectedNodeInfo());
            } else if (area_levelB == AREA_LEVEL.SECOND_LEVEL) {
                selectedAddress.setSecondLevel(hierarchyNodeB.convert2SelectedNodeInfo());
            } else if (area_levelB == AREA_LEVEL.THIRD_LEVEL) {
                selectedAddress.setThirdLevel(hierarchyNodeB.convert2SelectedNodeInfo());
            } else if (area_levelB == AREA_LEVEL.FOUTH_LEVEL) {
                selectedAddress.setFouthLevel(hierarchyNodeB.convert2SelectedNodeInfo());
            }
            area_levelB = AREA_LEVEL.INSTANCE.b(area_levelB);
            if (area_levelB == null) {
                break;
            }
        }
        return selectedAddress;
    }

    @Nullable
    public final HierarchyNode b(@NotNull AREA_LEVEL area_level) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1885026182")) {
            return (HierarchyNode) iSurgeon.surgeon$dispatch("1885026182", new Object[]{this, area_level});
        }
        kotlin.jvm.internal.i.g(area_level, "level");
        return (HierarchyNode) this.a.get(area_level);
    }

    @Nullable
    public final HierarchyNode c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1238872145")) {
            return (HierarchyNode) iSurgeon.surgeon$dispatch("1238872145", new Object[]{this});
        }
        if (!h()) {
            return null;
        }
        LinkedHashMap linkedHashMap = this.a;
        HierarchyNode hierarchyNode = (HierarchyNode) linkedHashMap.get(AREA_LEVEL.FIRST_LEVEL);
        AREA_LEVEL area_level = AREA_LEVEL.SECOND_LEVEL;
        if (f(area_level)) {
            hierarchyNode = (HierarchyNode) linkedHashMap.get(area_level);
        }
        AREA_LEVEL area_level2 = AREA_LEVEL.THIRD_LEVEL;
        if (f(area_level2)) {
            hierarchyNode = (HierarchyNode) linkedHashMap.get(area_level2);
        }
        AREA_LEVEL area_level3 = AREA_LEVEL.FOUTH_LEVEL;
        return f(area_level3) ? (HierarchyNode) linkedHashMap.get(area_level3) : hierarchyNode;
    }

    @Nullable
    public final HierarchyNode d(@NotNull AREA_LEVEL area_level) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "398457241")) {
            return (HierarchyNode) iSurgeon.surgeon$dispatch("398457241", new Object[]{this, area_level});
        }
        kotlin.jvm.internal.i.g(area_level, "level");
        AREA_LEVEL area_levelB = AREA_LEVEL.INSTANCE.b(area_level);
        if (area_levelB != null) {
            return b(area_levelB);
        }
        return null;
    }

    @Nullable
    public final HierarchyNode e(@NotNull AREA_LEVEL area_level) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1034243485")) {
            return (HierarchyNode) iSurgeon.surgeon$dispatch("1034243485", new Object[]{this, area_level});
        }
        kotlin.jvm.internal.i.g(area_level, "level");
        AREA_LEVEL area_levelC = AREA_LEVEL.INSTANCE.c(area_level);
        if (area_levelC != null) {
            return b(area_levelC);
        }
        return null;
    }

    public final boolean f(@NotNull AREA_LEVEL area_level) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1506859176")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1506859176", new Object[]{this, area_level})).booleanValue();
        }
        kotlin.jvm.internal.i.g(area_level, "level");
        return this.a.get(area_level) != null;
    }

    public final void g(@NotNull AREA_LEVEL area_level, @NotNull HierarchyNode hierarchyNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1460297457")) {
            iSurgeon.surgeon$dispatch("1460297457", new Object[]{this, area_level, hierarchyNode});
            return;
        }
        kotlin.jvm.internal.i.g(area_level, "areaLevel");
        kotlin.jvm.internal.i.g(hierarchyNode, "node");
        this.a.put(area_level, hierarchyNode);
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170997827")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-170997827", new Object[]{this})).booleanValue();
        }
        if (!f(AREA_LEVEL.FIRST_LEVEL)) {
            return false;
        }
        if (f(AREA_LEVEL.FOUTH_LEVEL)) {
            return f(AREA_LEVEL.SECOND_LEVEL) && f(AREA_LEVEL.THIRD_LEVEL);
        }
        if (f(AREA_LEVEL.THIRD_LEVEL)) {
            return f(AREA_LEVEL.SECOND_LEVEL);
        }
        return true;
    }

    public final void i(@NotNull AREA_LEVEL area_level) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1649492376")) {
            iSurgeon.surgeon$dispatch("1649492376", new Object[]{this, area_level});
            return;
        }
        kotlin.jvm.internal.i.g(area_level, "areaLevel");
        int index = area_level.getIndex();
        int iA = AREA_LEVEL.INSTANCE.a();
        if (index > iA) {
            return;
        }
        while (true) {
            AREA_LEVEL area_levelE = AREA_LEVEL.INSTANCE.e(index);
            if (area_levelE != null) {
            }
            if (index == iA) {
                return;
            } else {
                index++;
            }
        }
    }
}
