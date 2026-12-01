package com.taobao.android.riverlogger.inspector;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.riverlogger.RVLRemoteConnectCallback;
import com.taobao.android.riverlogger.internal.RVLUtils;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class RemoteChannel extends Channel {
    private static final String InfoEnabledKey = "enabled";
    private static final String InfoServerKey = "server";
    private static File _configFile;
    private RVLRemoteConnectCallback _connectCallback;
    private int _failCount = 0;
    private boolean _persisted;
    private final String _server;
    private volatile RVLWebSocketClient _socket;

    public RemoteChannel(@NonNull String str) {
        this._server = str;
        getSocket();
    }

    public static /* synthetic */ int access$108(RemoteChannel remoteChannel) {
        int i = remoteChannel._failCount;
        remoteChannel._failCount = i + 1;
        return i;
    }

    public static RemoteChannel createPersistServer(String str) {
        JSONObject json;
        if (str == null) {
            return null;
        }
        File file = new File(str, "rc_config");
        _configFile = file;
        byte[] file2 = FileUtil.readFile(file, false);
        if (file2 == null || (json = RVLUtils.parseJSON(new String(file2, StandardCharsets.UTF_8))) == null) {
            return null;
        }
        String strOptString = json.optString("server");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        RemoteChannel remoteChannel = new RemoteChannel(strOptString);
        remoteChannel.setPersisted(true);
        JSONArray jSONArrayOptJSONArray = json.optJSONArray(InfoEnabledKey);
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            HashSet hashSet = new HashSet();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString2 = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString2)) {
                    hashSet.add(strOptString2);
                }
            }
            remoteChannel._enabled.addAll(hashSet);
        }
        return remoteChannel;
    }

    private void createSocket() {
        this._socket = new RVLWebSocketClient(URI.create(this._server), new WebSocketCallback() { // from class: com.taobao.android.riverlogger.inspector.RemoteChannel.1
            @Override // com.taobao.android.riverlogger.inspector.WebSocketCallback
            public void onSocketClose(int i, String str) {
                RemoteChannel.access$108(RemoteChannel.this);
                if (i == 4040) {
                    str = "Debug page is closed";
                } else if (TextUtils.isEmpty(str)) {
                    str = "WebSocket closed";
                }
                RemoteChannel.this.receiveError(i, str);
                if (i == 4040) {
                    RemoteChannel.this.close(str);
                } else if (RemoteChannel.this._failCount >= 3) {
                    RemoteChannel.this.close("connect failed");
                }
                RemoteChannel.this._socket = null;
            }

            @Override // com.taobao.android.riverlogger.inspector.WebSocketCallback
            public void onSocketError(String str) {
                if (TextUtils.isEmpty(str)) {
                    str = "WebSocket error";
                }
                RemoteChannel.this.receiveError(-1, str);
                RemoteChannel.this._socket = null;
            }

            @Override // com.taobao.android.riverlogger.inspector.WebSocketCallback
            public void onSocketMessage(String str) {
                RemoteChannel.this._failCount = 0;
                RemoteChannel.this.receiveMessage(str);
            }

            @Override // com.taobao.android.riverlogger.inspector.WebSocketCallback
            public void onSocketOpen() {
                RemoteChannel.this.socketConnected();
            }
        });
        if (this._isAdded) {
            sendClientInfo();
        }
    }

    private RVLWebSocketClient getSocket() {
        if (this._socket == null) {
            synchronized (this) {
                try {
                    if (this._socket == null) {
                        createSocket();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this._socket;
    }

    private void persistServer() {
        if (!this._persisted || _configFile == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("server", this._server);
            jSONObject.put(InfoEnabledKey, new JSONArray((Collection) this._enabled));
            writeFile(_configFile, jSONObject.toString());
        } catch (IOException | JSONException e) {
            RVLLog.build(RVLLevel.Warn, RVLUtils.RVLModuleName).event("persistServer", traceId()).error(101, "write config failed: ", e.getMessage()).done();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void socketConnected() {
        RVLRemoteConnectCallback rVLRemoteConnectCallback = this._connectCallback;
        if (rVLRemoteConnectCallback != null) {
            this._connectCallback = null;
            rVLRemoteConnectCallback.finish(true, null);
        }
    }

    private static void writeFile(@NonNull File file, @Nullable String str) throws Throwable {
        file.getParentFile().mkdirs();
        FileWriter fileWriter = null;
        try {
            file.createNewFile();
            FileWriter fileWriter2 = new FileWriter(_configFile);
            try {
                fileWriter2.write(str);
                fileWriter2.flush();
                try {
                    fileWriter2.close();
                } catch (IOException unused) {
                }
            } catch (Throwable th) {
                th = th;
                fileWriter = fileWriter2;
                if (fileWriter != null) {
                    try {
                        fileWriter.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void added() {
        super.added();
        persistServer();
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void close(String str) {
        super.close(str);
        if (this._socket != null) {
            this._socket.close();
        }
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void enableChanged() {
        super.enableChanged();
        persistServer();
    }

    public String getServer() {
        return this._server;
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void receiveError(int i, String str) {
        super.receiveError(i, str);
        RVLRemoteConnectCallback rVLRemoteConnectCallback = this._connectCallback;
        if (rVLRemoteConnectCallback != null) {
            this._connectCallback = null;
            rVLRemoteConnectCallback.finish(false, str);
        }
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void removed() {
        File file;
        super.removed();
        if (!this._persisted || (file = _configFile) == null) {
            return;
        }
        file.delete();
    }

    @Override // com.taobao.android.riverlogger.inspector.Channel
    public void sendMessage(@NonNull String str, @NonNull MessagePriority messagePriority) {
        RVLWebSocketClient socket = getSocket();
        if (socket != null) {
            socket.send(str, messagePriority);
        }
    }

    public void setConnectCallback(RVLRemoteConnectCallback rVLRemoteConnectCallback) {
        this._connectCallback = rVLRemoteConnectCallback;
    }

    public void setPersisted(boolean z) {
        this._persisted = z;
    }
}
