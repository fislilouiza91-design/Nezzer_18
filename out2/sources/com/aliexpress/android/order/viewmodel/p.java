package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kv1.a<Long> a;

    public p(int i) {
        OrderDialogFatigueGuard$1 orderDialogFatigueGuard$1 = new kv1.a<Long>() { // from class: com.aliexpress.android.order.viewmodel.OrderDialogFatigueGuard$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Long m863invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "999038738") ? (Long) iSurgeon.surgeon$dispatch("999038738", new Object[]{this}) : Long.valueOf(System.currentTimeMillis());
            }
        };
        kotlin.jvm.internal.i.f(orderDialogFatigueGuard$1, "clock");
        this.a = orderDialogFatigueGuard$1;
    }

    public final boolean a(@Nullable OrderBottomActionButtonModel.DialogData dialogData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391113061")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1391113061", new Object[]{this, dialogData})).booleanValue();
        }
        if (dialogData != null) {
            String expireKey = dialogData.getExpireKey();
            if (expireKey != null && expireKey.length() != 0) {
                ib0.a aVarE = ib0.a.e("order_dialog_fatigue");
                long jI = aVarE.i(expireKey, 0L);
                long jLongValue = ((Number) this.a.invoke()).longValue();
                if (jI <= 0 || jLongValue - jI >= dialogData.getExpireTime()) {
                    aVarE.x(expireKey, jLongValue);
                }
            }
            return true;
        }
        return false;
    }

    public final boolean b(@Nullable OrderBottomActionButtonModel.DialogData dialogData) {
        String string;
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "976258677")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("976258677", new Object[]{this, dialogData})).booleanValue();
        }
        if (dialogData != null) {
            String fatigueTime = dialogData.getFatigueTime();
            long jLongValue = (fatigueTime == null || (string = kotlin.text.w.X(fatigueTime).toString()) == null || (lI = kotlin.text.s.i(string)) == null) ? 0L : lI.longValue();
            if (jLongValue <= 0) {
                return true;
            }
            long j = jLongValue * 1000;
            ib0.a aVarC = ib0.a.c();
            long jI = aVarC.i("order_dialog_fatigue_last_timedetail_dialog", 0L);
            long jLongValue2 = ((Number) this.a.invoke()).longValue();
            if (jI <= 0 || jLongValue2 - jI >= j) {
                aVarC.x("order_dialog_fatigue_last_timedetail_dialog", jLongValue2);
                return true;
            }
        }
        return false;
    }
}
