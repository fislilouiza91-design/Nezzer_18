package p5;

import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import o5.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static File f15274b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LruCache<String, byte[]> f15275a = new LruCache<>(50);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f15276a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static b f15277b = null;
    }

    public static b d() {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-939521298")) {
            return (b) iSurgeon.surgeon$dispatch("-939521298", new Object[0]);
        }
        return (!AHEngine.y() || (bVar = a.f15277b) == null) ? a.f15276a : bVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static void i(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1478649767")) {
            iSurgeon.surgeon$dispatch("1478649767", new Object[]{bVar});
        } else if (a.f15277b == null) {
            a.f15277b = bVar;
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1589584893")) {
            iSurgeon.surgeon$dispatch("1589584893", new Object[]{this});
            return;
        }
        synchronized (this.f15275a) {
            this.f15275a.evictAll();
        }
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1261162954") ? (String) iSurgeon.surgeon$dispatch("1261162954", new Object[]{this}) : "aheTemplate/";
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1312933245")) {
            return (String) iSurgeon.surgeon$dispatch("-1312933245", new Object[]{this});
        }
        File file = f15274b;
        return file == null ? CodeInputView.EMPTY_TEXT : file.getAbsolutePath();
    }

    public final void e(@NonNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "873457539")) {
            iSurgeon.surgeon$dispatch("873457539", new Object[]{this, context});
            return;
        }
        if (context == null) {
            b5.b.c("AEHybridX_File", "AHEFileManager", "context is null");
        }
        File file = f15274b;
        if (file == null || !file.exists()) {
            File file2 = new File(context.getFilesDir(), "aeHybrid/");
            f15274b = file2;
            if (file2.exists() || f15274b.mkdirs()) {
                return;
            }
            f15274b.mkdirs();
        }
    }

    public final byte[] f(String str, AHERuntimeContext aHERuntimeContext) {
        ArrayList arrayList;
        byte[] bArrB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1019512567")) {
            return (byte[]) iSurgeon.surgeon$dispatch("1019512567", new Object[]{this, str, aHERuntimeContext});
        }
        long jNanoTime = System.nanoTime();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            synchronized (this.f15275a) {
                try {
                    bArrB = this.f15275a.get(str);
                    if (bArrB == null || bArrB.length == 0) {
                        bArrB = e.b(str);
                        if (bArrB != null && bArrB.length > 0) {
                            this.f15275a.put(str, bArrB);
                        }
                    }
                    j(System.nanoTime() - jNanoTime, "Template_Read");
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return bArrB;
        } catch (IOException e10) {
            if (aHERuntimeContext == null || aHERuntimeContext.f() == null || (arrayList = aHERuntimeContext.f().f5156c) == null) {
                return null;
            }
            h.a aVar = new h.a("Template", "Template_Read", 60020);
            if (e10 instanceof FileNotFoundException) {
                aVar.f5163e = android.taobao.windvane.embed.a.c("fileNotFound ", str);
            } else {
                aVar.f5163e = n4.a.a(e10);
            }
            arrayList.add(aVar);
            return null;
        }
    }

    public final void g(String str, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1288820592")) {
            iSurgeon.surgeon$dispatch("-1288820592", new Object[]{this, str, bArr});
            return;
        }
        if (TextUtils.isEmpty(str) || bArr == null) {
            return;
        }
        synchronized (this.f15275a) {
            try {
                if (this.f15275a.get(str) != null) {
                    return;
                }
                this.f15275a.put(str, bArr);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean h(String str, byte[] bArr) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-386651538")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-386651538", new Object[]{this, str, bArr})).booleanValue();
        }
        long jNanoTime = System.nanoTime();
        boolean zE = e.e(str, bArr);
        if (zE) {
            j(System.nanoTime() - jNanoTime, "Template_Write");
        }
        return zE;
    }

    public final void j(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397229197")) {
            iSurgeon.surgeon$dispatch("397229197", new Object[]{this, str, Long.valueOf(j10)});
        } else {
            AHEAppMonitor.l(2, "AEHybridX_File", "Template", str, null, AHEAppMonitor.c(j10), j10);
        }
    }
}
