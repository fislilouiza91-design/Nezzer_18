package hc0;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2Params;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.component.countrypickerv2.ShippingAddressSelectV2Activity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final l a = new l();

    @NotNull
    public final Intent a(@NotNull Activity activity, @NotNull CyPrCtPickerV2Params cyPrCtPickerV2Params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797601025")) {
            return (Intent) iSurgeon.surgeon$dispatch("-1797601025", new Object[]{this, activity, cyPrCtPickerV2Params});
        }
        kotlin.jvm.internal.i.g(activity, "context");
        kotlin.jvm.internal.i.g(cyPrCtPickerV2Params, "params");
        Intent intent = new Intent(activity, (Class<?>) ShippingAddressSelectV2Activity.class);
        intent.putExtra(ShippingAddressSelectV2Activity.INSTANCE.a(), cyPrCtPickerV2Params);
        return intent;
    }

    @NotNull
    public final Intent b(@NotNull CyPrCtPickerV2ResultParams cyPrCtPickerV2ResultParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1478717001")) {
            return (Intent) iSurgeon.surgeon$dispatch("1478717001", new Object[]{this, cyPrCtPickerV2ResultParams});
        }
        kotlin.jvm.internal.i.g(cyPrCtPickerV2ResultParams, "params");
        Intent intent = new Intent();
        intent.putExtra("EXTRA_SHIPPING_ADDRESS_SELECT_RESULT", cyPrCtPickerV2ResultParams);
        return intent;
    }

    @Nullable
    public final CyPrCtPickerV2ResultParams c(@NotNull Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-553104929")) {
            return (CyPrCtPickerV2ResultParams) iSurgeon.surgeon$dispatch("-553104929", new Object[]{this, intent});
        }
        kotlin.jvm.internal.i.g(intent, "intent");
        if (intent.getExtras() == null) {
            return null;
        }
        Bundle extras = intent.getExtras();
        return (CyPrCtPickerV2ResultParams) (extras != null ? extras.getSerializable("EXTRA_SHIPPING_ADDRESS_SELECT_RESULT") : null);
    }
}
