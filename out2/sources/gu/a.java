package gu;

import com.alibaba.fastjson.JSONObject;
import d61.f;
import o40.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements f.a {
    public final /* synthetic */ int a;
    public final /* synthetic */ JSONObject b;

    public /* synthetic */ a(int i, JSONObject jSONObject) {
        this.a = i;
        this.b = jSONObject;
    }

    public final Object run(f.b bVar) {
        switch (this.a) {
            case 0:
                return b.b(this.b, (f.e) bVar);
            default:
                return r.a(this.b, (f.e) bVar);
        }
    }
}
