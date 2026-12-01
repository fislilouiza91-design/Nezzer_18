package o40;

import android.taobao.windvane.extra.uc.v;
import com.alibaba.global.payment.ui.viewholder2.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.component.monitor.PLogger;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final l a = new l();

    @NotNull
    public static final AtomicReference<List<String>> b;

    static {
        AtomicReference<List<String>> atomicReference = new AtomicReference<>(com.aliexpress.android.aesearch.category.module.categorynav.d.b());
        b = atomicReference;
        List<String> list = atomicReference.get();
        if (list != null) {
            list.add("\n# Launch Session: " + PLogger.a.j() + '\n');
        }
        List<String> list2 = atomicReference.get();
        if (list2 == null) {
            return;
        }
        list2.add("\n# App Version: " + ((Object) wa0.b.c()) + ' ' + wa0.b.b() + " \n");
    }

    public static kotlin.l a(List list, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-732271523")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-732271523", new Object[]{list, eVar});
        }
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication != null) {
            try {
                File file = new File(baseInitApplication.getExternalFilesDir(PerformanceApi.NAME), "HomePerfLog.txt");
                if (file.length() <= 5242880 || file.delete()) {
                    h hVar = h.a;
                    String strC0 = j.a.c0();
                    if (hVar.c()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(strC0);
                        sb.append(": ");
                        sb.append("Write to file " + ((Object) file.getAbsolutePath()) + ", " + file.length() + " bytes now");
                        System.out.println((Object) sb.toString());
                        if (hVar.d()) {
                            hVar.a().add("Write to file " + ((Object) file.getAbsolutePath()) + ", " + file.length() + " bytes now");
                        }
                    }
                    FileOutputStream fileOutputStreamD = a.d(file);
                    try {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            Charset charset = kotlin.text.d.b;
                            if (str == null) {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                            }
                            byte[] bytes = str.getBytes(charset);
                            kotlin.jvm.internal.i.e(bytes, "(this as java.lang.String).getBytes(charset)");
                            fileOutputStreamD.write(bytes);
                        }
                        kotlin.l lVar = kotlin.l.a;
                        kotlin.io.b.a(fileOutputStreamD, (Throwable) null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            kotlin.io.b.a(fileOutputStreamD, th);
                            throw th2;
                        }
                    }
                }
            } catch (Exception e) {
                h hVar2 = h.a;
                String strC1 = j.a.c0();
                if (hVar2.c()) {
                    StringBuilder sbB = v.b(strC1, ": ");
                    sbB.append(kotlin.jvm.internal.i.l(e, "onSaveToFile fail "));
                    System.out.println((Object) sbB.toString());
                    if (hVar2.d()) {
                        hVar2.a().add(kotlin.jvm.internal.i.l(e, "onSaveToFile fail "));
                    }
                }
            }
        }
        return kotlin.l.a;
    }

    public final void b(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "834486556")) {
            iSurgeon.surgeon$dispatch("834486556", new Object[]{this, list});
        } else {
            if (list.isEmpty()) {
                return;
            }
            d61.e.b().b(new d1(list));
        }
    }

    public final void c(@Nullable ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2034865780")) {
            iSurgeon.surgeon$dispatch("2034865780", new Object[]{this, "HomeLoadFlow", arrayList});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-255078398")) {
            iSurgeon2.surgeon$dispatch("-255078398", new Object[]{this, arrayList});
            return;
        }
        AtomicReference<List<String>> atomicReference = b;
        List<String> list = atomicReference.get();
        if (list != null) {
            list.addAll(arrayList);
        }
        List<String> andSet = atomicReference.getAndSet(Collections.synchronizedList(new ArrayList()));
        l lVar = a;
        if (andSet != null) {
            lVar.b(andSet);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2019284218")) {
            iSurgeon3.surgeon$dispatch("-2019284218", new Object[]{lVar});
            return;
        }
        List<String> andSet2 = atomicReference.getAndSet(new ArrayList());
        if (andSet2 == null) {
            return;
        }
        lVar.b(andSet2);
    }

    public final FileOutputStream d(File file) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "746537828")) {
            return (FileOutputStream) iSurgeon.surgeon$dispatch("746537828", new Object[]{this, file, Boolean.TRUE});
        }
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                throw new IOException("File '" + file + "' could not be created");
            }
        } else {
            if (file.isDirectory()) {
                throw new IOException("File '" + file + "' exists but is a directory");
            }
            if (!file.canWrite()) {
                throw new IOException("File '" + file + "' cannot be written to");
            }
        }
        return new FileOutputStream(file, true);
    }
}
