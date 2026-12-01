package tl1;

import com.alipay.mobile.common.rpc.RpcException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h {
    public final SecretKeySpec a;

    public h(String str, String str2, String str3, String str4) throws InvalidKeySpecException, NoSuchAlgorithmException, IllegalArgumentException {
        this.a = j.a(a.a(str), a.a(str2), a.a(str3), a.a(str4), RpcException.ErrorCode.SERVER_UNKNOWERROR);
    }
}
