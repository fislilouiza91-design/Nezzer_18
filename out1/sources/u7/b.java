package u7;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import aq0.a0;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.app.AEApp;
import com.aliexpress.framework.init.image.OkHttpClient3Factory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f16427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<String, Typeface> f16428b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f16429c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f16430d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f16431e;

    public static final class a<T> implements d61.f.a<l> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f16433b;

        public a(Context context) {
            this.f16433b = context;
        }

        /* JADX WARN: Code duplicated, block: B:35:0x00a1 A[PHI: r2
          0x00a1: PHI (r2v5 java.io.FileOutputStream) = (r2v7 java.io.FileOutputStream), (r2v8 java.io.FileOutputStream) binds: [B:37:0x00ac, B:34:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
        public final Object run(d61.f.b bVar) throws Throwable {
            File externalCacheDir;
            String path;
            b bVar2 = b.this;
            Context context = this.f16433b;
            String strF = bVar2.f();
            String strG = b.this.g();
            if (context != null && (externalCacheDir = context.getExternalCacheDir()) != null && (path = externalCacheDir.getPath()) != null) {
                File file = new File(a0.b(m0.b.a(path), File.separator, "remoteFont"), strG);
                if (file.exists()) {
                    file.delete();
                }
                file.mkdirs();
                boolean zL = t.l(strF, ".ttf", true);
                File file2 = zL ? new File(file, strG.concat(".ttf")) : new File(file, strG.concat(".zip"));
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        y.a aVar = new y.a();
                        aVar.g(strF);
                        d0 d0VarExecute = new OkHttpClient3Factory().d().a(aVar.b()).execute();
                        if (d0VarExecute.h()) {
                            e0 e0Var = d0VarExecute.h;
                            byte[] bArrF = e0Var != null ? e0Var.f() : null;
                            if (bArrF != null) {
                                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                                try {
                                    fileOutputStream2.write(bArrF);
                                    bVar2.v();
                                    fileOutputStream = fileOutputStream2;
                                } catch (Exception e10) {
                                    e = e10;
                                    fileOutputStream = fileOutputStream2;
                                    bVar2.u(e.getMessage());
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStream = fileOutputStream2;
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    throw th;
                                }
                            }
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
                if (file2.exists()) {
                    if (zL) {
                        bVar2.t(context, true);
                    } else {
                        try {
                            String path2 = file.getPath();
                            i.b(path2, "fontFamilyDir.path");
                            bVar2.w(context, file2, path2);
                        } catch (Exception e12) {
                            bVar2.u(e12.getMessage());
                        }
                    }
                }
                bVar2.f16427a = false;
            }
            return l.a;
        }
    }

    /* JADX INFO: renamed from: u7.b$b, reason: collision with other inner class name */
    public static final class RunnableC0207b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f16435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AEApp f16436c;

        /* JADX INFO: renamed from: u7.b$b$a */
        public static final class a implements zg0.c {
            public a() {
            }

            public final void onConfigUpdate(String str, Map<String, String> map) {
                RunnableC0207b runnableC0207b;
                String str2;
                String str3;
                if (map == null || (str3 = map.get((str2 = (runnableC0207b = RunnableC0207b.this).f16435b))) == null) {
                    return;
                }
                b.this.getClass();
                b.s(runnableC0207b.f16436c, str2, str3);
            }
        }

        public RunnableC0207b(String str, AEApp aEApp) {
            this.f16435b = str;
            this.f16436c = aEApp;
        }

        @Override // java.lang.Runnable
        public final void run() {
            zg0.a.c("custom_font_config", new a());
        }
    }

    public static boolean a(b bVar, Context context) {
        LinkedHashMap linkedHashMapH;
        if (bVar.l()) {
            if (!bVar.f16428b.isEmpty()) {
                return true;
            }
            if (bVar.e() && !bVar.f16427a && (linkedHashMapH = bVar.h(context)) != null) {
                Iterator it = linkedHashMapH.entrySet().iterator();
                while (it.hasNext()) {
                    File file = (File) ((Map.Entry) it.next()).getValue();
                    if (!file.exists() || file.length() == 0) {
                        bVar.t(context, false);
                        return false;
                    }
                }
                bVar.q(context, (File) linkedHashMapH.get(bVar.j()), bVar.j());
                return true;
            }
        }
        return false;
    }

    public static int d(int i10) {
        if (i10 == 0) {
            return 0;
        }
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                i11 = 3;
                if (i10 != 3) {
                    return 0;
                }
            }
        }
        return i11;
    }

    @Nullable
    public static String n(@Nullable AEApp aEApp, @NotNull String str) {
        i.g(str, "spName");
        SharedPreferences sharedPreferences = aEApp != null ? aEApp.getSharedPreferences("CustomFontSPConfig", 0) : null;
        if (sharedPreferences != null) {
            return sharedPreferences.getString(str, null);
        }
        return null;
    }

    public static void s(@Nullable AEApp aEApp, @NotNull String str, @NotNull String str2) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        i.g(str, "spName");
        if (aEApp == null || (sharedPreferences = aEApp.getSharedPreferences("CustomFontSPConfig", 0)) == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public abstract void b(@NotNull ArrayList arrayList);

    public void c(@Nullable Context context) {
        LinkedHashMap linkedHashMapH;
        if (context == null || !l() || this.f16427a || (linkedHashMapH = h(context)) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMapH.entrySet()) {
            String str = (String) entry.getKey();
            File file = (File) entry.getValue();
            if (file.exists() && file.length() > 0) {
                linkedHashMap.put(str, file);
            }
        }
        int size = linkedHashMap.size();
        ArrayList arrayList = this.f16430d;
        if (arrayList.isEmpty()) {
            b(arrayList);
        }
        if (size == arrayList.size()) {
            return;
        }
        this.f16427a = true;
        d61.e.b().b(new a(context));
    }

    public abstract boolean e();

    @NotNull
    public abstract String f();

    @NotNull
    public abstract String g();

    public final LinkedHashMap h(Context context) {
        File externalCacheDir;
        String path;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (context == null || (externalCacheDir = context.getExternalCacheDir()) == null || (path = externalCacheDir.getPath()) == null) {
            return null;
        }
        StringBuilder sbA = m0.b.a(path);
        String str = File.separator;
        sbA.append(str);
        sbA.append("remoteFont");
        sbA.append(str);
        sbA.append(g());
        File file = new File(sbA.toString());
        ArrayList arrayList = this.f16430d;
        if (arrayList.isEmpty()) {
            b(arrayList);
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (arrayList.isEmpty()) {
                b(arrayList);
            }
            String str2 = (String) arrayList.get(i10);
            linkedHashMap.put(str2, new File(file.getPath(), str2));
        }
        return linkedHashMap;
    }

    @NotNull
    public abstract String i();

    @NotNull
    public abstract String j();

    @Nullable
    public final String k(@NotNull String str) {
        i.g(str, "key");
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        if (aEApp == null) {
            return null;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0207b(str, aEApp), 5000L);
        return n(aEApp, str);
    }

    public final boolean l() {
        if (this.f16431e == null) {
            String strK = k(m());
            this.f16431e = strK != null ? Boolean.valueOf(strK.equals("true")) : Boolean.TRUE;
        }
        Boolean bool = this.f16431e;
        if (bool != null) {
            return bool.booleanValue();
        }
        i.m();
        throw null;
    }

    @NotNull
    public abstract String m();

    @Nullable
    public abstract Typeface o(@Nullable Context context, int i10, @NotNull String str);

    @Nullable
    public final Typeface p(@Nullable Context context, int i10, @NotNull String str) {
        File externalCacheDir;
        String path;
        i.g(str, "fontName");
        int iD = d(i10);
        ConcurrentHashMap<String, Typeface> concurrentHashMap = this.f16428b;
        Typeface typeface = concurrentHashMap.get(str);
        if (typeface == null) {
            if (context == null || (externalCacheDir = context.getExternalCacheDir()) == null || (path = externalCacheDir.getPath()) == null) {
                return null;
            }
            StringBuilder sbA = m0.b.a(path);
            String str2 = File.separator;
            sbA.append(str2);
            sbA.append("remoteFont");
            sbA.append(str2);
            sbA.append(g());
            q(context, new File(new File(sbA.toString()).getPath(), str), str);
            typeface = concurrentHashMap.get(str);
        }
        if (typeface == null || typeface.equals(Typeface.DEFAULT)) {
            return null;
        }
        try {
            return Typeface.create(typeface, iD);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void q(Context context, File file, String str) {
        Typeface typefaceCreateFromFile;
        ReentrantLock reentrantLock = this.f16429c;
        reentrantLock.lock();
        ConcurrentHashMap<String, Typeface> concurrentHashMap = this.f16428b;
        try {
            if (concurrentHashMap.get(str) == null) {
                if (file == null || !file.exists()) {
                    concurrentHashMap.put(str, Typeface.DEFAULT);
                } else {
                    try {
                        typefaceCreateFromFile = Typeface.createFromFile(file);
                    } catch (Exception e10) {
                        String message = e10.getMessage();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (message == null) {
                            message = CodeInputView.EMPTY_TEXT;
                        }
                        linkedHashMap.put("error", message);
                        linkedHashMap.put("fontFamily", g());
                        linkedHashMap.put("biz", "remoteFont");
                        ke.i.t("InitFontTak", "TypeFace_LOAD_ERROR", linkedHashMap);
                        t(context, false);
                        typefaceCreateFromFile = null;
                    }
                    if (typefaceCreateFromFile != null) {
                        concurrentHashMap.put(str, typefaceCreateFromFile);
                    } else {
                        concurrentHashMap.put(str, Typeface.DEFAULT);
                    }
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public abstract boolean r();

    public abstract void t(@Nullable Context context, boolean z10);

    public final void u(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        linkedHashMap.put("error", str);
        linkedHashMap.put("fontFamily", g());
        linkedHashMap.put("biz", "remoteFont");
        ke.i.t("InitFontTak", "TypeFace_DOWNLOAD_ERROR", linkedHashMap);
    }

    public final void v() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("fontFamily", g());
        linkedHashMap.put("biz", "remoteFont");
        ke.i.t("InitFontTak", "TypeFace_DOWNLOAD_SUCCESS", linkedHashMap);
    }

    public final void w(Context context, File file, String str) throws IOException {
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        while (nextEntry != null) {
            try {
                try {
                    if (nextEntry.isDirectory()) {
                        zipInputStream.closeEntry();
                    } else {
                        File file2 = new File(str, nextEntry.getName());
                        if (!file2.exists()) {
                            kotlin.io.a.a(zipInputStream, new FileOutputStream(file2), AHEWidgetNode.AHE_WIDGET_NODE_IS_PRE_RENDERED);
                        }
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    }
                } catch (Exception e10) {
                    u(e10.getMessage());
                }
            } catch (Throwable th2) {
                zipInputStream.closeEntry();
                throw th2;
            }
        }
        try {
            zipInputStream.close();
        } catch (Exception unused) {
        }
        t(context, true);
    }
}
