package androidx.fragment.app;

import com.alibaba.aliexpress.aeui.countdownview.AECountDownTimerView;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.UniCartChoiceBarView;
import com.aliexpress.module.account.MyAccountSettingsFragment;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3121b;

    public /* synthetic */ h(Object obj, int i12) {
        this.f3120a = i12;
        this.f3121b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3120a) {
            case 0:
                q0.c(4, (ArrayList) this.f3121b);
                break;
            case 1:
                com.aliexpress.android.aeflash.health.rendering.c.a((com.aliexpress.android.aeflash.health.rendering.c) this.f3121b);
                break;
            case 2:
                AECountDownTimerView aECountDownTimerView = (AECountDownTimerView) this.f3121b;
                if (aECountDownTimerView.f8695j) {
                    aECountDownTimerView.updateCountDownViewTime();
                }
                break;
            case 3:
                UniCartChoiceBarView.c((UniCartChoiceBarView) this.f3121b);
                break;
            default:
                ((MyAccountSettingsFragment) this.f3121b).N2();
                break;
        }
    }
}
