package com.aliexpress.android.aeaicart.usecase;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.service.AiCartServiceImpl;
import com.aliexpress.android.aeaicart.ui.dialog.CartPriceReductionDialog;
import com.aliexpress.android.aeaicart.ui.dialog.CouponPriceDialog;
import com.aliexpress.android.aeaicart.ui.dialog.beans.ContentItem;
import com.aliexpress.android.aeaicart.ui.dialog.beans.DialogBean;
import com.aliexpress.android.aeaicart.viewmodel.parser.PageConfig;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ProductAHEFloorUseCase extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent b;

    @NotNull
    public final ProductAHEFloorUseCase$navigator$1 c;

    @NotNull
    public final RealDialogDispatcher d;

    @Nullable
    public ke.f e;
    public boolean f;

    public final class RealDialogDispatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1 a;

        /* JADX WARN: Type inference failed for: r0v0, types: [com.aliexpress.android.aeaicart.usecase.ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1] */
        public RealDialogDispatcher() {
            this.a = new kv1.q<String, JSONObject, Context, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.ProductAHEFloorUseCase$RealDialogDispatcher$dialogActionBlock$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((String) obj, (JSONObject) obj2, (Context) obj3);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull String str, @Nullable JSONObject jSONObject, @Nullable Context context) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1785233354")) {
                        iSurgeon.surgeon$dispatch("1785233354", new Object[]{this, str, jSONObject, context});
                        return;
                    }
                    kotlin.jvm.internal.i.f(str, "action");
                    ProductAHEFloorUseCase productAHEFloorUseCase = productAHEFloorUseCase;
                    productAHEFloorUseCase.e(str, jSONObject, context, productAHEFloorUseCase.e);
                }
            };
        }

        public final void a(@NotNull Context context, @Nullable JSONObject jSONObject, @Nullable ke.f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2063212457")) {
                iSurgeon.surgeon$dispatch("2063212457", new Object[]{this, context, jSONObject, fVar});
                return;
            }
            kotlin.jvm.internal.i.f(context, "context");
            ProductAHEFloorUseCase productAHEFloorUseCase = ProductAHEFloorUseCase.this;
            productAHEFloorUseCase.e = fVar;
            new com.aliexpress.android.aeaicart.ui.dialog.d(context, ProductAHEFloorUseCase.b(productAHEFloorUseCase, jSONObject != null ? jSONObject.getJSONObject("explanationPop") : null)).a();
        }

        public final void b(@NotNull Context context, @Nullable JSONObject jSONObject, @Nullable ke.f fVar) {
            String string;
            JSONObject jSONObject2;
            String string2;
            JSONObject jSONObject3;
            String string3;
            JSONObject jSONObject4;
            String str;
            JSONObject jSONObject5;
            JSONObject jSONObject6;
            JSONObject jSONObject7;
            PageConfig pageConfigG;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1932193848")) {
                iSurgeon.surgeon$dispatch("-1932193848", new Object[]{this, context, jSONObject, fVar});
                return;
            }
            kotlin.jvm.internal.i.f(context, "context");
            ProductAHEFloorUseCase productAHEFloorUseCase = ProductAHEFloorUseCase.this;
            productAHEFloorUseCase.e = fVar;
            lu.b bVarA = productAHEFloorUseCase.a();
            JSONObject buttons = (bVarA == null || (pageConfigG = bVarA.g()) == null) ? null : pageConfigG.getButtons();
            if (jSONObject == null || (string = jSONObject.getString("deleteText")) == null) {
                string = (buttons == null || (jSONObject2 = buttons.getJSONObject("remove")) == null) ? null : jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
            }
            if (jSONObject == null || (string2 = jSONObject.getString("moveText")) == null) {
                string2 = (buttons == null || (jSONObject3 = buttons.getJSONObject("move2wishList")) == null) ? null : jSONObject3.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
            }
            if (jSONObject == null || (string3 = jSONObject.getString("similarText")) == null) {
                string3 = (buttons == null || (jSONObject4 = buttons.getJSONObject("similar")) == null) ? null : jSONObject4.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
            }
            if (jSONObject == null || (string = jSONObject.getString("similarActionUrl")) == null) {
                JSONObject fields = productAHEFloorUseCase.b.getFields();
                if (fields == null || (jSONObject5 = fields.getJSONObject("actionView")) == null || (jSONObject6 = jSONObject5.getJSONObject("actionsMap")) == null || (jSONObject7 = jSONObject6.getJSONObject("SIMILAR_ACTION")) == null) {
                    str = null;
                } else {
                    String string4 = jSONObject7.getString("actionUrl");
                    str = string4;
                }
            } else {
                str = string4;
            }
            Boolean bool = jSONObject != null ? jSONObject.getBoolean("inEditMode") : null;
            new com.aliexpress.android.aeaicart.ui.dialog.h(context, this.a, fVar, string, string2, string3, str, bool != null ? bool.booleanValue() : false, jSONObject != null ? jSONObject.getString("skuId") : null).d();
        }

        public final void c(@NotNull Context context, @Nullable JSONObject jSONObject, @Nullable ke.f fVar) {
            String string;
            PageConfig pageConfigG;
            JSONObject buttons;
            JSONObject jSONObject2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "505563553")) {
                iSurgeon.surgeon$dispatch("505563553", new Object[]{this, context, jSONObject, fVar});
                return;
            }
            kotlin.jvm.internal.i.f(context, "context");
            ProductAHEFloorUseCase productAHEFloorUseCase = ProductAHEFloorUseCase.this;
            productAHEFloorUseCase.e = fVar;
            if (jSONObject == null || (string = jSONObject.getString("tipsText")) == null) {
                lu.b bVarA = productAHEFloorUseCase.a();
                string = (bVarA == null || (pageConfigG = bVarA.g()) == null || (buttons = pageConfigG.getButtons()) == null || (jSONObject2 = buttons.getJSONObject("move2wishList")) == null) ? null : jSONObject2.getString("tipsText");
            }
            new com.aliexpress.android.aeaicart.ui.dialog.q(context, this.a, fVar, string).a();
        }

        public final void d(@NotNull Context context, @Nullable JSONObject jSONObject, @Nullable ke.f fVar) {
            JSONObject jSONObject2;
            String string;
            String string2;
            String string3;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-165293062")) {
                iSurgeon.surgeon$dispatch("-165293062", new Object[]{this, context, jSONObject, fVar});
                return;
            }
            kotlin.jvm.internal.i.f(context, "context");
            ProductAHEFloorUseCase productAHEFloorUseCase = ProductAHEFloorUseCase.this;
            productAHEFloorUseCase.e = fVar;
            IGalaxyComponent iGalaxyComponent = productAHEFloorUseCase.b;
            JSONObject fields = iGalaxyComponent.getFields();
            String string4 = null;
            JSONObject jSONObject3 = fields != null ? fields.getJSONObject("cartPriceReductionItem") : null;
            if (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("popInfo")) == null) {
                jSONObject2 = jSONObject3 != null ? jSONObject3.getJSONObject("popInfo") : null;
                if (jSONObject2 == null) {
                    return;
                }
            }
            AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
            if (appCompatActivity == null || appCompatActivity.isFinishing() || appCompatActivity.isDestroyed()) {
                return;
            }
            Pair pair = new Pair("sameSku_id", jSONObject2.getString("skuId"));
            Pair pair2 = new Pair("sameItem_id", jSONObject2.getString("itemId"));
            if (jSONObject == null || (string = jSONObject.getString("skuId")) == null) {
                JSONObject fields2 = iGalaxyComponent.getFields();
                string = fields2 != null ? fields2.getString("skuId") : null;
            }
            Pair pair3 = new Pair("sku_id", string);
            if (jSONObject == null || (string2 = jSONObject.getString("itemId")) == null) {
                JSONObject fields3 = iGalaxyComponent.getFields();
                string2 = fields3 != null ? fields3.getString("itemId") : null;
            }
            Pair pair4 = new Pair("item_id", string2);
            if (jSONObject != null && (string3 = jSONObject.getString("businessType")) != null) {
                string4 = string3;
            } else if (jSONObject3 != null) {
                string4 = jSONObject3.getString("businessType");
            }
            LinkedHashMap linkedHashMapK = i0.k(new Pair[]{pair, pair2, pair3, pair4, new Pair("business_type", string4)});
            CartPriceReductionDialog cartPriceReductionDialogA = CartPriceReductionDialog.a.a(jSONObject2);
            JSONObject jSONObject4 = jSONObject2;
            cartPriceReductionDialogA.H2(new ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1(fVar, linkedHashMapK, context, jSONObject4, ProductAHEFloorUseCase.this, cartPriceReductionDialogA));
            cartPriceReductionDialogA.show(appCompatActivity.getSupportFragmentManager(), String.valueOf(jSONObject4.hashCode()));
        }

        public final void e(@NotNull Context context, @Nullable JSONObject jSONObject, @Nullable ke.f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1503079963")) {
                iSurgeon.surgeon$dispatch("1503079963", new Object[]{this, context, jSONObject, fVar});
                return;
            }
            kotlin.jvm.internal.i.f(context, "context");
            ProductAHEFloorUseCase.this.e = fVar;
            Integer integer = jSONObject != null ? jSONObject.getInteger("currentQuantity") : null;
            int iIntValue = integer == null ? 1 : integer.intValue();
            Integer integer2 = jSONObject != null ? jSONObject.getInteger("productQuantityMax") : null;
            int iIntValue2 = integer2 == null ? Integer.MAX_VALUE : integer2.intValue();
            Integer integer3 = jSONObject != null ? jSONObject.getInteger("productQuantityMin") : null;
            int iIntValue3 = integer3 == null ? 1 : integer3.intValue();
            Integer integer4 = jSONObject != null ? jSONObject.getInteger("removeThreshold") : null;
            new com.aliexpress.android.aeaicart.ui.dialog.x(context, this.a, iIntValue, iIntValue2, iIntValue3, integer4 == null ? 0 : integer4.intValue(), jSONObject != null ? jSONObject.getString("maxLimitTip") : null).d();
        }

        public final void f(@NotNull Context context, @Nullable JSONObject jSONObject, @Nullable ke.f fVar) {
            String string;
            PageConfig pageConfigG;
            JSONObject buttons;
            JSONObject jSONObject2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1355161657")) {
                iSurgeon.surgeon$dispatch("-1355161657", new Object[]{this, context, jSONObject, fVar});
                return;
            }
            kotlin.jvm.internal.i.f(context, "context");
            ProductAHEFloorUseCase productAHEFloorUseCase = ProductAHEFloorUseCase.this;
            productAHEFloorUseCase.e = fVar;
            if (jSONObject == null || (string = jSONObject.getString("tipsText")) == null) {
                lu.b bVarA = productAHEFloorUseCase.a();
                string = (bVarA == null || (pageConfigG = bVarA.g()) == null || (buttons = pageConfigG.getButtons()) == null || (jSONObject2 = buttons.getJSONObject("remove")) == null) ? null : jSONObject2.getString("tipsText");
            }
            new com.aliexpress.android.aeaicart.ui.dialog.y(context, this.a, fVar, string).a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductAHEFloorUseCase(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull lu.b bVar) {
        super(bVar);
        kotlin.jvm.internal.i.f(iGalaxyComponent, "component");
        this.b = iGalaxyComponent;
        this.c = ProductAHEFloorUseCase$navigator$1.INSTANCE;
        this.d = new RealDialogDispatcher();
    }

    public static final DialogBean b(ProductAHEFloorUseCase productAHEFloorUseCase, JSONObject jSONObject) {
        productAHEFloorUseCase.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-595173135")) {
            return (DialogBean) iSurgeon.surgeon$dispatch("-595173135", new Object[]{productAHEFloorUseCase, jSONObject});
        }
        if (jSONObject == null) {
            return null;
        }
        DialogBean dialogBean = new DialogBean();
        dialogBean.tittle = jSONObject.getString("tittle");
        dialogBean.contentText = jSONObject.getString("contentText");
        dialogBean.buttonText = jSONObject.getString("buttonText");
        dialogBean.buttonColor = jSONObject.getString("buttonColor");
        dialogBean.actionUrl = jSONObject.getString("actionUrl");
        JSONArray jSONArray = jSONObject.getJSONArray("content");
        if (jSONArray != null && !jSONArray.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int size = jSONArray.size();
            for (int i = 0; i < size; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2 != null) {
                    ContentItem contentItem = new ContentItem();
                    contentItem.title = jSONObject2.getString("title");
                    contentItem.content = jSONObject2.getString("content");
                    arrayList.add(contentItem);
                }
            }
            dialogBean.content = arrayList;
        }
        return dialogBean;
    }

    public static final void c(ProductAHEFloorUseCase productAHEFloorUseCase, String str, ProductAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1$onConfirm$1 productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1$onConfirm$1) {
        productAHEFloorUseCase.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-514594811")) {
            iSurgeon.surgeon$dispatch("-514594811", new Object[]{productAHEFloorUseCase, str, productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1$onConfirm$1});
            return;
        }
        if (str == null || str.length() == 0) {
            productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1$onConfirm$1.invoke();
            return;
        }
        Map<String, String> mapI = i0.i(new Pair[]{new Pair("siteType", "ISLAND"), new Pair("addItems", str)});
        AiCartServiceImpl aiCartServiceImplA = AiCartServiceImpl.INSTANCE.a();
        if (aiCartServiceImplA != null) {
            aiCartServiceImplA.addToShopCart(mapI, new w(productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1$onConfirm$1));
        } else {
            productAHEFloorUseCase$RealDialogDispatcher$showPriceReductionDialog$1$onConfirm$1.invoke();
        }
    }

    public final void d(JSONObject jSONObject, String str) {
        String string;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        Set<String> setKeySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1207466083")) {
            iSurgeon.surgeon$dispatch("-1207466083", new Object[]{this, str, jSONObject});
            return;
        }
        lu.b bVarA = a();
        if (bVarA == null) {
            return;
        }
        String str2 = null;
        IGalaxyComponent iGalaxyComponent = this.b;
        if (jSONObject == null || (string = jSONObject.getString("cartId")) == null) {
            JSONObject fields = iGalaxyComponent.getFields();
            string = (fields == null || (jSONObject3 = fields.getJSONObject("productBaseView")) == null) ? null : jSONObject3.getString("cartId");
            if (string == null) {
                JSONObject fields2 = iGalaxyComponent.getFields();
                string = (fields2 == null || (jSONObject2 = fields2.getJSONObject("itemView")) == null) ? null : jSONObject2.getString("cartId");
                if (string == null) {
                    return;
                }
            }
        }
        if (str.equals("remove")) {
            str2 = "DELETE";
        } else if (str.equals("MOVE_TO_WISH")) {
            str2 = "MOVE_TO_WISH";
        }
        if (str2 != null) {
            iGalaxyComponent.record();
            iGalaxyComponent.writeFields("operationType", str2);
        }
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("action", str), new Pair("cartId", string), new Pair("asyncObject", iGalaxyComponent)});
        if (jSONObject != null && (setKeySet = jSONObject.keySet()) != null) {
            for (String str3 : setKeySet) {
                if (!kotlin.jvm.internal.i.a(str3, "cartId")) {
                    kotlin.jvm.internal.i.e(str3, "key");
                    linkedHashMapK.put(str3, jSONObject.get(str3));
                }
            }
        }
        bVarA.c().a("async", linkedHashMapK);
    }

    public final void e(@NotNull String str, @Nullable JSONObject jSONObject, @Nullable Context context, @Nullable ke.f fVar) {
        String string;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        RealDialogDispatcher realDialogDispatcher = this.d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1964395602")) {
            iSurgeon.surgeon$dispatch("1964395602", new Object[]{this, str, jSONObject, context, fVar});
        }
        int iHashCode = str.hashCode();
        ProductAHEFloorUseCase$navigator$1 productAHEFloorUseCase$navigator$1 = this.c;
        IGalaxyComponent iGalaxyComponent = this.b;
        switch (iHashCode) {
            case -1656273361:
                if (str.equals("selectItem")) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-568755160")) {
                        iSurgeon2.surgeon$dispatch("-568755160", new Object[]{this, jSONObject});
                        break;
                    } else {
                        lu.b bVarA = a();
                        if (bVarA != null) {
                            Boolean bool = jSONObject != null ? jSONObject.getBoolean("isSelected") : null;
                            if (bool != null && (string = jSONObject.getString("cartId")) != null) {
                                iGalaxyComponent.record();
                                iGalaxyComponent.writeFields("operationType", "CHECKBOX");
                                JSONObject fields = iGalaxyComponent.getFields();
                                if (fields != null) {
                                    JSONObject jSONObject4 = fields.getJSONObject("checkbox");
                                    if (jSONObject4 != null) {
                                        jSONObject4.put("selected", bool);
                                    }
                                    iGalaxyComponent.writeFields("checkbox", jSONObject4);
                                    JSONObject jSONObject5 = fields.getJSONObject("itemView");
                                    if (jSONObject5 != null) {
                                        jSONObject5.put("checked", bool);
                                    }
                                    if (jSONObject5 != null && (jSONObject2 = jSONObject5.getJSONObject("checkbox")) != null) {
                                        jSONObject2.put("selected", bool);
                                    }
                                    iGalaxyComponent.writeFields("itemView", jSONObject5);
                                    Pair pair = new Pair("operationType", "CHECKBOX");
                                    JSONObject fields2 = iGalaxyComponent.getFields();
                                    bVarA.c().a("async", i0.k(new Pair[]{new Pair("action", "select_item"), new Pair("cartId", string), new Pair("checked", bool), new Pair("operationType", "CHECKBOX"), new Pair("asyncObject", iGalaxyComponent), new Pair("asyncParam", i0.k(new Pair[]{pair, new Pair("checkbox", fields2 != null ? fields2.getJSONObject("checkbox") : null)}))}));
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case -1626314018:
                if (str.equals("showGroupTitleDialog")) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "979717378")) {
                        iSurgeon3.surgeon$dispatch("979717378", new Object[]{this, context, jSONObject, fVar});
                        break;
                    } else if (context != null) {
                        realDialogDispatcher.a(context, jSONObject, fVar);
                        break;
                    }
                }
                break;
            case -1623370392:
                if (str.equals("clickItemBbc")) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1448650631")) {
                        iSurgeon4.surgeon$dispatch("1448650631", new Object[]{this, jSONObject, context});
                        break;
                    } else {
                        JSONObject string2 = jSONObject != null ? jSONObject.getString("credentialUrl") : null;
                        if (string2 != null && string2.length() != 0 && context != null) {
                            productAHEFloorUseCase$navigator$1.invoke(context, string2);
                            break;
                        }
                    }
                }
                break;
            case -1229597822:
                if (str.equals("explainContent")) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "979717378")) {
                        iSurgeon5.surgeon$dispatch("979717378", new Object[]{this, context, jSONObject, fVar});
                        break;
                    } else if (context != null) {
                        realDialogDispatcher.a(context, jSONObject, fVar);
                        break;
                    }
                }
                break;
            case -1100143235:
                if (str.equals("MOVE_TO_WISH")) {
                    d(jSONObject, "MOVE_TO_WISH");
                    break;
                }
                break;
            case -1094759152:
                if (str.equals("priceExplanation")) {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "646460485")) {
                        iSurgeon6.surgeon$dispatch("646460485", new Object[]{this, context, jSONObject});
                        break;
                    } else if (context != null) {
                        String jSONString = (jSONObject == null || (jSONObject3 = jSONObject.getJSONObject("priceExplanationPop")) == null) ? null : jSONObject3.toJSONString();
                        if (jSONString != null && jSONString.length() != 0) {
                            AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                            if (appCompatActivity != null) {
                                CouponPriceDialog couponPriceDialog = new CouponPriceDialog();
                                Bundle bundle = new Bundle();
                                bundle.putString("priceExplanationPop", jSONString);
                                couponPriceDialog.setArguments(bundle);
                                couponPriceDialog.show(appCompatActivity.getSupportFragmentManager(), "CouponPriceDialog" + jSONString.hashCode());
                                if (!this.f) {
                                    this.f = true;
                                    wu.d dVar = wu.d.a;
                                    lu.b bVarA2 = a();
                                    wu.d.h(dVar, bVarA2 != null ? bVarA2.h() : null, "Exposure_itempricedetail", new LinkedHashMap(), null, 24);
                                }
                                break;
                            }
                        }
                    }
                }
                break;
            case -969567002:
                if (str.equals("clickItemStore")) {
                    ISurgeon iSurgeon7 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon7, "-1819948983")) {
                        iSurgeon7.surgeon$dispatch("-1819948983", new Object[]{this, jSONObject, context});
                        break;
                    } else {
                        JSONObject string3 = jSONObject != null ? jSONObject.getString("shopUrl") : null;
                        if (string3 == null || string3.length() == 0) {
                            string3 = jSONObject != null ? jSONObject.getString("homeUrl") : null;
                        }
                        if (string3 != null && string3.length() != 0 && context != null) {
                            productAHEFloorUseCase$navigator$1.invoke(context, string3);
                            break;
                        }
                    }
                }
                break;
            case -934610812:
                if (str.equals("remove")) {
                    d(jSONObject, "remove");
                    break;
                }
                break;
            case -864822806:
                if (str.equals("showQuantityInputDialog")) {
                    ISurgeon iSurgeon8 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon8, "-219589086")) {
                        iSurgeon8.surgeon$dispatch("-219589086", new Object[]{this, context, jSONObject, fVar});
                        break;
                    } else if (context != null) {
                        realDialogDispatcher.e(context, jSONObject, fVar);
                        break;
                    }
                }
                break;
            case -593749693:
                str.equals("clickSameItemsDetail");
                break;
            case -577927145:
                if (str.equals("showLongClickDialog")) {
                    ISurgeon iSurgeon9 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon9, "-720219313")) {
                        iSurgeon9.surgeon$dispatch("-720219313", new Object[]{this, context, jSONObject, fVar});
                        break;
                    } else if (context != null) {
                        realDialogDispatcher.b(context, jSONObject, fVar);
                        break;
                    }
                }
                break;
            case -432377544:
                if (str.equals("showMoveToWishDialog")) {
                    ISurgeon iSurgeon10 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon10, "-1357569414")) {
                        iSurgeon10.surgeon$dispatch("-1357569414", new Object[]{this, context, jSONObject, fVar});
                        break;
                    } else if (context != null) {
                        realDialogDispatcher.c(context, jSONObject, fVar);
                        break;
                    }
                }
                break;
            case 102022252:
                if (str.equals("longClick")) {
                    ISurgeon iSurgeon11 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon11, "-720219313")) {
                        iSurgeon11.surgeon$dispatch("-720219313", new Object[]{this, context, jSONObject, fVar});
                        break;
                    } else if (context != null) {
                        realDialogDispatcher.b(context, jSONObject, fVar);
                        break;
                    }
                }
                break;
            case 215562115:
                if (str.equals("betterPriceRecommend")) {
                    ISurgeon iSurgeon12 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon12, "-2028426029")) {
                        iSurgeon12.surgeon$dispatch("-2028426029", new Object[]{this, context, jSONObject, fVar});
                        break;
                    } else if (context != null) {
                        realDialogDispatcher.d(context, jSONObject, fVar);
                        break;
                    }
                }
                break;
            case 245945927:
                if (str.equals("clickProduct")) {
                    ISurgeon iSurgeon13 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon13, "1224762120")) {
                        lu.b bVarA3 = a();
                        if (bVarA3 != null && !com.aliexpress.android.aeaicart.repo.repository.a.a.m(bVarA3.l())) {
                            String string4 = jSONObject != null ? jSONObject.getString("productUrl") : null;
                            String str2 = InitSecurityBridge.BLANK_STRING;
                            String str3 = string4 == null ? InitSecurityBridge.BLANK_STRING : string4;
                            if (str3.length() != 0 && context != null) {
                                String string5 = jSONObject != null ? jSONObject.getString("skuId") : null;
                                if (string5 != null) {
                                    str2 = string5;
                                }
                                if (!kotlin.text.w.E(str2)) {
                                    try {
                                        JSONObject jSONObject6 = new JSONObject();
                                        jSONObject6.put("sku_id", str2);
                                        jSONObject6.put("cart2PdpParams", jSONObject != null ? jSONObject.getJSONObject("cart2PdpParams") : null);
                                        String strB = com.aliexpress.common.util.s.b(str3, "pdp_ext_f", jSONObject6.toJSONString());
                                        kotlin.jvm.internal.i.e(strB, "addParamToUrl(itemUrl, \"…pdp_ext_f.toJSONString())");
                                        try {
                                            Result.constructor-impl(kotlin.l.a);
                                            str3 = strB;
                                        } catch (Throwable th) {
                                            th = th;
                                            str3 = strB;
                                            Result.constructor-impl(kotlin.g.a(th));
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                                String strB2 = com.aliexpress.common.util.s.b(str3, "sourcePageFrom", "cart");
                                kotlin.jvm.internal.i.e(strB2, "addParamToUrl(changedDet…\"sourcePageFrom\", \"cart\")");
                                productAHEFloorUseCase$navigator$1.invoke(context, strB2);
                            }
                        }
                    } else {
                        iSurgeon13.surgeon$dispatch("1224762120", new Object[]{this, jSONObject, context});
                    }
                    break;
                }
                break;
            case 972395439:
                if (str.equals("showPriceReductionDialog")) {
                    ISurgeon iSurgeon14 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon14, "-2028426029")) {
                        iSurgeon14.surgeon$dispatch("-2028426029", new Object[]{this, context, jSONObject, fVar});
                        break;
                    } else if (context != null) {
                        realDialogDispatcher.d(context, jSONObject, fVar);
                        break;
                    }
                }
                break;
            case 1098253751:
                if (str.equals("removeItem")) {
                    g(context, jSONObject, fVar);
                    break;
                }
                break;
            case 1214633424:
                if (str.equals("quantityView")) {
                    d(jSONObject, "quantityView");
                    break;
                }
                break;
            case 1455243702:
                if (str.equals("changeNum")) {
                    ISurgeon iSurgeon15 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon15, "-713908813")) {
                        iSurgeon15.surgeon$dispatch("-713908813", new Object[]{this, jSONObject});
                        break;
                    } else {
                        JSONObject integer = jSONObject != null ? jSONObject.getInteger("newValue") : null;
                        if (integer != null) {
                            f(integer.intValue(), "quantityView", jSONObject);
                            break;
                        } else {
                            JSONObject fields3 = iGalaxyComponent.getFields();
                            if (fields3 != null) {
                                JSONObject jSONObject7 = fields3.getJSONObject("quantityView");
                                int intValue = jSONObject7 != null ? jSONObject7.getIntValue("current") : 1;
                                int intValue2 = jSONObject != null ? jSONObject.getIntValue("delta") : 0;
                                if (intValue2 != 0) {
                                    intValue += intValue2;
                                } else if (jSONObject != null) {
                                    intValue = jSONObject.getIntValue("quantity");
                                }
                                f(intValue, "quantityView", jSONObject);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1617824393:
                if (str.equals("showRemoveDialog")) {
                    g(context, jSONObject, fVar);
                    break;
                }
                break;
            case 1795749905:
                if (str.equals("reduceQuantity")) {
                    ISurgeon iSurgeon16 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon16, "1026162637")) {
                        iSurgeon16.surgeon$dispatch("1026162637", new Object[]{this, jSONObject, context, fVar});
                        break;
                    } else if (jSONObject != null) {
                        int intValue3 = jSONObject.getIntValue("productQuantityCurrent");
                        if (intValue3 > jSONObject.getIntValue("productQuantityMin")) {
                            f(intValue3 - 1, "reduceQuantity", jSONObject);
                        } else {
                            g(context, jSONObject, fVar);
                        }
                        break;
                    }
                }
                break;
            case 2035683404:
                if (str.equals("addQuantity")) {
                    ISurgeon iSurgeon17 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon17, "-728815841")) {
                        iSurgeon17.surgeon$dispatch("-728815841", new Object[]{this, jSONObject, context});
                        break;
                    } else if (jSONObject != null) {
                        int intValue4 = jSONObject.getIntValue("productQuantityCurrent");
                        int intValue5 = jSONObject.getIntValue("productQuantityMax");
                        String string6 = jSONObject.getString("maxLimitTip");
                        if (intValue4 < intValue5 || string6 == null || string6.length() == 0) {
                            f(intValue4 + 1, "addQuantity", jSONObject);
                        } else if (context != null) {
                            ToastUtil.b(context.getApplicationContext(), 0, string6);
                        }
                        break;
                    }
                }
                break;
        }
    }

    public final void f(int i, String str, JSONObject jSONObject) {
        char c;
        Set<String> setKeySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594737222")) {
            iSurgeon.surgeon$dispatch("-1594737222", new Object[]{this, str, Integer.valueOf(i), jSONObject});
            return;
        }
        lu.b bVarA = a();
        if (bVarA == null) {
            return;
        }
        String string = jSONObject != null ? jSONObject.getString("cartId") : null;
        if (string == null) {
            return;
        }
        IGalaxyComponent iGalaxyComponent = this.b;
        iGalaxyComponent.record();
        iGalaxyComponent.writeFields("operationType", "UPDATE_QUANTITY_CHOSEN");
        JSONObject fields = iGalaxyComponent.getFields();
        if (fields == null) {
            return;
        }
        JSONObject jSONObject2 = fields.getJSONObject("quantityView");
        if (jSONObject2 != null) {
            c = 0;
            jSONObject2.put("current", Integer.valueOf(i));
        } else {
            c = 0;
        }
        iGalaxyComponent.writeFields("quantityView", jSONObject2);
        Pair pair = new Pair("operationType", "UPDATE_QUANTITY_CHOSEN");
        JSONObject fields2 = iGalaxyComponent.getFields();
        Pair pair2 = new Pair("quantityView", fields2 != null ? fields2.getJSONObject("quantityView") : null);
        JSONObject fields3 = iGalaxyComponent.getFields();
        Pair pair3 = new Pair("checkbox", fields3 != null ? fields3.getJSONObject("checkbox") : null);
        Pair[] pairArr = new Pair[3];
        pairArr[c] = pair;
        pairArr[1] = pair2;
        pairArr[2] = pair3;
        LinkedHashMap linkedHashMapK = i0.k(pairArr);
        Pair pair4 = new Pair("action", str);
        Pair pair5 = new Pair("cartId", string);
        Pair pair6 = new Pair("asyncObject", iGalaxyComponent);
        Pair pair7 = new Pair("asyncParam", linkedHashMapK);
        Pair[] pairArr2 = new Pair[4];
        pairArr2[c] = pair4;
        pairArr2[1] = pair5;
        pairArr2[2] = pair6;
        pairArr2[3] = pair7;
        LinkedHashMap linkedHashMapK2 = i0.k(pairArr2);
        if (jSONObject != null && (setKeySet = jSONObject.keySet()) != null) {
            for (String str2 : setKeySet) {
                if (!kotlin.jvm.internal.i.a(str2, "cartId") && !linkedHashMapK2.containsKey(str2)) {
                    kotlin.jvm.internal.i.e(str2, "key");
                    linkedHashMapK2.put(str2, jSONObject.get(str2));
                }
            }
        }
        bVarA.c().a("async", linkedHashMapK2);
    }

    public final void g(@Nullable Context context, @Nullable JSONObject jSONObject, @Nullable ke.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1856310560")) {
            iSurgeon.surgeon$dispatch("1856310560", new Object[]{this, context, jSONObject, fVar});
        } else {
            if (context == null) {
                return;
            }
            this.d.f(context, jSONObject, fVar);
        }
    }
}
