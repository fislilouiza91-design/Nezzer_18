package kh1;

import androidx.annotation.Nullable;
import com.google.android.datatransport.Priority;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MessagingClientEventExtension f57752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Priority f57753b;

    public a(MessagingClientEventExtension messagingClientEventExtension, Priority priority) {
        if (messagingClientEventExtension == null) {
            throw new NullPointerException("Null payload");
        }
        this.f57752a = messagingClientEventExtension;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        this.f57753b = priority;
    }

    @Override // kh1.c
    @Nullable
    public final Integer a() {
        return null;
    }

    @Override // kh1.c
    public final T b() {
        return (T) this.f57752a;
    }

    @Override // kh1.c
    public final Priority c() {
        return this.f57753b;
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
            return this.f57752a.equals(cVar.b()) && this.f57753b.equals(cVar.c());
        }
        return false;
    }

    public final int hashCode() {
        return this.f57753b.hashCode() ^ (((CardType.OFFICIAL_MESSAGE_DETAIL_ITEM * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f57752a.hashCode()) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM);
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f57752a + ", priority=" + this.f57753b + "}";
    }
}
