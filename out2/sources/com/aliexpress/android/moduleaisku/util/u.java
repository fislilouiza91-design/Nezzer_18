package com.aliexpress.android.moduleaisku.util;

import android.os.Build;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.module.productdesc.service.pojo.Block;
import com.aliexpress.module.productdesc.service.pojo.ImageBlock;
import com.aliexpress.module.productdesc.service.pojo.MediaBlock;
import com.aliexpress.module.productdesc.service.pojo.ProductDesc;
import com.aliexpress.module.productdesc.service.pojo.ProductStandardDesc;
import com.aliexpress.module.productdesc.service.pojo.TextBlock;
import com.aliexpress.service.utils.NetWorkUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u {

    @NotNull
    public static final a a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void d(a aVar, AISkuPanelViewModel aISkuPanelViewModel, LinkedHashMap linkedHashMap) {
            Set<String> setL2;
            Set<String> setL3;
            Boolean bool = Boolean.TRUE;
            aVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1839007579")) {
                iSurgeon.surgeon$dispatch("1839007579", new Object[]{aVar, aISkuPanelViewModel, "Page_Detail_BDG_Description_Exposure", "description", "0", linkedHashMap, bool});
                return;
            }
            try {
                if (!kotlin.jvm.internal.i.a(bool, bool) || aISkuPanelViewModel == null || (setL3 = aISkuPanelViewModel.l2()) == null || !setL3.contains("Page_Detail_BDG_Description_Exposure")) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (aISkuPanelViewModel != null) {
                        linkedHashMap2.putAll(o.a.e(aISkuPanelViewModel, false));
                    }
                    linkedHashMap2.putAll(linkedHashMap);
                    ke.i.e("Page_SKUSelecting", "Page_Detail_BDG_Description_Exposure", "a1z65.skuselecting.description.".concat("0"), linkedHashMap2);
                    if (!TextUtils.isEmpty("Page_Detail_BDG_Description_Exposure") && aISkuPanelViewModel != null && (setL2 = aISkuPanelViewModel.l2()) != null) {
                        setL2.add("Page_Detail_BDG_Description_Exposure");
                    }
                    Result.constructor-impl(kotlin.l.a);
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        @NotNull
        public final List<IGalaxyComponent> a(@Nullable ProductDesc.Desc desc, @Nullable String str, @Nullable AISkuPanelViewModel aISkuPanelViewModel, @Nullable JSONArray jSONArray, @Nullable String str2) {
            int iIntValue;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "701202062")) {
                return (List) iSurgeon.surgeon$dispatch("701202062", new Object[]{this, desc, str, aISkuPanelViewModel, jSONArray, str2});
            }
            ArrayList arrayList = new ArrayList();
            List list = desc.mobileDetail;
            if (list != null && (!list.isEmpty())) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-37406261")) {
                    iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-37406261", new Object[]{this, desc, str})).intValue();
                } else {
                    List list2 = desc.mobileDetail;
                    kotlin.jvm.internal.i.e(list2, "desc.mobileDetail");
                    Iterator it = list2.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        List<ProductDesc.ImageInfo> list3 = ((ProductDesc.ProductDescFloor) it.next()).images;
                        if (list3 != null) {
                            for (ProductDesc.ImageInfo imageInfo : list3) {
                                if (!TextUtils.isEmpty(imageInfo != null ? imageInfo.imgUrl : null)) {
                                    i++;
                                }
                            }
                        }
                    }
                    if (i >= 50) {
                        HashMap map = new HashMap();
                        map.put("productId", str == null ? InitSecurityBridge.BLANK_STRING : str);
                        map.put("imageCount", i + '#' + str);
                        ke.i.u("Detail_Description_Image_Count", map);
                    }
                    iIntValue = i;
                }
                boolean zF = f(iIntValue);
                if (!TextUtils.isEmpty(str2)) {
                    ProductDesc.ImageInfo imageInfo2 = new ProductDesc.ImageInfo();
                    imageInfo2.imgUrl = str2;
                    IGalaxyComponent iGalaxyComponentC = c("descImage");
                    iGalaxyComponentC.writeFields("imageInfo", imageInfo2);
                    iGalaxyComponentC.writeFields("rgb565", Boolean.valueOf(zF));
                    arrayList.add(iGalaxyComponentC);
                }
                List<ProductDesc.ProductDescFloor> list4 = desc.mobileDetail;
                kotlin.jvm.internal.i.e(list4, "desc.mobileDetail");
                for (ProductDesc.ProductDescFloor productDescFloor : list4) {
                    String str3 = productDescFloor != null ? productDescFloor.type : null;
                    boolean zA = kotlin.jvm.internal.i.a(str3, "image");
                    a aVar = u.a;
                    if (zA) {
                        for (ProductDesc.ImageInfo imageInfo3 : productDescFloor.images) {
                            if (!TextUtils.isEmpty(imageInfo3 != null ? imageInfo3.imgUrl : null)) {
                                String str4 = imageInfo3 != null ? imageInfo3.imgUrl : null;
                                if (str4 == null) {
                                    str4 = InitSecurityBridge.BLANK_STRING;
                                }
                                if (aVar.e(str4)) {
                                    IGalaxyComponent iGalaxyComponentC2 = aVar.c("descImage");
                                    iGalaxyComponentC2.writeFields("imageInfo", imageInfo3);
                                    iGalaxyComponentC2.writeFields("rgb565", Boolean.valueOf(zF));
                                    if (jSONArray != null) {
                                        iGalaxyComponentC2.writeFields("urlMatchList", jSONArray);
                                    }
                                    arrayList.add(iGalaxyComponentC2);
                                }
                            }
                        }
                    } else if (kotlin.jvm.internal.i.a(str3, AEDetailRichTextBannerItem.TYPE_TEXT)) {
                        IGalaxyComponent iGalaxyComponentC3 = aVar.c(AEDetailRichTextBannerItem.TYPE_TEXT);
                        iGalaxyComponentC3.writeFields(AEDetailRichTextBannerItem.TYPE_TEXT, productDescFloor.content);
                        iGalaxyComponentC3.writeFields("textSize", 14);
                        iGalaxyComponentC3.writeFields("padding", "16 12 16 12");
                        arrayList.add(iGalaxyComponentC3);
                    }
                }
                List list5 = desc.mobileDetail;
                d(this, aISkuPanelViewModel, kotlin.collections.i0.k(new Pair[]{new Pair("descItemCount", list5 != null ? Integer.valueOf(list5.size()).toString() : null)}));
            }
            return arrayList;
        }

        @NotNull
        public final List<IGalaxyComponent> b(@Nullable ProductStandardDesc productStandardDesc, @Nullable String str, @Nullable String str2, @Nullable AISkuPanelViewModel aISkuPanelViewModel, @Nullable JSONArray jSONArray, @Nullable String str3) {
            int iIntValue;
            boolean z;
            Iterator it;
            TextBlock textBlock;
            ImageBlock imageBlock;
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1183119686")) {
                return (List) iSurgeon.surgeon$dispatch("1183119686", new Object[]{this, productStandardDesc, str, str2, aISkuPanelViewModel, jSONArray, str3});
            }
            ArrayList arrayList = new ArrayList();
            List list = productStandardDesc.moduleList;
            if (list != null && (!list.isEmpty())) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1147801360")) {
                    iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-1147801360", new Object[]{this, productStandardDesc, str})).intValue();
                } else {
                    List<Block> list2 = productStandardDesc.moduleList;
                    kotlin.jvm.internal.i.e(list2, "desc.moduleList");
                    int i = 0;
                    for (Block block : list2) {
                        if ("image".equals(block != null ? block.type : null)) {
                            i++;
                        }
                    }
                    if (i >= 50) {
                        HashMap map = new HashMap();
                        map.put("productId", str == null ? InitSecurityBridge.BLANK_STRING : str);
                        map.put("imageCount", i + '#' + str);
                        ke.i.u("Detail_Description_Image_Count", map);
                    }
                    iIntValue = i;
                }
                boolean zF = f(iIntValue);
                if (!TextUtils.isEmpty(str3)) {
                    ProductDesc.ImageInfo imageInfo = new ProductDesc.ImageInfo();
                    imageInfo.imgUrl = str3;
                    IGalaxyComponent iGalaxyComponentC = c("descImage");
                    iGalaxyComponentC.writeFields("imageInfo", imageInfo);
                    iGalaxyComponentC.writeFields("rgb565", Boolean.valueOf(zF));
                    arrayList.add(iGalaxyComponentC);
                }
                List list3 = productStandardDesc.moduleList;
                kotlin.jvm.internal.i.e(list3, "desc.moduleList");
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    Block block2 = (Block) it2.next();
                    String str4 = block2 != null ? block2.type : null;
                    if (str4 != null) {
                        int iHashCode = str4.hashCode();
                        z = zF;
                        a aVar = u.a;
                        it = it2;
                        if (iHashCode != 3556653) {
                            if (iHashCode != 100313435) {
                                if (iHashCode == 103772132 && str4.equals("media") && str2 != null && str2.length() > 0) {
                                    try {
                                        JSONObject jSONObject = block2.data;
                                        String jSONString = jSONObject != null ? jSONObject.toJSONString() : null;
                                        int i2 = ie.a.a;
                                        obj = Result.constructor-impl((MediaBlock) JSON.parseObject(jSONString, MediaBlock.class));
                                    } catch (Throwable th) {
                                        obj = Result.constructor-impl(kotlin.g.a(th));
                                    }
                                    if (Result.isFailure-impl(obj)) {
                                        obj = null;
                                    }
                                    MediaBlock mediaBlock = (MediaBlock) obj;
                                    if (mediaBlock != null) {
                                        mediaBlock.mediaUrl = str2;
                                        IGalaxyComponent iGalaxyComponentC2 = aVar.c("descMedia");
                                        iGalaxyComponentC2.writeFields("mediaInfo", mediaBlock);
                                        iGalaxyComponentC2.writeFields("productId", str == null ? InitSecurityBridge.BLANK_STRING : str);
                                        arrayList.add(iGalaxyComponentC2);
                                    }
                                }
                            } else if (str4.equals("image")) {
                                try {
                                    JSONObject jSONObject2 = block2.data;
                                    String jSONString2 = jSONObject2 != null ? jSONObject2.toJSONString() : null;
                                    int i3 = ie.a.a;
                                    imageBlock = (ImageBlock) JSON.parseObject(jSONString2, ImageBlock.class);
                                } catch (Exception unused) {
                                    imageBlock = null;
                                }
                                if (imageBlock != null && !TextUtils.isEmpty(imageBlock.url)) {
                                    String str5 = imageBlock.url;
                                    kotlin.jvm.internal.i.e(str5, "imageBlock.url");
                                    if (aVar.e(str5)) {
                                        ProductDesc.ImageInfo imageInfo2 = new ProductDesc.ImageInfo();
                                        imageInfo2.imgUrl = imageBlock.url;
                                        imageInfo2.targetUrl = imageBlock.targetUrl;
                                        ImageBlock.Style style = imageBlock.style;
                                        if (style != null) {
                                            imageInfo2.width = style.width;
                                            imageInfo2.height = style.height;
                                            imageInfo2.paddingBottom = style.paddingBottom;
                                            imageInfo2.paddingLeft = style.paddingLeft;
                                            imageInfo2.paddingRight = style.paddingRight;
                                            imageInfo2.paddingTop = style.paddingTop;
                                        }
                                        IGalaxyComponent iGalaxyComponentC3 = aVar.c("descImage");
                                        iGalaxyComponentC3.writeFields("imageInfo", imageInfo2);
                                        iGalaxyComponentC3.writeFields("rgb565", Boolean.valueOf(z));
                                        if (jSONArray != null) {
                                            iGalaxyComponentC3.writeFields("urlMatchList", jSONArray);
                                        }
                                        arrayList.add(iGalaxyComponentC3);
                                    }
                                }
                            }
                        } else if (str4.equals(AEDetailRichTextBannerItem.TYPE_TEXT)) {
                            try {
                                JSONObject jSONObject3 = block2.data;
                                String jSONString3 = jSONObject3 != null ? jSONObject3.toJSONString() : null;
                                int i4 = ie.a.a;
                                textBlock = (TextBlock) JSON.parseObject(jSONString3, TextBlock.class);
                            } catch (Exception unused2) {
                                textBlock = null;
                            }
                            if (textBlock != null) {
                                IGalaxyComponent iGalaxyComponentC4 = aVar.c("itemDescriptionText");
                                iGalaxyComponentC4.writeFields("textInfo", textBlock);
                                arrayList.add(iGalaxyComponentC4);
                            }
                        }
                    } else {
                        z = zF;
                        it = it2;
                    }
                    it2 = it;
                    zF = z;
                }
                List list4 = productStandardDesc.moduleList;
                d(this, aISkuPanelViewModel, kotlin.collections.i0.k(new Pair[]{new Pair("descItemCount", list4 != null ? Integer.valueOf(list4.size()).toString() : null)}));
            }
            return arrayList;
        }

        @NotNull
        public final IGalaxyComponent c(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "778447687")) {
                return (IGalaxyComponent) iSurgeon.surgeon$dispatch("778447687", new Object[]{this, str});
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, new JSONObject());
            jSONObject.put("compName", str);
            return new GalaxyComponent(jSONObject, "native", null, null);
        }

        public final boolean e(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1431289331")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1431289331", new Object[]{this, str})).booleanValue();
            }
            z zVar = z.a;
            if (!kotlin.jvm.internal.i.a(zVar.n(), "all")) {
                Iterator it = kotlin.text.w.M(zVar.n(), new String[]{","}, 0, 6).iterator();
                while (it.hasNext()) {
                    if (kotlin.text.t.l(str, (String) it.next(), true)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final boolean f(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-392203406")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-392203406", new Object[]{this, Integer.valueOf(i)})).booleanValue();
            }
            int iA = wa0.c.a();
            int iD = wa0.c.d();
            return i > 10 || NetWorkUtil.f() < 2048 || Build.VERSION.SDK_INT < 23 || (Math.max(iA, iD) < Math.max(1280, 720) && Math.min(iA, iD) < Math.min(1280, 720));
        }
    }
}
