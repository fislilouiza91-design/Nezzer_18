package dr1;

import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f51568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f51569c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, o oVar, o oVar2) {
        super(oVar);
        this.f51569c = mVar;
        this.f51568b = oVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", (Object) this.f51569c.f51570a);
        String str = h.f51547a;
        this.f51568b.b(jSONObject, "scan");
    }
}
