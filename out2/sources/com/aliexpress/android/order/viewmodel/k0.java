package com.aliexpress.android.order.viewmodel;

import android.app.Activity;
import android.content.SharedPreferences;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.order.types.ConfirmReceiptGoodsInfo;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import com.aliexpress.android.order.ui.OrderListActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Pair;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k0 extends h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String e;

    public static final class a extends s {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.order.viewmodel.s
        public final boolean c(@NotNull IGalaxyComponent iGalaxyComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-811231207")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-811231207", new Object[]{this, iGalaxyComponent})).booleanValue();
            }
            return kotlin.jvm.internal.i.a(iGalaxyComponent.getEngineType(), IGlobalHouyiService.Constant.TYPE_AHE) && kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "app_omd_smart_action");
        }

        @Override // com.aliexpress.android.order.viewmodel.s
        @NotNull
        public final jt.b d(@NotNull IGalaxyComponent iGalaxyComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-210415444") ? (jt.b) iSurgeon.surgeon$dispatch("-210415444", new Object[]{this, iGalaxyComponent}) : new k0(iGalaxyComponent);
        }
    }

    public final void U0(@NotNull q qVar) {
        r rVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1581505918")) {
            iSurgeon.surgeon$dispatch("-1581505918", new Object[]{this, qVar});
            return;
        }
        g gVarN0 = N0();
        if (gVarN0 == null || (rVarB = gVarN0.b()) == null) {
            return;
        }
        rVarB.e(qVar);
    }

    public final void V0(@NotNull String str) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "972576539")) {
            iSurgeon.surgeon$dispatch("972576539", new Object[]{this, str});
            return;
        }
        if ((str.equals("EditDisputeSuccessNotification") || str.equals("NewOrderDetailRefresh")) && (str2 = this.e) != null) {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 != null) {
                U0(new q.b(null, str2, "refresh", getData()));
                this.e = null;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void W0(@NotNull OrderBottomActionButtonModel orderBottomActionButtonModel) {
        j0 j0VarA;
        boolean zBooleanValue;
        Activity activity;
        String string;
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1732773473")) {
            iSurgeon.surgeon$dispatch("-1732773473", new Object[]{this, orderBottomActionButtonModel});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "2144914651");
        String str = InitSecurityBridge.BLANK_STRING;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("2144914651", new Object[]{this, orderBottomActionButtonModel});
        } else {
            OrderBottomActionButtonModel.UtParams utParams = orderBottomActionButtonModel.getUtParams();
            if (utParams != null) {
                try {
                    g gVarN0 = N0();
                    String strC = (gVarN0 == null || (j0VarA = gVarN0.a()) == null) ? null : j0VarA.c();
                    if (strC == null) {
                        strC = InitSecurityBridge.BLANK_STRING;
                    }
                    if (strC.length() == 0) {
                        strC = OrderListActivity.PAGE_NAME;
                    }
                    String clickName = utParams.getClickName();
                    String spm = utParams.getArgs().get("spm-cnt");
                    if (spm == null && (spm = utParams.getSpm()) == null) {
                        spm = InitSecurityBridge.BLANK_STRING;
                    }
                    ke.i.E(strC, clickName, spm, utParams.getArgs());
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
        }
        if (kotlin.jvm.internal.i.a(orderBottomActionButtonModel.getActionType(), "ASYNC_CONFIRM") && orderBottomActionButtonModel.getDialogData() != null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1875308444")) {
                iSurgeon3.surgeon$dispatch("1875308444", new Object[]{this, orderBottomActionButtonModel});
                return;
            }
            if (kotlin.jvm.internal.i.a(orderBottomActionButtonModel.getType(), "CANCEL_STAY")) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "232361580")) {
                    zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("232361580", new Object[]{this, orderBottomActionButtonModel})).booleanValue();
                } else {
                    JSONObject extMap = orderBottomActionButtonModel.getExtMap();
                    long jLongValue = (extMap == null || (string = extMap.getString("fatigueTime")) == null || (lI = kotlin.text.s.i(string)) == null) ? Long.MAX_VALUE : lI.longValue();
                    g gVarN1 = N0();
                    if (gVarN1 == null || (activity = gVarN1.getActivity()) == null) {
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
                        U0(new q.d(str, null, null, 6));
                        return;
                    }
                    return;
                }
            }
            OrderBottomActionButtonModel.DialogData dialogData = orderBottomActionButtonModel.getDialogData();
            Object actionData = orderBottomActionButtonModel.getActionData();
            String orderId = orderBottomActionButtonModel.getOrderId();
            String str2 = orderId == null ? InitSecurityBridge.BLANK_STRING : orderId;
            String type = orderBottomActionButtonModel.getType();
            U0(new q.f(dialogData, actionData, str2, type == null ? InitSecurityBridge.BLANK_STRING : type, getData()));
            return;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "178700028")) {
            iSurgeon5.surgeon$dispatch("178700028", new Object[]{this, orderBottomActionButtonModel});
            return;
        }
        String actionType = orderBottomActionButtonModel.getActionType();
        if (actionType != null) {
            switch (actionType.hashCode()) {
                case -1929539197:
                    if (actionType.equals("ADD_FEEDBACK")) {
                        this.e = orderBottomActionButtonModel.getOrderId();
                        U0(new q.d("https://trade.aliexpress.com/leave_additional_feedback.htm", orderBottomActionButtonModel.getExtMap(), null, 4));
                        return;
                    }
                    return;
                case -5178204:
                    if (actionType.equals("UNDO_CANCEL_ORDER")) {
                        ISurgeon iSurgeon6 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon6, "1395754804")) {
                            iSurgeon6.surgeon$dispatch("1395754804", new Object[]{this, orderBottomActionButtonModel});
                            return;
                        }
                        if (orderBottomActionButtonModel.getDialogData() != null) {
                            OrderBottomActionButtonModel.DialogData dialogData2 = orderBottomActionButtonModel.getDialogData();
                            Object actionData2 = orderBottomActionButtonModel.getActionData();
                            String orderId2 = orderBottomActionButtonModel.getOrderId();
                            String str3 = orderId2 == null ? InitSecurityBridge.BLANK_STRING : orderId2;
                            String type2 = orderBottomActionButtonModel.getType();
                            U0(new q.f(dialogData2, actionData2, str3, type2 == null ? InitSecurityBridge.BLANK_STRING : type2, getData()));
                            return;
                        }
                        Object actionData3 = orderBottomActionButtonModel.getActionData();
                        String orderId3 = orderBottomActionButtonModel.getOrderId();
                        if (orderId3 == null) {
                            orderId3 = InitSecurityBridge.BLANK_STRING;
                        }
                        String type3 = orderBottomActionButtonModel.getType();
                        if (type3 != null) {
                            str = type3;
                        }
                        U0(new q.b(actionData3, orderId3, str, getData()));
                        return;
                    }
                    return;
                case 2377160:
                    if (actionType.equals("MTOP")) {
                        String orderId4 = orderBottomActionButtonModel.getOrderId();
                        if (orderId4 != null) {
                            str = orderId4;
                        }
                        U0(new q.a(str, "MERGE_PAY"));
                        return;
                    }
                    return;
                case 62589532:
                    if (actionType.equals("ASYNC")) {
                        Object actionData4 = orderBottomActionButtonModel.getActionData();
                        String orderId5 = orderBottomActionButtonModel.getOrderId();
                        if (orderId5 == null) {
                            orderId5 = InitSecurityBridge.BLANK_STRING;
                        }
                        String type4 = orderBottomActionButtonModel.getType();
                        if (type4 != null) {
                            str = type4;
                        }
                        U0(new q.b(actionData4, orderId5, str, getData()));
                        return;
                    }
                    return;
                case 133823739:
                    if (actionType.equals("COLLECT_COUPON")) {
                        ISurgeon iSurgeon7 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon7, "-1167130316")) {
                            iSurgeon7.surgeon$dispatch("-1167130316", new Object[]{this, orderBottomActionButtonModel});
                            return;
                        }
                        this.e = orderBottomActionButtonModel.getOrderId();
                        Object actionData5 = orderBottomActionButtonModel.getActionData();
                        String orderId6 = orderBottomActionButtonModel.getOrderId();
                        if (orderId6 != null) {
                            str = orderId6;
                        }
                        U0(new q.b(actionData5, str, "COLLECT_COUPON", getData()));
                        return;
                    }
                    return;
                case 279273946:
                    if (actionType.equals("OPEN_URL")) {
                        if (kotlin.jvm.internal.i.a(orderBottomActionButtonModel.getType(), "MODIFY_ADDRESS")) {
                            this.e = orderBottomActionButtonModel.getOrderId();
                        }
                        String href = orderBottomActionButtonModel.getHref();
                        if (href != null) {
                            str = href;
                        }
                        U0(new q.d(str, null, null, 6));
                        return;
                    }
                    return;
                case 317586647:
                    if (actionType.equals("CONFIRM_GOODS")) {
                        ISurgeon iSurgeon8 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon8, "-358275474")) {
                            iSurgeon8.surgeon$dispatch("-358275474", new Object[]{this, orderBottomActionButtonModel});
                            return;
                        }
                        ConfirmReceiptGoodsInfo confirmReceiptGoodsInfoA = j.n.a(orderBottomActionButtonModel.getExtMap(), orderBottomActionButtonModel.getOrderId());
                        String orderId7 = orderBottomActionButtonModel.getOrderId();
                        if (orderId7 != null) {
                            str = orderId7;
                        }
                        U0(new q.e(confirmReceiptGoodsInfoA, str, true, orderBottomActionButtonModel.getActionData(), getData()));
                        return;
                    }
                    return;
                case 551326212:
                    if (actionType.equals("EXTEND_SEND_GOODS")) {
                        z70.d dVar = z70.d.a;
                        long jC = z70.d.c(dVar, orderBottomActionButtonModel.getExtMap(), "endTime");
                        long jC2 = z70.d.c(dVar, orderBottomActionButtonModel.getExtMap(), "maxExtendDays");
                        String orderId8 = orderBottomActionButtonModel.getOrderId();
                        String str4 = orderId8 == null ? InitSecurityBridge.BLANK_STRING : orderId8;
                        String type5 = orderBottomActionButtonModel.getType();
                        U0(new q.g(jC, jC2, str4, type5 == null ? InitSecurityBridge.BLANK_STRING : type5, getData()));
                        return;
                    }
                    return;
                case 591125381:
                    if (actionType.equals("FEEDBACK")) {
                        this.e = orderBottomActionButtonModel.getOrderId();
                        U0(new q.d("https://trade.aliexpress.com/leave_feedback.htm", orderBottomActionButtonModel.getExtMap(), null, 4));
                        return;
                    }
                    return;
                case 779902959:
                    if (!actionType.equals("CANCEL_ORDER_AFTER_PAY")) {
                        return;
                    }
                    break;
                case 1753207081:
                    if (!actionType.equals("CANCEL_ORDER")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            ISurgeon iSurgeon9 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon9, "1063485368")) {
                iSurgeon9.surgeon$dispatch("1063485368", new Object[]{this, orderBottomActionButtonModel});
                return;
            }
            this.e = orderBottomActionButtonModel.getOrderId();
            JSONObject extMap3 = orderBottomActionButtonModel.getExtMap();
            String string3 = extMap3 != null ? extMap3.getString("orderId") : null;
            if (string3 == null && (string3 = orderBottomActionButtonModel.getOrderId()) == null) {
                string3 = InitSecurityBridge.BLANK_STRING;
            }
            JSONObject extMap4 = orderBottomActionButtonModel.getExtMap();
            String string4 = extMap4 != null ? extMap4.getString(INoCaptchaComponent.status) : null;
            if (string4 != null) {
                str = string4;
            }
            U0(new q.d("https://m.aliexpress.com/order_detail/cancel.htm", null, kotlin.collections.i0.i(new Pair[]{new Pair("orderId", string3), new Pair("orderShowStatus", str)}), 2));
        }
    }
}
