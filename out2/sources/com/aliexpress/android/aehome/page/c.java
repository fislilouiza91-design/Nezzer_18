package com.aliexpress.android.aehome.page;

import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public View a;

    public static void a(View view, FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1685879603")) {
            iSurgeon.surgeon$dispatch("-1685879603", new Object[]{fragmentActivity, view});
        } else {
            com.aliexpress.android.home.base.debug.f.a.n(fragmentActivity);
        }
    }

    public final void b(@Nullable FragmentActivity fragmentActivity, @Nullable ViewStub viewStub) {
        y51.c cVarB;
        IAppConfig iAppConfigA;
        View viewFindViewById;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1976165448")) {
            iSurgeon.surgeon$dispatch("-1976165448", new Object[]{this, fragmentActivity, viewStub});
            return;
        }
        if (fragmentActivity == null || viewStub == null || vw.b.a(fragmentActivity) || (cVarB = y51.c.b()) == null || (iAppConfigA = cVarB.a()) == null || !iAppConfigA.isDebug()) {
            return;
        }
        if (this.a == null) {
            this.a = viewStub.inflate();
        }
        View view = this.a;
        View viewFindViewById2 = view != null ? view.findViewById(2131364190) : null;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
        }
        View view2 = this.a;
        if (view2 == null || (viewFindViewById = view2.findViewById(2131364190)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new com.alibaba.global.payment.ui.widgets.r(fragmentActivity, 2));
    }

    public final void c(@NotNull NewHomeFragment newHomeFragment) {
        IAppConfig iAppConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-73697417")) {
            iSurgeon.surgeon$dispatch("-73697417", new Object[]{this, newHomeFragment});
            return;
        }
        EventCenter.b().e(newHomeFragment, new EventType[]{EventType.build("LoadHomeData", 100)});
        y51.c cVarB = y51.c.b();
        if (cVarB != null && (iAppConfigA = cVarB.a()) != null && iAppConfigA.isDebug()) {
            EventCenter.b().e(newHomeFragment, new EventType[]{EventType.build("EVENT_GOP_MOCK", 200)});
            EventCenter.b().e(newHomeFragment, new EventType[]{EventType.build("GOP_AUTO_TEST_REFRESH", -999)});
        }
        EventCenter.b().e(newHomeFragment, new EventType[]{EventType.build("LoadHomeData", 102)});
        EventCenter.b().e(newHomeFragment, new EventType[]{EventType.build("shipToEvent", 100)});
        EventCenter.b().e(newHomeFragment, new EventType[]{EventType.build("AccountEvent", 100)});
        EventCenter.b().e(newHomeFragment, new EventType[]{EventType.build("home_coupon_event", 2)});
    }

    public final void d(@NotNull NewHomeFragment newHomeFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-119635071")) {
            iSurgeon.surgeon$dispatch("-119635071", new Object[]{this, newHomeFragment});
            return;
        }
        EventCenter.b().e(newHomeFragment, new EventType[]{EventType.build("home_event_ui_interactive", 1001)});
        EventCenter.b().e(newHomeFragment, new EventType[]{EventType.build("home_event_ui_interactive_no_delay", 100)});
        EventCenter.b().e(newHomeFragment, new EventType[]{EventType.build("home_event_ui_render_callback_delay_1000ms", SecExceptionCode.SEC_ERROR_ATLAS_ENC_DATA_FILE_MISMATCH)});
        EventCenter.b().e(newHomeFragment, new EventType[]{EventType.build("event_snap_shot_interactive_no_delay", 102)});
    }
}
