package com.aliexpress.aepageflash.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a d = new a();
    public cf1.b a;
    public final File b;
    public final long c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final f a(@Nullable File file, long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "557881308")) {
                return (f) iSurgeon.surgeon$dispatch("557881308", new Object[]{this, file, Long.valueOf(j)});
            }
            if (file.isDirectory() || file.mkdirs()) {
                return new f(file, j);
            }
            return null;
        }
    }

    public f(@NotNull File file, long j) {
        this.b = file;
        this.c = j;
    }

    public final synchronized void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        try {
            if (InstrumentAPI.support(iSurgeon, "-1620973529")) {
                iSurgeon.surgeon$dispatch("-1620973529", new Object[]{this});
                return;
            }
            try {
                cf1.b bVarC = c();
                if (bVarC != null) {
                    bVarC.close();
                    cf1.d.a(bVarC.a);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            e();
        } catch (Throwable th) {
            e();
            throw th;
        }
    }

    @Nullable
    public final File b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1287517819")) {
            return (File) iSurgeon.surgeon$dispatch("-1287517819", new Object[]{this, str});
        }
        try {
            cf1.b bVarC = c();
            cf1.b.e eVarR = bVarC != null ? bVarC.r(str) : null;
            if (eVarR != null) {
                return eVarR.a[0];
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public final synchronized cf1.b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "570461966")) {
            return (cf1.b) iSurgeon.surgeon$dispatch("570461966", new Object[]{this});
        }
        if (this.a == null) {
            this.a = cf1.b.y(this.b, this.c);
        }
        return this.a;
    }

    public final synchronized void d(@Nullable String str, @NotNull CacheItem cacheItem) {
        cf1.b.c cVarK;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-601686377")) {
            iSurgeon.surgeon$dispatch("-601686377", new Object[]{this, str, cacheItem});
            return;
        }
        i.f(cacheItem, "item");
        try {
            cf1.b bVarC = c();
            if ((bVarC != null ? bVarC.r(str) : null) != null) {
                return;
            }
            if (bVarC == null || (cVarK = bVarC.k(str)) == null) {
                throw new IllegalStateException("Had two simultaneous puts for: " + str);
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(cVarK.c());
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
                objectOutputStream.writeObject(cacheItem);
                objectOutputStream.close();
                fileOutputStream.close();
                cf1.b.f(cVarK.d, cVarK, true);
                cVarK.c = true;
                cVarK.b();
            } catch (Throwable th) {
                cVarK.b();
                throw th;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public final synchronized void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1618038048")) {
            iSurgeon.surgeon$dispatch("1618038048", new Object[]{this});
        } else {
            this.a = null;
        }
    }
}
