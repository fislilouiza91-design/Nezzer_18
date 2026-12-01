package fm;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.sky.auth.user.pojo.PasskeyVerifyAndCreateAndLoginRequestBean;
import com.alibaba.snsauth.user.pojo.SnsVerifyResult;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.sky.user.util.AEWVPasskey;
import d61.f;
import java.util.HashMap;
import o61.g0;
import sm0.e;
import um0.l;
import um0.v;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements f.a, e.b {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public void onComplete() {
        l lVar = (l) this.b;
        if (!lVar.p.b((v.a) this.c) || lVar.k) {
            return;
        }
        lVar.b(true);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0095  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public Object run(f.b bVar) {
        byte b;
        switch (this.a) {
            case 0:
                HashMap map = (HashMap) this.b;
                hm.b bVar2 = (hm.b) this.c;
                try {
                    qm.a aVar = new qm.a();
                    aVar.b((String) map.get("identityScene"));
                    aVar.f((String) map.get(INoCaptchaComponent.token));
                    aVar.g((String) map.get(InitSecurityBridge.ARGS_USER_ID));
                    aVar.c((String) map.get("oauthCredential"));
                    String str = (String) map.get("relateType");
                    aVar.e(str);
                    if (str != null) {
                        switch (str.hashCode()) {
                            case 71274659:
                                if (!str.equals("KAKAO")) {
                                    b = -1;
                                } else {
                                    b = 2;
                                }
                                break;
                            case 74055920:
                                if (!str.equals("NAVER")) {
                                    b = -1;
                                } else {
                                    b = 3;
                                }
                                break;
                            case 1279756998:
                                if (!str.equals("FACEBOOK")) {
                                    b = -1;
                                } else {
                                    b = 1;
                                }
                                break;
                            case 2108052025:
                                if (!str.equals("GOOGLE")) {
                                    b = -1;
                                } else {
                                    b = 0;
                                }
                                break;
                            default:
                                b = -1;
                                break;
                        }
                        if (b == 0) {
                            aVar.d("OAUTH_ACCESS_TOKEN_V1");
                        } else if (b == 1 || b == 2 || b == 3) {
                            aVar.d("OAUTH_ACCESS_TOKEN");
                        }
                    }
                    bVar2.a((SnsVerifyResult) aVar.request());
                    return null;
                } catch (GdmBaseException e) {
                    bVar2.onError(e.hashCode(), e.getMessage());
                    return null;
                }
            default:
                return g0.d((PasskeyVerifyAndCreateAndLoginRequestBean) this.b, (AEWVPasskey.b) this.c, (f.e) bVar);
        }
    }
}
