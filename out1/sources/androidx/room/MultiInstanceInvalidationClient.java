package androidx.room;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class MultiInstanceInvalidationClient {

    /* JADX INFO: renamed from: androidx.room.MultiInstanceInvalidationClient$1, reason: invalid class name */
    public class AnonymousClass1 extends IMultiInstanceInvalidationCallback.Stub {
        public AnonymousClass1() {
        }

        @Override // androidx.room.IMultiInstanceInvalidationCallback
        public void onInvalidation(String[] strArr) {
            MultiInstanceInvalidationClient.this.getClass();
            throw null;
        }
    }
}
