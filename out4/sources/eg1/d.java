package eg1;

import android.os.Handler;
import android.os.Message;
import com.alibaba.fastjson.JSONObject;
import com.google.android.gms.internal.fido.k0;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements xf1.c.a {
    public final /* synthetic */ e a;

    public d(e eVar) {
        this.a = eVar;
    }

    @Override // xf1.c.a
    public final void a(String str) {
        k0.a("upload", "upload failed", str + ", request exception");
        e eVar = this.a;
        Message messageObtainMessage = eVar.a.obtainMessage();
        messageObtainMessage.what = 30001;
        messageObtainMessage.obj = "request exception";
        eVar.a.sendMessage(messageObtainMessage);
    }

    @Override // xf1.c.a
    public final void b(JSONObject jSONObject, int i, float f, float f2) {
        e eVar = this.a;
        eVar.getClass();
        k kVar = eVar.k;
        if (i != 0) {
            kVar.a.put("srt", Double.valueOf(i));
        } else {
            kVar.getClass();
        }
        k kVar2 = eVar.k;
        if (f != BitmapDescriptorFactory.HUE_RED) {
            kVar2.a.put("srt2", Double.valueOf(f));
        } else {
            kVar2.getClass();
        }
        k kVar3 = eVar.k;
        if (f2 != BitmapDescriptorFactory.HUE_RED) {
            kVar3.a.put("srt2_2", Double.valueOf(f2));
        } else {
            kVar3.getClass();
        }
        Handler handler = eVar.a;
        handler.sendMessage(handler.obtainMessage(20003, jSONObject));
        a.b("UploadImage");
    }
}
