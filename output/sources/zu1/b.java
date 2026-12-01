package zu1;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements io.reactivex.disposables.b, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedList f75681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f75682b;

    @Override // zu1.a
    public final boolean a(io.reactivex.disposables.b bVar) {
        if (!c(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // zu1.a
    public final boolean b(io.reactivex.disposables.b bVar) {
        if (!this.f75682b) {
            synchronized (this) {
                try {
                    if (!this.f75682b) {
                        LinkedList linkedList = this.f75681a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f75681a = linkedList;
                        }
                        linkedList.add(bVar);
                        return true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    @Override // zu1.a
    public final boolean c(io.reactivex.disposables.b bVar) {
        if (this.f75682b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f75682b) {
                    return false;
                }
                LinkedList linkedList = this.f75681a;
                if (linkedList != null && linkedList.remove(bVar)) {
                    return true;
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (this.f75682b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f75682b) {
                    return;
                }
                this.f75682b = true;
                LinkedList linkedList = this.f75681a;
                ArrayList arrayList = null;
                this.f75681a = null;
                if (linkedList == null) {
                    return;
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    try {
                        ((io.reactivex.disposables.b) it.next()).dispose();
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.a(th2);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th2);
                    }
                }
                if (arrayList != null) {
                    if (arrayList.size() != 1) {
                        throw new CompositeException(arrayList);
                    }
                    throw ExceptionHelper.d((Throwable) arrayList.get(0));
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f75682b;
    }
}
