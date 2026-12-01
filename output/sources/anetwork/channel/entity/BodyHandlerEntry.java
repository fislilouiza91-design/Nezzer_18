package anetwork.channel.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import anet.channel.request.BodyEntry;
import anetwork.channel.aidl.ParcelableBodyHandler;
import anetwork.channel.aidl.adapter.ParcelableBodyHandlerWrapper;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class BodyHandlerEntry implements BodyEntry {
    public static final Parcelable.Creator<BodyHandlerEntry> CREATOR = new a();
    ParcelableBodyHandler bodyHandler;

    public static class a implements Parcelable.Creator<BodyHandlerEntry> {
        @Override // android.os.Parcelable.Creator
        public final BodyHandlerEntry createFromParcel(Parcel parcel) {
            BodyHandlerEntry bodyHandlerEntry = new BodyHandlerEntry((a) null);
            bodyHandlerEntry.bodyHandler = ParcelableBodyHandler.Stub.asInterface(parcel.readStrongBinder());
            return bodyHandlerEntry;
        }

        @Override // android.os.Parcelable.Creator
        public final BodyHandlerEntry[] newArray(int i12) {
            return new BodyHandlerEntry[i12];
        }
    }

    public /* synthetic */ BodyHandlerEntry(a aVar) {
        this();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // anet.channel.request.BodyEntry
    public String getContentType() {
        return null;
    }

    @Override // anet.channel.request.BodyEntry
    public int writeTo(OutputStream outputStream) throws IOException {
        try {
            a3.a aVarA = a3.b.a.f62a.a(2048);
            byte[] bArr = aVarA.f55a;
            int i12 = 0;
            while (!this.bodyHandler.isCompleted()) {
                int i13 = this.bodyHandler.read(bArr);
                outputStream.write(bArr, 0, i13);
                i12 += i13;
            }
            aVarA.a();
            return i12;
        } catch (RemoteException e12) {
            throw new IOException("RemoteException", e12);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        parcel.writeStrongInterface(this.bodyHandler);
    }

    public BodyHandlerEntry(anetwork.channel.b bVar) {
        this.bodyHandler = null;
        this.bodyHandler = new ParcelableBodyHandlerWrapper(bVar);
    }

    private BodyHandlerEntry() {
        this.bodyHandler = null;
    }
}
