package androidx.p004work.multiprocess;

import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.p004work.impl.utils.futures.SettableFuture;
import java.util.NoSuchElementException;
import yj1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class RemoteCallback extends IWorkManagerImplCallback.Stub {
    private IBinder mBinder = null;
    private final SettableFuture<byte[]> mFuture = SettableFuture.create();
    private final IBinder.DeathRecipient mRecipient = new DeathRecipient(this);

    public static class DeathRecipient implements IBinder.DeathRecipient {
        private final RemoteCallback mCallback;

        public DeathRecipient(@NonNull RemoteCallback remoteCallback) {
            this.mCallback = remoteCallback;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            this.mCallback.onFailure("Binder died");
        }
    }

    private void unlinkToDeath() {
        IBinder iBinder = this.mBinder;
        if (iBinder != null) {
            try {
                iBinder.unlinkToDeath(this.mRecipient, 0);
            } catch (NoSuchElementException unused) {
            }
        }
    }

    @NonNull
    public a<byte[]> getFuture() {
        return this.mFuture;
    }

    @Override // androidx.p004work.multiprocess.IWorkManagerImplCallback
    public void onFailure(@NonNull String str) {
        onFailure(new RuntimeException(str));
    }

    public void onRequestCompleted() {
    }

    @Override // androidx.p004work.multiprocess.IWorkManagerImplCallback
    public void onSuccess(@NonNull byte[] bArr) throws RemoteException {
        this.mFuture.set(bArr);
        unlinkToDeath();
        onRequestCompleted();
    }

    public void setBinder(@NonNull IBinder iBinder) {
        this.mBinder = iBinder;
        try {
            iBinder.linkToDeath(this.mRecipient, 0);
        } catch (RemoteException e10) {
            onFailure(e10);
        }
    }

    private void onFailure(@NonNull Throwable th2) {
        this.mFuture.setException(th2);
        unlinkToDeath();
        onRequestCompleted();
    }
}
