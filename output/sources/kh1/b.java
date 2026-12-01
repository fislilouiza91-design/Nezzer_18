package kh1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import aq0.a0;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57754a;

    public b(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f57754a = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f57754a.equals(((b) obj).f57754a);
    }

    public final int hashCode() {
        return this.f57754a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
    }

    @NonNull
    public final String toString() {
        return a0.b(new StringBuilder("Encoding{name=\""), this.f57754a, "\"}");
    }
}
