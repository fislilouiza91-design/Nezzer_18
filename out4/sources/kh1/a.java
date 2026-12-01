package kh1;

import androidx.annotation.Nullable;
import com.google.android.datatransport.Priority;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a<T> extends c<T> {
    public final MessagingClientEventExtension a;
    public final Priority b;

    public a(MessagingClientEventExtension messagingClientEventExtension, Priority priority) {
        if (messagingClientEventExtension == null) {
            throw new NullPointerException("Null payload");
        }
        this.a = messagingClientEventExtension;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        this.b = priority;
    }

    @Override // kh1.c
    @Nullable
    public final Integer a() {
        return null;
    }

    @Override // kh1.c
    public final T b() {
        return (T) this.a;
    }

    @Override // kh1.c
    public final Priority c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (cVar.a() == null) {
            return this.a.equals(cVar.b()) && this.b.equals(cVar.c());
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ (((CardType.OFFICIAL_MESSAGE_DETAIL_ITEM * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.a.hashCode()) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM);
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.a + ", priority=" + this.b + "}";
    }
}
