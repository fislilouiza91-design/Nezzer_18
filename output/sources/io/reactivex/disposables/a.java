package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.e;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements b, zu1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e<b> f56066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f56067b;

    public static void e(e eVar) {
        if (eVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : eVar.f56439d) {
            if (obj instanceof b) {
                try {
                    ((b) obj).dispose();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.a(th2);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th2);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw ExceptionHelper.d((Throwable) arrayList.get(0));
        }
    }

    @Override // zu1.a
    public final boolean a(@NonNull b bVar) {
        if (!c(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [T[], java.lang.Object[]] */
    @Override // zu1.a
    public final boolean b(@NonNull b bVar) {
        io.reactivex.internal.functions.a.b(bVar, "disposable is null");
        if (!this.f56067b) {
            synchronized (this) {
                try {
                    if (!this.f56067b) {
                        e<b> eVar = this.f56066a;
                        if (eVar == null) {
                            eVar = new e<>();
                            int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(15));
                            eVar.f56436a = iNumberOfLeadingZeros - 1;
                            eVar.f56438c = (int) (0.75f * iNumberOfLeadingZeros);
                            eVar.f56439d = new Object[iNumberOfLeadingZeros];
                            this.f56066a = eVar;
                        }
                        eVar.a(bVar);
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
    public final boolean c(@NonNull b bVar) {
        b bVar2;
        io.reactivex.internal.functions.a.b(bVar, "disposables is null");
        if (this.f56067b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f56067b) {
                    return false;
                }
                e<b> eVar = this.f56066a;
                if (eVar != null) {
                    b[] bVarArr = eVar.f56439d;
                    int i12 = eVar.f56436a;
                    int iHashCode = bVar.hashCode() * (-1640531527);
                    int i13 = (iHashCode ^ (iHashCode >>> 16)) & i12;
                    b bVar3 = bVarArr[i13];
                    if (bVar3 != null) {
                        if (bVar3.equals(bVar)) {
                            eVar.b(i13, i12, bVarArr);
                        } else {
                            do {
                                i13 = (i13 + 1) & i12;
                                bVar2 = bVarArr[i13];
                                if (bVar2 == null) {
                                }
                            } while (!bVar2.equals(bVar));
                            eVar.b(i13, i12, bVarArr);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d() {
        if (this.f56067b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f56067b) {
                    return;
                }
                e<b> eVar = this.f56066a;
                this.f56066a = null;
                e(eVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (this.f56067b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f56067b) {
                    return;
                }
                this.f56067b = true;
                e<b> eVar = this.f56066a;
                this.f56066a = null;
                e(eVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final int f() {
        if (this.f56067b) {
            return 0;
        }
        synchronized (this) {
            try {
                if (this.f56067b) {
                    return 0;
                }
                e<b> eVar = this.f56066a;
                return eVar != null ? eVar.f56437b : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f56067b;
    }
}
