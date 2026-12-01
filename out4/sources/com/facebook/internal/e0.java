package com.facebook.internal;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.FacebookContentProvider;
import com.facebook.FacebookException;
import com.huawei.hms.api.FailedBinderCallBack;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.UUID;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e0 {

    @NotNull
    public static final e0 a = new e0();

    @Nullable
    public static File b;

    public static final class a {

        @NotNull
        public final UUID a;

        @Nullable
        public final Bitmap b;

        @Nullable
        public final Uri c;

        @NotNull
        public final String d;

        @Nullable
        public final String e;
        public final boolean f;
        public final boolean g;

        public a(@NotNull UUID uuid, @Nullable Bitmap bitmap, @Nullable Uri uri) {
            String strValueOf;
            kotlin.jvm.internal.i.f(uuid, FailedBinderCallBack.CALLER_ID);
            this.a = uuid;
            this.b = bitmap;
            this.c = uri;
            if (uri != null) {
                String scheme = uri.getScheme();
                if ("content".equalsIgnoreCase(scheme)) {
                    this.f = true;
                    String authority = uri.getAuthority();
                    this.g = (authority == null || kotlin.text.t.t(authority, "media", false)) ? false : true;
                } else if (MonitorCacheEvent.CACHE_FILE.equalsIgnoreCase(uri.getScheme())) {
                    this.g = true;
                } else if (!p0.B(uri)) {
                    throw new FacebookException(kotlin.jvm.internal.i.l(scheme, "Unsupported scheme for media Uri : "));
                }
            } else {
                if (bitmap == null) {
                    throw new FacebookException("Cannot share media without a bitmap or Uri set");
                }
                this.g = true;
            }
            String string = !this.g ? null : UUID.randomUUID().toString();
            this.e = string;
            if (this.g) {
                FacebookContentProvider.Companion companion = FacebookContentProvider.INSTANCE;
                String strB = com.facebook.p.b();
                companion.getClass();
                strValueOf = String.format("%s%s/%s/%s", Arrays.copyOf(new Object[]{"content://com.facebook.app.FacebookContentProvider", strB, uuid.toString(), string}, 4));
            } else {
                strValueOf = String.valueOf(uri);
            }
            this.d = strValueOf;
        }
    }

    @JvmStatic
    public static final void a(@Nullable Collection<a> collection) throws FacebookException {
        File fileD;
        InputStream fileInputStream;
        File fileE;
        if (collection.isEmpty()) {
            return;
        }
        if (b == null && (fileE = e()) != null) {
            kotlin.io.d.a(fileE);
        }
        File fileE2 = e();
        if (fileE2 != null) {
            fileE2.mkdirs();
        }
        ArrayList<File> arrayList = new ArrayList();
        try {
            for (a aVar : collection) {
                if (aVar.g && (fileD = d(aVar.a, aVar.e, true)) != null) {
                    arrayList.add(fileD);
                    Bitmap bitmap = aVar.b;
                    e0 e0Var = a;
                    if (bitmap != null) {
                        e0Var.getClass();
                        FileOutputStream fileOutputStream = new FileOutputStream(fileD);
                        try {
                            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                            p0.d(fileOutputStream);
                        } catch (Throwable th) {
                            p0.d(fileOutputStream);
                            throw th;
                        }
                    } else {
                        Uri uri = aVar.c;
                        if (uri != null) {
                            boolean z = aVar.f;
                            e0Var.getClass();
                            FileOutputStream fileOutputStream2 = new FileOutputStream(fileD);
                            if (z) {
                                fileInputStream = com.facebook.p.a().getContentResolver().openInputStream(uri);
                            } else {
                                try {
                                    fileInputStream = new FileInputStream(uri.getPath());
                                } catch (Throwable th2) {
                                    p0.d(fileOutputStream2);
                                    throw th2;
                                }
                            }
                            p0.j(fileInputStream, fileOutputStream2);
                            p0.d(fileOutputStream2);
                        } else {
                            continue;
                        }
                    }
                }
            }
        } catch (IOException e) {
            kotlin.jvm.internal.i.l(e, "Got unexpected exception:");
            for (File file : arrayList) {
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
            }
            throw new FacebookException(e);
        }
    }

    @JvmStatic
    @NotNull
    public static final a b(@NotNull UUID uuid, @NotNull Bitmap bitmap) {
        kotlin.jvm.internal.i.f(uuid, FailedBinderCallBack.CALLER_ID);
        kotlin.jvm.internal.i.f(bitmap, "attachmentBitmap");
        return new a(uuid, bitmap, null);
    }

    @JvmStatic
    @NotNull
    public static final a c(@NotNull UUID uuid, @NotNull Uri uri) {
        kotlin.jvm.internal.i.f(uuid, FailedBinderCallBack.CALLER_ID);
        kotlin.jvm.internal.i.f(uri, "attachmentUri");
        return new a(uuid, null, uri);
    }

    @JvmStatic
    @Nullable
    public static final File d(@NotNull UUID uuid, @Nullable String str, boolean z) throws IOException {
        kotlin.jvm.internal.i.f(uuid, FailedBinderCallBack.CALLER_ID);
        File fileF = f(uuid, z);
        if (fileF == null) {
            return null;
        }
        try {
            return new File(fileF, URLEncoder.encode(str, "UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final synchronized File e() {
        try {
            if (b == null) {
                b = new File(com.facebook.p.a().getCacheDir(), "com.facebook.NativeAppCallAttachmentStore.files");
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    @JvmStatic
    @Nullable
    public static final File f(@NotNull UUID uuid, boolean z) {
        kotlin.jvm.internal.i.f(uuid, FailedBinderCallBack.CALLER_ID);
        if (b == null) {
            return null;
        }
        File file = new File(b, uuid.toString());
        if (z && !file.exists()) {
            file.mkdirs();
        }
        return file;
    }
}
