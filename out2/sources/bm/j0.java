package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.RetrievePasswordInfo;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class j0 extends GdmOceanNetScene<RetrievePasswordInfo> {
    public j0() {
        super("getPasswordRetrieveUrl", "mtop.aliexpress.account.info.passwordRetrieveH5Url.get", "1.0", NetType.POST);
    }
}
