package com.aliexpress.android.moduleaidetail.ui.event;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.b1;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DetailBroadcastManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final b1 a;

    @Nullable
    public DetailBroadcastManager$register$1 b;
    public boolean c;

    public DetailBroadcastManager(@NotNull b1 b1Var) {
        this.a = b1Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void a(DetailBroadcastManager detailBroadcastManager, Intent intent) {
        int intExtra;
        detailBroadcastManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1179174714")) {
            iSurgeon.surgeon$dispatch("1179174714", new Object[]{detailBroadcastManager, intent});
        }
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            b1 b1Var = detailBroadcastManager.a;
            switch (iHashCode) {
                case -1483095810:
                    if (!action.equals("myvehiclesNotification")) {
                    }
                    String strD = j70.a.a.d(intent.getStringExtra("defaultVehicleId"), intent.getStringExtra("id"));
                    b1Var.f(strD, intent.getStringExtra("AEGarageReqKey"), strD);
                    break;
                case -786784504:
                    if (action.equals("com.alibaba.aliexpresshd.action.detail") && (intExtra = intent.getIntExtra("img_position", -1)) >= 0) {
                        b1Var.c(intExtra);
                    }
                    break;
                case -135324447:
                    if (!action.equals("new_user_get_coupon_broadcast_event")) {
                    }
                    b1Var.d();
                    break;
                case 48746835:
                    if (!action.equals("EliteRedeemSucceed")) {
                    }
                    b1Var.d();
                    break;
                case 395972903:
                    if (!action.equals("PRIME_STATUS_CHANGED")) {
                    }
                    b1Var.d();
                    break;
                case 447067240:
                    if (!action.equals("country_changed_broadcast_event")) {
                    }
                    b1Var.d();
                    break;
                case 1152598745:
                    if (action.equals("ACTION_AE_DETECT_USER_SCREENSHOT_CLICK_SHARE")) {
                        b1Var.e(intent.getStringExtra("screenshot_path"));
                        break;
                    }
                    break;
                case 1448680996:
                    if (!action.equals("SelectMyVehicle")) {
                    }
                    String strD2 = j70.a.a.d(intent.getStringExtra("defaultVehicleId"), intent.getStringExtra("id"));
                    b1Var.f(strD2, intent.getStringExtra("AEGarageReqKey"), strD2);
                    break;
                case 1990160509:
                    if (action.equals("AEDetailPageReload")) {
                        JSONObject serializableExtra = intent.getSerializableExtra("param");
                        JSONObject jSONObject = serializableExtra instanceof JSONObject ? serializableExtra : null;
                        String string = jSONObject != null ? jSONObject.getString("itemId") : null;
                        String strA = b1Var.a();
                        if (string != null && string.equals(strA)) {
                            b1Var.b(string);
                            break;
                        }
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [android.content.BroadcastReceiver, com.aliexpress.android.moduleaidetail.ui.event.DetailBroadcastManager$register$1] */
    public final void b(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1153055497")) {
            iSurgeon.surgeon$dispatch("-1153055497", new Object[]{this, context});
            return;
        }
        if (this.c) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.alibaba.aliexpresshd.action.detail");
        intentFilter.addAction("country_changed_broadcast_event");
        intentFilter.addAction("new_user_get_coupon_broadcast_event");
        intentFilter.addAction("PRIME_STATUS_CHANGED");
        intentFilter.addAction("EliteRedeemSucceed");
        intentFilter.addAction("SelectMyVehicle");
        intentFilter.addAction("myvehiclesNotification");
        intentFilter.addAction("ACTION_AE_DETECT_USER_SCREENSHOT_CLICK_SHARE");
        intentFilter.addAction("AEDetailPageReload");
        ?? r2 = new BroadcastReceiver() { // from class: com.aliexpress.android.moduleaidetail.ui.event.DetailBroadcastManager$register$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(@NotNull Context context2, @NotNull Intent intent) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "590955583")) {
                    iSurgeon2.surgeon$dispatch("590955583", new Object[]{this, context2, intent});
                    return;
                }
                kotlin.jvm.internal.i.f(context2, "context");
                kotlin.jvm.internal.i.f(intent, "intent");
                try {
                    DetailBroadcastManager.a(this.this$0, intent);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
        };
        this.b = r2;
        l2.a.b(context).c((BroadcastReceiver) r2, intentFilter);
        this.c = true;
    }

    public final void c(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-107149616")) {
            iSurgeon.surgeon$dispatch("-107149616", new Object[]{this, context});
            return;
        }
        if (this.c) {
            DetailBroadcastManager$register$1 detailBroadcastManager$register$1 = this.b;
            if (detailBroadcastManager$register$1 != null) {
                l2.a.b(context).e(detailBroadcastManager$register$1);
            }
            this.b = null;
            this.c = false;
        }
    }
}
