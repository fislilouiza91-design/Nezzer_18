package av;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String b;

    @Override // av.g
    public final void execute() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1856324950")) {
            iSurgeon.surgeon$dispatch("1856324950", new Object[]{this});
            return;
        }
        String str = this.b;
        if (str == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.addFlags(268435456);
        Application applicationD = AESreFlash.f.a().d();
        if (applicationD == null) {
            return;
        }
        if (intent.resolveActivity(applicationD.getPackageManager()) != null) {
            applicationD.startActivity(intent);
            return;
        }
        if (t.t(str, "http://", false) || t.t(str, "https://", false)) {
            try {
                applicationD.startActivity(intent);
            } catch (Throwable th) {
                com.aliexpress.android.aeflash.utils.e.a.a("Command", i.l(str, "on Goto Url "), th);
            }
        }
    }
}
