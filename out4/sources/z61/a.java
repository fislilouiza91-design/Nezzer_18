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
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: z61.a$a, reason: collision with other inner class name */
    public class C0149a implements v.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: z61.a$a$a, reason: collision with other inner class name */
        public class C0150a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public C0150a() {
            }

            public final void a(String str, String str2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1956166694")) {
                    iSurgeon.surgeon$dispatch("1956166694", new Object[]{this, str, str2});
                } else {
                    ToastUtil.b(com.aidc.immortal.a.a, 0, str2);
                }
            }

            public final void b(PasskeyDeleteResult passkeyDeleteResult) {
                C0149a c0149a = C0149a.this;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "325470640")) {
                    iSurgeon.surgeon$dispatch("325470640", new Object[]{this, passkeyDeleteResult});
                    return;
                }
                try {
                    c0.o("AEPasskeySetting", "SettingPasskey_Delete_Success", null);
                    a aVar = a.this;
                    aVar.b.a.remove(aVar.a);
                    a aVar2 = a.this;
                    aVar2.b.notifyItemRemoved(aVar2.a);
                    b bVar = aVar2.b;
                    bVar.notifyItemRangeChanged(aVar2.a, bVar.a.size());
                    AEApp aEApp = com.aidc.immortal.a.a;
                    ToastUtil.b(aEApp, 0, aEApp.getString(2131886333));
                } catch (Exception e) {
                    dm.j.a("onDeletePasskeyPositiveBtnClick", e);
                }
            }
        }

        public C0149a() {
        }

        @Override // com.aliexpress.sky.user.util.v.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1395833367")) {
                iSurgeon.surgeon$dispatch("1395833367", new Object[]{this});
            } else {
                a aVar = a.this;
                g0.a.V(aVar.b.a.get(aVar.a).getCredentialId(), new C0150a());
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

    public a(b bVar, int i) {
        this.b = bVar;
        this.a = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353650343")) {
            iSurgeon.surgeon$dispatch("-353650343", new Object[]{this, view});
            return;
        }
        b bVar = this.b;
        if (bVar.b == null) {
            return;
        }
        c0.o("AEPasskeySetting", "SettingPasskey_Delete", null);
        v.a(bVar.b, new C0149a());
    }
}
