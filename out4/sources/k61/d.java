package k61;

import android.widget.TextView;
import com.alibaba.sky.auth.user.pojo.PasskeyCreateAccountResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.PasskeyDebugToolActivity;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements m61.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PasskeyDebugToolActivity a;

    public d(PasskeyDebugToolActivity passkeyDebugToolActivity) {
        this.a = passkeyDebugToolActivity;
    }

    @Override // m61.c
    public final void a(@Nullable PasskeyCreateAccountResult passkeyCreateAccountResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-198846151")) {
            iSurgeon.surgeon$dispatch("-198846151", new Object[]{this, passkeyCreateAccountResult});
            return;
        }
        TextView textView = (TextView) this.a.findViewById(2131363008);
        if (textView == null) {
            return;
        }
        textView.setText(String.valueOf(passkeyCreateAccountResult));
    }

    @Override // m61.c
    public final void onFailed(@Nullable String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-610043147")) {
            iSurgeon.surgeon$dispatch("-610043147", new Object[]{this, str, str2});
            return;
        }
        String strA = ah1.e.a(':', str, str2);
        TextView textView = (TextView) this.a.findViewById(2131363008);
        if (textView == null) {
            return;
        }
        textView.setText(strA);
    }
}
