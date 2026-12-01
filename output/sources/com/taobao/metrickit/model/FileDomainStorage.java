package com.taobao.metrickit.model;

import android.app.Application;
import android.taobao.windvane.jsbridge.api.d;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import aq0.a0;
import com.taobao.ju.track.param.BaseParamBuilder;
import com.taobao.metrickit.utils.FileUtils;
import com.taobao.monitor.performance.common.ParseUtil;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FileDomainStorage implements IDomainStorage {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String KEY_PATH_SAVE_TYPE = "retention_type_use_parse_key_type";
    private static final int MAX_FILE_COUNT = 10;
    public static final String SLICE_DATA_DIR = a0.b(new StringBuilder("metrickit"), File.separator, "upload");
    private final Application application;
    private boolean isKeyPathSaveType;
    private final String pluginDataPrefix;
    private final File saveIn;

    public FileDomainStorage(@NonNull Application application, @NonNull String str, long j12) {
        this(application, str, new File(path(application) + makeFileName(IDomainStorage.SIMPLE_DATE_FORMAT.format(new Date()), j12)));
    }

    public static void checkFileNum(Application application) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(application.getCacheDir().getPath());
        String str = File.separator;
        sb2.append(str);
        File[] fileArrListFiles = new File(a0.b(sb2, SLICE_DATA_DIR, str)).listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length < 10) {
            return;
        }
        Arrays.sort(fileArrListFiles, new a());
        for (int i12 = 0; i12 < fileArrListFiles.length - 9; i12++) {
            fileArrListFiles[i12].delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$checkFileNum$14(File file, File file2) {
        return Long.compare(file2.lastModified(), file.lastModified());
    }

    public static String makeFileName(@NonNull String str, long j12) {
        return "metrickit_V1_" + j12 + BaseParamBuilder.DIVIDER + str + ".txt";
    }

    public static String path(Application application) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(application.getCacheDir().getPath());
        String str = File.separator;
        sb2.append(str);
        return a0.b(sb2, SLICE_DATA_DIR, str);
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
    public boolean getBoolean(@NonNull String str, boolean z12) {
        throw new RuntimeException("FileDomainStorage cannot be read!");
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    @NonNull
    public IDomainStorage.Editor getEditor() {
        return new FileEditor();
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    public Map<String, ?> getEncodedAll() throws Throwable {
        String strFromFile = FileUtils.getStrFromFile(this.saveIn);
        if (TextUtils.isEmpty(strFromFile)) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        for (String str : strFromFile.split("\n")) {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split(" ", 2);
                if (strArrSplit.length == 2) {
                    String[] strArrSplit2 = strArrSplit[1].split("=", 2);
                    if (strArrSplit2.length == 2 && !TextUtils.isEmpty(strArrSplit2[0])) {
                        String str2 = strArrSplit[0];
                        str2.getClass();
                        switch (str2) {
                            case "String":
                                map.put(strArrSplit2[0], strArrSplit2[1]);
                                break;
                            case "incrementInt":
                                Object obj = map.get(strArrSplit2[0]);
                                int i12 = ParseUtil.parseInt(strArrSplit2[1], 1);
                                if (obj instanceof Integer) {
                                    map.put(strArrSplit2[0], Integer.valueOf(((Integer) obj).intValue() + i12));
                                    break;
                                } else {
                                    map.put(strArrSplit2[0], Integer.valueOf(i12));
                                    break;
                                }
                                break;
                            case "incrementLong":
                                Object obj2 = map.get(strArrSplit2[0]);
                                long j12 = ParseUtil.parseLong(strArrSplit2[1], 1L);
                                if (obj2 instanceof Long) {
                                    map.put(strArrSplit2[0], Long.valueOf(((Long) obj2).longValue() + j12));
                                    break;
                                } else {
                                    map.put(strArrSplit2[0], Long.valueOf(j12));
                                    break;
                                }
                                break;
                            case "int":
                                map.put(strArrSplit2[0], Integer.valueOf(Integer.parseInt(strArrSplit2[1])));
                                break;
                            case "long":
                                map.put(strArrSplit2[0], Long.valueOf(Long.parseLong(strArrSplit2[1])));
                                break;
                            case "boolean":
                                map.put(strArrSplit2[0], Boolean.valueOf(Boolean.parseBoolean(strArrSplit2[1])));
                                break;
                            case "float":
                                map.put(strArrSplit2[0], Float.valueOf(Float.parseFloat(strArrSplit2[1])));
                                break;
                            case "addElement":
                                Object obj3 = map.get(strArrSplit2[0]);
                                String str3 = strArrSplit2[1];
                                if (obj3 instanceof String) {
                                    map.put(strArrSplit2[0], obj3 + "," + str3);
                                    break;
                                } else {
                                    map.put(strArrSplit2[0], str3);
                                    break;
                                }
                                break;
                        }
                    }
                }
            }
        }
        return map;
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    public float getFloat(@NonNull String str, float f12) {
        throw new RuntimeException("FileDomainStorage cannot be read!");
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    public int getInt(@NonNull String str, int i12) {
        throw new RuntimeException("FileDomainStorage cannot be read!");
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    public long getLong(@NonNull String str, long j12) {
        throw new RuntimeException("FileDomainStorage cannot be read!");
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    public String getString(@NonNull String str, String str2) {
        throw new RuntimeException("FileDomainStorage cannot be read!");
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    @NonNull
    public IDomainStorage getSubDomain(String str) {
        if (this.isKeyPathSaveType) {
            throw new RuntimeException("KEY_PATH_SAVE_TYPE cannot getSubDomain!");
        }
        b.a(this, str);
        return new FileDomainStorage(this.application, a0.b(new StringBuilder(), this.pluginDataPrefix, str), this.saveIn);
    }

    @Override // com.taobao.metrickit.model.IDomainStorage
    @NonNull
    public Set<String> keySet() {
        throw new RuntimeException("FileDomainStorage cannot be read!");
    }

    public class FileEditor implements IDomainStorage.Editor {
        private boolean append;
        private final Set<String> newData;

        private FileEditor() {
            this.newData = new HashSet();
            this.append = true;
        }

        private void addData(String str, String str2, String str3) {
            this.newData.add(str + " " + str2 + "=" + str3);
        }

        private String encodeKey(String str) {
            return FileDomainStorage.this.isKeyPathSaveType ? b.f(str) : b.e(str);
        }

        @Override // com.taobao.metrickit.model.IDomainStorage.Editor
        public IDomainStorage.Editor addAll(Map<String, ?> map) {
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, ?> entry : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey())) {
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            putString(entry.getKey(), (String) value);
                        }
                        if (value instanceof Boolean) {
                            putBoolean(entry.getKey(), ((Boolean) entry.getValue()).booleanValue());
                        }
                        if (value instanceof Integer) {
                            putInt(entry.getKey(), ((Integer) entry.getValue()).intValue());
                        }
                        if (value instanceof Long) {
                            putLong(entry.getKey(), ((Long) entry.getValue()).longValue());
                        }
                        if (value instanceof Float) {
                            putFloat(entry.getKey(), ((Float) entry.getValue()).floatValue());
                        }
                    }
                }
            }
            return this;
        }

        @Override // com.taobao.metrickit.model.IDomainStorage.Editor
        public IDomainStorage.Editor addElement(@NonNull String str, String str2) {
            String strEncodeKey = encodeKey(str);
            FileDomainStorage fileDomainStorage = FileDomainStorage.this;
            fileDomainStorage.getClass();
            b.b(fileDomainStorage, strEncodeKey);
            addData("addElement", FileDomainStorage.this.pluginDataPrefix + strEncodeKey, str2);
            return this;
        }

        @Override // com.taobao.metrickit.model.IDomainStorage.Editor
        public IDomainStorage.Editor clear() {
            this.append = false;
            return this;
        }

        @Override // com.taobao.metrickit.model.IDomainStorage.Editor
        public void commit() throws Throwable {
            if (!FileDomainStorage.this.saveIn.exists()) {
                FileDomainStorage.checkFileNum(FileDomainStorage.this.application);
            }
            StringBuilder sb2 = new StringBuilder(200);
            Iterator<String> it = this.newData.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append("\n");
            }
            FileUtils.writeTo(FileDomainStorage.this.saveIn.getPath(), sb2.toString(), this.append);
            this.newData.clear();
        }

        @Override // com.taobao.metrickit.model.IDomainStorage.Editor
        public boolean hasChanged() {
            return !this.newData.isEmpty();
        }

        @Override // com.taobao.metrickit.model.IDomainStorage.Editor
        public IDomainStorage.Editor incrementInt(@NonNull String str) {
            String strEncodeKey = encodeKey(str);
            FileDomainStorage fileDomainStorage = FileDomainStorage.this;
            fileDomainStorage.getClass();
            b.b(fileDomainStorage, strEncodeKey);
            addData("incrementInt", FileDomainStorage.this.pluginDataPrefix + strEncodeKey, null);
            return this;
        }

        @Override // com.taobao.metrickit.model.IDomainStorage.Editor
        public IDomainStorage.Editor incrementLong(@NonNull String str) {
            String strEncodeKey = encodeKey(str);
            FileDomainStorage fileDomainStorage = FileDomainStorage.this;
            fileDomainStorage.getClass();
            b.b(fileDomainStorage, strEncodeKey);
            addData("incrementLong", FileDomainStorage.this.pluginDataPrefix + strEncodeKey, null);
            return this;
        }

        @Override // com.taobao.metrickit.model.IDomainStorage.Editor
        public IDomainStorage.Editor putBoolean(@NonNull String str, boolean z12) {
            String strEncodeKey = encodeKey(str);
            FileDomainStorage fileDomainStorage = FileDomainStorage.this;
            fileDomainStorage.getClass();
            b.b(fileDomainStorage, strEncodeKey);
            addData("boolean", FileDomainStorage.this.pluginDataPrefix + strEncodeKey, String.valueOf(z12));
            return this;
        }

        @Override // com.taobao.metrickit.model.IDomainStorage.Editor
        public IDomainStorage.Editor putFloat(@NonNull String str, float f12) {
            String strEncodeKey = encodeKey(str);
            FileDomainStorage fileDomainStorage = FileDomainStorage.this;
            fileDomainStorage.getClass();
            b.b(fileDomainStorage, strEncodeKey);
            addData("float", FileDomainStorage.this.pluginDataPrefix + strEncodeKey, String.valueOf(f12));
            return this;
        }

        @Override // com.taobao.metrickit.model.IDomainStorage.Editor
        public IDomainStorage.Editor putInt(@NonNull String str, int i12) {
            String strEncodeKey = encodeKey(str);
            FileDomainStorage fileDomainStorage = FileDomainStorage.this;
            fileDomainStorage.getClass();
            b.b(fileDomainStorage, strEncodeKey);
            addData("int", FileDomainStorage.this.pluginDataPrefix + strEncodeKey, String.valueOf(i12));
            return this;
        }

        @Override // com.taobao.metrickit.model.IDomainStorage.Editor
        public IDomainStorage.Editor putLong(@NonNull String str, long j12) {
            String strEncodeKey = encodeKey(str);
            FileDomainStorage fileDomainStorage = FileDomainStorage.this;
            fileDomainStorage.getClass();
            b.b(fileDomainStorage, strEncodeKey);
            addData("long", FileDomainStorage.this.pluginDataPrefix + strEncodeKey, String.valueOf(j12));
            return this;
        }

        @Override // com.taobao.metrickit.model.IDomainStorage.Editor
        public IDomainStorage.Editor putString(@NonNull String str, String str2) {
            String strEncodeKey = encodeKey(str);
            FileDomainStorage fileDomainStorage = FileDomainStorage.this;
            fileDomainStorage.getClass();
            b.b(fileDomainStorage, strEncodeKey);
            addData("String", FileDomainStorage.this.pluginDataPrefix + strEncodeKey, str2);
            return this;
        }

        @Override // com.taobao.metrickit.model.IDomainStorage.Editor
        public final /* synthetic */ IDomainStorage.Editor putStringIfNotEmpty(String str, String str2) {
            return c.b(this, str, str2);
        }

        @Override // com.taobao.metrickit.model.IDomainStorage.Editor
        public IDomainStorage.Editor incrementInt(@NonNull String str, int i12) {
            String strEncodeKey = encodeKey(str);
            FileDomainStorage fileDomainStorage = FileDomainStorage.this;
            fileDomainStorage.getClass();
            b.b(fileDomainStorage, strEncodeKey);
            addData("incrementInt", FileDomainStorage.this.pluginDataPrefix + strEncodeKey, String.valueOf(i12));
            return this;
        }

        @Override // com.taobao.metrickit.model.IDomainStorage.Editor
        public IDomainStorage.Editor incrementLong(@NonNull String str, long j12) {
            String strEncodeKey = encodeKey(str);
            FileDomainStorage fileDomainStorage = FileDomainStorage.this;
            fileDomainStorage.getClass();
            b.b(fileDomainStorage, strEncodeKey);
            addData("incrementLong", FileDomainStorage.this.pluginDataPrefix + strEncodeKey, String.valueOf(j12));
            return this;
        }
    }

    public FileDomainStorage(@NonNull Application application, @NonNull String str, @NonNull File file) {
        this.isKeyPathSaveType = false;
        this.application = application;
        this.saveIn = file;
        if (TextUtils.equals(KEY_PATH_SAVE_TYPE, str)) {
            this.pluginDataPrefix = "";
            this.isKeyPathSaveType = true;
        } else if (TextUtils.isEmpty(str)) {
            this.pluginDataPrefix = "";
        } else {
            this.pluginDataPrefix = d.b(str, IDomainStorage.SEPARATOR);
        }
    }
}
