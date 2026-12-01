package com.aliexpress.android.placeorder.ui.floors.semiclearance;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroidx/fragment/app/FragmentActivity;", "host", InitSecurityBridge.BLANK_STRING, "schema", InitSecurityBridge.BLANK_STRING, "requestCode", "features", "Lkotlin/l;", "invoke", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;ILjava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class SemiClearanceViewModel$navigateToForm$1 extends Lambda implements r<FragmentActivity, String, Integer, String, l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final SemiClearanceViewModel$navigateToForm$1 INSTANCE = new SemiClearanceViewModel$navigateToForm$1();

    public SemiClearanceViewModel$navigateToForm$1() {
        super(4);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        invoke((FragmentActivity) obj, (String) obj2, ((Number) obj3).intValue(), (String) obj4);
        return l.a;
    }

    public final void invoke(@NotNull FragmentActivity fragmentActivity, @NotNull String str, int i, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "710307475")) {
            iSurgeon.surgeon$dispatch("710307475", new Object[]{this, fragmentActivity, str, Integer.valueOf(i), str2});
            return;
        }
        i.f(fragmentActivity, "host");
        i.f(str, "schema");
        Bundle bundle = new Bundle();
        if (str2 != null) {
            bundle.putString("features", str2);
        }
        Nav.d(fragmentActivity).c(i).C(bundle).z(str);
    }
}
