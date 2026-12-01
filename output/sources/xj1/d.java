package xj1;

import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.lazada.msg.ui.data.model.CardType;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f73140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f73141c;

    public /* synthetic */ d(Integer num, Map map) {
        this.f73140b = num;
        this.f73141c = map;
    }

    @Override // xj1.p
    @Nullable
    @SplitInstallErrorCode
    public final Integer a() {
        return this.f73140b;
    }

    @Override // xj1.p
    public final Map b() {
        return this.f73141c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        Integer num = this.f73140b;
        if (num == null) {
            if (pVar.a() != null) {
                return false;
            }
        } else if (!num.equals(pVar.a())) {
            return false;
        }
        return this.f73141c.equals(pVar.b());
    }

    public final int hashCode() {
        Integer num = this.f73140b;
        return (((num == null ? 0 : num.hashCode()) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f73141c.hashCode();
    }

    public final String toString() {
        return "LocalTestingConfig{defaultSplitInstallErrorCode=" + this.f73140b + ", splitInstallErrorCodeByModule=" + String.valueOf(this.f73141c) + "}";
    }
}
