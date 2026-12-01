package o80;

import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.ordertotal.ContentData;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.android.placeorder.types.ordertotal.DialogData;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.android.placeorder.types.ordertotal.PriceItem;
import com.aliexpress.android.placeorder.types.ordertotal.TitleData;
import com.aliexpress.android.placeorder.ui.floors.ordertotal.model.ButtonState;
import com.aliexpress.android.placeorder.ui.floors.ordertotal.model.OrderTotalUiModel;
import com.aliexpress.android.placeorder.ui.floors.ordertotal.model.PriceRowUiModel;
import com.aliexpress.android.placeorder.ui.prerender.creator.PoDMComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g extends com.aliexpress.android.placeorder.viewmodel.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<DialogData> d;
    public final boolean e;

    @Nullable
    public com.aliexpress.android.placeorder.usecase.floors.d f;
    public boolean g;

    @Nullable
    public final OrderTotalData.PriceReminder h;

    @NotNull
    public final OrderTotalUiModel i;

    @NotNull
    public final e0<ButtonState> j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:100:0x018f  */
    /* JADX WARN: Code duplicated, block: B:107:0x019d  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:121:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:128:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:140:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:142:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:147:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:149:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:157:0x020c  */
    /* JADX WARN: Code duplicated, block: B:165:0x021f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0109  */
    /* JADX WARN: Code duplicated, block: B:85:0x016f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0177  */
    /* JADX WARN: Code duplicated, block: B:92:0x017c  */
    public g(@NotNull IGalaxyComponent iGalaxyComponent) {
        Object obj;
        EmptyList emptyList;
        EmptyList emptyList2;
        String str;
        String str2;
        String str3;
        ContentData contentData;
        String str4;
        ContentData contentData2;
        String str5;
        ContentData contentData3;
        String str6;
        ContentData contentData4;
        String str7;
        ContentData contentData5;
        String str8;
        PriceRowUiModel priceRowUiModel;
        String str9;
        String str10;
        CssStyle cssStyle;
        String str11;
        CssStyle cssStyle2;
        String str12;
        OrderTotalUiModel orderTotalUiModel;
        super(iGalaxyComponent);
        int i = 2;
        this.d = new e0<>((Object) null);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1871566690")) {
            orderTotalUiModel = (OrderTotalUiModel) iSurgeon.surgeon$dispatch("1871566690", new Object[]{this});
        } else {
            try {
                obj = Result.constructor-impl((OrderTotalData) JSON.toJavaObject(getData().getFields(), OrderTotalData.class));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            OrderTotalData orderTotalData = (OrderTotalData) (Result.isFailure-impl(obj) ? null : obj);
            orderTotalData = orderTotalData == null ? new OrderTotalData() : orderTotalData;
            this.h = orderTotalData.priceReminder;
            DialogData dialogData = orderTotalData.dialog;
            if (dialogData != null && !this.e) {
                this.e = true;
                this.d.j(dialogData);
            }
            String str13 = orderTotalData.payText;
            String str14 = str13 == null ? "Pay now" : str13;
            String str15 = orderTotalData.placeOrderText;
            String str16 = str15 == null ? "Place order" : str15;
            String str17 = orderTotalData.payButtonColor;
            String str18 = str17 == null ? "#F00633" : str17;
            boolean z = !kotlin.jvm.internal.i.a(orderTotalData.payAvailable, "false");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1728784576")) {
                emptyList = (List) iSurgeon2.surgeon$dispatch("-1728784576", new Object[]{this, orderTotalData});
            } else {
                List<PriceItem> list = orderTotalData.priceList;
                if (list != null) {
                    List<PriceItem> list2 = list;
                    EmptyList arrayList = new ArrayList(s.m(list2));
                    for (PriceItem priceItem : list2) {
                        kotlin.jvm.internal.i.e(priceItem, "it");
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "760173494")) {
                            Object[] objArr = new Object[i];
                            objArr[0] = this;
                            objArr[1] = priceItem;
                            priceRowUiModel = (PriceRowUiModel) iSurgeon3.surgeon$dispatch("760173494", objArr);
                        } else {
                            TitleData titleData = priceItem.title;
                            String str19 = InitSecurityBridge.BLANK_STRING;
                            String str20 = (titleData == null || (str12 = titleData.title) == null) ? InitSecurityBridge.BLANK_STRING : str12;
                            if (titleData != null && (str = titleData.icon) != null) {
                                str = str.length() <= 0 ? null : str;
                                str = str == null ? priceItem.icon : str;
                            }
                            String str21 = str;
                            TitleData titleData2 = priceItem.title;
                            boolean z2 = !(titleData2 != null ? titleData2.titlePrevious : priceItem.titlePrevious);
                            CssStyle cssStyle3 = (titleData2 == null || (cssStyle2 = titleData2.style) == null) ? new CssStyle() : cssStyle2;
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "951664345")) {
                                Object[] objArr2 = new Object[i];
                                objArr2[0] = this;
                                objArr2[1] = priceItem;
                                str19 = (String) iSurgeon4.surgeon$dispatch("951664345", objArr2);
                            } else {
                                ContentData contentData6 = priceItem.content;
                                String str22 = contentData6 != null ? contentData6.formatPriceInfo : null;
                                if (str22 == null || str22.length() == 0) {
                                    ContentData contentData7 = priceItem.content;
                                    str2 = (contentData7 != null || (str2 = contentData7.content) == null) ? priceItem.text : str2;
                                    if (str2 == null) {
                                        str3 = str2;
                                    }
                                } else {
                                    List listM = w.M(str22, new String[]{"|"}, 0, 6);
                                    if (listM.isEmpty()) {
                                        ContentData contentData8 = priceItem.content;
                                        if (contentData8 != null) {
                                        }
                                        if (str2 == null) {
                                            str3 = str2;
                                        }
                                    } else {
                                        str19 = (String) listM.get(0);
                                    }
                                }
                                contentData = priceItem.content;
                                if (contentData != null || (str11 = contentData.icon) == null || str11.length() <= 0) {
                                    str4 = null;
                                } else {
                                    str4 = str11;
                                }
                                ContentData contentData9 = priceItem.content;
                                CssStyle cssStyle4 = (contentData9 != null || (cssStyle = contentData9.style) == null) ? new CssStyle() : cssStyle;
                                contentData2 = priceItem.content;
                                if (contentData2 != null || (str5 = contentData2.schema) == null) {
                                    TitleData titleData3 = priceItem.title;
                                    str5 = (titleData3 != null || (str5 = titleData3.schema) == null || str5.length() <= 0) ? null : str5;
                                    if (str5 == null) {
                                        str5 = priceItem.schema;
                                    }
                                } else {
                                    str5 = str5.length() <= 0 ? null : str5;
                                    if (str5 == null) {
                                        TitleData titleData4 = priceItem.title;
                                        if (titleData4 != null) {
                                        }
                                        if (str5 == null) {
                                            str5 = priceItem.schema;
                                        }
                                    }
                                }
                                String str23 = str5;
                                contentData3 = priceItem.content;
                                if (contentData3 != null || (str6 = contentData3.data) == null) {
                                    TitleData titleData5 = priceItem.title;
                                    str6 = (titleData5 != null || (str6 = titleData5.data) == null || str6.length() <= 0) ? null : str6;
                                    if (str6 == null) {
                                        str6 = priceItem.data;
                                    }
                                } else {
                                    str6 = str6.length() <= 0 ? null : str6;
                                    if (str6 == null) {
                                        TitleData titleData6 = priceItem.title;
                                        if (titleData6 != null) {
                                        }
                                        if (str6 == null) {
                                            str6 = priceItem.data;
                                        }
                                    }
                                }
                                String str24 = str6;
                                Long l = priceItem.coinNumber;
                                contentData4 = priceItem.content;
                                if (contentData4 != null || (str10 = contentData4.currency) == null || str10.length() <= 0) {
                                    str7 = null;
                                } else {
                                    str7 = str10;
                                }
                                contentData5 = priceItem.content;
                                if (contentData5 != null || (str9 = contentData5.formatPriceInfo) == null || str9.length() <= 0) {
                                    str8 = null;
                                } else {
                                    str8 = str9;
                                }
                                priceRowUiModel = new PriceRowUiModel(str20, str21, z2, cssStyle3, str3, str4, cssStyle4, l, str23, str24, str7, str8);
                            }
                            str3 = str19;
                            contentData = priceItem.content;
                            if (contentData != null) {
                                str4 = null;
                            } else {
                                str4 = null;
                            }
                            ContentData contentData10 = priceItem.content;
                            CssStyle cssStyle5 = (contentData10 != null || (cssStyle = contentData10.style) == null) ? new CssStyle() : cssStyle;
                            contentData2 = priceItem.content;
                            if (contentData2 != null) {
                                TitleData titleData7 = priceItem.title;
                                if (titleData7 != null) {
                                }
                                if (str5 == null) {
                                    str5 = priceItem.schema;
                                }
                            } else {
                                TitleData titleData8 = priceItem.title;
                                if (titleData8 != null) {
                                }
                                if (str5 == null) {
                                    str5 = priceItem.schema;
                                }
                            }
                            String str25 = str5;
                            contentData3 = priceItem.content;
                            if (contentData3 != null) {
                                TitleData titleData9 = priceItem.title;
                                if (titleData9 != null) {
                                }
                                if (str6 == null) {
                                    str6 = priceItem.data;
                                }
                            } else {
                                TitleData titleData10 = priceItem.title;
                                if (titleData10 != null) {
                                }
                                if (str6 == null) {
                                    str6 = priceItem.data;
                                }
                            }
                            String str26 = str6;
                            Long l2 = priceItem.coinNumber;
                            contentData4 = priceItem.content;
                            if (contentData4 != null) {
                                str7 = null;
                            } else {
                                str7 = null;
                            }
                            contentData5 = priceItem.content;
                            if (contentData5 != null) {
                                str8 = null;
                            } else {
                                str8 = null;
                            }
                            priceRowUiModel = new PriceRowUiModel(str20, str21, z2, cssStyle3, str3, str4, cssStyle5, l2, str25, str26, str7, str8);
                        }
                        arrayList.add(priceRowUiModel);
                        i = 2;
                    }
                    emptyList2 = arrayList;
                } else {
                    emptyList = EmptyList.INSTANCE;
                }
                orderTotalUiModel = new OrderTotalUiModel(str14, str16, str18, z, emptyList2, orderTotalData.utParams);
            }
            emptyList2 = emptyList;
            orderTotalUiModel = new OrderTotalUiModel(str14, str16, str18, z, emptyList2, orderTotalData.utParams);
        }
        this.i = orderTotalUiModel;
        this.j = new e0<>(new ButtonState(orderTotalUiModel.getPlaceOrderText(), orderTotalUiModel.getPayAvailable(), orderTotalUiModel.getPayButtonColor(), false, 8, null));
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1062239188")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1062239188", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (aVar instanceof e80.a.h) {
            this.j.j(e1());
            return false;
        }
        if (aVar instanceof e80.a.d) {
            this.g = true;
            return false;
        }
        if (!(aVar instanceof e80.a.e)) {
            return false;
        }
        d1();
        return true;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final Map<String, Object> N0() {
        String strP;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1164584153")) {
            return (Map) iSurgeon.surgeon$dispatch("-1164584153", new Object[]{this});
        }
        d80.h hVarU0 = U0();
        return (hVarU0 == null || (strP = hVarU0.p()) == null) ? i0.e() : com.alibaba.global.payment.cards.d.a("paymentOption", strP);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1380308573")) {
            iSurgeon.surgeon$dispatch("1380308573", new Object[]{this, gVar});
            return;
        }
        this.f = new com.aliexpress.android.placeorder.usecase.floors.d(gVar);
        this.j.m(e1());
        d80.h hVarA = gVar.a();
        if (!hVarA.z() || hVarA.E()) {
            return;
        }
        O0(new e80.c.j(this.h));
    }

    @NotNull
    public final e0<ButtonState> a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1952558009") ? (e0) iSurgeon.surgeon$dispatch("1952558009", new Object[]{this}) : this.j;
    }

    @NotNull
    public final e0<DialogData> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1844975883") ? (e0) iSurgeon.surgeon$dispatch("1844975883", new Object[]{this}) : this.d;
    }

    @NotNull
    public final OrderTotalUiModel c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-526070854") ? (OrderTotalUiModel) iSurgeon.surgeon$dispatch("-526070854", new Object[]{this}) : this.i;
    }

    public final void d1() {
        ke.f fVarE;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1561346875")) {
            iSurgeon.surgeon$dispatch("-1561346875", new Object[]{this});
            return;
        }
        if (this.g) {
            return;
        }
        IGalaxyComponent data = getData();
        PoDMComponent poDMComponent = data instanceof PoDMComponent ? (PoDMComponent) data : null;
        if (poDMComponent == null || !poDMComponent.isPreRender()) {
            com.aliexpress.android.placeorder.usecase.floors.d dVar = this.f;
            if (dVar != null) {
                dVar.a(getData());
                return;
            }
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "998503536")) {
            iSurgeon2.surgeon$dispatch("998503536", new Object[]{this});
        } else {
            com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
            if (gVarT0 != null && (fVarE = gVarT0.e()) != null) {
                IGalaxyComponent data2 = getData();
                PoDMComponent poDMComponent2 = data2 instanceof PoDMComponent ? (PoDMComponent) data2 : null;
                if (poDMComponent2 != null) {
                    poDMComponent2.isPreRender();
                    str = "preRender";
                } else {
                    str = "unknown";
                }
                try {
                    ke.i.t(fVarE.getPage(), "preRenderCheckout", i0.g(new Pair[]{new Pair("pageState", str)}));
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
        }
        e0<ButtonState> e0Var = this.j;
        ButtonState buttonState = (ButtonState) e0Var.d();
        e0Var.m(buttonState != null ? ButtonState.copy$default(buttonState, null, false, null, true, 5, null) : null);
    }

    public final ButtonState e1() {
        String placeOrderText;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "115779694")) {
            return (ButtonState) iSurgeon.surgeon$dispatch("115779694", new Object[]{this});
        }
        com.aliexpress.android.placeorder.usecase.floors.d dVar = this.f;
        OrderTotalUiModel orderTotalUiModel = this.i;
        if (dVar == null || (placeOrderText = dVar.b(orderTotalUiModel.getPayText(), orderTotalUiModel.getPlaceOrderText())) == null) {
            placeOrderText = orderTotalUiModel.getPlaceOrderText();
        }
        return new ButtonState(placeOrderText, orderTotalUiModel.getPayAvailable(), orderTotalUiModel.getPayButtonColor(), false, 8, null);
    }
}
