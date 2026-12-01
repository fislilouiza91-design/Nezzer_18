package cq;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nLruDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruDiskCache.kt\ncom/aliexpress/adc/cache/disk/LruDiskCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"})
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final a a;

    @Nullable
    public final w51.a b;

    public b(@NotNull a aVar) {
        Object obj;
        w51.a aVar2;
        File file;
        File file2;
        i.f(aVar, "builder");
        this.a = aVar;
        String strA = aVar.a();
        long jB = aVar.b();
        String strD = aVar.d();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-818755764")) {
            aVar2 = (w51.a) iSurgeon.surgeon$dispatch("-818755764", new Object[]{this, strA, Long.valueOf(jB), strD});
        } else {
            w51.a aVarC = null;
            try {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2121943642")) {
                    file2 = (File) iSurgeon2.surgeon$dispatch("2121943642", new Object[]{this, strA, strD});
                } else {
                    try {
                        file = new File(com.aidc.immortal.a.a.getCacheDir(), strA);
                        try {
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                        } catch (Exception e) {
                            e = e;
                            l.d(strD, e, new Object[0]);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        file = null;
                    }
                    file2 = file;
                }
                if (file2 != null && file2.getUsableSpace() > jB) {
                    aVarC = w51.a.C(file2, 1, 1, jB);
                    obj = Result.constructor-impl(kotlin.l.a);
                    Throwable th = Result.exceptionOrNull-impl(obj);
                    if (th != null) {
                        l.c(strD, String.valueOf(th), new Object[0]);
                    }
                }
            } catch (Throwable th2) {
                obj = Result.constructor-impl(g.a(th2));
            }
            aVar2 = aVarC;
        }
        this.b = aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void a(@Nullable String str, @Nullable byte[] bArr) throws Throwable {
        w51.a.b bVar;
        w51.a.b bVarZ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1526587846")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-1526587846", new Object[]{this, str, bArr})).getClass();
            return;
        }
        if (bArr.length == 0) {
            return;
        }
        w51.a aVar = this.b;
        if (f(aVar)) {
            w51.a.b bVarC = null;
            if (aVar != null) {
                try {
                    try {
                        bVarZ = aVar.z(str);
                    } catch (Throwable th) {
                        th = th;
                        w51.a.k(bVarC);
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    bVar = null;
                    if (bVarC != null) {
                        try {
                            try {
                                bVarC.a();
                            } catch (IOException e2) {
                                l.d("LruCacheProvider", e2, new Object[0]);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bVarC = bVar;
                            w51.a.k(bVarC);
                            throw th;
                        }
                    }
                    l.d("LruCacheProvider", e, new Object[0]);
                    w51.a.k(bVar);
                }
            } else {
                bVarZ = null;
            }
            if (bVarZ == null) {
                w51.a.k((Closeable) null);
                return;
            }
            try {
                bVarC = bVarZ.c(this.a.c());
                bVarC.write(bArr);
                bVarZ.b();
                d();
                w51.a.k(bVarC);
            } catch (Exception e3) {
                w51.a.b bVar2 = bVarC;
                bVarC = bVarZ;
                e = e3;
                bVar = bVar2;
                if (bVarC != null) {
                    bVarC.a();
                }
                l.d("LruCacheProvider", e, new Object[0]);
                w51.a.k(bVar);
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1711171567")) {
            iSurgeon.surgeon$dispatch("-1711171567", new Object[]{this});
            return;
        }
        w51.a aVar = this.b;
        if (f(aVar) && aVar != null) {
            try {
                aVar.r();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final boolean c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1731814302")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1731814302", new Object[]{this, str})).booleanValue();
        }
        w51.a aVar = this.b;
        return f(aVar) && aVar != null && aVar.n(str);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2034444640")) {
            iSurgeon.surgeon$dispatch("2034444640", new Object[]{this});
            return;
        }
        w51.a aVar = this.b;
        if (f(aVar) && aVar != null) {
            try {
                aVar.flush();
            } catch (Exception e) {
                l.d("LruCacheProvider", e, new Object[0]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable] */
    @Nullable
    public final byte[] e(@Nullable String str) throws Throwable {
        InputStream inputStreamF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-858646052")) {
            return (byte[]) iSurgeon.surgeon$dispatch("-858646052", new Object[]{this, str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zBooleanValue = InstrumentAPI.support(iSurgeon2, "368919433") ? ((Boolean) iSurgeon2.surgeon$dispatch("368919433", new Object[]{this})).booleanValue() : true;
        ?? r2 = 0;
        if (zBooleanValue) {
            w51.a aVar = this.b;
            try {
                if (f(aVar)) {
                    try {
                        i.c(aVar);
                        w51.a.d dVarA = aVar.A(str);
                        if (dVarA == null) {
                            w51.a.k((Closeable) null);
                            return null;
                        }
                        inputStreamF = dVarA.f(this.a.c());
                        if (inputStreamF == null) {
                            w51.a.k(inputStreamF);
                            return null;
                        }
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i = inputStreamF.read(bArr);
                                if (i == -1) {
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    w51.a.k(inputStreamF);
                                    return byteArray;
                                }
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                        } catch (Exception e) {
                            e = e;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        inputStreamF = null;
                    } catch (Throwable th) {
                        th = th;
                        w51.a.k((Closeable) r2);
                        throw th;
                    }
                    l.d("LruCacheProvider", e, new Object[0]);
                    w51.a.k(inputStreamF);
                }
            } catch (Throwable th2) {
                th = th2;
                r2 = str;
            }
        }
        return null;
    }

    public final boolean f(w51.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "148037332")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("148037332", new Object[]{this, aVar})).booleanValue();
        }
        return (aVar == null || aVar.isClosed()) ? false : true;
    }

    public final boolean g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "473012692")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("473012692", new Object[]{this, str})).booleanValue();
        }
        if (c(str)) {
            try {
                w51.a aVar = this.b;
                if (aVar != null) {
                    aVar.h0(str);
                }
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }
}
