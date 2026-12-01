package km;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.snsauth.user.ins.InsUserPlugin;
import com.alibaba.snsauth.user.ins.bean.InstagramUserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import nm.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements f<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ InsUserPlugin.b b;

    public b(String str, InsUserPlugin.b bVar) {
        this.a = str;
        this.b = bVar;
    }

    @Override // nm.f
    public final void a(nm.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2006469102")) {
            iSurgeon.surgeon$dispatch("-2006469102", new Object[]{this, dVar});
        } else {
            c.a(dVar, this.b);
        }
    }

    @Override // nm.f
    public final void onSuccess(String str) {
        String str2 = str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "512734656")) {
            iSurgeon.surgeon$dispatch("512734656", new Object[]{this, str2});
            return;
        }
        JSONObject object = JSON.parseObject(str2);
        InstagramUserInfo instagramUserInfo = new InstagramUserInfo();
        instagramUserInfo.from = "instagram";
        instagramUserInfo.name = object.getString("username");
        instagramUserInfo.userId = object.getString("ig_id");
        instagramUserInfo.id = object.getString("id");
        instagramUserInfo.accountType = object.getString("account_type");
        instagramUserInfo.accessToken = this.a;
        this.b.b(instagramUserInfo);
    }
}
