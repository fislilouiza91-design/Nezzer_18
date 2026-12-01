package androidx.browser.browseractions;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.taobao.windvane.extra.uc.i;
import android.taobao.windvane.extra.uc.v;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
@Deprecated
public final class BrowserServiceFileProvider extends FileProvider {
    static Object sFileCleanupLock = new Object();

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ContentResolver f746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Uri f747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.concurrent.futures.b f748c;

        public a(ContentResolver contentResolver, Uri uri, androidx.concurrent.futures.b bVar) {
            this.f746a = contentResolver;
            this.f747b = uri;
            this.f748c = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            androidx.concurrent.futures.b bVar = this.f748c;
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f746a.openFileDescriptor(this.f747b, "r");
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    bVar.setException(new FileNotFoundException());
                    return;
                }
                Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                parcelFileDescriptorOpenFileDescriptor.close();
                if (bitmapDecodeFileDescriptor == null) {
                    bVar.setException(new IOException("File could not be decoded."));
                } else {
                    bVar.set(bitmapDecodeFileDescriptor);
                }
            } catch (IOException e10) {
                bVar.setException(e10);
            }
        }
    }

    public static class b extends AsyncTask<Void, Void, Void> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final long f749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final long f750c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final long f751d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f752a;

        static {
            TimeUnit timeUnit = TimeUnit.DAYS;
            f749b = timeUnit.toMillis(7L);
            f750c = timeUnit.toMillis(7L);
            f751d = timeUnit.toMillis(1L);
        }

        public b(Context context) {
            this.f752a = context.getApplicationContext();
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(Void[] voidArr) {
            SharedPreferences sharedPreferences = this.f752a.getSharedPreferences(this.f752a.getPackageName() + ".image_provider", 0);
            if (System.currentTimeMillis() <= sharedPreferences.getLong("last_cleanup_time", System.currentTimeMillis()) + f750c) {
                return null;
            }
            synchronized (BrowserServiceFileProvider.sFileCleanupLock) {
                try {
                    File file = new File(this.f752a.getFilesDir(), "image_provider");
                    if (!file.exists()) {
                        return null;
                    }
                    File[] fileArrListFiles = file.listFiles();
                    long jCurrentTimeMillis = System.currentTimeMillis() - f749b;
                    boolean z10 = true;
                    for (File file2 : fileArrListFiles) {
                        if (file2.getName().endsWith("..png") && file2.lastModified() < jCurrentTimeMillis && !file2.delete()) {
                            Objects.toString(file2.getAbsoluteFile());
                            z10 = false;
                        }
                    }
                    long jCurrentTimeMillis2 = z10 ? System.currentTimeMillis() : (System.currentTimeMillis() - f750c) + f751d;
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.putLong("last_cleanup_time", jCurrentTimeMillis2);
                    editorEdit.apply();
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static class c extends AsyncTask<String, Void, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bitmap f755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Uri f756d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final androidx.concurrent.futures.b<Uri> f757e;

        public c(Context context, String str, Bitmap bitmap, Uri uri, androidx.concurrent.futures.b<Uri> bVar) {
            this.f753a = context.getApplicationContext();
            this.f754b = str;
            this.f755c = bitmap;
            this.f756d = uri;
            this.f757e = bVar;
        }

        public final void a(File file) {
            FileOutputStream fileOutputStreamA;
            int i10 = Build.VERSION.SDK_INT;
            Uri uri = this.f756d;
            Bitmap bitmap = this.f755c;
            androidx.concurrent.futures.b<Uri> bVar = this.f757e;
            if (i10 < 22) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                    bVar.set(uri);
                    return;
                } catch (IOException e10) {
                    bVar.setException(e10);
                    return;
                }
            }
            androidx.core.util.a aVar = new androidx.core.util.a(file);
            File file2 = aVar.f1871b;
            try {
                fileOutputStreamA = aVar.a();
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStreamA);
                    fileOutputStreamA.close();
                    try {
                        fileOutputStreamA.getFD().sync();
                    } catch (IOException unused) {
                    }
                    try {
                        fileOutputStreamA.close();
                    } catch (IOException unused2) {
                    }
                    File file3 = aVar.f1870a;
                    if (file3.isDirectory() && !file3.delete()) {
                        file3.toString();
                    }
                    if (!file2.renameTo(file3)) {
                        file2.toString();
                        file3.toString();
                    }
                    bVar.set(uri);
                } catch (IOException e11) {
                    e = e11;
                    if (fileOutputStreamA != null) {
                        try {
                            fileOutputStreamA.getFD().sync();
                        } catch (IOException unused3) {
                        }
                        try {
                            fileOutputStreamA.close();
                        } catch (IOException unused4) {
                        }
                        if (!file2.delete()) {
                            Objects.toString(file2);
                        }
                    }
                    bVar.setException(e);
                }
            } catch (IOException e12) {
                e = e12;
                fileOutputStreamA = null;
            }
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(String[] strArr) {
            File file = new File(this.f753a.getFilesDir(), "image_provider");
            synchronized (BrowserServiceFileProvider.sFileCleanupLock) {
                try {
                    if (!file.exists() && !file.mkdir()) {
                        this.f757e.setException(new IOException("Could not create file directory."));
                        return null;
                    }
                    File file2 = new File(file, this.f754b + ".png");
                    if (file2.exists()) {
                        this.f757e.set(this.f756d);
                    } else {
                        a(file2);
                    }
                    file2.setLastModified(System.currentTimeMillis());
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Void r6) {
            new b(this.f753a).executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }
    }

    public static void grantReadPermission(@NonNull Intent intent, @Nullable List<Uri> list, @NonNull Context context) {
        if (list == null || list.size() == 0) {
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        intent.addFlags(1);
        ClipData clipDataNewUri = ClipData.newUri(contentResolver, "image_provider_uris", list.get(0));
        for (int i10 = 1; i10 < list.size(); i10++) {
            clipDataNewUri.addItem(new ClipData.Item(list.get(i10)));
        }
        intent.setClipData(clipDataNewUri);
    }

    @NonNull
    public static yj1.a<Bitmap> loadBitmap(@NonNull ContentResolver contentResolver, @NonNull Uri uri) {
        androidx.concurrent.futures.b bVar = new androidx.concurrent.futures.b();
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new a(contentResolver, uri, bVar));
        return bVar;
    }

    @NonNull
    @UiThread
    public static androidx.concurrent.futures.b<Uri> saveBitmap(@NonNull Context context, @NonNull Bitmap bitmap, @NonNull String str, int i10) {
        StringBuilder sbB = v.b(str, "_");
        sbB.append(Integer.toString(i10));
        String string = sbB.toString();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(context.getPackageName() + ".image_provider").path(i.b("image_provider_images/", string, ".png")).build();
        androidx.concurrent.futures.b<Uri> bVar = new androidx.concurrent.futures.b<>();
        new c(context, string, bitmap, uriBuild, bVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
        return bVar;
    }
}
