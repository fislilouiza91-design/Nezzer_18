package xj1;

import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.lazada.msg.ui.data.model.CardType;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends p {
    public final Integer b;
    public final Map c;

    public /* synthetic */ d(Integer num, Map map) {
        this.b = num;
        this.c = map;
    }

    @Override // xj1.p
    @Nullable
    @SplitInstallErrorCode
    public final Integer a() {
        return this.b;
    }

    @Override // xj1.p
    public final Map b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        Integer num = this.b;
        if (num == null) {
            if (pVar.a() != null) {
                return false;
            }
        } else if (!num.equals(pVar.a())) {
            return false;
        }
        return this.c.equals(pVar.b());
    }

    public final int hashCode() {
        Integer num = this.b;
        return (((num == null ? 0 : num.hashCode()) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.c.hashCode();
    }

    public final String toString() {
        return "LocalTestingConfig{defaultSplitInstallErrorCode=" + this.b + ", splitInstallErrorCodeByModule=" + String.valueOf(this.c) + "}";
    }
}
