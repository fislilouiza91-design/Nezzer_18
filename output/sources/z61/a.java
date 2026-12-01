package z61;

import android.view.View;
import com.alibaba.sky.auth.user.pojo.PasskeyDeleteResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.util.v;
import o61.g0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f75231b;

    /* JADX INFO: renamed from: z61.a$a, reason: collision with other inner class name */
    public class C1119a implements v.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: z61.a$a$a, reason: collision with other inner class name */
        public class C1120a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public C1120a() {
            }

            public final void a(String str, String str2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1956166694")) {
                    iSurgeon.surgeon$dispatch("1956166694", new Object[]{this, str, str2});
                } else {
                    ToastUtil.b(com.aidc.immortal.a.f8351a, 0, str2);
                }
            }

            public final void b(PasskeyDeleteResult passkeyDeleteResult) {
                C1119a c1119a = C1119a.this;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "325470640")) {
                    iSurgeon.surgeon$dispatch("325470640", new Object[]{this, passkeyDeleteResult});
                    return;
                }
                try {
                    c0.o("AEPasskeySetting", "SettingPasskey_Delete_Success", null);
                    a aVar = a.this;
                    aVar.f75231b.f75234a.remove(aVar.f75230a);
                    a aVar2 = a.this;
                    aVar2.f75231b.notifyItemRemoved(aVar2.f75230a);
                    b bVar = aVar2.f75231b;
                    bVar.notifyItemRangeChanged(aVar2.f75230a, bVar.f75234a.size());
                    AEApp aEApp = com.aidc.immortal.a.f8351a;
                    ToastUtil.b(aEApp, 0, aEApp.getString(2131886333));
                } catch (Exception e12) {
                    dm.j.a("onDeletePasskeyPositiveBtnClick", e12);
                }
            }
        }

        public C1119a() {
        }

        @Override // com.aliexpress.sky.user.util.v.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1395833367")) {
                iSurgeon.surgeon$dispatch("1395833367", new Object[]{this});
            } else {
                a aVar = a.this;
                g0.f64000a.V(aVar.f75231b.f75234a.get(aVar.f75230a).getCredentialId(), new C1120a());
            }
        }

        @Override // com.aliexpress.sky.user.util.v.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "900057691")) {
                iSurgeon.surgeon$dispatch("900057691", new Object[]{this});
            }
        }
    }

    public a(b bVar, int i12) {
        this.f75231b = bVar;
        this.f75230a = i12;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353650343")) {
            iSurgeon.surgeon$dispatch("-353650343", new Object[]{this, view});
            return;
        }
        b bVar = this.f75231b;
        if (bVar.f75235b == null) {
            return;
        }
        c0.o("AEPasskeySetting", "SettingPasskey_Delete", null);
        v.a(bVar.f75235b, new C1119a());
    }
}
