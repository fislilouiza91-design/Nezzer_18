package com.aliexpress.android.aeaicart.viewmodel.ahe;

import android.content.Context;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.r0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.viewmodel.floor.EmptyCartAHEFloorViewModel;
import com.aliexpress.android.aeaicart.viewmodel.floor.FilterAHEFloorViewModel;
import com.aliexpress.android.aeaicart.viewmodel.floor.GroupTitleAHEFloorViewModel;
import com.aliexpress.android.aeaicart.viewmodel.floor.InvalidHeaderAHEFloorViewModel;
import com.aliexpress.android.aeaicart.viewmodel.floor.InvalidProductAHEFloorViewModel;
import com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel;
import com.aliexpress.android.aeaicart.viewmodel.floor.StoreHeaderAHEFloorViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.o;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;
import xu.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\b\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/aeaicart/viewmodel/ahe/AHECartGlobalEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHECartGlobalEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_CART_GLOBAL_EVENT = 5448722383605815820L;

    @NotNull
    private static final String EVENT_ADDON = "addon";

    @NotNull
    private static final String EVENT_FIND_SIMILAR = "findSimilar";

    @NotNull
    private static final String EVENT_NAVIGATE = "navigate";

    @NotNull
    private static final String EVENT_SELECT_GROUP = "selectGroup";

    @NotNull
    private static final String EVENT_SELECT_STORE = "selectStore";

    @NotNull
    private static final String EVENT_TITLE_COMMENTARY = "titleCommentary";

    @NotNull
    private static final String EVENT_REMOVE_ITEM = "removeItem";

    @NotNull
    private static final Set<String> PRODUCT_AHE_ACTION_SET = o.A(new String[]{"selectItem", "changeNum", EVENT_REMOVE_ITEM, "changeSku", "updateFreight", "longClick", "priceExplanation", "explainContent", "collectCoupon", "betterPriceRecommend", "clickProduct", "addQuantity", "reduceQuantity", "clickItemBbc", "clickItemStore", "clickSameItemsDetail"});

    /* JADX WARN: Code duplicated, block: B:67:0x00d5 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x0029, B:15:0x0030, B:19:0x0037, B:21:0x003d, B:24:0x0043, B:26:0x0049, B:28:0x004d, B:140:0x01e7, B:32:0x0055, B:34:0x005d, B:36:0x0066, B:39:0x0070, B:40:0x0077, B:41:0x007c, B:44:0x0082, B:46:0x008a, B:48:0x0092, B:49:0x009b, B:53:0x00a7, B:59:0x00b9, B:67:0x00d5, B:69:0x00dd, B:62:0x00c4, B:65:0x00cc, B:70:0x00e6, B:73:0x00ec, B:80:0x00fe, B:89:0x011b, B:91:0x0123, B:83:0x0108, B:86:0x0113, B:92:0x012c, B:95:0x0136, B:98:0x013e, B:103:0x0149, B:105:0x014f, B:107:0x015c, B:109:0x0165, B:110:0x0169, B:112:0x0171, B:114:0x0177, B:116:0x017f, B:117:0x0187, B:119:0x0190, B:121:0x0198, B:122:0x01a0, B:124:0x01a4, B:127:0x01ac, B:128:0x01b0, B:130:0x01b8, B:132:0x01c0, B:133:0x01cb, B:135:0x01cf, B:137:0x01d8, B:139:0x01e0), top: B:144:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00dd A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x0029, B:15:0x0030, B:19:0x0037, B:21:0x003d, B:24:0x0043, B:26:0x0049, B:28:0x004d, B:140:0x01e7, B:32:0x0055, B:34:0x005d, B:36:0x0066, B:39:0x0070, B:40:0x0077, B:41:0x007c, B:44:0x0082, B:46:0x008a, B:48:0x0092, B:49:0x009b, B:53:0x00a7, B:59:0x00b9, B:67:0x00d5, B:69:0x00dd, B:62:0x00c4, B:65:0x00cc, B:70:0x00e6, B:73:0x00ec, B:80:0x00fe, B:89:0x011b, B:91:0x0123, B:83:0x0108, B:86:0x0113, B:92:0x012c, B:95:0x0136, B:98:0x013e, B:103:0x0149, B:105:0x014f, B:107:0x015c, B:109:0x0165, B:110:0x0169, B:112:0x0171, B:114:0x0177, B:116:0x017f, B:117:0x0187, B:119:0x0190, B:121:0x0198, B:122:0x01a0, B:124:0x01a4, B:127:0x01ac, B:128:0x01b0, B:130:0x01b8, B:132:0x01c0, B:133:0x01cb, B:135:0x01cf, B:137:0x01d8, B:139:0x01e0), top: B:144:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x011b A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x0029, B:15:0x0030, B:19:0x0037, B:21:0x003d, B:24:0x0043, B:26:0x0049, B:28:0x004d, B:140:0x01e7, B:32:0x0055, B:34:0x005d, B:36:0x0066, B:39:0x0070, B:40:0x0077, B:41:0x007c, B:44:0x0082, B:46:0x008a, B:48:0x0092, B:49:0x009b, B:53:0x00a7, B:59:0x00b9, B:67:0x00d5, B:69:0x00dd, B:62:0x00c4, B:65:0x00cc, B:70:0x00e6, B:73:0x00ec, B:80:0x00fe, B:89:0x011b, B:91:0x0123, B:83:0x0108, B:86:0x0113, B:92:0x012c, B:95:0x0136, B:98:0x013e, B:103:0x0149, B:105:0x014f, B:107:0x015c, B:109:0x0165, B:110:0x0169, B:112:0x0171, B:114:0x0177, B:116:0x017f, B:117:0x0187, B:119:0x0190, B:121:0x0198, B:122:0x01a0, B:124:0x01a4, B:127:0x01ac, B:128:0x01b0, B:130:0x01b8, B:132:0x01c0, B:133:0x01cb, B:135:0x01cf, B:137:0x01d8, B:139:0x01e0), top: B:144:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0123 A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x0029, B:15:0x0030, B:19:0x0037, B:21:0x003d, B:24:0x0043, B:26:0x0049, B:28:0x004d, B:140:0x01e7, B:32:0x0055, B:34:0x005d, B:36:0x0066, B:39:0x0070, B:40:0x0077, B:41:0x007c, B:44:0x0082, B:46:0x008a, B:48:0x0092, B:49:0x009b, B:53:0x00a7, B:59:0x00b9, B:67:0x00d5, B:69:0x00dd, B:62:0x00c4, B:65:0x00cc, B:70:0x00e6, B:73:0x00ec, B:80:0x00fe, B:89:0x011b, B:91:0x0123, B:83:0x0108, B:86:0x0113, B:92:0x012c, B:95:0x0136, B:98:0x013e, B:103:0x0149, B:105:0x014f, B:107:0x015c, B:109:0x0165, B:110:0x0169, B:112:0x0171, B:114:0x0177, B:116:0x017f, B:117:0x0187, B:119:0x0190, B:121:0x0198, B:122:0x01a0, B:124:0x01a4, B:127:0x01ac, B:128:0x01b0, B:130:0x01b8, B:132:0x01c0, B:133:0x01cb, B:135:0x01cf, B:137:0x01d8, B:139:0x01e0), top: B:144:0x0029 }] */
    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        q<String, JSONObject, Context, l> qVarB1;
        q<String, JSONObject, Context, l> qVarB2;
        q<String, JSONObject, Context, l> qVarB3;
        q<String, JSONObject, Context, l> qVarB4;
        JSONObject jSONObject;
        q<String, JSONObject, Context, l> qVarB5;
        q<String, JSONObject, Context, l> qVarB6;
        q<String, JSONObject, Context, l> qVarI1;
        kv1.l<String, l> lVarB1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1883716883")) {
            iSurgeon.surgeon$dispatch("-1883716883", new Object[]{this, event, args, runtimeContext});
            return;
        }
        if (args == null || args.length == 0 || args.length != 2) {
            return;
        }
        try {
            Object obj = args[0];
            String string = null;
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = args[1];
            JSONObject jSONObject2 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
            r0 r0VarA0 = runtimeContext != null ? runtimeContext.a0() : null;
            a aVar = r0VarA0 instanceof a ? (a) r0VarA0 : null;
            if (aVar != null) {
                com.aliexpress.android.aeaicart.viewmodel.a aVarA = aVar.a();
                if (aVarA instanceof FilterAHEFloorViewModel) {
                    if (i.a(str, "filterTab") && (lVarB1 = ((FilterAHEFloorViewModel) aVarA).b1()) != null) {
                        lVarB1.invoke(jSONObject2 != null ? jSONObject2.getString("filterItem") : null);
                    }
                } else if (aVarA instanceof ProductAHEFloorViewModel) {
                    if (str != null && PRODUCT_AHE_ACTION_SET.contains(str) && (qVarI1 = ((ProductAHEFloorViewModel) aVarA).i1()) != null) {
                        qVarI1.invoke(str, jSONObject2, runtimeContext.q());
                    }
                } else if (aVarA instanceof StoreHeaderAHEFloorViewModel) {
                    if (str != null) {
                        int iHashCode = str.hashCode();
                        if (iHashCode != -39386344) {
                            if (iHashCode != 92660288) {
                                if (iHashCode == 204378437 && str.equals(EVENT_SELECT_STORE)) {
                                    qVarB6 = ((StoreHeaderAHEFloorViewModel) aVarA).b1();
                                    if (qVarB6 != null) {
                                        qVarB6.invoke(str, jSONObject2, runtimeContext.q());
                                    }
                                }
                            } else if (str.equals(EVENT_ADDON)) {
                                qVarB6 = ((StoreHeaderAHEFloorViewModel) aVarA).b1();
                                if (qVarB6 != null) {
                                    qVarB6.invoke(str, jSONObject2, runtimeContext.q());
                                }
                            }
                        } else if (str.equals("jumpToStore")) {
                            qVarB6 = ((StoreHeaderAHEFloorViewModel) aVarA).b1();
                            if (qVarB6 != null) {
                                qVarB6.invoke(str, jSONObject2, runtimeContext.q());
                            }
                        }
                    }
                } else if (aVarA instanceof GroupTitleAHEFloorViewModel) {
                    if (str != null) {
                        int iHashCode2 = str.hashCode();
                        if (iHashCode2 != 92660288) {
                            if (iHashCode2 != 193236707) {
                                if (iHashCode2 == 408480801 && str.equals(EVENT_TITLE_COMMENTARY)) {
                                    qVarB5 = ((GroupTitleAHEFloorViewModel) aVarA).b1();
                                    if (qVarB5 != null) {
                                        qVarB5.invoke(str, jSONObject2, runtimeContext.q());
                                    }
                                }
                            } else if (str.equals(EVENT_SELECT_GROUP)) {
                                qVarB5 = ((GroupTitleAHEFloorViewModel) aVarA).b1();
                                if (qVarB5 != null) {
                                    qVarB5.invoke(str, jSONObject2, runtimeContext.q());
                                }
                            }
                        } else if (str.equals(EVENT_ADDON)) {
                            qVarB5 = ((GroupTitleAHEFloorViewModel) aVarA).b1();
                            if (qVarB5 != null) {
                                qVarB5.invoke(str, jSONObject2, runtimeContext.q());
                            }
                        }
                    }
                } else if (aVarA instanceof InvalidProductAHEFloorViewModel) {
                    if (i.a(str, EVENT_REMOVE_ITEM)) {
                        String string2 = jSONObject2 != null ? jSONObject2.getString("type") : null;
                        String string3 = jSONObject2 != null ? jSONObject2.getString("cartId") : null;
                        JSONObject fields = ((InvalidProductAHEFloorViewModel) aVarA).getData().getFields();
                        if (fields != null && (jSONObject = fields.getJSONObject("itemView")) != null) {
                            string = jSONObject.getString("cartId");
                        }
                        if (i.a(string2, "2") && i.a(string3, string) && (qVarB4 = ((InvalidProductAHEFloorViewModel) aVarA).b1()) != null) {
                            qVarB4.invoke(str, jSONObject2, runtimeContext.q());
                        }
                    } else if (i.a(str, EVENT_FIND_SIMILAR) && (qVarB3 = ((InvalidProductAHEFloorViewModel) aVarA).b1()) != null) {
                        qVarB3.invoke(str, jSONObject2, runtimeContext.q());
                    }
                } else if (aVarA instanceof InvalidHeaderAHEFloorViewModel) {
                    if (i.a(str, EVENT_REMOVE_ITEM)) {
                        if (i.a(jSONObject2 != null ? jSONObject2.getString("type") : null, "3") && (qVarB2 = ((InvalidHeaderAHEFloorViewModel) aVarA).b1()) != null) {
                            qVarB2.invoke("removeAll", jSONObject2, runtimeContext.q());
                        }
                    }
                } else if ((aVarA instanceof EmptyCartAHEFloorViewModel) && i.a(str, EVENT_NAVIGATE) && (qVarB1 = ((EmptyCartAHEFloorViewModel) aVarA).b1()) != null) {
                    qVarB1.invoke(str, jSONObject2, runtimeContext.q());
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
