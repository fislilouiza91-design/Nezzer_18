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
    public static final a3.a f4262g = new a3.a(null, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4267e;
    final ReentrantLock lock;
    final Condition newDataArrive;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f4263a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedList<a3.a> f4264b = new LinkedList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4268f = 10000;

    public ParcelableInputStreamImpl() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.newDataArrive = reentrantLock.newCondition();
    }

    public final void a() {
        this.lock.lock();
        try {
            this.f4264b.set(this.f4265c, f4262g).a();
        } finally {
            this.lock.unlock();
        }
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public int available() throws RemoteException {
        if (this.f4263a.get()) {
            throw new RuntimeException("Stream is closed");
        }
        this.lock.lock();
        try {
            int i10 = 0;
            if (this.f4265c != this.f4264b.size()) {
                ListIterator<a3.a> listIterator = this.f4264b.listIterator(this.f4265c);
                while (listIterator.hasNext()) {
                    i10 += listIterator.next().f16c;
                }
                i10 -= this.f4266d;
            }
            return i10;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public void close() throws RemoteException {
        if (this.f4263a.compareAndSet(false, true)) {
            this.lock.lock();
            try {
                for (a3.a aVar : this.f4264b) {
                    if (aVar != f4262g) {
                        aVar.a();
                    }
                }
                this.f4264b.clear();
                this.f4264b = null;
                this.f4265c = -1;
                this.f4266d = -1;
                this.f4267e = 0;
            } finally {
                this.lock.unlock();
            }
        }
    }

    public void init(i iVar, int i10) {
        this.f4267e = i10;
        String str = iVar.f4342m;
        this.f4268f = iVar.f4340k;
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public int length() throws RemoteException {
        return this.f4267e;
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public int read(byte[] bArr) throws RemoteException {
        return readBytes(bArr, 0, bArr.length);
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public int readByte() throws RemoteException {
        byte b10;
        if (this.f4263a.get()) {
            throw new RuntimeException("Stream is closed");
        }
        this.lock.lock();
        while (true) {
            try {
                try {
                    if (this.f4265c == this.f4264b.size() && !this.newDataArrive.await(this.f4268f, TimeUnit.MILLISECONDS)) {
                        close();
                        throw new RuntimeException("await timeout.");
                    }
                    a3.a aVar = this.f4264b.get(this.f4265c);
                    if (aVar == f4262g) {
                        b10 = -1;
                        break;
                    }
                    int i10 = this.f4266d;
                    if (i10 < aVar.f16c) {
                        b10 = aVar.f14a[i10];
                        this.f4266d = i10 + 1;
                        break;
                    }
                    a();
                    this.f4265c++;
                    this.f4266d = 0;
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
        return b10;
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public int readBytes(byte[] bArr, int i10, int i11) throws RemoteException {
        int i12;
        if (this.f4263a.get()) {
            throw new RuntimeException("Stream is closed");
        }
        bArr.getClass();
        if (i10 < 0 || i11 < 0 || (i12 = i11 + i10) > bArr.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.lock.lock();
        int i13 = i10;
        while (i13 < i12) {
            try {
                try {
                    if (this.f4265c == this.f4264b.size() && !this.newDataArrive.await(this.f4268f, TimeUnit.MILLISECONDS)) {
                        close();
                        throw new RuntimeException("await timeout.");
                    }
                    a3.a aVar = this.f4264b.get(this.f4265c);
                    if (aVar == f4262g) {
                        break;
                    }
                    int i14 = aVar.f16c;
                    int i15 = this.f4266d;
                    int i16 = i14 - i15;
                    int i17 = i12 - i13;
                    byte[] bArr2 = aVar.f14a;
                    if (i16 < i17) {
                        System.arraycopy(bArr2, i15, bArr, i13, i16);
                        i13 += i16;
                        a();
                        this.f4265c++;
                        this.f4266d = 0;
                    } else {
                        System.arraycopy(bArr2, i15, bArr, i13, i17);
                        this.f4266d += i17;
                        i13 += i17;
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
        int i18 = i13 - i10;
        if (i18 > 0) {
            return i18;
        }
        return -1;
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public long skip(int i10) throws RemoteException {
        a3.a aVar;
        this.lock.lock();
        int i11 = 0;
        while (i11 < i10) {
            try {
                if (this.f4265c == this.f4264b.size() || (aVar = this.f4264b.get(this.f4265c)) == f4262g) {
                    break;
                    break;
                }
                int i12 = aVar.f16c;
                int i13 = this.f4266d;
                int i14 = i10 - i11;
                if (i12 - i13 < i14) {
                    i11 += i12 - i13;
                    a();
                    this.f4265c++;
                    this.f4266d = 0;
                } else {
                    this.f4266d = i13 + i14;
                    i11 = i10;
                }
            } catch (Throwable th2) {
                this.lock.unlock();
                throw th2;
            }
        }
        this.lock.unlock();
        return i11;
    }

    public void write(a3.a aVar) {
        if (this.f4263a.get()) {
            return;
        }
        this.lock.lock();
        try {
            this.f4264b.add(aVar);
            this.newDataArrive.signal();
        } finally {
            this.lock.unlock();
        }
    }

    public void writeEnd() {
        write(f4262g);
    }
}
