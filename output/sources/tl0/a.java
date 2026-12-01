package tl0;

import android.view.View;
import com.aliexpress.module.cart.cod.dialog.CODCapDialog;
import com.aliexpress.module.onboard.ui.cookies.LandingCookieFragment;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeySettingActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f69429b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f69428a = i12;
        this.f69429b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f69428a) {
            case 0:
                CODCapDialog.G2((CODCapDialog) this.f69429b, view);
                break;
            case 1:
                LandingCookieFragment.H2((LandingCookieFragment) this.f69429b, view);
                break;
            default:
                SkyPasskeySettingActivity.p((SkyPasskeySettingActivity) this.f69429b, view);
                break;
        }
    }
}
