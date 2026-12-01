package mo1;

import android.content.Context;
import android.widget.Toast;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.IResultListener;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements IResultListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Context a;
    public final /* synthetic */ tm1.a.C0129a b;
    public final /* synthetic */ c c;

    public b(c cVar, Context context, tm1.a.C0129a c0129a) {
        this.c = cVar;
        this.a = context;
        this.b = c0129a;
    }

    public final void onResult(int i, Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1098498695")) {
            iSurgeon.surgeon$dispatch("1098498695", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        Context context = this.a;
        c cVar = this.c;
        try {
            if (200 == i) {
                if (map != null) {
                    if (!map.isEmpty()) {
                        if (new JSONObject((String) map.get("responseData")).optBoolean("result")) {
                            this.b.b();
                        } else if (!map.isEmpty()) {
                            Toast.makeText(context, (String) map.get("retCode"), 0).show();
                        }
                    }
                }
            } else if (map != null) {
                if (!map.isEmpty()) {
                    Toast.makeText(context, (String) map.get("retCode"), 0).show();
                }
            }
            d dVar = cVar.a;
            if (dVar == null || !dVar.isShowing()) {
                return;
            }
            cVar.a.dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            d dVar2 = cVar.a;
            if (dVar2 != null && dVar2.isShowing()) {
                cVar.a.dismiss();
            }
        }
    }
}
