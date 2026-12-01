package com.taobao.android.riverlogger.inspector;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import aq0.a0;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.Deflater;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class DeviceInspectorAgent implements InspectorAgent {
    private static AssetManager _assetManager;
    private static final HashMap<String, Path> _topPaths = new HashMap<>();

    public static class Path {
        public final boolean isAssets;
        public final String path;
        private String[] _list = null;
        boolean needFilterApp = false;

        public Path(String str, boolean z) {
            this.path = str;
            this.isAssets = z;
        }

        public Path append(String str) {
            if (!this.path.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.path);
                str = a0.b(sb, File.separator, str);
            }
            return new Path(str, this.isAssets);
        }

        public JSONObject getInfo() {
            long length;
            JSONObject jSONObject = new JSONObject();
            boolean zIsDirectory = isDirectory();
            try {
                jSONObject.put("isDirectory", zIsDirectory);
                if (!this.isAssets) {
                    jSONObject.put("modificationTimestamp", new File(this.path).lastModified());
                }
            } catch (JSONException unused) {
            }
            try {
                if (!zIsDirectory) {
                    if (this.isAssets) {
                        try {
                            AssetFileDescriptor assetFileDescriptorOpenFd = DeviceInspectorAgent._assetManager.openFd(this.path);
                            try {
                                length = assetFileDescriptorOpenFd.getLength();
                                try {
                                    assetFileDescriptorOpenFd.close();
                                } catch (IOException unused2) {
                                }
                            } catch (Throwable th) {
                                if (assetFileDescriptorOpenFd != null) {
                                    try {
                                        assetFileDescriptorOpenFd.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        } catch (IOException unused3) {
                            length = 0;
                        }
                    } else {
                        length = new File(this.path).length();
                    }
                    if (length > 0) {
                        jSONObject.put("fileSize", length);
                    }
                    return jSONObject;
                }
                int i = 0;
                int i2 = 0;
                for (String str : list()) {
                    if (append(str).isDirectory()) {
                        i++;
                    } else {
                        i2++;
                    }
                }
                jSONObject.put("directoryCount", i).put("fileCount", i2);
            } catch (JSONException unused4) {
            }
            return jSONObject;
        }

        public boolean isDirectory() {
            if (this.isAssets) {
                return list().length > 0;
            }
            return new File(this.path).isDirectory();
        }

        public String[] list() {
            if (this.isAssets) {
                if (this._list == null) {
                    try {
                        this._list = DeviceInspectorAgent._assetManager.list(this.path);
                    } catch (IOException unused) {
                        this._list = new String[0];
                    }
                }
                return this._list;
            }
            String[] list = new File(this.path).list();
            if (list == null || !this.needFilterApp) {
                return list;
            }
            ArrayList arrayList = new ArrayList(list.length);
            for (String str : list) {
                if (str.startsWith("app_")) {
                    arrayList.add(str);
                }
            }
            return (String[]) arrayList.toArray(new String[0]);
        }

        @Nullable
        public byte[] readFile() throws IOException {
            if (!this.isAssets) {
                File file = new File(this.path);
                if (file.isFile()) {
                    return FileUtil.readFile(file, true);
                }
                return null;
            }
            InputStream inputStreamOpen = DeviceInspectorAgent._assetManager.open(this.path);
            try {
                byte[] stream = FileUtil.readStream(inputStreamOpen, true);
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return stream;
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    public DeviceInspectorAgent(@NonNull Context context) {
        HashMap<String, Path> map = _topPaths;
        map.put("Files", new Path(context.getFilesDir().getAbsolutePath(), false));
        map.put("Caches", new Path(context.getCacheDir().getAbsolutePath(), false));
        map.put("Assets", new Path("", true));
        File parentFile = context.getFilesDir().getParentFile();
        if (parentFile != null) {
            Path path = new Path(parentFile.getAbsolutePath(), false);
            path.needFilterApp = true;
            map.put("Data", path);
        }
        _assetManager = context.getAssets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Path getRealPath(String str) {
        int iIndexOf = str.indexOf(File.separator);
        if (iIndexOf <= 0) {
            return _topPaths.get(str);
        }
        Path path = _topPaths.get(str.substring(0, iIndexOf));
        if (path == null) {
            return null;
        }
        String strSubstring = str.substring(iIndexOf + 1);
        if (path.isAssets) {
            return path.append(strSubstring);
        }
        String absolutePath = new File(path.path, strSubstring).getAbsolutePath();
        if (absolutePath.startsWith(path.path)) {
            String strSubstring2 = absolutePath.substring(path.path.length());
            if (strSubstring2.isEmpty()) {
                return path;
            }
            if (strSubstring2.charAt(0) == File.separatorChar) {
                return path.append(strSubstring2.substring(1));
            }
        }
        return null;
    }

    @Override // com.taobao.android.riverlogger.inspector.InspectorAgent
    public void connectionChanged(boolean z) {
    }

    @Override // com.taobao.android.riverlogger.inspector.InspectorAgent
    public Map<String, InspectorCommandHandler> getCommands() {
        return new HashMap<String, InspectorCommandHandler>() { // from class: com.taobao.android.riverlogger.inspector.DeviceInspectorAgent.1
            {
                put("Device.readDirectory", new InspectorCommandHandler() { // from class: com.taobao.android.riverlogger.inspector.DeviceInspectorAgent.1.1
                    @Override // com.taobao.android.riverlogger.inspector.InspectorCommandHandler
                    public void handle(@NonNull JSONObject jSONObject, @NonNull InspectorCommandContext inspectorCommandContext) {
                        String strOptString = jSONObject.optString("path");
                        JSONObject jSONObject2 = new JSONObject();
                        if (strOptString.isEmpty()) {
                            for (Map.Entry entry : DeviceInspectorAgent._topPaths.entrySet()) {
                                try {
                                    jSONObject2.put((String) entry.getKey(), ((Path) entry.getValue()).getInfo());
                                } catch (JSONException unused) {
                                }
                            }
                        } else {
                            Path realPath = DeviceInspectorAgent.getRealPath(strOptString);
                            if (realPath != null) {
                                for (String str : realPath.list()) {
                                    try {
                                        jSONObject2.put(str, realPath.append(str).getInfo());
                                    } catch (JSONException unused2) {
                                    }
                                }
                            }
                        }
                        inspectorCommandContext.callbackSuccess(jSONObject2);
                    }
                });
                put("Device.readFile", new InspectorCommandHandler() { // from class: com.taobao.android.riverlogger.inspector.DeviceInspectorAgent.1.2
                    @Override // com.taobao.android.riverlogger.inspector.InspectorCommandHandler
                    public void handle(@NonNull JSONObject jSONObject, @NonNull InspectorCommandContext inspectorCommandContext) {
                        String strAddStream;
                        Path realPath = DeviceInspectorAgent.getRealPath(jSONObject.optString("path"));
                        if (realPath == null) {
                            inspectorCommandContext.callbackFailed(101, "Invalid path");
                            return;
                        }
                        try {
                            byte[] file = realPath.readFile();
                            JSONObject jSONObjectPut = new JSONObject().put("size", file == null ? 0 : file.length);
                            if (file != null) {
                                Deflater deflater = new Deflater();
                                deflater.setInput(file);
                                deflater.finish();
                                byte[] bArr = new byte[file.length];
                                deflater.deflate(bArr);
                                if (deflater.finished()) {
                                    strAddStream = InspectorNativeAgent.addStream(bArr);
                                    jSONObjectPut.put("gzip", true);
                                } else {
                                    strAddStream = InspectorNativeAgent.addStream(file);
                                }
                                deflater.end();
                                jSONObjectPut.put(MonitorCacheEvent.RESOURCE_STREAM, strAddStream);
                            }
                            inspectorCommandContext.callbackSuccess(jSONObjectPut);
                        } catch (IOException | JSONException unused) {
                            inspectorCommandContext.callbackFailed(102, "Read file failed");
                        }
                    }
                });
            }
        };
    }

    @Override // com.taobao.android.riverlogger.inspector.InspectorAgent
    public void sessionClosed(@NonNull String str) {
    }

    @Override // com.taobao.android.riverlogger.inspector.InspectorAgent
    public void sessionOpened(@NonNull String str) {
    }
}
