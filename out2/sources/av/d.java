package av;

import android.app.Application;
import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import com.aliexpress.android.aeflash.command.CommandDialogActivity;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean b;

    @Override // av.g
    public final void execute() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1451622905")) {
            iSurgeon.surgeon$dispatch("-1451622905", new Object[]{this});
            return;
        }
        if (!this.b) {
            com.aliexpress.android.aeflash.utils.e.a.a("Command", i.l(a(), "not valid: "));
            return;
        }
        Application applicationD = AESreFlash.f.a().d();
        if (applicationD == null) {
            return;
        }
        Intent intent = new Intent(applicationD, (Class<?>) CommandDialogActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("cmd_data", String.valueOf(a()));
        applicationD.startActivity(intent);
    }
}
