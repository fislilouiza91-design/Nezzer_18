package com.aliexpress.component.photopicker.crop;

import android.content.ContentResolver;
import android.database.Cursor;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a extends MonitoredActivity.a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CropActivity f26616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Runnable f26617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Handler f26618c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final RunnableC0223a f26619d = new RunnableC0223a();

        /* JADX INFO: renamed from: com.aliexpress.component.photopicker.crop.h$a$a, reason: collision with other inner class name */
        public class RunnableC0223a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public RunnableC0223a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1337578101")) {
                    iSurgeon.surgeon$dispatch("1337578101", new Object[]{this});
                } else {
                    a aVar = a.this;
                    aVar.f26616a.removeLifeCycleListener(aVar);
                }
            }
        }

        public a(CropActivity cropActivity, Runnable runnable, Handler handler) {
            this.f26616a = cropActivity;
            this.f26617b = runnable;
            cropActivity.addLifeCycleListener(this);
            this.f26618c = handler;
        }

        @Override // com.aliexpress.component.photopicker.crop.MonitoredActivity.b
        public final void b(MonitoredActivity monitoredActivity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "581985512")) {
                iSurgeon.surgeon$dispatch("581985512", new Object[]{this, monitoredActivity});
            }
        }

        @Override // com.aliexpress.component.photopicker.crop.MonitoredActivity.b
        public final void c(MonitoredActivity monitoredActivity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1614332544")) {
                iSurgeon.surgeon$dispatch("-1614332544", new Object[]{this, monitoredActivity});
                return;
            }
            RunnableC0223a runnableC0223a = this.f26619d;
            runnableC0223a.run();
            this.f26618c.removeCallbacks(runnableC0223a);
        }

        @Override // com.aliexpress.component.photopicker.crop.MonitoredActivity.b
        public final void d(MonitoredActivity monitoredActivity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1388030412")) {
                iSurgeon.surgeon$dispatch("-1388030412", new Object[]{this, monitoredActivity});
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            RunnableC0223a runnableC0223a = this.f26619d;
            Handler handler = this.f26618c;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1509491240")) {
                iSurgeon.surgeon$dispatch("1509491240", new Object[]{this});
                return;
            }
            try {
                this.f26617b.run();
            } finally {
                handler.post(runnableC0223a);
            }
        }
    }

    public static void a(@Nullable Closeable closeable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-602373059")) {
            iSurgeon.surgeon$dispatch("-602373059", new Object[]{closeable});
        } else {
            if (closeable == null) {
                return;
            }
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void b(File file, File file2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-612864207")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-612864207", new Object[]{file, file2})).getClass();
            return;
        }
        if (file == null || file2 == null) {
            return;
        }
        try {
            ExifInterface exifInterface = new ExifInterface(file.getAbsolutePath());
            ExifInterface exifInterface2 = new ExifInterface(file2.getAbsolutePath());
            exifInterface2.setAttribute("Orientation", exifInterface.getAttribute("Orientation"));
            exifInterface2.saveAttributes();
        } catch (IOException e12) {
            l.d("Error copying Exif data", e12, new Object[0]);
        }
    }

    public static int c(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1933898386")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1933898386", new Object[]{file})).intValue();
        }
        if (file == null) {
            return 0;
        }
        try {
            int attributeInt = new ExifInterface(file.getAbsolutePath()).getAttributeInt("Orientation", 0);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e12) {
            l.d("Error getting Exif data", e12, new Object[0]);
            return 0;
        }
    }

    @Nullable
    public static File d(CropActivity cropActivity, ContentResolver contentResolver, Uri uri) throws Throwable {
        Cursor cursorQuery;
        Throwable th2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1782091338")) {
            return (File) iSurgeon.surgeon$dispatch("-1782091338", new Object[]{cropActivity, contentResolver, uri});
        }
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
                                File fileE = e(cropActivity, contentResolver, uri);
                                if (cursor != null) {
                                    cursor.close();
                                }
                                return fileE;
                            } catch (SecurityException unused2) {
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                cursor = cursorQuery;
                                if (cursor == null) {
                                    throw th2;
                                }
                                cursor.close();
                                throw th2;
                            }
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                            return null;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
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
    public static File e(CropActivity cropActivity, ContentResolver contentResolver, Uri uri) throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-3715086")) {
            return (File) iSurgeon.surgeon$dispatch("-3715086", new Object[]{cropActivity, contentResolver, uri});
        }
        FileInputStream fileInputStream2 = null;
        if (uri != null) {
            try {
                fileInputStream = new FileInputStream(contentResolver.openFileDescriptor(uri, "r").getFileDescriptor());
                try {
                    String strF = f(cropActivity);
                    fileOutputStream = new FileOutputStream(strF);
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i12 = fileInputStream.read(bArr);
                            if (i12 == -1) {
                                File file = new File(strF);
                                a(fileInputStream);
                                a(fileOutputStream);
                                return file;
                            }
                            fileOutputStream.write(bArr, 0, i12);
                        }
                    } catch (IOException unused) {
                        a(fileInputStream);
                        a(fileOutputStream);
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream2 = fileInputStream;
                        a(fileInputStream2);
                        a(fileOutputStream);
                        throw th;
                    }
                } catch (IOException unused2) {
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                }
            } catch (IOException unused3) {
                fileOutputStream = null;
                fileInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        }
        return null;
    }

    public static String f(CropActivity cropActivity) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1339131985") ? (String) iSurgeon.surgeon$dispatch("-1339131985", new Object[]{cropActivity}) : File.createTempFile("image", "tmp", cropActivity.getCacheDir()).getAbsolutePath();
    }

    public static void g(CropActivity cropActivity, String str, Runnable runnable, Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "905342229")) {
            iSurgeon.surgeon$dispatch("905342229", new Object[]{cropActivity, null, str, runnable, handler});
        } else {
            new Thread(new a(cropActivity, runnable, handler)).start();
        }
    }
}
