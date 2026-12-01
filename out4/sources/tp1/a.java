package tp1;

import android.widget.CompoundButton;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.settings.NotificationSettingDetailActivity;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a(@NotNull CompoundButton compoundButton, @NotNull NotificationSettingDetailActivity notificationSettingDetailActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919815180")) {
            return (c) iSurgeon.surgeon$dispatch("1919815180", new Object[]{compoundButton, notificationSettingDetailActivity});
        }
        i.f(compoundButton, "<this>");
        b bVar = new b(notificationSettingDetailActivity);
        compoundButton.setOnCheckedChangeListener(bVar);
        return bVar;
    }
}
