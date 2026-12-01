package dr1;

import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l extends c {
    public final /* synthetic */ o b;
    public final /* synthetic */ m c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, o oVar, o oVar2) {
        super(oVar);
        this.c = mVar;
        this.b = oVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", this.c.a);
        String str = h.a;
        this.b.b(jSONObject, "scan");
    }
}
