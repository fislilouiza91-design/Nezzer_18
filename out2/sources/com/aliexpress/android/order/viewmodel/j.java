package com.aliexpress.android.order.viewmodel;

import android.app.Activity;
import android.content.SharedPreferences;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.order.types.ConfirmReceiptGoodsInfo;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import com.aliexpress.android.order.types.OrderConnectSellerModel;
import com.aliexpress.android.order.types.OrderTimeTipModel;
import com.aliexpress.android.order.ui.OrderListActivity;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class j extends u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a n = new a();

    @Nullable
    public com.aliexpress.android.order.ui.c0 a;

    @NotNull
    public List<OrderBottomActionButtonModel> b;
    public long c;

    @Nullable
    public String d;

    @Nullable
    public OrderTimeTipModel e;

    @NotNull
    public final androidx.lifecycle.e0<List<OrderBottomActionButtonModel>> f;

    @NotNull
    public final androidx.lifecycle.e0<List<OrderBottomActionButtonModel>> g;

    @NotNull
    public final androidx.lifecycle.e0<b> h;
    public boolean i;
    public boolean j;

    @Nullable
    public Lambda k;

    @Nullable
    public Lambda l;

    @Nullable
    public String m;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final ConfirmReceiptGoodsInfo a(@Nullable JSONObject jSONObject, @Nullable String str) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "402747769")) {
                return (ConfirmReceiptGoodsInfo) iSurgeon.surgeon$dispatch("402747769", new Object[]{this, jSONObject, str});
            }
            if (jSONObject == null) {
                return null;
            }
            try {
                obj = Result.constructor-impl((ConfirmReceiptGoodsInfo) JSON.parseObject(jSONObject.toJSONString(), ConfirmReceiptGoodsInfo.class));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                HashMap mapC = com.alibaba.sky.auth.user.pojo.a.c("OrderBottomActionVM", i.a.a(th2, new StringBuilder("parseConfirmReceiptGoodsInfo failed: ")), new Object[0]);
                mapC.put("print", th2.toString());
                mapC.put("tag", "OrderBottomAction_parseConfirmReceiptGoodsInfo");
                ke.i.u("OrderJSONParseError", mapC);
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            ConfirmReceiptGoodsInfo confirmReceiptGoodsInfo = (ConfirmReceiptGoodsInfo) obj;
            if (confirmReceiptGoodsInfo == null) {
                return null;
            }
            String orderId = confirmReceiptGoodsInfo.getOrderId();
            if ((orderId == null || orderId.length() == 0) && str != null && str.length() != 0) {
                confirmReceiptGoodsInfo.setOrderId(str);
            }
            return confirmReceiptGoodsInfo;
        }

        @JvmStatic
        @NotNull
        public final String b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "510921241")) {
                return (String) iSurgeon.surgeon$dispatch("510921241", new Object[]{this, str});
            }
            int iB = kotlin.text.w.B(str, '?', 0, 6);
            if (iB < 0) {
                return str;
            }
            int iB2 = kotlin.text.w.B(str, '#', iB, 4);
            if (iB2 < 0) {
                String strSubstring = str.substring(0, iB);
                kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return strSubstring;
            }
            String strSubstring2 = str.substring(0, iB);
            kotlin.jvm.internal.i.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            String strSubstring3 = str.substring(iB2);
            kotlin.jvm.internal.i.e(strSubstring3, "this as java.lang.String).substring(startIndex)");
            return strSubstring2.concat(strSubstring3);
        }
    }

    public static abstract class b {

        public static final class a extends b {

            @NotNull
            public static final a a = new a();
        }

        /* JADX INFO: renamed from: com.aliexpress.android.order.viewmodel.j$b$b, reason: collision with other inner class name */
        public static final class C0075b extends b {

            @NotNull
            public static final C0075b a = new C0075b();
        }

        public static final class c extends b {

            @NotNull
            public static final c a = new c();
        }

        public static final class d extends b {

            @NotNull
            public static final d a = new d();
        }

        public static final class e extends b {

            @NotNull
            public static final e a = new e();
        }
    }

    public j(@NotNull IGalaxyComponent iGalaxyComponent) {
        super(iGalaxyComponent);
        EmptyList emptyList = EmptyList.INSTANCE;
        this.b = emptyList;
        this.f = new androidx.lifecycle.e0<>(emptyList);
        this.g = new androidx.lifecycle.e0<>(emptyList);
        this.h = new androidx.lifecycle.e0<>(b.c.a);
    }

    public final void N0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "926015174")) {
            iSurgeon.surgeon$dispatch("926015174", new Object[]{this, str});
        } else {
            O0(new q.b(null, str, "refresh", getData()));
        }
    }

    public final void O0(@NotNull q qVar) {
        r rVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1789657808")) {
            iSurgeon.surgeon$dispatch("1789657808", new Object[]{this, qVar});
            return;
        }
        kotlin.jvm.internal.i.f(qVar, "event");
        g gVarS0 = S0();
        if (gVarS0 == null || (rVarB = gVarS0.b()) == null) {
            return;
        }
        rVarB.e(qVar);
    }

    public int P0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "178721847")) {
            return ((Integer) iSurgeon.surgeon$dispatch("178721847", new Object[]{this, str})).intValue();
        }
        return str.equals("primary") ? -2948324 : -13421773;
    }

    @Nullable
    public final g S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1675837385") ? (g) iSurgeon.surgeon$dispatch("1675837385", new Object[]{this}) : this.a;
    }

    @NotNull
    public final androidx.lifecycle.e0<b> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1712013598") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("1712013598", new Object[]{this}) : this.h;
    }

    public final long U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "505233124") ? ((Long) iSurgeon.surgeon$dispatch("505233124", new Object[]{this})).longValue() : this.c;
    }

    @NotNull
    public final androidx.lifecycle.e0<List<OrderBottomActionButtonModel>> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1103625226") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("1103625226", new Object[]{this}) : this.g;
    }

    @Nullable
    public final String W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1111285120") ? (String) iSurgeon.surgeon$dispatch("-1111285120", new Object[]{this}) : this.d;
    }

    @Nullable
    public final OrderTimeTipModel X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-686641083") ? (OrderTimeTipModel) iSurgeon.surgeon$dispatch("-686641083", new Object[]{this}) : this.e;
    }

    @NotNull
    public final androidx.lifecycle.e0<List<OrderBottomActionButtonModel>> Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-142442524") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-142442524", new Object[]{this}) : this.f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void Z0(@NotNull OrderBottomActionButtonModel orderBottomActionButtonModel) {
        String strC;
        j0 j0VarA;
        g gVarS0;
        r rVarB;
        boolean zBooleanValue;
        Activity activity;
        String string;
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1694162132")) {
            iSurgeon.surgeon$dispatch("-1694162132", new Object[]{this, orderBottomActionButtonModel});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "730249897")) {
            iSurgeon2.surgeon$dispatch("730249897", new Object[]{this, orderBottomActionButtonModel});
        } else {
            OrderBottomActionButtonModel.UtParams utParams = orderBottomActionButtonModel.getUtParams();
            if (utParams != null) {
                g gVarS1 = S0();
                if (gVarS1 == null || (j0VarA = gVarS1.a()) == null || (strC = j0VarA.c()) == null) {
                    strC = OrderListActivity.PAGE_NAME;
                }
                Map<String, String> args = utParams.getArgs();
                if (args.isEmpty()) {
                    args = kotlin.collections.i0.e();
                }
                Lambda lambda = this.k;
                if (lambda != null) {
                    lambda.invoke(strC, utParams.getClickName(), args);
                }
            }
        }
        boolean zA = kotlin.jvm.internal.i.a(orderBottomActionButtonModel.getType(), "CANCEL_STAY");
        String str = InitSecurityBridge.BLANK_STRING;
        if (zA) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-2141943074")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-2141943074", new Object[]{this, orderBottomActionButtonModel})).booleanValue();
            } else {
                JSONObject extMap = orderBottomActionButtonModel.getExtMap();
                long jLongValue = (extMap == null || (string = extMap.getString("fatigueTime")) == null || (lI = kotlin.text.s.i(string)) == null) ? Long.MAX_VALUE : lI.longValue();
                g gVarS2 = S0();
                if (gVarS2 == null || (activity = gVarS2.getActivity()) == null) {
                    zBooleanValue = true;
                } else {
                    SharedPreferences sharedPreferences = activity.getSharedPreferences("order_prefs", 0);
                    long j = sharedPreferences.getLong("cancel_order_stay_fatigue", 0L);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - j < jLongValue) {
                        zBooleanValue = false;
                    } else {
                        sharedPreferences.edit().putLong("cancel_order_stay_fatigue", jCurrentTimeMillis).apply();
                        zBooleanValue = true;
                    }
                }
            }
            if (!zBooleanValue) {
                JSONObject extMap2 = orderBottomActionButtonModel.getExtMap();
                String string2 = extMap2 != null ? extMap2.getString("fatigueTimeUrl") : null;
                if (string2 != null) {
                    str = string2;
                }
                if (str.length() > 0) {
                    O0(new q.d(str, null, null, 6));
                    return;
                }
                return;
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-726234386")) {
            iSurgeon4.surgeon$dispatch("-726234386", new Object[]{this, orderBottomActionButtonModel});
            return;
        }
        String actionType = orderBottomActionButtonModel.getActionType();
        if (actionType != null) {
            int iHashCode = actionType.hashCode();
            a aVar = n;
            switch (iHashCode) {
                case -1929539197:
                    if (actionType.equals("ADD_FEEDBACK")) {
                        this.m = orderBottomActionButtonModel.getOrderId();
                        O0(new q.d("https://trade.aliexpress.com/leave_additional_feedback.htm", orderBottomActionButtonModel.getExtMap(), null, 4));
                        break;
                    }
                    break;
                case -140859612:
                    if (actionType.equals("ASYNC_OPERATION")) {
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (!InstrumentAPI.support(iSurgeon5, "-562620633")) {
                            String orderId = orderBottomActionButtonModel.getOrderId();
                            if (orderId != null) {
                                str = orderId;
                            }
                            O0(new q.a(str, "MERGE_PAY"));
                        } else {
                            iSurgeon5.surgeon$dispatch("-562620633", new Object[]{this, orderBottomActionButtonModel});
                        }
                        break;
                    }
                    break;
                case -38467651:
                    if (actionType.equals("ASYNC_CONFIRM")) {
                        OrderBottomActionButtonModel.DialogData dialogData = orderBottomActionButtonModel.getDialogData();
                        Object actionData = orderBottomActionButtonModel.getActionData();
                        String orderId2 = orderBottomActionButtonModel.getOrderId();
                        String str2 = orderId2 == null ? InitSecurityBridge.BLANK_STRING : orderId2;
                        String type = orderBottomActionButtonModel.getType();
                        O0(new q.f(dialogData, actionData, str2, type == null ? InitSecurityBridge.BLANK_STRING : type, getData()));
                        break;
                    }
                    break;
                case 62589532:
                    if (actionType.equals("ASYNC")) {
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (!InstrumentAPI.support(iSurgeon6, "966588296")) {
                            Object actionData2 = orderBottomActionButtonModel.getActionData();
                            String orderId3 = orderBottomActionButtonModel.getOrderId();
                            if (orderId3 == null) {
                                orderId3 = InitSecurityBridge.BLANK_STRING;
                            }
                            String type2 = orderBottomActionButtonModel.getType();
                            if (type2 != null) {
                                str = type2;
                            }
                            O0(new q.b(actionData2, orderId3, str, getData()));
                        } else {
                            iSurgeon6.surgeon$dispatch("966588296", new Object[]{this, orderBottomActionButtonModel});
                        }
                        break;
                    }
                    break;
                case 279273946:
                    if (actionType.equals("OPEN_URL")) {
                        this.m = orderBottomActionButtonModel.getOrderId();
                        String href = orderBottomActionButtonModel.getHref();
                        if (href == null) {
                            href = InitSecurityBridge.BLANK_STRING;
                        }
                        O0(new q.d(href, null, null, 6));
                        ISurgeon iSurgeon7 = $surgeonFlag;
                        if (!InstrumentAPI.support(iSurgeon7, "1187664632")) {
                            String href2 = orderBottomActionButtonModel.getHref();
                            if (href2 != null) {
                                String str3 = href2.length() > 0 ? href2 : null;
                                if (str3 != null && (gVarS0 = S0()) != null && (rVarB = gVarS0.b()) != null) {
                                    Pair pair = new Pair(DialogData.ActionBtn.ACTION_URL, str3);
                                    String type3 = orderBottomActionButtonModel.getType();
                                    if (type3 != null) {
                                        str = type3;
                                    }
                                    rVarB.k("OpenURL", kotlin.collections.i0.i(new Pair[]{pair, new Pair("bizType", str), new Pair("urlExcludeQuery", aVar.b(str3))}));
                                }
                            }
                        } else {
                            iSurgeon7.surgeon$dispatch("1187664632", new Object[]{this, orderBottomActionButtonModel});
                        }
                    }
                    break;
                case 317586647:
                    if (actionType.equals("CONFIRM_GOODS")) {
                        ConfirmReceiptGoodsInfo confirmReceiptGoodsInfoA = aVar.a(orderBottomActionButtonModel.getExtMap(), orderBottomActionButtonModel.getOrderId());
                        String orderId4 = orderBottomActionButtonModel.getOrderId();
                        O0(new q.e(confirmReceiptGoodsInfoA, orderId4 == null ? InitSecurityBridge.BLANK_STRING : orderId4, c1(), orderBottomActionButtonModel.getActionData(), getData()));
                        break;
                    }
                    break;
                case 551326212:
                    if (actionType.equals("EXTEND_SEND_GOODS")) {
                        z70.d dVar = z70.d.a;
                        long jC = z70.d.c(dVar, orderBottomActionButtonModel.getExtMap(), "endTime");
                        long jC2 = z70.d.c(dVar, orderBottomActionButtonModel.getExtMap(), "maxExtendDays");
                        String orderId5 = orderBottomActionButtonModel.getOrderId();
                        String str4 = orderId5 == null ? InitSecurityBridge.BLANK_STRING : orderId5;
                        String type4 = orderBottomActionButtonModel.getType();
                        O0(new q.g(jC, jC2, str4, type4 == null ? InitSecurityBridge.BLANK_STRING : type4, getData()));
                        break;
                    }
                    break;
                case 591125381:
                    if (actionType.equals("FEEDBACK")) {
                        this.m = orderBottomActionButtonModel.getOrderId();
                        O0(new q.d("https://trade.aliexpress.com/leave_feedback.htm", orderBottomActionButtonModel.getExtMap(), null, 4));
                        break;
                    }
                    break;
                case 1446470928:
                    if (actionType.equals("EXIT_PAGE")) {
                        O0(q.c.a);
                        break;
                    }
                    break;
            }
        }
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
    public final void a1(@NotNull String str) {
        String str2;
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1024014195")) {
            iSurgeon.surgeon$dispatch("-1024014195", new Object[]{this, str});
            return;
        }
        int iHashCode = str.hashCode();
        Object obj = null;
        if (iHashCode == 835066612) {
            if (str.equals("EditDisputeSuccessNotification") && (str2 = this.m) != null) {
                String str4 = str2.length() > 0 ? str2 : null;
                if (str4 != null) {
                    N0(str4);
                    return;
                }
                return;
            }
            return;
        }
        if (iHashCode == 1073039932) {
            if (str.equals("NewOrderDetailRefresh") && (str3 = this.m) != null) {
                String str5 = str3.length() > 0 ? str3 : null;
                if (str5 != null) {
                    N0(str5);
                    return;
                }
                return;
            }
            return;
        }
        if (iHashCode == 1810590924 && str.equals("AEAddressClearanceInfoSaveSuccess")) {
            for (Object obj2 : this.b) {
                if (kotlin.jvm.internal.i.a(((OrderBottomActionButtonModel) obj2).getType(), "COMPLETE_CLEARANCE_INFO")) {
                    obj = obj2;
                    break;
                }
            }
            OrderBottomActionButtonModel orderBottomActionButtonModel = (OrderBottomActionButtonModel) obj;
            if (orderBottomActionButtonModel != null) {
                String orderId = orderBottomActionButtonModel.getOrderId();
                if (orderId == null) {
                    orderId = InitSecurityBridge.BLANK_STRING;
                }
                N0(orderId);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    public final void b1(@NotNull OrderTimeTipModel orderTimeTipModel) {
        LinkedHashMap linkedHashMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "224120191")) {
            iSurgeon.surgeon$dispatch("224120191", new Object[]{this, orderTimeTipModel});
            return;
        }
        String schema = orderTimeTipModel.getSchema();
        if (schema != null) {
            if (schema.length() <= 0) {
                schema = null;
            }
            if (schema == null) {
                return;
            }
            OrderTimeTipModel.PopupData popupData = orderTimeTipModel.getPopupData();
            if (popupData != null) {
                linkedHashMap = new LinkedHashMap();
                String title = popupData.getTitle();
                if (title != null) {
                    if (title.length() <= 0) {
                        title = null;
                    }
                    if (title != null) {
                        linkedHashMap.put("titleText", title);
                    }
                }
                String content = popupData.getContent();
                if (content != null) {
                    if (content.length() <= 0) {
                        content = null;
                    }
                    if (content != null) {
                        linkedHashMap.put("HTMLText", content);
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    linkedHashMap = null;
                }
            } else {
                linkedHashMap = null;
            }
            O0(new q.d(schema, linkedHashMap, null, 4));
        }
    }

    public boolean c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-537037776")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-537037776", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380338391")) {
            iSurgeon.surgeon$dispatch("380338391", new Object[]{this});
            return;
        }
        if (this.j) {
            return;
        }
        this.j = true;
        List list = (List) this.g.d();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                j1((OrderBottomActionButtonModel) it.next());
            }
        }
    }

    public final void e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1430116893")) {
            iSurgeon.surgeon$dispatch("-1430116893", new Object[]{this});
            return;
        }
        if (this.i) {
            return;
        }
        this.i = true;
        List list = (List) this.f.d();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                j1((OrderBottomActionButtonModel) it.next());
            }
        }
    }

    public final void f1(@Nullable JSONObject jSONObject) {
        Object obj;
        EmptyList emptyList;
        Object obj2;
        OrderTimeTipModel orderTimeTipModel;
        Object obj3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "408466968")) {
            iSurgeon.surgeon$dispatch("408466968", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject == null) {
            m1();
            return;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("buttons");
        if (jSONArray != null) {
            try {
                EmptyList array = JSON.parseArray(jSONArray.toJSONString(), OrderBottomActionButtonModel.class);
                if (array == null) {
                    array = EmptyList.INSTANCE;
                }
                obj = Result.constructor-impl(array);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                HashMap mapC = com.alibaba.sky.auth.user.pojo.a.c("OrderBottomActionVM", i.a.a(th2, new StringBuilder("parseButtons failed: ")), new Object[0]);
                mapC.put("print", th2.toString());
                mapC.put("tag", "OrderBottomAction_parseButtons");
                ke.i.u("OrderJSONParseError", mapC);
            }
            EmptyList emptyList2 = EmptyList.INSTANCE;
            if (Result.isFailure-impl(obj)) {
                obj = emptyList2;
            }
            emptyList = (List) obj;
        } else {
            emptyList = EmptyList.INSTANCE;
        }
        this.b = emptyList;
        this.c = z70.d.c(z70.d.a, jSONObject, "endTimeMillsTimeStamp");
        this.d = jSONObject.getString("timePrefix");
        JSONObject jSONObject2 = jSONObject.getJSONObject("timeTip");
        if (jSONObject2 != null) {
            try {
                obj2 = Result.constructor-impl((OrderTimeTipModel) jSONObject2.toJavaObject(OrderTimeTipModel.class));
            } catch (Throwable th3) {
                obj2 = Result.constructor-impl(kotlin.g.a(th3));
            }
            Throwable th4 = Result.exceptionOrNull-impl(obj2);
            if (th4 != null) {
                HashMap mapC2 = com.alibaba.sky.auth.user.pojo.a.c("OrderBottomActionVM", i.a.a(th4, new StringBuilder("parseTimeTip failed: ")), new Object[0]);
                mapC2.put("print", th4.toString());
                mapC2.put("tag", "OrderBottomAction_parseTimeTip");
                ke.i.u("OrderJSONParseError", mapC2);
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            orderTimeTipModel = (OrderTimeTipModel) obj2;
        } else {
            orderTimeTipModel = null;
        }
        this.e = orderTimeTipModel;
        JSONObject jSONObject3 = jSONObject.getJSONObject("connectSeller");
        if (jSONObject3 != null) {
            try {
                obj3 = Result.constructor-impl((OrderConnectSellerModel) jSONObject3.toJavaObject(OrderConnectSellerModel.class));
            } catch (Throwable th5) {
                obj3 = Result.constructor-impl(kotlin.g.a(th5));
            }
            Throwable th6 = Result.exceptionOrNull-impl(obj3);
            if (th6 != null) {
                HashMap mapC3 = com.alibaba.sky.auth.user.pojo.a.c("OrderBottomActionVM", i.a.a(th6, new StringBuilder("parseConnectSeller failed: ")), new Object[0]);
                mapC3.put("print", th6.toString());
                mapC3.put("tag", "OrderBottomAction_parseConnectSeller");
                ke.i.u("OrderJSONParseError", mapC3);
            }
        }
        m1();
    }

    public final void g1(@NotNull com.aliexpress.android.order.ui.c0 c0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1711398135")) {
            iSurgeon.surgeon$dispatch("1711398135", new Object[]{this, c0Var});
        } else {
            kotlin.jvm.internal.i.f(c0Var, "ctx");
            this.a = c0Var;
        }
    }

    public final void h1(@Nullable kv1.q<? super String, ? super String, ? super Map<String, String>, kotlin.l> qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502518267")) {
            iSurgeon.surgeon$dispatch("1502518267", new Object[]{this, qVar});
        } else {
            this.k = (Lambda) qVar;
        }
    }

    public final void i1(@Nullable kv1.q<? super String, ? super String, ? super Map<String, String>, kotlin.l> qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123941995")) {
            iSurgeon.surgeon$dispatch("123941995", new Object[]{this, qVar});
        } else {
            this.l = (Lambda) qVar;
        }
    }

    public final void j1(OrderBottomActionButtonModel orderBottomActionButtonModel) {
        String strC;
        j0 j0VarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "721560063")) {
            iSurgeon.surgeon$dispatch("721560063", new Object[]{this, orderBottomActionButtonModel});
            return;
        }
        OrderBottomActionButtonModel.UtParams utParams = orderBottomActionButtonModel.getUtParams();
        if (utParams == null) {
            return;
        }
        g gVarS0 = S0();
        if (gVarS0 == null || (j0VarA = gVarS0.a()) == null || (strC = j0VarA.c()) == null) {
            strC = OrderListActivity.PAGE_NAME;
        }
        Map<String, String> args = utParams.getArgs();
        if (args.isEmpty()) {
            args = kotlin.collections.i0.e();
        }
        StringBuilder sbB = androidx.core.app.q.b(strC, '_');
        sbB.append(utParams.getClickName());
        sbB.append("_Exposure");
        String string = sbB.toString();
        Lambda lambda = this.l;
        if (lambda != null) {
            lambda.invoke(strC, string, args);
        }
    }

    public final void m1() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-501251594")) {
            iSurgeon.surgeon$dispatch("-501251594", new Object[]{this});
            return;
        }
        this.f.j(kotlin.collections.y.f0(this.b, 2));
        this.g.j(kotlin.collections.y.C(this.b, 2));
        androidx.lifecycle.e0<b> e0Var = this.h;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1393985214")) {
            obj = (b) iSurgeon2.surgeon$dispatch("-1393985214", new Object[]{this});
        } else {
            long j = this.c;
            if (j <= 0 && this.d != null && this.e != null) {
                obj = b.e.a;
            } else if (j > 0 && this.d == null && this.e == null) {
                obj = b.a.a;
            } else if (j <= 0 || this.d != null || this.e == null) {
                obj = (j <= 0 || this.d == null || this.e == null) ? b.c.a : b.d.a;
            } else {
                obj = b.C0075b.a;
            }
        }
        e0Var.j(obj);
    }
}
