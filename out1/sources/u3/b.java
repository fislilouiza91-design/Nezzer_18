package u3;

import android.content.Context;
import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Context context = a.f16343x;
        String string = (context == null ? null : context.getSharedPreferences("network_ab", 0)).getString("okhttp_url_list", CodeInputView.EMPTY_TEXT);
        a.m(string);
        ALog.e("awcn.ABSwitchUtils", "loadSPConfig, okhttpUrlListString: " + string, null, new Object[0]);
    }
}
