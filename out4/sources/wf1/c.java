package wf1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.util.Pair;
import com.etao.feimagesearch.model.IrpParamModel;
import com.taobao.alivfsadapter.MonitorCacheEvent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ b c;
    public final /* synthetic */ d d;

    public c(d dVar, String str, int i, b bVar) {
        this.d = dVar;
        this.a = str;
        this.b = i;
        this.c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bitmap bitmapA;
        d dVar = this.d;
        IrpParamModel.getQuality(dVar.d);
        int maxSize = IrpParamModel.getMaxSize(dVar.d);
        String str = this.a;
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        boolean zStartsWith = str.startsWith("/");
        int i = this.b;
        if (zStartsWith || TextUtils.isEmpty(scheme)) {
            bitmapA = kg1.c.a(BitmapFactory.decodeFile(str), i, maxSize);
        } else {
            bitmapA = (TextUtils.equals(scheme, MonitorCacheEvent.CACHE_FILE) || TextUtils.equals(scheme, "content")) ? kg1.c.a(kg1.c.c(dVar.d, uri, maxSize, 1), i, maxSize) : null;
        }
        b bVar = this.c;
        if (bitmapA != null) {
            dVar.d(d.b(bitmapA), bVar);
            return;
        }
        bVar.c = new Pair(0, "");
        eg1.c.a aVar = bVar.i;
        if (aVar != null) {
            eg1.e eVar = eg1.c.this.a;
            Message messageObtainMessage = eVar.a.obtainMessage();
            messageObtainMessage.what = 30001;
            messageObtainMessage.obj = "";
            eVar.a.sendMessage(messageObtainMessage);
        }
    }
}
