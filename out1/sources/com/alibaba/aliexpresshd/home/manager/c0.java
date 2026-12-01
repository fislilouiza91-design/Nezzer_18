package com.alibaba.aliexpresshd.home.manager;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.eventcenter.EventBean;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c0 implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final FragmentActivity f8214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final p f8215b;

    public c0(@Nullable FragmentActivity fragmentActivity, @Nullable p pVar) {
        this.f8214a = fragmentActivity;
        this.f8215b = pVar;
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        p pVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "69650021")) {
            iSurgeon.surgeon$dispatch("69650021", new Object[]{this, eventBean});
            return;
        }
        FragmentActivity fragmentActivity = this.f8214a;
        if (fragmentActivity == null || fragmentActivity.isFinishing() || fragmentActivity.isDestroyed() || eventBean == null || (pVar = this.f8215b) == null || !"home_event_ui_render_callback_delay_5000ms".equals(eventBean.getEventName()) || 1000 != eventBean.getEventId()) {
            return;
        }
        pVar.q(fragmentActivity);
    }
}
