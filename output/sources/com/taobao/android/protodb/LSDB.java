package com.taobao.android.protodb;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import b.b;
import com.taobao.alivfsadapter.utils.AVFSApplicationUtils;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class LSDB extends NativeBridgedObject {
    public static int COMPACT_LEVEL_AGGRESSIVE = 2;
    public static int COMPACT_LEVEL_MINOR = 0;
    public static int COMPACT_LEVEL_NORMAL = 1;
    private static final long MIN_AVAILABLE_STORAGE = 1073741824;
    private static final long MIN_USAGE_STORAGE = 134217728;
    private static final int SIZE_OF_BOOL = 1;
    private static final int SIZE_OF_DOUBLE = 8;
    private static final int SIZE_OF_FLOAT = 4;
    private static final int SIZE_OF_INT = 4;
    private static final int SIZE_OF_LONG = 8;
    private static final String TO_BE_CLEAR_TAG = ".clear";
    private static final ConcurrentLinkedQueue<LSDB> sLSDBInstances = new ConcurrentLinkedQueue<>();
    private final String path;
    private final int sdkVersion;
    private final String tag;

    public LSDB(long j12, String str, int i12) {
        super(j12);
        this.tag = "ProtoDB";
        this.path = str;
        this.sdkVersion = i12;
    }

    public static void compactAll(int i12) {
        java.util.Iterator<LSDB> it = sLSDBInstances.iterator();
        while (it.hasNext()) {
            it.next().forceCompact(i12);
        }
    }

    public static boolean downgradeOn32Bit(Context context) {
        if (Build.VERSION.SDK_INT < 23 || Process.is64Bit()) {
            return false;
        }
        return Objects.equals(context.getSharedPreferences("BadTokenOrangeCommand", 0).getString("downgradeOn32Bit", "false"), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    private static long getAvailableInternalMemorySize() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }

    private static long getFolderDirectFileSize(File file) {
        long length = 0;
        for (File file2 : file.listFiles()) {
            if (file2.isFile()) {
                length = file2.length() + length;
            }
        }
        return length;
    }

    @Keep
    private native boolean nativeClose(long j12);

    @Keep
    private native boolean nativeCompact(long j12);

    @Keep
    private native boolean nativeContains(long j12, String str);

    @Keep
    private native boolean nativeDelete(long j12, String str);

    @Keep
    private native byte[] nativeGetBinary(long j12, String str);

    @Keep
    private native boolean nativeGetBinaryToBuffer(long j12, String str, byte[] bArr, int i12);

    @Keep
    private native int nativeGetDataSize(long j12, String str);

    @Keep
    private native boolean nativeInsert(long j12, String str, int i12, byte[] bArr, int i13);

    @Keep
    private native String[] nativeKeyIterator(long j12, String str, String str2);

    @Keep
    private static native long nativeOpen(String str, Config config);

    public static LSDB open(String str, Config config) {
        Application application = AVFSApplicationUtils.getApplication();
        if (application != null) {
            return open(application, str, config);
        }
        throw new RuntimeException("Failed to get android context!");
    }

    private static LSDB openInternal(String str, Config config, int i12) {
        File[] fileArrListFiles;
        if (new File(str, TO_BE_CLEAR_TAG).exists() && (fileArrListFiles = new File(str).listFiles()) != null) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
        long jNativeOpen = nativeOpen(str, config);
        if (jNativeOpen == 0) {
            return null;
        }
        LSDB lsdb = new LSDB(jNativeOpen, str, i12);
        sLSDBInstances.add(lsdb);
        return lsdb;
    }

    public static void removeDB(String str) {
        Application application = AVFSApplicationUtils.getApplication();
        if (application == null) {
            throw new RuntimeException("Failed to get android context!");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(application.getFilesDir());
        File[] fileArrListFiles = new File(b.a(File.separator, "lsdb-", str, sb2)).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
    }

    public static int tryLoadNativeLibrary() {
        return NativeLibLoader.loadNativeLibrary();
    }

    public boolean close() {
        sLSDBInstances.remove(this);
        return nativeClose(getNativePointer());
    }

    public boolean contains(@NonNull Key key) {
        return nativeContains(getNativePointer(), key.getStringKey());
    }

    public boolean delete(@NonNull Key key) {
        return nativeDelete(getNativePointer(), key.getStringKey());
    }

    public boolean forceCompact(int i12) {
        if (i12 == COMPACT_LEVEL_NORMAL) {
            return nativeCompact(getNativePointer());
        }
        if (i12 != COMPACT_LEVEL_AGGRESSIVE) {
            return true;
        }
        try {
            return new File(this.path, TO_BE_CLEAR_TAG).createNewFile();
        } catch (IOException unused) {
            return false;
        }
    }

    public byte[] getBinary(@NonNull Key key) {
        return nativeGetBinary(getNativePointer(), key.getStringKey());
    }

    public boolean getBinaryToBuffer(@NonNull Key key, byte[] bArr) {
        return nativeGetBinaryToBuffer(getNativePointer(), key.getStringKey(), bArr, bArr.length);
    }

    public boolean getBool(@NonNull Key key) {
        byte[] bArr = new byte[1];
        return nativeGetBinaryToBuffer(getNativePointer(), key.getStringKey(), bArr, 1) && ByteBuffer.wrap(bArr).get() != 0;
    }

    public int getDataSize(@NonNull Key key) {
        return nativeGetDataSize(getNativePointer(), key.getStringKey());
    }

    public double getDouble(@NonNull Key key) {
        byte[] bArr = new byte[8];
        if (nativeGetBinaryToBuffer(getNativePointer(), key.getStringKey(), bArr, 8)) {
            return ByteBuffer.wrap(bArr).getDouble();
        }
        return 0.0d;
    }

    public float getFloat(@NonNull Key key) {
        byte[] bArr = new byte[4];
        if (nativeGetBinaryToBuffer(getNativePointer(), key.getStringKey(), bArr, 4)) {
            return ByteBuffer.wrap(bArr).getFloat();
        }
        return 0.0f;
    }

    public int getInt(@NonNull Key key) {
        byte[] bArr = new byte[4];
        if (nativeGetBinaryToBuffer(getNativePointer(), key.getStringKey(), bArr, 4)) {
            return ByteBuffer.wrap(bArr).getInt();
        }
        return 0;
    }

    public long getLong(@NonNull Key key) {
        byte[] bArr = new byte[8];
        if (nativeGetBinaryToBuffer(getNativePointer(), key.getStringKey(), bArr, 8)) {
            return ByteBuffer.wrap(bArr).getLong();
        }
        return 0L;
    }

    public int getSdkVersion() {
        return this.sdkVersion;
    }

    public String getString(@NonNull Key key) {
        byte[] bArrNativeGetBinary = nativeGetBinary(getNativePointer(), key.getStringKey());
        if (bArrNativeGetBinary == null || bArrNativeGetBinary.length <= 0) {
            return null;
        }
        return new String(bArrNativeGetBinary, Charset.forName("UTF-8"));
    }

    public boolean insertBinary(@NonNull Key key, byte[] bArr) {
        return nativeInsert(getNativePointer(), key.getStringKey(), Integer.MAX_VALUE, bArr, bArr != null ? bArr.length : 0);
    }

    public boolean insertBool(@NonNull Key key, boolean z12) {
        return nativeInsert(getNativePointer(), key.getStringKey(), Integer.MAX_VALUE, new byte[]{z12 ? (byte) 1 : (byte) 0}, 1);
    }

    public boolean insertDouble(@NonNull Key key, double d12) {
        return nativeInsert(getNativePointer(), key.getStringKey(), Integer.MAX_VALUE, ByteBuffer.allocate(8).putDouble(d12).array(), 8);
    }

    public boolean insertFloat(@NonNull Key key, float f12) {
        return nativeInsert(getNativePointer(), key.getStringKey(), Integer.MAX_VALUE, ByteBuffer.allocate(4).putFloat(f12).array(), 4);
    }

    public boolean insertInt(@NonNull Key key, int i12) {
        return nativeInsert(getNativePointer(), key.getStringKey(), Integer.MAX_VALUE, ByteBuffer.allocate(4).putInt(i12).array(), 4);
    }

    public boolean insertLong(@NonNull Key key, long j12) {
        return nativeInsert(getNativePointer(), key.getStringKey(), Integer.MAX_VALUE, ByteBuffer.allocate(8).putLong(j12).array(), 8);
    }

    public boolean insertStream(@NonNull Key key, int i12, InputStream inputStream) {
        if (inputStream != null) {
            try {
                int iAvailable = inputStream.available();
                byte[] bArr = new byte[iAvailable];
                if (inputStream.read(bArr, 0, inputStream.available()) == iAvailable) {
                    return insertBinary(key, i12, bArr);
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public boolean insertString(@NonNull Key key, @NonNull String str) {
        if (str == null) {
            return nativeInsert(getNativePointer(), key.getStringKey(), Integer.MAX_VALUE, null, 0);
        }
        byte[] bytes = str.getBytes(Charset.forName("UTF-8"));
        return nativeInsert(getNativePointer(), key.getStringKey(), Integer.MAX_VALUE, bytes, bytes.length);
    }

    public Iterator<Key> keyIterator() {
        return new KeyIterator(nativeKeyIterator(getNativePointer(), null, null));
    }

    public boolean insertBinary(@NonNull Key key, int i12, byte[] bArr) {
        return nativeInsert(getNativePointer(), key.getStringKey(), i12, bArr, bArr != null ? bArr.length : 0);
    }

    public Iterator<Key> keyIterator(@NonNull Key key, @NonNull Key key2) {
        return new KeyIterator(nativeKeyIterator(getNativePointer(), key.getStringKey(), key2.getStringKey()));
    }

    public static void compactAll() {
        for (LSDB lsdb : sLSDBInstances) {
            File file = new File(lsdb.path);
            if (file.exists()) {
                long availableInternalMemorySize = getAvailableInternalMemorySize();
                long folderDirectFileSize = getFolderDirectFileSize(file);
                if (availableInternalMemorySize < MIN_AVAILABLE_STORAGE && folderDirectFileSize > 536870912) {
                    lsdb.forceCompact(COMPACT_LEVEL_AGGRESSIVE);
                } else if (folderDirectFileSize > MIN_AVAILABLE_STORAGE) {
                    lsdb.forceCompact(COMPACT_LEVEL_AGGRESSIVE);
                } else {
                    lsdb.forceCompact(COMPACT_LEVEL_NORMAL);
                }
            }
        }
    }

    public static LSDB open(Context context, String str, Config config) {
        int iLoadNativeLibrary = NativeLibLoader.loadNativeLibrary();
        if (iLoadNativeLibrary < 0) {
            Metrics.onFailedToOpenDB(str, "FAILED_TO_LOAD_LIBRARY");
            return new LSDBDefaultImpl(context);
        }
        if (getAvailableInternalMemorySize() < MIN_USAGE_STORAGE) {
            Metrics.onFailedToOpenDB(str, "NO_AVAILABLE_SPACE");
            return new LSDBDefaultImpl(context);
        }
        if (config == null) {
            config = new Config();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getFilesDir());
        LSDB lsdbOpenInternal = openInternal(b.a(File.separator, "lsdb-", str, sb2), config, iLoadNativeLibrary);
        return lsdbOpenInternal != null ? lsdbOpenInternal : new LSDBDefaultImpl(context);
    }
}
