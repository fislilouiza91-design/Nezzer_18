package av;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import com.aliexpress.android.aeflash.safemode.SafemodeActivity;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String b;

    @Override // av.g
    public final void execute() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1977795756")) {
            iSurgeon.surgeon$dispatch("1977795756", new Object[]{this});
            return;
        }
        String strL = i.l(this.b, SafemodeActivity.APP_STORE_PREFIX);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(268435456);
        intent.setData(Uri.parse(strL));
        try {
            Application applicationD = AESreFlash.f.a().d();
            if (applicationD == null) {
                return;
            }
            applicationD.startActivity(intent);
        } catch (Exception e) {
            com.aliexpress.android.aeflash.utils.e.a.a("TRRule", " on Update Command: ", e);
        }
    }
}
