package com.ta.utdid2.core.persistent;

import android.taobao.windvane.extra.uc.i;
import android.taobao.windvane.jsbridge.api.d;
import com.taobao.orange.OConstant;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TransactionXMLFile {
    private static final Object GLOBAL_COMMIT_LOCK = new Object();
    public static final int MODE_PRIVATE = 0;
    private File mPreferencesDir;
    private final Object mSync = new Object();
    private HashMap<File, MySharedPreferencesImpl> sSharedPrefs = new HashMap<>();

    public static final class MySharedPreferencesImpl implements MySharedPreferences {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Object f48875f = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File f48876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final File f48877b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Map f48878c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f48879d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final WeakHashMap<MySharedPreferences.OnSharedPreferenceChangeListener, Object> f48880e;

        public final class EditorImpl implements MySharedPreferences.MyEditor {
            private final Map<String, Object> mModified = new HashMap();
            private boolean mClear = false;

            public EditorImpl() {
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor clear() {
                synchronized (this) {
                    this.mClear = true;
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public boolean commit() {
                boolean z12;
                ArrayList arrayList;
                HashSet<MySharedPreferences.OnSharedPreferenceChangeListener> hashSet;
                boolean zA;
                synchronized (TransactionXMLFile.GLOBAL_COMMIT_LOCK) {
                    try {
                        z12 = MySharedPreferencesImpl.this.f48880e.size() > 0;
                        if (z12) {
                            arrayList = new ArrayList();
                            hashSet = new HashSet(MySharedPreferencesImpl.this.f48880e.keySet());
                        } else {
                            arrayList = null;
                            hashSet = null;
                        }
                        synchronized (this) {
                            try {
                                if (this.mClear) {
                                    MySharedPreferencesImpl.this.f48878c.clear();
                                    this.mClear = false;
                                }
                                for (Map.Entry<String, Object> entry : this.mModified.entrySet()) {
                                    String key = entry.getKey();
                                    Object value = entry.getValue();
                                    if (value == this) {
                                        MySharedPreferencesImpl.this.f48878c.remove(key);
                                    } else {
                                        MySharedPreferencesImpl.this.f48878c.put(key, value);
                                    }
                                    if (z12) {
                                        arrayList.add(key);
                                    }
                                }
                                this.mModified.clear();
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        zA = MySharedPreferencesImpl.a(MySharedPreferencesImpl.this);
                        if (zA) {
                            MySharedPreferencesImpl.this.d();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (z12) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (MySharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : hashSet) {
                            if (onSharedPreferenceChangeListener != null) {
                                onSharedPreferenceChangeListener.onSharedPreferenceChanged(MySharedPreferencesImpl.this, str);
                            }
                        }
                    }
                }
                return zA;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putBoolean(String str, boolean z12) {
                synchronized (this) {
                    this.mModified.put(str, Boolean.valueOf(z12));
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putFloat(String str, float f12) {
                synchronized (this) {
                    this.mModified.put(str, Float.valueOf(f12));
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putInt(String str, int i12) {
                synchronized (this) {
                    this.mModified.put(str, Integer.valueOf(i12));
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putLong(String str, long j12) {
                synchronized (this) {
                    this.mModified.put(str, Long.valueOf(j12));
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putString(String str, String str2) {
                synchronized (this) {
                    this.mModified.put(str, str2);
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor remove(String str) {
                synchronized (this) {
                    this.mModified.put(str, this);
                }
                return this;
            }
        }

        public MySharedPreferencesImpl(File file, HashMap map) {
            this.f48876a = file;
            this.f48877b = TransactionXMLFile.makeBackupFile(file);
            this.f48878c = map == null ? new HashMap() : map;
            this.f48880e = new WeakHashMap<>();
        }

        public static boolean a(MySharedPreferencesImpl mySharedPreferencesImpl) {
            FileOutputStream fileOutputStream;
            File file = mySharedPreferencesImpl.f48876a;
            boolean zExists = file.exists();
            File file2 = mySharedPreferencesImpl.f48877b;
            if (zExists) {
                if (file2.exists()) {
                    file.delete();
                } else if (!file.renameTo(file2)) {
                    return false;
                }
            }
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Exception unused) {
                    if (!file.exists()) {
                        return false;
                    }
                    file.delete();
                    return false;
                }
            } catch (FileNotFoundException unused2) {
                if (file.getParentFile().mkdir()) {
                    try {
                        fileOutputStream = new FileOutputStream(file);
                    } catch (FileNotFoundException unused3) {
                        fileOutputStream = null;
                    }
                } else {
                    fileOutputStream = null;
                }
            }
            if (fileOutputStream == null) {
                return false;
            }
            Map map = mySharedPreferencesImpl.f48878c;
            a aVar = new a();
            aVar.setOutput(fileOutputStream, OConstant.UTF_8);
            aVar.startDocument(null, Boolean.TRUE);
            aVar.setFeature("http://xmlpull.org/v1/doc/features.html#indent-output", true);
            b.c(map, null, aVar);
            aVar.flush();
            fileOutputStream.close();
            file2.delete();
            return true;
        }

        public final boolean b() {
            boolean z12;
            synchronized (this) {
                z12 = this.f48879d;
            }
            return z12;
        }

        public final void c(HashMap map) {
            if (map != null) {
                synchronized (this) {
                    this.f48878c = map;
                }
            }
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final boolean checkFile() {
            File file = this.f48876a;
            return file != null && new File(file.getAbsolutePath()).exists();
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final boolean contains(String str) {
            boolean zContainsKey;
            synchronized (this) {
                zContainsKey = this.f48878c.containsKey(str);
            }
            return zContainsKey;
        }

        public final void d() {
            synchronized (this) {
                this.f48879d = true;
            }
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final MySharedPreferences.MyEditor edit() {
            return new EditorImpl();
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final Map<String, ?> getAll() {
            HashMap map;
            synchronized (this) {
                map = new HashMap(this.f48878c);
            }
            return map;
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final boolean getBoolean(String str, boolean z12) {
            synchronized (this) {
                try {
                    Boolean bool = (Boolean) this.f48878c.get(str);
                    if (bool != null) {
                        z12 = bool.booleanValue();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return z12;
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final float getFloat(String str, float f12) {
            synchronized (this) {
                try {
                    Float f13 = (Float) this.f48878c.get(str);
                    if (f13 != null) {
                        f12 = f13.floatValue();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return f12;
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final int getInt(String str, int i12) {
            synchronized (this) {
                try {
                    Integer num = (Integer) this.f48878c.get(str);
                    if (num != null) {
                        i12 = num.intValue();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return i12;
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final long getLong(String str, long j12) {
            synchronized (this) {
                try {
                    Long l12 = (Long) this.f48878c.get(str);
                    if (l12 != null) {
                        j12 = l12.longValue();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return j12;
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final String getString(String str, String str2) {
            synchronized (this) {
                String str3 = (String) this.f48878c.get(str);
                if (str3 != null) {
                    str2 = str3;
                }
            }
            return str2;
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final void registerOnSharedPreferenceChangeListener(MySharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            synchronized (this) {
                this.f48880e.put(onSharedPreferenceChangeListener, f48875f);
            }
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final void unregisterOnSharedPreferenceChangeListener(MySharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            synchronized (this) {
                this.f48880e.remove(onSharedPreferenceChangeListener);
            }
        }
    }

    public TransactionXMLFile(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException("Directory can not be empty");
        }
        this.mPreferencesDir = new File(str);
    }

    private File getPreferencesDir() {
        File file;
        synchronized (this.mSync) {
            file = this.mPreferencesDir;
        }
        return file;
    }

    private File getSharedPrefsFile(String str) {
        return makeFilename(getPreferencesDir(), d.b(str, ".xml"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File makeBackupFile(File file) {
        return new File(file.getPath() + ".bak");
    }

    private File makeFilename(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException(i.b("File ", str, " contains a path separator"));
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0099 A[Catch: all -> 0x0063, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0063, blocks: (B:33:0x0060, B:58:0x0099), top: B:80:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a2 A[Catch: all -> 0x00bc, TRY_ENTER, TryCatch #14 {all -> 0x00bc, blocks: (B:63:0x00a2, B:69:0x00be, B:64:0x00a6, B:66:0x00b1), top: B:91:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6 A[Catch: all -> 0x00bc, TryCatch #14 {all -> 0x00bc, blocks: (B:63:0x00a2, B:69:0x00be, B:64:0x00a6, B:66:0x00b1), top: B:91:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1 A[Catch: all -> 0x00bc, TryCatch #14 {all -> 0x00bc, blocks: (B:63:0x00a2, B:69:0x00be, B:64:0x00a6, B:66:0x00b1), top: B:91:0x00a0 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ta.utdid2.core.persistent.MySharedPreferences, com.ta.utdid2.core.persistent.TransactionXMLFile$MySharedPreferencesImpl] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.ta.utdid2.core.persistent.MySharedPreferences] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public MySharedPreferences getMySharedPreferences(String str, int i12) throws Throwable {
        MySharedPreferencesImpl mySharedPreferencesImpl;
        ?? r1;
        FileInputStream fileInputStream;
        File sharedPrefsFile = getSharedPrefsFile(str);
        synchronized (GLOBAL_COMMIT_LOCK) {
            try {
                MySharedPreferencesImpl mySharedPreferencesImpl2 = this.sSharedPrefs.get(sharedPrefsFile);
                if (mySharedPreferencesImpl2 != 0 && !mySharedPreferencesImpl2.b()) {
                    return mySharedPreferencesImpl2;
                }
                File fileMakeBackupFile = makeBackupFile(sharedPrefsFile);
                if (fileMakeBackupFile.exists()) {
                    sharedPrefsFile.delete();
                    fileMakeBackupFile.renameTo(sharedPrefsFile);
                }
                ?? A = 0;
                A = 0;
                A = 0;
                FileInputStream fileInputStream2 = null;
                FileInputStream fileInputStream3 = null;
                A = 0;
                FileInputStream fileInputStream4 = null;
                if (sharedPrefsFile.exists()) {
                    ?? CanRead = sharedPrefsFile.canRead();
                    try {
                        try {
                            if (CanRead != 0) {
                                try {
                                    FileInputStream fileInputStream5 = new FileInputStream(sharedPrefsFile);
                                    try {
                                        A = b.a(fileInputStream5);
                                        fileInputStream5.close();
                                        try {
                                            fileInputStream5.close();
                                        } catch (Throwable unused) {
                                        }
                                    } catch (XmlPullParserException unused2) {
                                        ?? r6 = A;
                                        fileInputStream2 = fileInputStream5;
                                        CanRead = r6;
                                        try {
                                            fileInputStream = new FileInputStream(sharedPrefsFile);
                                            try {
                                                fileInputStream.read(new byte[fileInputStream.available()]);
                                                try {
                                                    fileInputStream.close();
                                                } catch (Throwable unused3) {
                                                }
                                            } catch (Exception unused4) {
                                                fileInputStream2 = fileInputStream;
                                                if (fileInputStream2 != null) {
                                                    try {
                                                        fileInputStream2.close();
                                                    } catch (Throwable unused5) {
                                                    }
                                                }
                                                fileInputStream = fileInputStream2;
                                                if (fileInputStream != null) {
                                                    fileInputStream.close();
                                                    CanRead = CanRead;
                                                }
                                                A = CanRead;
                                                synchronized (GLOBAL_COMMIT_LOCK) {
                                                    try {
                                                        if (mySharedPreferencesImpl2 != 0) {
                                                            mySharedPreferencesImpl2.c(A);
                                                            r1 = mySharedPreferencesImpl2;
                                                        } else {
                                                            mySharedPreferencesImpl = this.sSharedPrefs.get(sharedPrefsFile);
                                                            if (mySharedPreferencesImpl == null) {
                                                                r1 = mySharedPreferencesImpl;
                                                                MySharedPreferencesImpl mySharedPreferencesImpl3 = new MySharedPreferencesImpl(sharedPrefsFile, A);
                                                                this.sSharedPrefs.put(sharedPrefsFile, mySharedPreferencesImpl3);
                                                                r1 = mySharedPreferencesImpl3;
                                                            }
                                                        }
                                                        return r1;
                                                    } catch (Throwable th2) {
                                                        throw th2;
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                fileInputStream2 = fileInputStream;
                                                if (fileInputStream2 != null) {
                                                    try {
                                                        fileInputStream2.close();
                                                    } catch (Throwable unused6) {
                                                    }
                                                }
                                                throw th;
                                            }
                                        } catch (Exception unused7) {
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                            CanRead = CanRead;
                                        }
                                        A = CanRead;
                                    } catch (Exception unused8) {
                                        ?? r12 = A;
                                        fileInputStream3 = fileInputStream5;
                                        CanRead = r12;
                                        if (fileInputStream3 != null) {
                                            fileInputStream3.close();
                                            CanRead = CanRead;
                                        }
                                        A = CanRead;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        fileInputStream4 = fileInputStream5;
                                        if (fileInputStream4 != null) {
                                            try {
                                                fileInputStream4.close();
                                            } catch (Throwable unused9) {
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (XmlPullParserException unused10) {
                                    CanRead = 0;
                                } catch (Exception unused11) {
                                    CanRead = 0;
                                }
                            }
                        } catch (Throwable unused12) {
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                synchronized (GLOBAL_COMMIT_LOCK) {
                    if (mySharedPreferencesImpl2 != 0) {
                        mySharedPreferencesImpl2.c(A);
                        r1 = mySharedPreferencesImpl2;
                    } else {
                        mySharedPreferencesImpl = this.sSharedPrefs.get(sharedPrefsFile);
                        if (mySharedPreferencesImpl == null) {
                            r1 = mySharedPreferencesImpl;
                            MySharedPreferencesImpl mySharedPreferencesImpl4 = new MySharedPreferencesImpl(sharedPrefsFile, A);
                            this.sSharedPrefs.put(sharedPrefsFile, mySharedPreferencesImpl4);
                            r1 = mySharedPreferencesImpl4;
                        }
                    }
                }
                return r1;
            } catch (Throwable th7) {
                throw th7;
            }
        }
    }
}
