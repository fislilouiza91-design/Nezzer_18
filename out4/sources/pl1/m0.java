package pl1;

import android.text.TextUtils;
import com.hihonor.push.sdk.common.data.UpMsgType;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m0 {
    public final int a = Arrays.hashCode(new Object[]{UpMsgType.REQUEST_PUSH_TOKEN});

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m0.class != obj.getClass()) {
            return false;
        }
        return TextUtils.equals(UpMsgType.REQUEST_PUSH_TOKEN, UpMsgType.REQUEST_PUSH_TOKEN);
    }

    public final int hashCode() {
        return this.a;
    }
}
