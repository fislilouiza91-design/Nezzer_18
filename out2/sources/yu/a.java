package yu;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aeaicart.config.CartFloorRegistry;
import com.aliexpress.android.aeaicart.viewmodel.floor.GroupTitleAHEFloorViewModel;
import com.aliexpress.android.aeaicart.viewmodel.floor.InvalidHeaderAHEFloorViewModel;
import com.aliexpress.android.aeaicart.viewmodel.parser.PageConfig;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.ExtendBlock;
import dt.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final List<IGalaxyComponent> a(t20.a aVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-408344858")) {
            return (List) iSurgeon.surgeon$dispatch("-408344858", new Object[]{this, aVar, str});
        }
        EmptyList emptyListC = aVar.c();
        if (emptyListC == null) {
            emptyListC = EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) emptyListC) {
            IGalaxyComponent iGalaxyComponent = (IGalaxyComponent) obj;
            if (i.a(iGalaxyComponent.getPosition(), str) && iGalaxyComponent.getStatus() != 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x024a  */
    /* JADX WARN: Code duplicated, block: B:122:0x025f  */
    /* JADX WARN: Code duplicated, block: B:125:0x027c  */
    /* JADX WARN: Code duplicated, block: B:127:0x028f  */
    /* JADX WARN: Code duplicated, block: B:128:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:134:0x02be  */
    /* JADX WARN: Code duplicated, block: B:136:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:138:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:142:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:148:0x0314  */
    /* JADX WARN: Code duplicated, block: B:154:0x0336  */
    /* JADX WARN: Code duplicated, block: B:156:0x0344  */
    /* JADX WARN: Code duplicated, block: B:158:0x034a  */
    /* JADX WARN: Code duplicated, block: B:159:0x0351  */
    /* JADX WARN: Code duplicated, block: B:162:0x035c  */
    /* JADX WARN: Code duplicated, block: B:164:0x036c  */
    /* JADX WARN: Code duplicated, block: B:169:0x037d A[Catch: all -> 0x0381, TryCatch #0 {all -> 0x0381, blocks: (B:167:0x0373, B:169:0x037d, B:173:0x0384), top: B:183:0x0373 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0383  */
    /* JADX WARN: Code duplicated, block: B:179:0x0398  */
    /* JADX WARN: Code duplicated, block: B:183:0x0373 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x02ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x02eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0322 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x030e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5  */
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final b b(@NotNull t20.a aVar, @NotNull lu.b bVar) {
        IDMComponent extendBlock;
        boolean zBooleanValue;
        JSONObject data;
        JSONObject fields;
        Collection collectionValues;
        Object next;
        IDMComponent extendBlock2;
        List list;
        List list2;
        d stickyInfo;
        int iNextIndex;
        ISurgeon iSurgeon;
        ArrayList arrayList;
        ArrayList arrayList2;
        char c;
        char c2;
        ArrayList arrayList3;
        Iterator it;
        ArrayList arrayList4;
        Iterator it2;
        List listV;
        com.aliexpress.android.aeaicart.viewmodel.a aVarA;
        com.aliexpress.android.aeaicart.viewmodel.a aVarA2;
        IGalaxyComponent iGalaxyComponent;
        ISurgeon iSurgeon2;
        boolean zBooleanValue2;
        ISurgeon iSurgeon3;
        List<GalaxyTemplate> listB;
        List<AHETemplateItem> list3;
        List<AHETemplateItem> listB2;
        ISurgeon iSurgeon4;
        JSONObject global;
        Object obj;
        PageConfig pageConfig;
        List listW;
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1252875818")) {
            return (b) iSurgeon5.surgeon$dispatch("-1252875818", new Object[]{this, aVar, bVar});
        }
        i.f(bVar, "sharedData");
        ISurgeon iSurgeon6 = $surgeonFlag;
        Object obj2 = null;
        if (InstrumentAPI.support(iSurgeon6, "-898303869")) {
            zBooleanValue = ((Boolean) iSurgeon6.surgeon$dispatch("-898303869", new Object[]{this, aVar})).booleanValue();
        } else {
            Map mapB = gt.b.b(aVar);
            if (mapB == null || (collectionValues = mapB.values()) == null) {
                extendBlock = null;
            } else {
                Iterator it3 = collectionValues.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                    ExtendBlock extendBlock3 = (ExtendBlock) next;
                    IDMComponent extendBlock4 = extendBlock3.getExtendBlock();
                    i.e(extendBlock4, "it.extendBlock");
                    if ("app_cart_pagination_container_page".equals(n20.a.a(extendBlock4))) {
                        break;
                    }
                    extendBlock2 = extendBlock3.getExtendBlock();
                    i.e(extendBlock2, "it.extendBlock");
                } while (!"app_cart_pagination_container".equals(n20.a.a(extendBlock2)));
                ExtendBlock extendBlock5 = (ExtendBlock) next;
                if (extendBlock5 != null) {
                    extendBlock = extendBlock5.getExtendBlock();
                } else {
                    extendBlock = null;
                }
            }
            Boolean bool = (extendBlock == null || (fields = extendBlock.getFields()) == null) ? null : fields.getBoolean("hasMore");
            if (bool == null ? false : bool.booleanValue()) {
                zBooleanValue = true;
            } else {
                Boolean bool2 = (extendBlock == null || (data = extendBlock.getData()) == null) ? null : data.getBoolean("hasMore");
                if (bool2 == null ? false : bool2.booleanValue()) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
            }
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "917749706")) {
            list = (List) iSurgeon7.surgeon$dispatch("917749706", new Object[]{this, aVar, bVar});
        } else {
            List<IGalaxyComponent> listA = a(aVar, "header");
            ArrayList arrayList5 = new ArrayList();
            Iterator<T> it4 = listA.iterator();
            while (it4.hasNext()) {
                com.aliexpress.android.aeaicart.viewmodel.a aVarA3 = CartFloorRegistry.a.a((IGalaxyComponent) it4.next(), bVar);
                if (aVarA3 != null) {
                    arrayList5.add(aVarA3);
                }
            }
            list = arrayList5;
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon8, "1624750437")) {
            List<IGalaxyComponent> listA2 = a(aVar, "body");
            ArrayList arrayList6 = new ArrayList();
            Iterator<T> it5 = listA2.iterator();
            while (it5.hasNext()) {
                com.aliexpress.android.aeaicart.viewmodel.a aVarA4 = CartFloorRegistry.a.a((IGalaxyComponent) it5.next(), bVar);
                if (aVarA4 != null) {
                    arrayList6.add(aVarA4);
                }
            }
            ArrayList arrayList7 = new ArrayList();
            for (Object obj3 : arrayList6) {
                com.aliexpress.android.aeaicart.viewmodel.a aVar2 = (com.aliexpress.android.aeaicart.viewmodel.a) obj3;
                if (zBooleanValue) {
                    if (!(aVar2 != null) || !aVar2.isScrollable()) {
                    }
                }
                arrayList7.add(obj3);
            }
            if (!arrayList7.isEmpty()) {
                Iterator it6 = arrayList7.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        IAncItemModel iAncItemModel = (IAncItemModel) it6.next();
                        if ((iAncItemModel instanceof com.aliexpress.android.aeaicart.viewmodel.a) && (stickyInfo = iAncItemModel.getStickyInfo()) != null && stickyInfo.d() && ((iAncItemModel instanceof GroupTitleAHEFloorViewModel) || (iAncItemModel instanceof InvalidHeaderAHEFloorViewModel))) {
                            if (!zBooleanValue) {
                                ListIterator listIterator = arrayList7.listIterator(arrayList7.size());
                                while (true) {
                                    if (!listIterator.hasPrevious()) {
                                        iNextIndex = -1;
                                        break;
                                    }
                                    IAncItemModel iAncItemModel2 = (IAncItemModel) listIterator.previous();
                                    if (iAncItemModel2 instanceof com.aliexpress.android.aeaicart.viewmodel.a) {
                                        com.aliexpress.android.aeaicart.viewmodel.a aVar3 = (com.aliexpress.android.aeaicart.viewmodel.a) iAncItemModel2;
                                        if (i.a(aVar3.getData().getCompName(), "app_cart_product_component_group_ahe") || i.a(aVar3.getData().getCompName(), "app_cart_invaliditem_component_ahe")) {
                                            iNextIndex = listIterator.nextIndex();
                                            break;
                                        }
                                    }
                                }
                                if (iNextIndex > 0 && iNextIndex < arrayList7.size()) {
                                    com.aliexpress.android.aeaicart.viewmodel.floor.i iVar = new com.aliexpress.android.aeaicart.viewmodel.floor.i((IGalaxyComponent) y.P(listA2), bVar);
                                    ArrayList arrayListJ0 = y.j0(arrayList7);
                                    arrayListJ0.add(iNextIndex + 1, iVar);
                                    listW = arrayListJ0;
                                }
                            }
                        }
                    }
                    if (zBooleanValue) {
                    }
                    list2 = arrayList7;
                }
            } else if (zBooleanValue || arrayList7.size() <= 1) {
                list2 = arrayList7;
            } else {
                listW = y.W(arrayList7, new com.aliexpress.android.aeaicart.viewmodel.floor.d((IGalaxyComponent) y.P(listA2), bVar));
            }
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-17933188")) {
                listV = (List) iSurgeon.surgeon$dispatch("-17933188", new Object[]{this, aVar, bVar});
                c = 1;
                c2 = 0;
            } else {
                List<IGalaxyComponent> listA3 = a(aVar, "footer");
                arrayList = new ArrayList();
                arrayList2 = new ArrayList();
                for (Object obj4 : listA3) {
                    iGalaxyComponent = (IGalaxyComponent) obj4;
                    iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1513981006")) {
                        zBooleanValue2 = ((Boolean) iSurgeon2.surgeon$dispatch("-1513981006", new Object[]{this, iGalaxyComponent})).booleanValue();
                    } else if (!i.a(iGalaxyComponent.getTag(), "cart_island") || i.a(iGalaxyComponent.getType(), "cart_island")) {
                        zBooleanValue2 = true;
                    } else {
                        zBooleanValue2 = false;
                    }
                    if (zBooleanValue2) {
                        arrayList.add(obj4);
                    } else {
                        arrayList2.add(obj4);
                    }
                }
                c = 1;
                c2 = 0;
                Pair pair = new Pair(arrayList, arrayList2);
                List list4 = (List) pair.component1();
                List list5 = (List) pair.component2();
                arrayList3 = new ArrayList();
                it = list5.iterator();
                while (it.hasNext()) {
                    aVarA2 = CartFloorRegistry.a.a((IGalaxyComponent) it.next(), bVar);
                    if (aVarA2 != null) {
                        arrayList3.add(aVarA2);
                    }
                }
                arrayList4 = new ArrayList();
                it2 = list4.iterator();
                while (it2.hasNext()) {
                    aVarA = CartFloorRegistry.a.a((IGalaxyComponent) it2.next(), bVar);
                    if (aVarA != null) {
                        arrayList4.add(aVarA);
                    }
                }
                listV = y.V(arrayList3, arrayList4);
            }
            List list6 = listV;
            iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1417907116")) {
                listB = aVar.b();
                if (listB != null) {
                    listB2 = jt.d.a.b(listB);
                } else {
                    list3 = null;
                }
                iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "497685769")) {
                    Object[] objArr = new Object[2];
                    objArr[c2] = this;
                    objArr[c] = aVar;
                    obj2 = (PageConfig) iSurgeon4.surgeon$dispatch("497685769", objArr);
                } else {
                    global = aVar.getGlobal();
                    if (global != null) {
                        try {
                            pageConfig = (PageConfig) JSON.toJavaObject(global, PageConfig.class);
                            if (pageConfig != null) {
                                pageConfig.setRawGlobal(global);
                            } else {
                                pageConfig = null;
                            }
                            obj = Result.constructor-impl(pageConfig);
                        } catch (Throwable th) {
                            obj = Result.constructor-impl(g.a(th));
                        }
                        obj2 = (PageConfig) (Result.isFailure-impl(obj) ? null : obj);
                    }
                }
                return new b(list, list2, list6, list3, obj2, zBooleanValue);
            }
            Object[] objArr2 = new Object[2];
            objArr2[c2] = this;
            objArr2[c] = aVar;
            listB2 = (List) iSurgeon3.surgeon$dispatch("-1417907116", objArr2);
            list3 = listB2;
            iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "497685769")) {
                Object[] objArr3 = new Object[2];
                objArr3[c2] = this;
                objArr3[c] = aVar;
                obj2 = (PageConfig) iSurgeon4.surgeon$dispatch("497685769", objArr3);
            } else {
                global = aVar.getGlobal();
                if (global != null) {
                    pageConfig = (PageConfig) JSON.toJavaObject(global, PageConfig.class);
                    if (pageConfig != null) {
                        pageConfig.setRawGlobal(global);
                    } else {
                        pageConfig = null;
                    }
                    obj = Result.constructor-impl(pageConfig);
                    obj2 = (PageConfig) (Result.isFailure-impl(obj) ? null : obj);
                }
            }
            return new b(list, list2, list6, list3, obj2, zBooleanValue);
        }
        listW = (List) iSurgeon8.surgeon$dispatch("1624750437", new Object[]{this, aVar, bVar, Boolean.valueOf(zBooleanValue)});
        list2 = listW;
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-17933188")) {
            listV = (List) iSurgeon.surgeon$dispatch("-17933188", new Object[]{this, aVar, bVar});
            c = 1;
            c2 = 0;
        } else {
            List<IGalaxyComponent> listA4 = a(aVar, "footer");
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            while (r3.hasNext()) {
                iGalaxyComponent = (IGalaxyComponent) obj4;
                iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1513981006")) {
                    zBooleanValue2 = ((Boolean) iSurgeon2.surgeon$dispatch("-1513981006", new Object[]{this, iGalaxyComponent})).booleanValue();
                } else if (i.a(iGalaxyComponent.getTag(), "cart_island")) {
                    zBooleanValue2 = true;
                } else {
                    zBooleanValue2 = true;
                }
                if (zBooleanValue2) {
                    arrayList.add(obj4);
                } else {
                    arrayList2.add(obj4);
                }
            }
            c = 1;
            c2 = 0;
            Pair pair2 = new Pair(arrayList, arrayList2);
            List list7 = (List) pair2.component1();
            List list8 = (List) pair2.component2();
            arrayList3 = new ArrayList();
            it = list8.iterator();
            while (it.hasNext()) {
                aVarA2 = CartFloorRegistry.a.a((IGalaxyComponent) it.next(), bVar);
                if (aVarA2 != null) {
                    arrayList3.add(aVarA2);
                }
            }
            arrayList4 = new ArrayList();
            it2 = list7.iterator();
            while (it2.hasNext()) {
                aVarA = CartFloorRegistry.a.a((IGalaxyComponent) it2.next(), bVar);
                if (aVarA != null) {
                    arrayList4.add(aVarA);
                }
            }
            listV = y.V(arrayList3, arrayList4);
        }
        List list9 = listV;
        iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1417907116")) {
            listB = aVar.b();
            if (listB != null) {
                listB2 = jt.d.a.b(listB);
            } else {
                list3 = null;
            }
            iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "497685769")) {
                Object[] objArr4 = new Object[2];
                objArr4[c2] = this;
                objArr4[c] = aVar;
                obj2 = (PageConfig) iSurgeon4.surgeon$dispatch("497685769", objArr4);
            } else {
                global = aVar.getGlobal();
                if (global != null) {
                    pageConfig = (PageConfig) JSON.toJavaObject(global, PageConfig.class);
                    if (pageConfig != null) {
                        pageConfig.setRawGlobal(global);
                    } else {
                        pageConfig = null;
                    }
                    obj = Result.constructor-impl(pageConfig);
                    obj2 = (PageConfig) (Result.isFailure-impl(obj) ? null : obj);
                }
            }
            return new b(list, list2, list9, list3, obj2, zBooleanValue);
        }
        Object[] objArr5 = new Object[2];
        objArr5[c2] = this;
        objArr5[c] = aVar;
        listB2 = (List) iSurgeon3.surgeon$dispatch("-1417907116", objArr5);
        list3 = listB2;
        iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "497685769")) {
            Object[] objArr6 = new Object[2];
            objArr6[c2] = this;
            objArr6[c] = aVar;
            obj2 = (PageConfig) iSurgeon4.surgeon$dispatch("497685769", objArr6);
        } else {
            global = aVar.getGlobal();
            if (global != null) {
                pageConfig = (PageConfig) JSON.toJavaObject(global, PageConfig.class);
                if (pageConfig != null) {
                    pageConfig.setRawGlobal(global);
                } else {
                    pageConfig = null;
                }
                obj = Result.constructor-impl(pageConfig);
                obj2 = (PageConfig) (Result.isFailure-impl(obj) ? null : obj);
            }
        }
        return new b(list, list2, list9, list3, obj2, zBooleanValue);
    }
}
