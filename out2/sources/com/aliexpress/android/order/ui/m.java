package com.aliexpress.android.order.ui;

import android.content.res.Resources;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final m a = new m();

    public final void a(@NotNull View view, @Nullable String str) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "491429069")) {
            iSurgeon.surgeon$dispatch("491429069", new Object[]{this, view, str});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        try {
            Resources resources = view.getContext().getResources();
            if (str != null && str.length() != 0) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1383228885) {
                    if (iHashCode != 115029) {
                        i = (iHashCode == 3029889 && str.equals("both")) ? 2131233579 : 2131233581;
                    } else if (str.equals("top")) {
                        i = 2131233582;
                    }
                } else if (str.equals("bottom")) {
                    i = 2131233580;
                }
                view.setBackgroundResource(i);
                return;
            }
            view.setBackgroundColor(androidx.core.content.res.a.b(resources, 2131100861, view.getContext().getTheme()));
        } catch (Resources.NotFoundException e) {
            com.aliexpress.service.utils.l.c("OrderFloorBgApplier", "resource not found: " + e.getMessage(), new Object[0]);
        }
    }
}
