package s90;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1438193543")) {
            iSurgeon.surgeon$dispatch("-1438193543", new Object[]{this, context, str});
            return;
        }
        try {
            Uri uri = !TextUtils.isEmpty(str) ? Uri.parse(str) : null;
            if (uri != null) {
                String queryParameter = uri.getQueryParameter(xa0.a.f72927i);
                if (!TextUtils.isEmpty(queryParameter) && queryParameter.toLowerCase(Locale.ENGLISH).equalsIgnoreCase("present") && (context instanceof Activity)) {
                    ((Activity) context).overridePendingTransition(2130772177, 2130772181);
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }
}
