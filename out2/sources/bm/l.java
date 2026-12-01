package bm;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.sky.auth.user.pojo.FindAccountInfo;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class l extends GdmOceanNetScene<FindAccountInfo> {
    public l() {
        super("getFindAccountInfo", "mtop.aliexpress.account.info.findAccountH5Url.get", "1.0", NetType.POST);
    }
}
