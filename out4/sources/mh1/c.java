package mh1;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.annotations.Encodable;
import com.lazada.msg.ui.data.model.CardType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends g {
    public final ArrayList a;

    public c(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // mh1.g
    @NonNull
    @Encodable.Field(name = "logRequest")
    public final List<i> a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            return this.a.equals(((g) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.a + "}";
    }
}
