package io.reactivex.disposables;

import io.reactivex.annotations.NonNull;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.e;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements b, zu1.a {
    public e<b> a;
    public volatile boolean b;

    public static void e(e eVar) {
        if (eVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : eVar.d) {
            if (obj instanceof b) {
                try {
                    ((b) obj).dispose();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.a(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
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
        if (!this.b) {
            synchronized (this) {
                try {
                    if (!this.b) {
                        e<b> eVar = this.a;
                        if (eVar == null) {
                            eVar = new e<>();
                            int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(15));
                            eVar.a = iNumberOfLeadingZeros - 1;
                            eVar.c = (int) (0.75f * iNumberOfLeadingZeros);
                            eVar.d = new Object[iNumberOfLeadingZeros];
                            this.a = eVar;
                        }
                        eVar.a(bVar);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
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
        if (this.b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return false;
                }
                e<b> eVar = this.a;
                if (eVar != null) {
                    b[] bVarArr = eVar.d;
                    int i = eVar.a;
                    int iHashCode = bVar.hashCode() * (-1640531527);
                    int i2 = (iHashCode ^ (iHashCode >>> 16)) & i;
                    b bVar3 = bVarArr[i2];
                    if (bVar3 != null) {
                        if (bVar3.equals(bVar)) {
                            eVar.b(i2, i, bVarArr);
                        } else {
                            do {
                                i2 = (i2 + 1) & i;
                                bVar2 = bVarArr[i2];
                                if (bVar2 == null) {
                                }
                            } while (!bVar2.equals(bVar));
                            eVar.b(i2, i, bVarArr);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                e<b> eVar = this.a;
                this.a = null;
                e(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (this.b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                this.b = true;
                e<b> eVar = this.a;
                this.a = null;
                e(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int f() {
        if (this.b) {
            return 0;
        }
        synchronized (this) {
            try {
                if (this.b) {
                    return 0;
                }
                e<b> eVar = this.a;
                return eVar != null ? eVar.b : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.b;
    }
}
