package com.soundcloud.android.crop;

import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.taobao.accs.data.Message;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i {

    public static class a extends k.a implements Runnable {
        public final CropImageActivity a;
        public final ProgressDialog b;
        public final Runnable c;
        public final Handler d;
        public final RunnableC0050a e = new RunnableC0050a();

        /* JADX INFO: renamed from: com.soundcloud.android.crop.i$a$a, reason: collision with other inner class name */
        public class RunnableC0050a implements Runnable {
            public RunnableC0050a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                aVar.a.removeLifeCycleListener(aVar);
                ProgressDialog progressDialog = aVar.b;
                if (progressDialog.getWindow() != null) {
                    progressDialog.dismiss();
                }
            }
        }

        public a(CropImageActivity cropImageActivity, Runnable runnable, ProgressDialog progressDialog, Handler handler) {
            this.a = cropImageActivity;
            this.b = progressDialog;
            this.c = runnable;
            cropImageActivity.addLifeCycleListener(this);
            this.d = handler;
        }

        @Override // com.soundcloud.android.crop.k.b
        public final void a() {
            this.b.hide();
        }

        @Override // com.soundcloud.android.crop.k.b
        public final void b() {
            RunnableC0050a runnableC0050a = this.e;
            runnableC0050a.run();
            this.d.removeCallbacks(runnableC0050a);
        }

        @Override // com.soundcloud.android.crop.k.b
        public final void c() {
            this.b.show();
        }

        @Override // java.lang.Runnable
        public final void run() {
            RunnableC0050a runnableC0050a = this.e;
            Handler handler = this.d;
            try {
                this.c.run();
            } finally {
                handler.post(runnableC0050a);
            }
        }
    }

    public static void a(@Nullable Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable unused) {
        }
    }

    @Nullable
    public static File b(CropImageActivity cropImageActivity, ContentResolver contentResolver, Uri uri) {
        Cursor cursorQuery;
        Throwable th;
        Cursor cursor = null;
        if (uri != null) {
            if (MonitorCacheEvent.CACHE_FILE.equals(uri.getScheme())) {
                return new File(uri.getPath());
            }
            if ("content".equals(uri.getScheme())) {
                try {
                    try {
                        cursorQuery = contentResolver.query(uri, new String[]{"_data", "_display_name"}, null, null, null);
                        if (cursorQuery != null) {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    int columnIndex = uri.toString().startsWith("content://com.google.android.gallery3d") ? cursorQuery.getColumnIndex("_display_name") : cursorQuery.getColumnIndex("_data");
                                    if (columnIndex != -1) {
                                        String string = cursorQuery.getString(columnIndex);
                                        if (!TextUtils.isEmpty(string)) {
                                            File file = new File(string);
                                            cursorQuery.close();
                                            return file;
                                        }
                                    }
                                }
                            } catch (IllegalArgumentException unused) {
                                cursor = cursorQuery;
                                File fileC = c(cropImageActivity, contentResolver, uri);
                                if (cursor != null) {
                                    cursor.close();
                                }
                                return fileC;
                            } catch (SecurityException unused2) {
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                cursor = cursorQuery;
                                if (cursor == null) {
                                    throw th;
                                }
                                cursor.close();
                                throw th;
                            }
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                            return null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IllegalArgumentException unused3) {
                } catch (SecurityException unused4) {
                    cursorQuery = null;
                }
            }
        }
        return null;
    }

    @Nullable
    public static File c(CropImageActivity cropImageActivity, ContentResolver contentResolver, Uri uri) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        if (uri != null) {
            try {
                fileInputStream = new FileInputStream(contentResolver.openFileDescriptor(uri, "r").getFileDescriptor());
                try {
                    String absolutePath = File.createTempFile("image", "tmp", cropImageActivity.getCacheDir()).getAbsolutePath();
                    fileOutputStream = new FileOutputStream(absolutePath);
                    try {
                        byte[] bArr = new byte[Message.FLAG_ERR];
                        while (true) {
                            int i = fileInputStream.read(bArr);
                            if (i == -1) {
                                File file = new File(absolutePath);
                                a(fileInputStream);
                                a(fileOutputStream);
                                return file;
                            }
                            fileOutputStream.write(bArr, 0, i);
                        }
                    } catch (IOException unused) {
                        a(fileInputStream);
                        a(fileOutputStream);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream2 = fileInputStream;
                        a(fileInputStream2);
                        a(fileOutputStream);
                        throw th;
                    }
                } catch (IOException unused2) {
                    fileOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                }
            } catch (IOException unused3) {
                fileOutputStream = null;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        }
        return null;
    }
}
