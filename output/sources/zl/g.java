package zl;

import com.alibaba.sky.auth.user.pojo.RefreshTokenInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface g {

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static String a(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "628337985")) {
                return (String) iSurgeon.surgeon$dispatch("628337985", new Object[]{Integer.valueOf(i12)});
            }
            if (i12 == 1) {
                return "refresh_token_invalid";
            }
            if (i12 == 2) {
                return "refresh_token_need_login";
            }
            return i12 == 3 ? "network_exception" : "other_error";
        }
    }

    void a(RefreshTokenInfo refreshTokenInfo);

    void b(int i12, String str);
}
