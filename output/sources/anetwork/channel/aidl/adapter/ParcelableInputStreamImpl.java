package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anetwork.channel.aidl.ParcelableInputStream;
import anetwork.channel.entity.i;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ParcelableInputStreamImpl extends ParcelableInputStream.Stub {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a3.a f4804g = new a3.a(null, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4809e;
    final ReentrantLock lock;
    final Condition newDataArrive;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f4805a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedList<a3.a> f4806b = new LinkedList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4810f = 10000;

    public ParcelableInputStreamImpl() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.newDataArrive = reentrantLock.newCondition();
    }

    public final void a() {
        this.lock.lock();
        try {
            this.f4806b.set(this.f4807c, f4804g).a();
        } finally {
            this.lock.unlock();
        }
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public int available() throws RemoteException {
        if (this.f4805a.get()) {
            throw new RuntimeException("Stream is closed");
        }
        this.lock.lock();
        try {
            int i12 = 0;
            if (this.f4807c != this.f4806b.size()) {
                ListIterator<a3.a> listIterator = this.f4806b.listIterator(this.f4807c);
                while (listIterator.hasNext()) {
                    i12 += listIterator.next().f57c;
                }
                i12 -= this.f4808d;
            }
            return i12;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public void close() throws RemoteException {
        if (this.f4805a.compareAndSet(false, true)) {
            this.lock.lock();
            try {
                for (a3.a aVar : this.f4806b) {
                    if (aVar != f4804g) {
                        aVar.a();
                    }
                }
                this.f4806b.clear();
                this.f4806b = null;
                this.f4807c = -1;
                this.f4808d = -1;
                this.f4809e = 0;
            } finally {
                this.lock.unlock();
            }
        }
    }

    public void init(i iVar, int i12) {
        this.f4809e = i12;
        String str = iVar.f4884m;
        this.f4810f = iVar.f4882k;
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public int length() throws RemoteException {
        return this.f4809e;
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public int read(byte[] bArr) throws RemoteException {
        return readBytes(bArr, 0, bArr.length);
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public int readByte() throws RemoteException {
        byte b12;
        if (this.f4805a.get()) {
            throw new RuntimeException("Stream is closed");
        }
        this.lock.lock();
        while (true) {
            try {
                try {
                    if (this.f4807c == this.f4806b.size() && !this.newDataArrive.await(this.f4810f, TimeUnit.MILLISECONDS)) {
                        close();
                        throw new RuntimeException("await timeout.");
                    }
                    a3.a aVar = this.f4806b.get(this.f4807c);
                    if (aVar == f4804g) {
                        b12 = -1;
                        break;
                    }
                    int i12 = this.f4808d;
                    if (i12 < aVar.f57c) {
                        b12 = aVar.f55a[i12];
                        this.f4808d = i12 + 1;
                        break;
                    }
                    a();
                    this.f4807c++;
                    this.f4808d = 0;
                } catch (InterruptedException unused) {
                    close();
                    throw new RuntimeException("await interrupt");
                }
            } catch (Throwable th2) {
                this.lock.unlock();
                throw th2;
            }
        }
        this.lock.unlock();
        return b12;
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public int readBytes(byte[] bArr, int i12, int i13) throws RemoteException {
        int i14;
        if (this.f4805a.get()) {
            throw new RuntimeException("Stream is closed");
        }
        bArr.getClass();
        if (i12 < 0 || i13 < 0 || (i14 = i13 + i12) > bArr.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.lock.lock();
        int i15 = i12;
        while (i15 < i14) {
            try {
                try {
                    if (this.f4807c == this.f4806b.size() && !this.newDataArrive.await(this.f4810f, TimeUnit.MILLISECONDS)) {
                        close();
                        throw new RuntimeException("await timeout.");
                    }
                    a3.a aVar = this.f4806b.get(this.f4807c);
                    if (aVar == f4804g) {
                        break;
                    }
                    int i16 = aVar.f57c;
                    int i17 = this.f4808d;
                    int i18 = i16 - i17;
                    int i19 = i14 - i15;
                    byte[] bArr2 = aVar.f55a;
                    if (i18 < i19) {
                        System.arraycopy(bArr2, i17, bArr, i15, i18);
                        i15 += i18;
                        a();
                        this.f4807c++;
                        this.f4808d = 0;
                    } else {
                        System.arraycopy(bArr2, i17, bArr, i15, i19);
                        this.f4808d += i19;
                        i15 += i19;
                    }
                } catch (InterruptedException unused) {
                    close();
                    throw new RuntimeException("await interrupt");
                }
            } catch (Throwable th2) {
                this.lock.unlock();
                throw th2;
            }
        }
        this.lock.unlock();
        int i22 = i15 - i12;
        if (i22 > 0) {
            return i22;
        }
        return -1;
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public long skip(int i12) throws RemoteException {
        a3.a aVar;
        this.lock.lock();
        int i13 = 0;
        while (i13 < i12) {
            try {
                if (this.f4807c == this.f4806b.size() || (aVar = this.f4806b.get(this.f4807c)) == f4804g) {
                    break;
                    break;
                }
                int i14 = aVar.f57c;
                int i15 = this.f4808d;
                int i16 = i12 - i13;
                if (i14 - i15 < i16) {
                    i13 += i14 - i15;
                    a();
                    this.f4807c++;
                    this.f4808d = 0;
                } else {
                    this.f4808d = i15 + i16;
                    i13 = i12;
                }
            } catch (Throwable th2) {
                this.lock.unlock();
                throw th2;
            }
        }
        this.lock.unlock();
        return i13;
    }

    public void write(a3.a aVar) {
        if (this.f4805a.get()) {
            return;
        }
        this.lock.lock();
        try {
            this.f4806b.add(aVar);
            this.newDataArrive.signal();
        } finally {
            this.lock.unlock();
        }
    }

    public void writeEnd() {
        write(f4804g);
    }
}
