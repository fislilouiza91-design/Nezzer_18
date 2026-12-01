package z61;

import android.view.View;
import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyReloginFragment;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPasskeyReloginFragment a;

    public class a implements m61.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // m61.f
        public final void a(PasskeyChallengeResult passkeyChallengeResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2035255181")) {
                iSurgeon.surgeon$dispatch("2035255181", new Object[]{this, passkeyChallengeResult});
                return;
            }
            o61.i iVarS = o61.i.s();
            SkyPasskeyReloginFragment skyPasskeyReloginFragment = o.this.a;
            iVarS.o(skyPasskeyReloginFragment.getActivity(), skyPasskeyReloginFragment.getActivity(), passkeyChallengeResult, skyPasskeyReloginFragment.r);
        }

        @Override // m61.f
        public final void onFailed(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1935432869")) {
                iSurgeon.surgeon$dispatch("-1935432869", new Object[]{this, str, str2});
            } else {
                ToastUtil.g(com.aidc.immortal.a.a, str2, ToastUtil.ToastType.INFO);
            }
        }
    }

    public o(SkyPasskeyReloginFragment skyPasskeyReloginFragment) {
        this.a = skyPasskeyReloginFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "862012897")) {
            iSurgeon.surgeon$dispatch("862012897", new Object[]{this, view});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SkyPasskeyReloginFragment skyPasskeyReloginFragment = this.a;
        if (jCurrentTimeMillis - skyPasskeyReloginFragment.s > 800) {
            skyPasskeyReloginFragment.s = jCurrentTimeMillis;
            g0.a.b0("webauthn.get", null, new a());
        }
    }
}
