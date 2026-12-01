package n90;

import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment$pageEventGateway$1;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TrackingFragment$pageEventGateway$1 a;

    @Nullable
    public TrackingFragment.d b;

    public a(@NotNull TrackingFragment$pageEventGateway$1 trackingFragment$pageEventGateway$1) {
        this.a = trackingFragment$pageEventGateway$1;
    }

    public final void a(@NotNull TrackingFragment.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-932533510")) {
            iSurgeon.surgeon$dispatch("-932533510", new Object[]{this, dVar});
        } else {
            this.b = dVar;
            EventCenter.b().e(this, new EventType[]{EventType.build("event_refresh_ship_tracking_page", SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GOOGLE_PLAY_SERVICE_IS_NOT_AVAILABLE_USER_CAN_RECOVERY)});
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1256260539")) {
            iSurgeon.surgeon$dispatch("1256260539", new Object[]{this});
        } else {
            EventCenter.b().f(this);
            this.b = null;
        }
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        TrackingFragment.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2049407562")) {
            iSurgeon.surgeon$dispatch("-2049407562", new Object[]{this, eventBean});
        } else if (((Boolean) invoke()).booleanValue()) {
            if (!i.a(eventBean != null ? eventBean.getEventName() : null, "event_refresh_ship_tracking_page") || (dVar = this.b) == null) {
                return;
            }
            dVar.a();
        }
    }
}
