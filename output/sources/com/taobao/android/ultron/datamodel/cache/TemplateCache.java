package com.taobao.android.ultron.datamodel.cache;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Environment;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.taobao.android.ultron.datamodel.cache.db.FileCache;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TemplateCache {
    private static final int BUFFER_SIZE = 8192;
    private static final int MAX_BUFFER_SIZE = 2147483639;
    private static final String TAG = "TemplateCache";
    protected final Context context;
    protected final String dbName;
    protected FileCache fileCache;
    protected final long fileCapacity;
    protected final int memCacheSize;
    protected final File rootDir;
    protected final String rootDirName;
    protected final boolean useTemplateIdAsFileName;

    public static final class Builder {
        private Context context;
        private String dbName;
        private String rootDirName;
        private int memCacheSize = 8;
        private long fileCapacity = PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        private boolean useTemplateIdAsFileName = true;

        public TemplateCache build() {
            if (this.context == null || TextUtils.isEmpty(this.rootDirName) || TextUtils.isEmpty(this.dbName)) {
                throw new IllegalArgumentException();
            }
            return new TemplateCache(this);
        }

        public Builder withContext(Context context) {
            this.context = context;
            return this;
        }

        public Builder withDbName(String str) {
            this.dbName = str;
            return this;
        }

        public Builder withFileCapacity(long j12) {
            this.fileCapacity = j12;
            return this;
        }

        public Builder withMemCacheSize(int i12) {
            this.memCacheSize = i12;
            return this;
        }

        public Builder withRootDirName(String str) {
            this.rootDirName = str;
            return this;
        }

        public Builder withUseTemplateIdAsFileName(boolean z12) {
            this.useTemplateIdAsFileName = z12;
            return this;
        }
    }

    private File createRootDir() {
        File availableParentDir = getAvailableParentDir();
        if (availableParentDir == null) {
            return null;
        }
        File file = new File(availableParentDir, this.rootDirName);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private File getAvailableParentDir() {
        File filesDir = this.context.getFilesDir();
        if (filesDir != null && filesDir.canWrite()) {
            return filesDir;
        }
        File cacheDir = this.context.getCacheDir();
        if (cacheDir != null && cacheDir.canWrite()) {
            return cacheDir;
        }
        if ("mounted".equals(Environment.getExternalStorageState())) {
            try {
                File externalFilesDir = this.context.getExternalFilesDir(null);
                if (externalFilesDir != null && externalFilesDir.canWrite()) {
                    return externalFilesDir;
                }
                File externalCacheDir = this.context.getExternalCacheDir();
                if (externalCacheDir != null && externalCacheDir.canWrite()) {
                    return externalCacheDir;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private byte[] readAllBytes(File file) throws IOException {
        int i12;
        long length = file.length();
        if (length > 2147483639) {
            throw new OutOfMemoryError("Required array size too large");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        int iMax = (int) length;
        byte[] bArrCopyOf = new byte[iMax];
        int i13 = 0;
        while (true) {
            int i14 = fileInputStream.read(bArrCopyOf, i13, iMax - i13);
            if (i14 > 0) {
                i13 += i14;
            } else {
                if (i14 < 0 || (i12 = fileInputStream.read()) < 0) {
                    break;
                }
                if (iMax <= MAX_BUFFER_SIZE - iMax) {
                    iMax = Math.max(iMax << 1, 8192);
                } else {
                    if (iMax == MAX_BUFFER_SIZE) {
                        throw new OutOfMemoryError("Required array size too large");
                    }
                    iMax = MAX_BUFFER_SIZE;
                }
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, iMax);
                bArrCopyOf[i13] = (byte) i12;
                i13++;
            }
        }
        fileInputStream.close();
        return iMax == i13 ? bArrCopyOf : Arrays.copyOf(bArrCopyOf, i13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0024 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0013: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:20), block:B:8:0x0013 */
    public File writeTemplateToFile(byte[] bArr, File file) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        OutputStream outputStream;
        OutputStream outputStream2 = null;
        try {
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    bufferedOutputStream.write(bArr);
                } catch (Exception unused) {
                    if (file != null) {
                        file.delete();
                        file = null;
                    }
                    if (bufferedOutputStream != null) {
                    }
                    return file;
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream2 = outputStream;
                if (outputStream2 != null) {
                    try {
                        outputStream2.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception unused3) {
            bufferedOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (outputStream2 != null) {
                outputStream2.close();
            }
            throw th;
        }
        try {
            bufferedOutputStream.close();
        } catch (IOException unused4) {
        }
        return file;
    }

    public synchronized void delTemplateById(String str) {
        this.fileCache.del(str);
    }

    public byte[] fetchTemplate(String str) {
        FileCache.CacheEntry cacheEntryLookup = this.fileCache.lookup(str);
        if (cacheEntryLookup != null) {
            return readTemplateFromFile(cacheEntryLookup.cacheFile);
        }
        return null;
    }

    public List<String> getTemplateIds() {
        ArrayList arrayList = new ArrayList();
        List<FileCache.CacheEntry> all = this.fileCache.getAll();
        if (all != null && all.size() != 0) {
            Iterator<FileCache.CacheEntry> it = all.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().tag);
            }
        }
        return arrayList;
    }

    public byte[] readTemplateFromFile(File file) {
        try {
            return readAllBytes(file);
        } catch (IOException unused) {
            return null;
        }
    }

    public void saveTemplate(final String str, final byte[] bArr) {
        if (bArr == null) {
            return;
        }
        new AsyncTask<Void, Void, Void>() { // from class: com.taobao.android.ultron.datamodel.cache.TemplateCache.1
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                String str2 = str;
                synchronized (TemplateCache.class) {
                    File file = new File(TemplateCache.this.rootDir, str2);
                    if (file.exists()) {
                        return null;
                    }
                    TemplateCache.this.writeTemplateToFile(bArr, file);
                    if (file.isFile() && file.length() > 0) {
                        try {
                            TemplateCache.this.fileCache.store(str, file);
                        } catch (Throwable unused) {
                        }
                    }
                    return null;
                }
            }
        }.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
    }

    private TemplateCache(Builder builder) {
        this.rootDirName = builder.rootDirName;
        Context context = builder.context;
        this.context = context;
        String str = builder.dbName;
        this.dbName = str;
        this.memCacheSize = builder.memCacheSize;
        long j12 = builder.fileCapacity;
        this.fileCapacity = j12;
        this.useTemplateIdAsFileName = builder.useTemplateIdAsFileName;
        File fileCreateRootDir = createRootDir();
        this.rootDir = fileCreateRootDir;
        this.fileCache = new FileCache(context, fileCreateRootDir, str, j12);
    }
}
