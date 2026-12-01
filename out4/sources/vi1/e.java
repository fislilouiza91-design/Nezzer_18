package vi1;

import com.google.android.gms.common.api.Scope;
import com.huawei.hms.support.api.entity.common.CommonConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    public static final b a = new b();

    static {
        new c();
        new Scope(CommonConstant.SCOPE.SCOPE_ACCOUNT_PROFILE);
        new Scope("email");
    }
}
