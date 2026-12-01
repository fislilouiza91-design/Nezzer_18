package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.PasskeyQueryResult;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class u extends GdmOceanNetScene<PasskeyQueryResult> {
    public u() {
        super("mtop.aliexpress.account.passkey.query", "mtop.aliexpress.account.passkey.query", "1.0", NetType.POST);
    }
}
