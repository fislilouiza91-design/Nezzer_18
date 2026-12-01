package com.ta.utdid2.core.persistent;

import android.taobao.windvane.extra.uc.i;
import android.taobao.windvane.jsbridge.api.d;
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
        public static final Object f = new Object();
        public final File a;
        public final File b;
        public Map c;
        public boolean d = false;
        public final WeakHashMap<MySharedPreferences.OnSharedPreferenceChangeListener, Object> e;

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
                boolean z;
                ArrayList arrayList;
                HashSet<MySharedPreferences.OnSharedPreferenceChangeListener> hashSet;
                boolean zA;
                synchronized (TransactionXMLFile.GLOBAL_COMMIT_LOCK) {
                    try {
                        z = MySharedPreferencesImpl.this.e.size() > 0;
                        if (z) {
                            arrayList = new ArrayList();
                            hashSet = new HashSet(MySharedPreferencesImpl.this.e.keySet());
                        } else {
                            arrayList = null;
                            hashSet = null;
                        }
                        synchronized (this) {
                            try {
                                if (this.mClear) {
                                    MySharedPreferencesImpl.this.c.clear();
                                    this.mClear = false;
                                }
                                for (Map.Entry<String, Object> entry : this.mModified.entrySet()) {
                                    String key = entry.getKey();
                                    Object value = entry.getValue();
                                    if (value == this) {
                                        MySharedPreferencesImpl.this.c.remove(key);
                                    } else {
                                        MySharedPreferencesImpl.this.c.put(key, value);
                                    }
                                    if (z) {
                                        arrayList.add(key);
                                    }
                                }
                                this.mModified.clear();
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        zA = MySharedPreferencesImpl.a(MySharedPreferencesImpl.this);
                        if (zA) {
                            MySharedPreferencesImpl.this.d();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z) {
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
            public MySharedPreferences.MyEditor putBoolean(String str, boolean z) {
                synchronized (this) {
                    this.mModified.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putFloat(String str, float f) {
                synchronized (this) {
                    this.mModified.put(str, Float.valueOf(f));
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putInt(String str, int i) {
                synchronized (this) {
                    this.mModified.put(str, Integer.valueOf(i));
                }
                return this;
            }

            @Override // com.ta.utdid2.core.persistent.MySharedPreferences.MyEditor
            public MySharedPreferences.MyEditor putLong(String str, long j) {
                synchronized (this) {
                    this.mModified.put(str, Long.valueOf(j));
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
            this.a = file;
            this.b = TransactionXMLFile.makeBackupFile(file);
            this.c = map == null ? new HashMap() : map;
            this.e = new WeakHashMap<>();
        }

        public static boolean a(MySharedPreferencesImpl mySharedPreferencesImpl) {
            FileOutputStream fileOutputStream;
            File file = mySharedPreferencesImpl.a;
            boolean zExists = file.exists();
            File file2 = mySharedPreferencesImpl.b;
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
            Map map = mySharedPreferencesImpl.c;
            a aVar = new a();
            aVar.setOutput(fileOutputStream, "utf-8");
            aVar.startDocument(null, Boolean.TRUE);
            aVar.setFeature("http://xmlpull.org/v1/doc/features.html#indent-output", true);
            b.c(map, null, aVar);
            aVar.flush();
            fileOutputStream.close();
            file2.delete();
            return true;
        }

        public final boolean b() {
            boolean z;
            synchronized (this) {
                z = this.d;
            }
            return z;
        }

        public final void c(HashMap map) {
            if (map != null) {
                synchronized (this) {
                    this.c = map;
                }
            }
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final boolean checkFile() {
            File file = this.a;
            return file != null && new File(file.getAbsolutePath()).exists();
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final boolean contains(String str) {
            boolean zContainsKey;
            synchronized (this) {
                zContainsKey = this.c.containsKey(str);
            }
            return zContainsKey;
        }

        public final void d() {
            synchronized (this) {
                this.d = true;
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
                map = new HashMap(this.c);
            }
            return map;
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final boolean getBoolean(String str, boolean z) {
            synchronized (this) {
                try {
                    Boolean bool = (Boolean) this.c.get(str);
                    if (bool != null) {
                        z = bool.booleanValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final float getFloat(String str, float f2) {
            synchronized (this) {
                try {
                    Float f3 = (Float) this.c.get(str);
                    if (f3 != null) {
                        f2 = f3.floatValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return f2;
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final int getInt(String str, int i) {
            synchronized (this) {
                try {
                    Integer num = (Integer) this.c.get(str);
                    if (num != null) {
                        i = num.intValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return i;
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final long getLong(String str, long j) {
            synchronized (this) {
                try {
                    Long l = (Long) this.c.get(str);
                    if (l != null) {
                        j = l.longValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return j;
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final String getString(String str, String str2) {
            synchronized (this) {
                String str3 = (String) this.c.get(str);
                if (str3 != null) {
                    str2 = str3;
                }
            }
            return str2;
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final void registerOnSharedPreferenceChangeListener(MySharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            synchronized (this) {
                this.e.put(onSharedPreferenceChangeListener, f);
            }
        }

        @Override // com.ta.utdid2.core.persistent.MySharedPreferences
        public final void unregisterOnSharedPreferenceChangeListener(MySharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            synchronized (this) {
                this.e.remove(onSharedPreferenceChangeListener);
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
    public MySharedPreferences getMySharedPreferences(String str, int i) throws Throwable {
        MySharedPreferencesImpl mySharedPreferencesImpl;
        ?? r0;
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
                                        ?? r3 = A;
                                        fileInputStream2 = fileInputStream5;
                                        CanRead = r3;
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
                                                            r0 = mySharedPreferencesImpl2;
                                                        } else {
                                                            mySharedPreferencesImpl = this.sSharedPrefs.get(sharedPrefsFile);
                                                            if (mySharedPreferencesImpl == null) {
                                                                r0 = mySharedPreferencesImpl;
                                                                MySharedPreferencesImpl mySharedPreferencesImpl3 = new MySharedPreferencesImpl(sharedPrefsFile, A);
                                                                this.sSharedPrefs.put(sharedPrefsFile, mySharedPreferencesImpl3);
                                                                r0 = mySharedPreferencesImpl3;
                                                            }
                                                        }
                                                        return r0;
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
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
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                            CanRead = CanRead;
                                        }
                                        A = CanRead;
                                    } catch (Exception unused8) {
                                        ?? r4 = A;
                                        fileInputStream3 = fileInputStream5;
                                        CanRead = r4;
                                        if (fileInputStream3 != null) {
                                            fileInputStream3.close();
                                            CanRead = CanRead;
                                        }
                                        A = CanRead;
                                    } catch (Throwable th4) {
                                        th = th4;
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
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                synchronized (GLOBAL_COMMIT_LOCK) {
                    if (mySharedPreferencesImpl2 != 0) {
                        mySharedPreferencesImpl2.c(A);
                        r0 = mySharedPreferencesImpl2;
                    } else {
                        mySharedPreferencesImpl = this.sSharedPrefs.get(sharedPrefsFile);
                        if (mySharedPreferencesImpl == null) {
                            r0 = mySharedPreferencesImpl;
                            MySharedPreferencesImpl mySharedPreferencesImpl4 = new MySharedPreferencesImpl(sharedPrefsFile, A);
                            this.sSharedPrefs.put(sharedPrefsFile, mySharedPreferencesImpl4);
                            r0 = mySharedPreferencesImpl4;
                        }
                    }
                }
                return r0;
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }
}
