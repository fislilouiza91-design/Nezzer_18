package tp1;

import android.widget.CompoundButton;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.settings.NotificationSettingDetailActivity;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements CompoundButton.OnCheckedChangeListener, c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final NotificationSettingDetailActivity a;
    public boolean b;

    public b(@NotNull NotificationSettingDetailActivity notificationSettingDetailActivity) {
        this.a = notificationSettingDetailActivity;
    }

    @Override // tp1.c
    public final void a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2022717566")) {
            iSurgeon.surgeon$dispatch("-2022717566", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.b = z;
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(@NotNull CompoundButton compoundButton, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "274356657")) {
            iSurgeon.surgeon$dispatch("274356657", new Object[]{this, compoundButton, Boolean.valueOf(z)});
            return;
        }
        i.f(compoundButton, "buttonView");
        if (this.b) {
            return;
        }
        this.a.onCheckedChanged(compoundButton, z);
    }
}
