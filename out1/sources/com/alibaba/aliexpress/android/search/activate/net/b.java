package com.alibaba.aliexpress.android.search.activate.net;

import android.content.res.Resources;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.activate.bean.ActivateANCItemModel;
import com.alibaba.aliexpress.android.search.activate.bean.ActivateNativeCellBean;
import com.alibaba.aliexpress.android.search.activate.bean.ActivateRankListBean;
import com.alibaba.aliexpress.android.search.activate.bean.ActivateTppResult;
import com.alibaba.aliexpress.android.search.activate.bean.HeaderAtmosphereBean;
import com.alibaba.aliexpress.android.search.activate.nav.activate.i;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.AeSearchBarActionPointDTO;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.utils.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nActivateDataParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivateDataParser.kt\ncom/alibaba/aliexpress/android/search/activate/net/ActivateDataParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,264:1\n1864#2,3:265\n*S KotlinDebug\n*F\n+ 1 ActivateDataParser.kt\ncom/alibaba/aliexpress/android/search/activate/net/ActivateDataParser\n*L\n95#1:265,3\n*E\n"})
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final x0 f6815a;

    public b(@Nullable x0 x0Var) {
        this.f6815a = x0Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0200  */
    /* JADX WARN: Code duplicated, block: B:102:0x020d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0217  */
    /* JADX WARN: Code duplicated, block: B:111:0x024a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0251  */
    /* JADX WARN: Code duplicated, block: B:117:0x0256  */
    /* JADX WARN: Code duplicated, block: B:119:0x025e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0278  */
    /* JADX WARN: Code duplicated, block: B:123:0x0296  */
    /* JADX WARN: Code duplicated, block: B:134:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:135:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:140:0x030d  */
    /* JADX WARN: Code duplicated, block: B:146:0x031c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0326  */
    /* JADX WARN: Code duplicated, block: B:161:0x0351  */
    /* JADX WARN: Code duplicated, block: B:165:0x035a  */
    /* JADX WARN: Code duplicated, block: B:167:0x0368  */
    /* JADX WARN: Code duplicated, block: B:169:0x0377  */
    /* JADX WARN: Code duplicated, block: B:172:0x038c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0395  */
    /* JADX WARN: Code duplicated, block: B:180:0x039e  */
    /* JADX WARN: Code duplicated, block: B:181:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:183:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:185:0x03af  */
    /* JADX WARN: Code duplicated, block: B:186:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:193:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:197:0x03de  */
    /* JADX WARN: Code duplicated, block: B:199:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:205:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:210:0x040e A[EDGE_INSN: B:210:0x040e->B:212:0x0417 BREAK  A[LOOP:1: B:204:0x03f6->B:211:0x0412]] */
    /* JADX WARN: Code duplicated, block: B:211:0x0412 A[LOOP:1: B:204:0x03f6->B:211:0x0412, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:214:0x0421  */
    /* JADX WARN: Code duplicated, block: B:215:0x0430  */
    /* JADX WARN: Code duplicated, block: B:217:0x043b  */
    /* JADX WARN: Code duplicated, block: B:218:0x043d  */
    /* JADX WARN: Code duplicated, block: B:221:0x044a  */
    /* JADX WARN: Code duplicated, block: B:222:0x044c  */
    /* JADX WARN: Code duplicated, block: B:230:0x022e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x03eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x03e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0404 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x018d  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:98:0x01eb  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @NotNull
    public final ActivateTppResult a(@Nullable JSONObject jSONObject, @Nullable String str, @Nullable String str2) {
        char c10;
        char c11;
        char c12;
        int i10;
        ISurgeon iSurgeon;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONArray jSONArray;
        String str3;
        String string;
        int i11;
        int size;
        int i12;
        n nVar;
        ActivateNativeCellBean activateNativeCellBeanN0;
        char c13;
        int i13;
        JSONObject jSONObject4;
        String string2;
        ISurgeon iSurgeon2;
        String string3;
        String string4;
        n nVar2;
        i iVar;
        ActivateNativeCellBean activateNativeCellBeanN1;
        ActivateNativeCellBean activateNativeCellBeanN2;
        ActivateNativeCellBean activateNativeCellBeanN3;
        ActivateNativeCellBean activateNativeCellBeanN4;
        ActivateNativeCellBean activateNativeCellBeanN5;
        String str4;
        ActivateNativeCellBean activateNativeCellBeanN6;
        ActivateNativeCellBean activateNativeCellBeanN7;
        ActivateNativeCellBean activateNativeCellBeanN8;
        Resources resources;
        ActivateNativeCellBean.Action action;
        Object obj;
        ActivateNativeCellBean activateNativeCellBean;
        ActivateANCItemModel activateANCItemModel;
        ISurgeon iSurgeon3;
        Object obj2;
        ActivateRankListBean activateRankListBean;
        ISurgeon iSurgeon4;
        Boolean bool;
        boolean zBooleanValue;
        Boolean bool2;
        boolean zBooleanValue2;
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-96529959")) {
            return (ActivateTppResult) iSurgeon5.surgeon$dispatch("-96529959", new Object[]{this, jSONObject, str, str2});
        }
        ActivateTppResult activateTppResult = new ActivateTppResult();
        String string5 = jSONObject.getString("fromCache");
        activateTppResult.fromCache = string5 != null && string5.equals("true");
        jSONObject.remove("fromCache");
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-555526249")) {
            iSurgeon6.surgeon$dispatch("-555526249", new Object[]{this, activateTppResult, jSONObject});
        } else {
            JSONObject jSONObject5 = jSONObject.getJSONObject("headerAtmosphere");
            if (jSONObject5 != null) {
                activateTppResult.headerAtmosphere = (HeaderAtmosphereBean) JSON.toJavaObject(jSONObject5, HeaderAtmosphereBean.class);
            }
            JSONObject jSONObject6 = jSONObject.getJSONObject("searchShadingEntry");
            if (jSONObject6 != null) {
                activateTppResult.searchShadingBean = (AeSearchBarActionPointDTO) JSON.toJavaObject(jSONObject6, AeSearchBarActionPointDTO.class);
                oa.c.a().f(activateTppResult.searchShadingBean);
            }
            JSONObject jSONObject7 = jSONObject.getJSONObject("searchCarouselEntry");
            if (jSONObject7 != null) {
                activateTppResult.searchCarouselEntry = jSONObject7;
            }
            JSONObject jSONObject8 = jSONObject.getJSONObject("searchBarConfig");
            if (jSONObject8 != null) {
                activateTppResult.searchBarConfig = jSONObject8;
            }
            activateTppResult.isActivateV3 = true;
        }
        x0 x0Var = this.f6815a;
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon7, "391434236")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("templates");
            if (jSONArray2 != null && !jSONArray2.isEmpty()) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                c10 = 2;
                ArrayList arrayList = new ArrayList();
                c11 = 3;
                int size2 = jSONArray2.size();
                c12 = 1;
                for (int i14 = 0; i14 < size2; i14 = i10 + 1) {
                    try {
                        JSONObject jSONObject9 = jSONArray2.getJSONObject(i14);
                        if (jSONObject9 == null) {
                            i10 = i14;
                        } else {
                            String string6 = jSONObject9.getString("templateName");
                            String string7 = jSONObject9.getString("url");
                            String string8 = jSONObject9.getString("version");
                            if (string6 != null && t.t(string6, "ahe_", false) && x.f(string7) && x.f(string8)) {
                                AHETemplateItem aHETemplateItem = new AHETemplateItem();
                                aHETemplateItem.name = string6;
                                aHETemplateItem.templateUrl = string7;
                                kotlin.jvm.internal.i.e(string8, "version");
                                i10 = i14;
                                try {
                                    aHETemplateItem.version = Long.parseLong(string8);
                                    AHETemplateItem aHETemplateItemF = x0Var != null ? x0Var.f(aHETemplateItem) : null;
                                    if (aHETemplateItemF == null || aHETemplateItemF.version != aHETemplateItem.version) {
                                        arrayList.add(aHETemplateItem);
                                    }
                                    concurrentHashMap.put(string6, aHETemplateItem);
                                } catch (Exception e10) {
                                    e = e10;
                                    e.printStackTrace();
                                }
                            } else {
                                i10 = i14;
                            }
                            if (!concurrentHashMap.isEmpty()) {
                                activateTppResult.aheTemplateItemMap.putAll(concurrentHashMap);
                                List<AHETemplateItem> list = activateTppResult.aheTemplateItemList;
                                Collection<? extends AHETemplateItem> collectionValues = concurrentHashMap.values();
                                kotlin.jvm.internal.i.e(collectionValues, "aheTemplateMap.values");
                                list.addAll(collectionValues);
                                if (x0Var != null) {
                                    x0Var.e(arrayList);
                                }
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                        i10 = i14;
                    }
                }
            }
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1810557461")) {
                jSONObject2 = jSONObject.getJSONObject("mods");
                if (jSONObject2 != null) {
                    jSONObject3 = jSONObject2.getJSONObject("itemList");
                } else {
                    jSONObject3 = null;
                }
                if (jSONObject3 != null) {
                    jSONArray = jSONObject3.getJSONArray("content");
                } else {
                    jSONArray = null;
                }
                if (jSONArray != null) {
                    str3 = "tpp_trace";
                    string = jSONObject.getString("tpp_trace");
                    if (string == null) {
                        string = CodeInputView.EMPTY_TEXT;
                    }
                    i11 = 0;
                    for (Object obj3 : jSONArray) {
                        i13 = i11 + 1;
                        if (i11 >= 0) {
                            r.l();
                            throw null;
                        }
                        if (obj3 instanceof JSONObject) {
                            jSONObject4 = (JSONObject) obj3;
                            string2 = jSONObject4.getString("modName");
                            if ("searchHotEntry".equals(string2)) {
                                if ("nt_activation_search_ranking".equals(jSONObject4.getString("tItemType"))) {
                                    iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "-601432955")) {
                                        Integer numValueOf = Integer.valueOf(i11);
                                        Object[] objArr = new Object[5];
                                        objArr[0] = this;
                                        objArr[c12] = jSONObject4;
                                        objArr[c10] = activateTppResult;
                                        objArr[c11] = numValueOf;
                                        objArr[4] = string;
                                        iSurgeon3.surgeon$dispatch("-601432955", objArr);
                                    } else {
                                        try {
                                            obj2 = Result.constructor-impl((ActivateRankListBean) JSON.toJavaObject(jSONObject4, ActivateRankListBean.class));
                                        } catch (Throwable th2) {
                                            obj2 = Result.constructor-impl(g.a(th2));
                                        }
                                        if (Result.isFailure-impl(obj2)) {
                                            obj2 = null;
                                        }
                                        activateRankListBean = (ActivateRankListBean) obj2;
                                        if (activateRankListBean != null) {
                                            activateRankListBean.tppTrace = string;
                                        }
                                        activateTppResult.rankList = activateRankListBean;
                                    }
                                    str3 = str3;
                                }
                            } else if ("imageSearchGoldCoinsEntry".equals(string2)) {
                                activateTppResult.equityText = jSONObject4.getString("equityText");
                                activateTppResult.equityType = jSONObject4.getString("equityType");
                            }
                            iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-337417364")) {
                                Integer numValueOf2 = Integer.valueOf(i11);
                                Object[] objArr2 = new Object[7];
                                objArr2[0] = this;
                                objArr2[c12] = jSONObject4;
                                objArr2[c10] = activateTppResult;
                                objArr2[c11] = numValueOf2;
                                objArr2[4] = string;
                                objArr2[5] = str;
                                objArr2[6] = str2;
                                iSurgeon2.surgeon$dispatch("-337417364", objArr2);
                            } else {
                                string3 = jSONObject4.getString("modName");
                                if (string3 != null && !"SearchShadingEntry".equals(string3) && (string4 = jSONObject4.getString("tItemType")) != null) {
                                    if (t.t(string4, "ahe_", false)) {
                                        activateANCItemModel = new ActivateANCItemModel(jSONObject4, string4);
                                        JSONObject jSONObject10 = new JSONObject();
                                        jSONObject10.put("isFromCache", Boolean.valueOf(activateTppResult.fromCache));
                                        jSONObject10.put(str3, string);
                                        jSONObject4.put(AHEScrollableLayout.MSG_PROPERTY_status, jSONObject10);
                                        str3 = str3;
                                    } else if (kotlin.jvm.internal.i.a(jSONObject4.getString("modName"), "searchHistoryEntry")) {
                                        i iVar2 = new i(jSONObject4, string4);
                                        ActivateNativeCellBean activateNativeCellBean2 = (ActivateNativeCellBean) JSON.toJavaObject(jSONObject4, ActivateNativeCellBean.class);
                                        activateNativeCellBean2.querys = i8.c.f14000a.b(str, str2).querys;
                                        activateNativeCellBean2.sellerId = str;
                                        activateNativeCellBean2.osf = str2;
                                        iVar2.O0(activateNativeCellBean2);
                                        activateNativeCellBeanN4 = iVar2.N0();
                                        if (activateNativeCellBeanN4 != null) {
                                            activateNativeCellBeanN4.modName = string3;
                                        }
                                        activateNativeCellBeanN5 = iVar2.N0();
                                        if (activateNativeCellBeanN5 != null || (action = activateNativeCellBeanN5.action) == null) {
                                            str4 = null;
                                        } else {
                                            str4 = action.content;
                                        }
                                        if (str4 == null || (activateNativeCellBeanN8 = iVar2.N0()) == null) {
                                            str3 = str3;
                                        } else {
                                            ActivateNativeCellBean.Action action2 = new ActivateNativeCellBean.Action();
                                            AEApp aEApp = com.aidc.immortal.a.f6247a;
                                            action2.content = (aEApp == null || (resources = aEApp.getResources()) == null) ? null : resources.getString(2131890509);
                                            activateNativeCellBeanN8.action = action2;
                                        }
                                        activateNativeCellBeanN6 = iVar2.N0();
                                        if (activateNativeCellBeanN6 != null) {
                                            activateNativeCellBeanN6.tppTrace = string;
                                        }
                                        activateNativeCellBeanN7 = iVar2.N0();
                                        if (activateNativeCellBeanN7 != null) {
                                            activateNativeCellBeanN7.fromCache = activateTppResult.fromCache;
                                        }
                                        i8.d.j(jSONObject4.getString("enableProductImage"));
                                        nVar2 = iVar2;
                                    } else {
                                        str3 = str3;
                                        if (kotlin.jvm.internal.i.a(jSONObject4.getString("modName"), "searchDiscoveryEntry")) {
                                            iVar = new i(jSONObject4, string4);
                                            iVar.O0((ActivateNativeCellBean) JSON.toJavaObject(jSONObject4, ActivateNativeCellBean.class));
                                            activateNativeCellBeanN1 = iVar.N0();
                                            if (activateNativeCellBeanN1 != null) {
                                                activateNativeCellBeanN1.modName = string3;
                                            }
                                            activateNativeCellBeanN2 = iVar.N0();
                                            if (activateNativeCellBeanN2 != null) {
                                                activateNativeCellBeanN2.tppTrace = string;
                                            }
                                            activateNativeCellBeanN3 = iVar.N0();
                                            nVar2 = iVar;
                                            if (activateNativeCellBeanN3 != null) {
                                                activateNativeCellBeanN3.fromCache = activateTppResult.fromCache;
                                            }
                                        } else {
                                            nVar2 = null;
                                        }
                                    }
                                    if (nVar2 != null) {
                                        nVar2 = iVar;
                                        if (string3.equals("bigSaleBanner")) {
                                            nVar2 = activateANCItemModel;
                                            activateTppResult.bigSaleBanner = nVar2;
                                            activateTppResult.dynamicCellList.add(0, nVar2);
                                        } else {
                                            nVar2 = activateANCItemModel;
                                            activateTppResult.dynamicCellList.add(nVar2);
                                        }
                                    }
                                    try {
                                        nVar2 = iVar;
                                        nVar2 = activateANCItemModel;
                                        obj = Result.constructor-impl((ActivateNativeCellBean) JSON.toJavaObject(jSONObject4, ActivateNativeCellBean.class));
                                    } catch (Throwable th3) {
                                        obj = Result.constructor-impl(g.a(th3));
                                    }
                                    if (Result.isFailure-impl(obj)) {
                                        obj = null;
                                    }
                                    activateNativeCellBean = (ActivateNativeCellBean) obj;
                                    if (activateNativeCellBean != null) {
                                        activateNativeCellBean.tppTrace = string;
                                    }
                                    if (activateNativeCellBean != null) {
                                        activateNativeCellBean.fromCache = activateTppResult.fromCache;
                                    }
                                }
                            }
                            str3 = str3;
                        } else {
                            str3 = str3;
                        }
                        i11 = i13;
                        str3 = str3;
                    }
                    size = activateTppResult.dynamicCellList.size();
                    i12 = 0;
                    while (true) {
                        if (i12 < size) {
                            nVar = activateTppResult.dynamicCellList.get(i12);
                            if (nVar instanceof i) {
                                activateNativeCellBeanN0 = ((i) nVar).N0();
                                if (activateNativeCellBeanN0 == null) {
                                    c13 = 1;
                                    activateNativeCellBeanN0.needExtraTop = true;
                                    break;
                                }
                                break;
                            }
                            i12++;
                        }
                    }
                }
                iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "758478098")) {
                    Object[] objArr3 = new Object[3];
                    objArr3[0] = this;
                    objArr3[c13] = activateTppResult;
                    objArr3[c10] = jSONObject;
                    iSurgeon4.surgeon$dispatch("758478098", objArr3);
                } else {
                    bool = jSONObject.getBoolean("needCacheOsf");
                    if (bool == null) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = bool.booleanValue();
                    }
                    bool2 = jSONObject.getBoolean("needRefresh");
                    if (bool2 == null) {
                        zBooleanValue2 = true;
                    } else {
                        zBooleanValue2 = bool2.booleanValue();
                    }
                    activateTppResult.needOsfCache = zBooleanValue;
                    activateTppResult.needRefresh = zBooleanValue2;
                }
                activateTppResult.setOriginData(jSONObject);
                return activateTppResult;
            }
            Object[] objArr4 = new Object[5];
            objArr4[0] = this;
            objArr4[c12] = activateTppResult;
            objArr4[c10] = jSONObject;
            objArr4[c11] = str;
            objArr4[4] = str2;
            iSurgeon.surgeon$dispatch("-1810557461", objArr4);
            c13 = 1;
            iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "758478098")) {
                Object[] objArr5 = new Object[3];
                objArr5[0] = this;
                objArr5[c13] = activateTppResult;
                objArr5[c10] = jSONObject;
                iSurgeon4.surgeon$dispatch("758478098", objArr5);
            } else {
                bool = jSONObject.getBoolean("needCacheOsf");
                if (bool == null) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = bool.booleanValue();
                }
                bool2 = jSONObject.getBoolean("needRefresh");
                if (bool2 == null) {
                    zBooleanValue2 = true;
                } else {
                    zBooleanValue2 = bool2.booleanValue();
                }
                activateTppResult.needOsfCache = zBooleanValue;
                activateTppResult.needRefresh = zBooleanValue2;
            }
            activateTppResult.setOriginData(jSONObject);
            return activateTppResult;
        }
        iSurgeon7.surgeon$dispatch("391434236", new Object[]{this, jSONObject, activateTppResult});
        c10 = 2;
        c11 = 3;
        c12 = 1;
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1810557461")) {
            jSONObject2 = jSONObject.getJSONObject("mods");
            if (jSONObject2 != null) {
                jSONObject3 = jSONObject2.getJSONObject("itemList");
            } else {
                jSONObject3 = null;
            }
            if (jSONObject3 != null) {
                jSONArray = jSONObject3.getJSONArray("content");
            } else {
                jSONArray = null;
            }
            if (jSONArray != null) {
                break;
            }
            str3 = "tpp_trace";
            string = jSONObject.getString("tpp_trace");
            if (string == null) {
                string = CodeInputView.EMPTY_TEXT;
            }
            i11 = 0;
            while (r7.hasNext()) {
                i13 = i11 + 1;
                if (i11 >= 0) {
                    r.l();
                    throw null;
                }
                if (obj3 instanceof JSONObject) {
                    str3 = str3;
                } else {
                    jSONObject4 = (JSONObject) obj3;
                    string2 = jSONObject4.getString("modName");
                    if ("searchHotEntry".equals(string2)) {
                        if ("nt_activation_search_ranking".equals(jSONObject4.getString("tItemType"))) {
                            iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-601432955")) {
                                Integer numValueOf3 = Integer.valueOf(i11);
                                Object[] objArr6 = new Object[5];
                                objArr6[0] = this;
                                objArr6[c12] = jSONObject4;
                                objArr6[c10] = activateTppResult;
                                objArr6[c11] = numValueOf3;
                                objArr6[4] = string;
                                iSurgeon3.surgeon$dispatch("-601432955", objArr6);
                            } else {
                                obj2 = Result.constructor-impl((ActivateRankListBean) JSON.toJavaObject(jSONObject4, ActivateRankListBean.class));
                                if (Result.isFailure-impl(obj2)) {
                                    obj2 = null;
                                }
                                activateRankListBean = (ActivateRankListBean) obj2;
                                if (activateRankListBean != null) {
                                    activateRankListBean.tppTrace = string;
                                }
                                activateTppResult.rankList = activateRankListBean;
                            }
                            str3 = str3;
                        }
                    } else if ("imageSearchGoldCoinsEntry".equals(string2)) {
                        activateTppResult.equityText = jSONObject4.getString("equityText");
                        activateTppResult.equityType = jSONObject4.getString("equityType");
                    }
                    iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-337417364")) {
                        Integer numValueOf4 = Integer.valueOf(i11);
                        Object[] objArr7 = new Object[7];
                        objArr7[0] = this;
                        objArr7[c12] = jSONObject4;
                        objArr7[c10] = activateTppResult;
                        objArr7[c11] = numValueOf4;
                        objArr7[4] = string;
                        objArr7[5] = str;
                        objArr7[6] = str2;
                        iSurgeon2.surgeon$dispatch("-337417364", objArr7);
                    } else {
                        string3 = jSONObject4.getString("modName");
                        if (string3 != null) {
                            if (t.t(string4, "ahe_", false)) {
                                activateANCItemModel = new ActivateANCItemModel(jSONObject4, string4);
                                JSONObject jSONObject11 = new JSONObject();
                                jSONObject11.put("isFromCache", Boolean.valueOf(activateTppResult.fromCache));
                                jSONObject11.put(str3, string);
                                jSONObject4.put(AHEScrollableLayout.MSG_PROPERTY_status, jSONObject11);
                                str3 = str3;
                            } else if (kotlin.jvm.internal.i.a(jSONObject4.getString("modName"), "searchHistoryEntry")) {
                                i iVar3 = new i(jSONObject4, string4);
                                ActivateNativeCellBean activateNativeCellBean3 = (ActivateNativeCellBean) JSON.toJavaObject(jSONObject4, ActivateNativeCellBean.class);
                                activateNativeCellBean3.querys = i8.c.f14000a.b(str, str2).querys;
                                activateNativeCellBean3.sellerId = str;
                                activateNativeCellBean3.osf = str2;
                                iVar3.O0(activateNativeCellBean3);
                                activateNativeCellBeanN4 = iVar3.N0();
                                if (activateNativeCellBeanN4 != null) {
                                    activateNativeCellBeanN4.modName = string3;
                                }
                                activateNativeCellBeanN5 = iVar3.N0();
                                if (activateNativeCellBeanN5 != null) {
                                    str4 = null;
                                } else {
                                    str4 = null;
                                }
                                if (str4 == null) {
                                    str3 = str3;
                                } else {
                                    str3 = str3;
                                }
                                activateNativeCellBeanN6 = iVar3.N0();
                                if (activateNativeCellBeanN6 != null) {
                                    activateNativeCellBeanN6.tppTrace = string;
                                }
                                activateNativeCellBeanN7 = iVar3.N0();
                                if (activateNativeCellBeanN7 != null) {
                                    activateNativeCellBeanN7.fromCache = activateTppResult.fromCache;
                                }
                                i8.d.j(jSONObject4.getString("enableProductImage"));
                                nVar2 = iVar3;
                            } else {
                                str3 = str3;
                                if (kotlin.jvm.internal.i.a(jSONObject4.getString("modName"), "searchDiscoveryEntry")) {
                                    iVar = new i(jSONObject4, string4);
                                    iVar.O0((ActivateNativeCellBean) JSON.toJavaObject(jSONObject4, ActivateNativeCellBean.class));
                                    activateNativeCellBeanN1 = iVar.N0();
                                    if (activateNativeCellBeanN1 != null) {
                                        activateNativeCellBeanN1.modName = string3;
                                    }
                                    activateNativeCellBeanN2 = iVar.N0();
                                    if (activateNativeCellBeanN2 != null) {
                                        activateNativeCellBeanN2.tppTrace = string;
                                    }
                                    activateNativeCellBeanN3 = iVar.N0();
                                    nVar2 = iVar;
                                    if (activateNativeCellBeanN3 != null) {
                                        activateNativeCellBeanN3.fromCache = activateTppResult.fromCache;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                            }
                            if (nVar2 != null) {
                                nVar2 = iVar;
                                if (string3.equals("bigSaleBanner")) {
                                    nVar2 = activateANCItemModel;
                                    activateTppResult.bigSaleBanner = nVar2;
                                    activateTppResult.dynamicCellList.add(0, nVar2);
                                } else {
                                    nVar2 = activateANCItemModel;
                                    activateTppResult.dynamicCellList.add(nVar2);
                                }
                            }
                            nVar2 = iVar;
                            nVar2 = activateANCItemModel;
                            obj = Result.constructor-impl((ActivateNativeCellBean) JSON.toJavaObject(jSONObject4, ActivateNativeCellBean.class));
                            if (Result.isFailure-impl(obj)) {
                                obj = null;
                            }
                            activateNativeCellBean = (ActivateNativeCellBean) obj;
                            if (activateNativeCellBean != null) {
                                activateNativeCellBean.tppTrace = string;
                            }
                            if (activateNativeCellBean != null) {
                                activateNativeCellBean.fromCache = activateTppResult.fromCache;
                            }
                        }
                    }
                    str3 = str3;
                }
                i11 = i13;
                str3 = str3;
            }
            size = activateTppResult.dynamicCellList.size();
            i12 = 0;
            while (true) {
                if (i12 < size) {
                    nVar = activateTppResult.dynamicCellList.get(i12);
                    if (nVar instanceof i) {
                        activateNativeCellBeanN0 = ((i) nVar).N0();
                        if (activateNativeCellBeanN0 == null) {
                            c13 = 1;
                            activateNativeCellBeanN0.needExtraTop = true;
                            break;
                        }
                        break;
                    }
                    i12++;
                }
            }
            iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "758478098")) {
                Object[] objArr8 = new Object[3];
                objArr8[0] = this;
                objArr8[c13] = activateTppResult;
                objArr8[c10] = jSONObject;
                iSurgeon4.surgeon$dispatch("758478098", objArr8);
            } else {
                bool = jSONObject.getBoolean("needCacheOsf");
                if (bool == null) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = bool.booleanValue();
                }
                bool2 = jSONObject.getBoolean("needRefresh");
                if (bool2 == null) {
                    zBooleanValue2 = true;
                } else {
                    zBooleanValue2 = bool2.booleanValue();
                }
                activateTppResult.needOsfCache = zBooleanValue;
                activateTppResult.needRefresh = zBooleanValue2;
            }
            activateTppResult.setOriginData(jSONObject);
            return activateTppResult;
        }
        Object[] objArr9 = new Object[5];
        objArr9[0] = this;
        objArr9[c12] = activateTppResult;
        objArr9[c10] = jSONObject;
        objArr9[c11] = str;
        objArr9[4] = str2;
        iSurgeon.surgeon$dispatch("-1810557461", objArr9);
        c13 = 1;
        iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "758478098")) {
            Object[] objArr10 = new Object[3];
            objArr10[0] = this;
            objArr10[c13] = activateTppResult;
            objArr10[c10] = jSONObject;
            iSurgeon4.surgeon$dispatch("758478098", objArr10);
        } else {
            bool = jSONObject.getBoolean("needCacheOsf");
            if (bool == null) {
                zBooleanValue = false;
            } else {
                zBooleanValue = bool.booleanValue();
            }
            bool2 = jSONObject.getBoolean("needRefresh");
            if (bool2 == null) {
                zBooleanValue2 = true;
            } else {
                zBooleanValue2 = bool2.booleanValue();
            }
            activateTppResult.needOsfCache = zBooleanValue;
            activateTppResult.needRefresh = zBooleanValue2;
        }
        activateTppResult.setOriginData(jSONObject);
        return activateTppResult;
    }
}
