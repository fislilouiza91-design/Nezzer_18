package com.taobao.accs.asp;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.taobao.windvane.jsbridge.api.d;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
abstract class BaseSharedPreferences implements SharedPreferences {
    static final int TYPE_CORE = 0;
    static final int TYPE_EDGE = 1;
    final File mLockFile;
    final String mName;
    final SharedPreferences mSystemSP;
    private final int mType;
    private static final Handler sUiHandler = new Handler(Looper.getMainLooper());
    private static final Object CONTENT = new Object();
    private final WeakHashMap<SharedPreferences.OnSharedPreferenceChangeListener, Object> mListeners = new WeakHashMap<>();
    private final Object mLock = new Object();
    Map<String, MemoryObject> mMap = new HashMap();
    boolean mLoaded = false;

    public abstract class BaseEditor implements SharedPreferences.Editor {
        private final Object mEditorLock = new Object();
        private Bundle mModified = new Bundle();
        private boolean mClear = false;

        public BaseEditor() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:48:0x00d7 A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:15:0x003e, B:17:0x0042, B:19:0x004c, B:23:0x0059, B:24:0x0064, B:26:0x006a, B:28:0x007a, B:29:0x0082, B:31:0x008e, B:35:0x0097, B:38:0x00a2, B:48:0x00d7, B:39:0x00aa, B:41:0x00b4, B:43:0x00c2, B:46:0x00c9, B:50:0x00dc, B:52:0x00e8, B:53:0x0102, B:54:0x0109), top: B:61:0x003e, outer: #1 }] */
        public MemoryCommitResult commitToMemory(long j12) {
            ArrayList arrayList;
            HashSet hashSet;
            boolean z12;
            MemoryCommitResult memoryCommitResult;
            Object obj;
            synchronized (BaseSharedPreferences.this.mLock) {
                try {
                    boolean z13 = BaseSharedPreferences.this.mListeners.size() > 0;
                    if (z13) {
                        arrayList = new ArrayList();
                        hashSet = new HashSet(BaseSharedPreferences.this.mListeners.keySet());
                    } else {
                        arrayList = null;
                        hashSet = null;
                    }
                    synchronized (this.mEditorLock) {
                        try {
                            if (!this.mClear || BaseSharedPreferences.this.mMap.isEmpty()) {
                                z12 = false;
                            } else {
                                BaseSharedPreferences.this.mMap.clear();
                                z12 = true;
                            }
                            boolean z14 = z12;
                            for (String str : this.mModified.keySet()) {
                                Object hashSet2 = this.mModified.get(str);
                                if (hashSet2 instanceof ArrayList) {
                                    hashSet2 = new HashSet((ArrayList) hashSet2);
                                }
                                MemoryObject memoryObject = BaseSharedPreferences.this.mMap.get(str);
                                if (memoryObject == null || memoryObject.timestampVersion < j12) {
                                    if (hashSet2 == null) {
                                        if (BaseSharedPreferences.this.mMap.containsKey(str)) {
                                            BaseSharedPreferences.this.mMap.remove(str);
                                            if (z13) {
                                                arrayList.add(str);
                                            }
                                            z14 = true;
                                        }
                                    } else if (!BaseSharedPreferences.this.mMap.containsKey(str) || (obj = BaseSharedPreferences.this.mMap.get(str).value) == null || !obj.equals(hashSet2)) {
                                        BaseSharedPreferences baseSharedPreferences = BaseSharedPreferences.this;
                                        baseSharedPreferences.mMap.put(str, baseSharedPreferences.new MemoryObject(hashSet2, j12));
                                        if (z13) {
                                            arrayList.add(str);
                                        }
                                        z14 = true;
                                    }
                                }
                            }
                            memoryCommitResult = new MemoryCommitResult(z14, arrayList, hashSet);
                            memoryCommitResult.changesMade = z14;
                            if (z14) {
                                ModifiedRecord modifiedRecord = new ModifiedRecord(BaseSharedPreferences.this.mName);
                                modifiedRecord.isClear = this.mClear;
                                modifiedRecord.modified = new Bundle(this.mModified);
                                modifiedRecord.timestampVersion = j12;
                                memoryCommitResult.modifiedRecord = modifiedRecord;
                            }
                            this.mModified.clear();
                            this.mClear = false;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return memoryCommitResult;
        }

        private void saveEditor() {
            final MemoryCommitResult memoryCommitResultCommitToMemory = commitToMemory(SystemClock.elapsedRealtimeNanos());
            if (memoryCommitResultCommitToMemory.changesMade) {
                AThreadPool.submitWriteTask(new Runnable() { // from class: com.taobao.accs.asp.BaseSharedPreferences.BaseEditor.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BaseEditor.this.commitToDisk(memoryCommitResultCommitToMemory);
                    }
                });
            }
            BaseSharedPreferences.this.notifyListeners(memoryCommitResultCommitToMemory);
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            saveEditor();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            synchronized (this.mEditorLock) {
                this.mClear = true;
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            saveEditor();
            return true;
        }

        public abstract void commitToDisk(MemoryCommitResult memoryCommitResult);

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z12) {
            synchronized (this.mEditorLock) {
                this.mModified.putBoolean(str, z12);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f12) {
            synchronized (this.mEditorLock) {
                this.mModified.putFloat(str, f12);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i12) {
            synchronized (this.mEditorLock) {
                this.mModified.putInt(str, i12);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j12) {
            synchronized (this.mEditorLock) {
                this.mModified.putLong(str, j12);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, @Nullable String str2) {
            synchronized (this.mEditorLock) {
                this.mModified.putString(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, @Nullable Set<String> set) {
            synchronized (this.mEditorLock) {
                this.mModified.putStringArrayList(str, set == null ? null : new ArrayList<>(set));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            synchronized (this.mEditorLock) {
                this.mModified.putParcelable(str, null);
            }
            return this;
        }
    }

    public class MemoryCommitResult {
        boolean changesMade;

        @Nullable
        final List<String> keysModified;

        @Nullable
        final Set<SharedPreferences.OnSharedPreferenceChangeListener> listeners;
        ModifiedRecord modifiedRecord;

        private MemoryCommitResult(@Nullable boolean z12, @Nullable List<String> list, Set<SharedPreferences.OnSharedPreferenceChangeListener> set) {
            this.changesMade = z12;
            this.keysModified = list;
            this.listeners = set;
        }
    }

    public BaseSharedPreferences(Context context, String str, SharedPreferences sharedPreferences, int i12) {
        this.mName = str;
        this.mLockFile = getLockFile(context, str);
        this.mSystemSP = sharedPreferences;
        this.mType = i12;
        AThreadPool.submitLoadTask(new Runnable() { // from class: com.taobao.accs.asp.BaseSharedPreferences.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (BaseSharedPreferences.this.mLock) {
                    BaseSharedPreferences.this.loadFromSP();
                    BaseSharedPreferences.this.mLock.notifyAll();
                }
            }
        });
    }

    private void awaitLoadedLocked() {
        while (!this.mLoaded) {
            try {
                this.mLock.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    private File getLockFile(Context context, String str) {
        File file = new File(context.getFilesDir(), "shared_prefs");
        if (!file.exists()) {
            file.mkdir();
        }
        return new File(file, d.b(str, ".lock"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyListeners(MemoryCommitResult memoryCommitResult) {
        List<String> list;
        if (memoryCommitResult.listeners == null || !memoryCommitResult.changesMade || (list = memoryCommitResult.keysModified) == null || list.size() == 0) {
            return;
        }
        for (int size = memoryCommitResult.keysModified.size() - 1; size >= 0; size--) {
            final String str = memoryCommitResult.keysModified.get(size);
            for (final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : memoryCommitResult.listeners) {
                if (onSharedPreferenceChangeListener != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        onSharedPreferenceChangeListener.onSharedPreferenceChanged(this, str);
                    } else {
                        sUiHandler.post(new Runnable() { // from class: com.taobao.accs.asp.BaseSharedPreferences.3
                            @Override // java.lang.Runnable
                            public void run() {
                                onSharedPreferenceChangeListener.onSharedPreferenceChanged(BaseSharedPreferences.this, str);
                            }
                        });
                    }
                }
            }
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        boolean zContainsKey;
        synchronized (this.mLock) {
            awaitLoadedLocked();
            zContainsKey = this.mMap.containsKey(str);
        }
        return zContainsKey;
    }

    public abstract BaseEditor customEdit();

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        synchronized (this.mLock) {
            awaitLoadedLocked();
        }
        return customEdit();
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        HashMap map;
        synchronized (this.mLock) {
            try {
                awaitLoadedLocked();
                map = new HashMap();
                for (Map.Entry<String, MemoryObject> entry : this.mMap.entrySet()) {
                    map.put(entry.getKey(), entry.getValue().value);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z12) {
        synchronized (this.mLock) {
            try {
                awaitLoadedLocked();
                MemoryObject memoryObject = this.mMap.get(str);
                Boolean bool = memoryObject != null ? (Boolean) memoryObject.value : null;
                if (bool != null) {
                    z12 = bool.booleanValue();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z12;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f12) {
        synchronized (this.mLock) {
            try {
                awaitLoadedLocked();
                MemoryObject memoryObject = this.mMap.get(str);
                Float f13 = memoryObject != null ? (Float) memoryObject.value : null;
                if (f13 != null) {
                    f12 = f13.floatValue();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f12;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i12) {
        synchronized (this.mLock) {
            try {
                awaitLoadedLocked();
                MemoryObject memoryObject = this.mMap.get(str);
                Integer num = memoryObject != null ? (Integer) memoryObject.value : null;
                if (num != null) {
                    i12 = num.intValue();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i12;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j12) {
        synchronized (this.mLock) {
            try {
                awaitLoadedLocked();
                MemoryObject memoryObject = this.mMap.get(str);
                Long l12 = memoryObject != null ? (Long) memoryObject.value : null;
                if (l12 != null) {
                    j12 = l12.longValue();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return j12;
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public String getString(String str, @Nullable String str2) {
        synchronized (this.mLock) {
            try {
                awaitLoadedLocked();
                MemoryObject memoryObject = this.mMap.get(str);
                String str3 = memoryObject != null ? (String) memoryObject.value : null;
                if (str3 != null) {
                    str2 = str3;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str2;
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public Set<String> getStringSet(String str, @Nullable Set<String> set) {
        synchronized (this.mLock) {
            try {
                awaitLoadedLocked();
                MemoryObject memoryObject = this.mMap.get(str);
                Set<String> set2 = memoryObject != null ? (Set) memoryObject.value : null;
                if (set2 != null) {
                    set = set2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return set;
    }

    public abstract void loadFromSP();

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        synchronized (this.mLock) {
            this.mListeners.put(onSharedPreferenceChangeListener, CONTENT);
        }
    }

    public void sync(ModifiedRecord modifiedRecord) {
        synchronized (this.mLock) {
            awaitLoadedLocked();
        }
        final BaseEditor baseEditorCustomEdit = customEdit();
        baseEditorCustomEdit.mModified = modifiedRecord.modified;
        baseEditorCustomEdit.mClear = modifiedRecord.isClear;
        final MemoryCommitResult memoryCommitResultCommitToMemory = baseEditorCustomEdit.commitToMemory(modifiedRecord.timestampVersion);
        if (memoryCommitResultCommitToMemory.changesMade && this.mType == 0) {
            AThreadPool.submitWriteTask(new Runnable() { // from class: com.taobao.accs.asp.BaseSharedPreferences.2
                @Override // java.lang.Runnable
                public void run() {
                    baseEditorCustomEdit.commitToDisk(memoryCommitResultCommitToMemory);
                }
            });
        }
        notifyListeners(memoryCommitResultCommitToMemory);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        synchronized (this.mLock) {
            this.mListeners.remove(onSharedPreferenceChangeListener);
        }
    }

    public class MemoryObject {
        long timestampVersion;
        Object value;

        public MemoryObject(Object obj) {
            this.value = obj;
        }

        public MemoryObject(Object obj, long j12) {
            this.value = obj;
            this.timestampVersion = j12;
        }
    }
}
