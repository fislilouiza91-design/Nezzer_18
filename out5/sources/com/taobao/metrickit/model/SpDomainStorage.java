package com.taobao.metrickit.model;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.taobao.windvane.jsbridge.api.d;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import aq0.a0;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SpDomainStorage implements IDomainStorage {
    public static final String SP_FROM_AREA = "from";
    public static final String SP_NAME = "MetricKitDomainStorage";
    public static final String SP_NAME_PREFIX = "MetricKitData_";
    public static final String SP_TO_AREA = "to";
    private static boolean sInit = false;
    private static volatile SharedPreferences sharedPreferences;
    private final Application application;
    private final String pluginDataPrefix;
    private final DomainUnifiedEditor unifiedEditor;

    public SpDomainStorage(@NonNull Application application, @NonNull String str) {
        this(application, str, new DomainUnifiedEditor(application));
    }

    public static long cachedLaunchSession(Application application) {
        return getSharedPreferences(application).getLong(IDomainStorage.VALID_STORAGE_LAUNCH_SESSION, -1L);
    }

    public static int cachedPid(@NonNull Application application) {
        return getSharedPreferences(application).getInt(IDomainStorage.VALID_STORAGE_PID, 0);
    }

    public static SharedPreferences getSharedPreferences(Context context) {
        if (sharedPreferences == null) {
            synchronized (SpDomainStorage.class) {
                try {
                    if (sharedPreferences == null) {
                        sharedPreferences = context.getSharedPreferences(SP_NAME, 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sharedPreferences;
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    public final /* synthetic */ void checkKeyValid(String str) {
        b.a(this, str);
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    public final /* synthetic */ void checkSeparatedKeyValid(String str) {
        b.b(this, str);
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    public boolean getBoolean(@NonNull String str, boolean z) {
        b.a(this, str);
        return getSharedPreferences(this.application).getBoolean(this.pluginDataPrefix + str, z);
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    @NonNull
    public IDomainStorage.Editor getEditor() {
        return new IDomainStorage.Editor() { // from class: com.taobao.metrickit.model.SpDomainStorage.1
            @Override // com.taobao.metrickit.model.IDomainStorage.Editor
            public final /* synthetic */ IDomainStorage.Editor addAll(Map map) {
                return c.a(this, map);
            }

            @Override // com.taobao.metrickit.model.IDomainStorage.Editor
            public IDomainStorage.Editor addElement(@NonNull String str, String str2) {
                SpDomainStorage spDomainStorage = SpDomainStorage.this;
                spDomainStorage.getClass();
                b.a(spDomainStorage, str);
                SpDomainStorage.this.unifiedEditor.addElement(SpDomainStorage.this.pluginDataPrefix + str, str2);
                return this;
            }

            @Override // com.taobao.metrickit.model.IDomainStorage.Editor
            public IDomainStorage.Editor clear() {
                SpDomainStorage.this.unifiedEditor.clear();
                return this;
            }

            @Override // com.taobao.metrickit.model.IDomainStorage.Editor
            public void commit() {
                SpDomainStorage.this.unifiedEditor.commit();
            }

            @Override // com.taobao.metrickit.model.IDomainStorage.Editor
            public boolean hasChanged() {
                return SpDomainStorage.this.unifiedEditor.hasChanged();
            }

            @Override // com.taobao.metrickit.model.IDomainStorage.Editor
            public IDomainStorage.Editor incrementInt(@NonNull String str) {
                putInt(str, SpDomainStorage.this.getInt(str, 0) + 1);
                return this;
            }

            @Override // com.taobao.metrickit.model.IDomainStorage.Editor
            public IDomainStorage.Editor incrementLong(@NonNull String str) {
                putLong(str, SpDomainStorage.this.getLong(str, 0L) + 1);
                return this;
            }

            @Override // com.taobao.metrickit.model.IDomainStorage.Editor
            public IDomainStorage.Editor putBoolean(@NonNull String str, boolean z) {
                SpDomainStorage spDomainStorage = SpDomainStorage.this;
                spDomainStorage.getClass();
                b.a(spDomainStorage, str);
                SpDomainStorage.this.unifiedEditor.putBoolean(SpDomainStorage.this.pluginDataPrefix + str, z);
                return this;
            }

            @Override // com.taobao.metrickit.model.IDomainStorage.Editor
            public IDomainStorage.Editor putFloat(@NonNull String str, float f) {
                SpDomainStorage spDomainStorage = SpDomainStorage.this;
                spDomainStorage.getClass();
                b.a(spDomainStorage, str);
                SpDomainStorage.this.unifiedEditor.putFloat(SpDomainStorage.this.pluginDataPrefix + str, f);
                return this;
            }

            @Override // com.taobao.metrickit.model.IDomainStorage.Editor
            public IDomainStorage.Editor putInt(@NonNull String str, int i) {
                SpDomainStorage spDomainStorage = SpDomainStorage.this;
                spDomainStorage.getClass();
                b.a(spDomainStorage, str);
                SpDomainStorage.this.unifiedEditor.putInt(SpDomainStorage.this.pluginDataPrefix + str, i);
                return this;
            }

            @Override // com.taobao.metrickit.model.IDomainStorage.Editor
            public IDomainStorage.Editor putLong(@NonNull String str, long j) {
                SpDomainStorage spDomainStorage = SpDomainStorage.this;
                spDomainStorage.getClass();
                b.a(spDomainStorage, str);
                SpDomainStorage.this.unifiedEditor.putLong(SpDomainStorage.this.pluginDataPrefix + str, j);
                return this;
            }

            @Override // com.taobao.metrickit.model.IDomainStorage.Editor
            public IDomainStorage.Editor putString(@NonNull String str, String str2) {
                SpDomainStorage spDomainStorage = SpDomainStorage.this;
                spDomainStorage.getClass();
                b.a(spDomainStorage, str);
                SpDomainStorage.this.unifiedEditor.putString(SpDomainStorage.this.pluginDataPrefix + str, str2);
                return this;
            }

            @Override // com.taobao.metrickit.model.IDomainStorage.Editor
            public final /* synthetic */ IDomainStorage.Editor putStringIfNotEmpty(String str, String str2) {
                return c.b(this, str, str2);
            }

            @Override // com.taobao.metrickit.model.IDomainStorage.Editor
            public IDomainStorage.Editor incrementInt(@NonNull String str, int i) {
                putInt(str, SpDomainStorage.this.getInt(str, 0) + i);
                return this;
            }

            @Override // com.taobao.metrickit.model.IDomainStorage.Editor
            public IDomainStorage.Editor incrementLong(@NonNull String str, long j) {
                putLong(str, SpDomainStorage.this.getLong(str, 0L) + j);
                return this;
            }
        };
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    public final /* synthetic */ Map getEncodedAll() {
        return b.c(this);
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    public float getFloat(@NonNull String str, float f) {
        b.a(this, str);
        return getSharedPreferences(this.application).getFloat(this.pluginDataPrefix + str, f);
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    public int getInt(@NonNull String str, int i) {
        b.a(this, str);
        return getSharedPreferences(this.application).getInt(this.pluginDataPrefix + str, i);
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    public long getLong(@NonNull String str, long j) {
        b.a(this, str);
        return getSharedPreferences(this.application).getLong(a0.b(new StringBuilder(), this.pluginDataPrefix, str), j);
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    public String getString(@NonNull String str, String str2) {
        b.a(this, str);
        return getSharedPreferences(this.application).getString(this.pluginDataPrefix + str, str2);
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    @NonNull
    public IDomainStorage getSubDomain(String str) {
        b.a(this, str);
        return new SpDomainStorage(this.application, a0.b(new StringBuilder(), this.pluginDataPrefix, str), this.unifiedEditor);
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    @NonNull
    public Set<String> keySet() {
        Map<String, ?> all = getSharedPreferences(this.application).getAll();
        if (all == null || all.size() == 0) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        for (String str : all.keySet()) {
            if (!TextUtils.isEmpty(str) && str.startsWith(this.pluginDataPrefix)) {
                String[] strArrSplit = str.substring(this.pluginDataPrefix.length()).split(IDomainStorage.UNESCAPED_SEPARATOR);
                if (strArrSplit.length >= 1) {
                    hashSet.add(strArrSplit[0]);
                }
            }
        }
        return hashSet;
    }

    public SpDomainStorage(@NonNull Application application, @NonNull String str, DomainUnifiedEditor domainUnifiedEditor) {
        this.pluginDataPrefix = d.b(str, IDomainStorage.SEPARATOR);
        this.application = application;
        this.unifiedEditor = domainUnifiedEditor;
        if (sInit) {
            return;
        }
        synchronized (SpDomainStorage.class) {
            try {
                if (!sInit) {
                    getSharedPreferences(application).edit().clear().putLong(IDomainStorage.VALID_STORAGE_LAUNCH_SESSION, IDomainStorage.LAUNCH_SESSION).putString(IDomainStorage.VALID_STORAGE_DATE, IDomainStorage.SIMPLE_DATE_FORMAT.format(new Date())).putInt(IDomainStorage.VALID_STORAGE_PID, Process.myPid()).apply();
                    sInit = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
