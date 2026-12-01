package com.aliexpress.anc.core.container.uitoken;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.DivideInfo;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.i;
import nt.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qt.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class UiTokenHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public List<UiTokenData> a;

    @Nullable
    public JSONObject b;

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
    @NotNull
    public final List<IAncItemModel> a(@NotNull List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1815811528")) {
            return (List) iSurgeon.surgeon$dispatch("-1815811528", new Object[]{this, list});
        }
        i.f(list, AHEWrapperView.DATA);
        try {
            List<UiTokenData> list2 = this.a;
            if (list2 != null) {
                return c(list, list2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            b.a.a(i.l(th, "handleUiToken error : "));
        }
        return list;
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
    public final void b(UiTokenData.DividerInfo dividerInfo, int i, int i2, IAncItemModel iAncItemModel, ArrayList<IAncItemModel> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "932199163")) {
            iSurgeon.surgeon$dispatch("932199163", new Object[]{this, dividerInfo, Integer.valueOf(i), Integer.valueOf(i2), iAncItemModel, arrayList});
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<DivideInfo> dividers = dividerInfo.getDividers();
        if (dividers != null) {
            Iterator<T> it = dividers.iterator();
            while (it.hasNext()) {
                arrayList2.add(new a((DivideInfo) it.next(), iAncItemModel.getUiTokenId(), i2 >= 0 ? arrayList.get(i2).getUiTokenId() : "common_divider"));
            }
        }
        arrayList.addAll(i, arrayList2);
    }

    public final List<IAncItemModel> c(List<? extends IAncItemModel> list, List<UiTokenData> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1475809131")) {
            return (List) iSurgeon.surgeon$dispatch("1475809131", new Object[]{this, list, list2});
        }
        ArrayList<IAncItemModel> arrayList = new ArrayList<>();
        arrayList.addAll(list);
        for (UiTokenData uiTokenData : list2) {
            ArrayList<IAncItemModel> arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (i.a(((IAncItemModel) obj).getUiTokenId(), uiTokenData.getFloorName())) {
                    arrayList2.add(obj);
                }
            }
            for (IAncItemModel iAncItemModel : arrayList2) {
                if (iAncItemModel.needRender()) {
                    int iIndexOf = arrayList.indexOf(iAncItemModel);
                    Object obj2 = null;
                    int i = iIndexOf - 1;
                    IAncItemModel iAncItemModel2 = null;
                    while (i >= 0) {
                        iAncItemModel2 = arrayList.get(i);
                        if (iAncItemModel2 instanceof a) {
                            iAncItemModel2 = null;
                            break;
                        }
                        if (iAncItemModel2.needRender()) {
                            break;
                        }
                        i--;
                    }
                    if (iAncItemModel2 == null) {
                        List<UiTokenData.DividerInfo> dividerInfo = uiTokenData.getDividerInfo();
                        if (dividerInfo != null) {
                            for (Object obj3 : dividerInfo) {
                                if (i.a(((UiTokenData.DividerInfo) obj3).getFloorName(), "common_divider")) {
                                    obj2 = obj3;
                                    break;
                                }
                            }
                            UiTokenData.DividerInfo dividerInfo2 = (UiTokenData.DividerInfo) obj2;
                            if (dividerInfo2 != null) {
                                b(dividerInfo2, iIndexOf, i, iAncItemModel, arrayList);
                            }
                        }
                    } else {
                        List<UiTokenData.DividerInfo> dividerInfo3 = uiTokenData.getDividerInfo();
                        if (dividerInfo3 != null) {
                            for (Object obj4 : dividerInfo3) {
                                UiTokenData.DividerInfo dividerInfo4 = (UiTokenData.DividerInfo) obj4;
                                IAncItemModel iAncItemModel3 = iAncItemModel2;
                                if ((i.a(dividerInfo4.getFloorName(), iAncItemModel3.getUiTokenId()) && iAncItemModel3.needRender()) || i.a(dividerInfo4.getFloorName(), "common_divider")) {
                                    obj2 = obj4;
                                    break;
                                }
                            }
                            UiTokenData.DividerInfo dividerInfo5 = (UiTokenData.DividerInfo) obj2;
                            if (dividerInfo5 != null) {
                                b(dividerInfo5, iIndexOf, i, iAncItemModel, arrayList);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final void d(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756337269")) {
            iSurgeon.surgeon$dispatch("1756337269", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject == null) {
            this.b = null;
            this.a = null;
            return;
        }
        try {
            if (jSONObject.equals(this.b)) {
                return;
            }
            this.b = jSONObject;
            Object object = JSON.parseObject(jSONObject.getString("floorDividerConfig"), new TypeReference<List<? extends UiTokenData>>() { // from class: com.aliexpress.anc.core.container.uitoken.UiTokenHelper$parseUiTokenConfig$1
            }.getType(), new Feature[0]);
            this.a = object instanceof List ? (List) object : null;
        } catch (Throwable th) {
            this.b = null;
            this.a = null;
            th.printStackTrace();
            b.a.a(i.l(th, "parseUiTokenConfig error : "));
        }
    }
}
