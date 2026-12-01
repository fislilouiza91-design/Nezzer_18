package gu;

import com.alibaba.fastjson.JSONObject;
import d61.f;
import o40.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f53942b;

    public /* synthetic */ a(int i12, JSONObject jSONObject) {
        this.f53941a = i12;
        this.f53942b = jSONObject;
    }

    @Override // d61.f.a
    public final Object run(f.b bVar) {
        switch (this.f53941a) {
            case 0:
                return b.b(this.f53942b, (f.e) bVar);
            default:
                return r.a(this.f53942b, (f.e) bVar);
        }
    }
}
