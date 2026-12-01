package com.taobao.alivfssdk.cache;

import android.os.AsyncTask;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class AVFSBaseCache implements IAVFSCache {
    private static final String TAG = "AVFSBaseCache";

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean containObjectForKey(@NonNull String str) {
        return containObjectForKey(str, (String) null);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    @Nullable
    public InputStream inputStreamForKey(@NonNull String str) {
        return inputStreamForKey(str, (String) null);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public long lengthForKey(String str) {
        return lengthForKey(str, null);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    @Nullable
    public <T> T objectForKey(@NonNull String str) {
        return (T) objectForKey(str, (String) null);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void removeAllObject(final IAVFSCache.OnAllObjectRemoveCallback onAllObjectRemoveCallback) {
        AsyncTask.execute(new Runnable() { // from class: com.taobao.alivfssdk.cache.AVFSBaseCache.10
            @Override // java.lang.Runnable
            public void run() {
                onAllObjectRemoveCallback.onAllObjectRemoveCallback(AVFSBaseCache.this.removeAllObject());
            }
        });
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean removeObjectForKey(@NonNull String str) {
        return removeObjectForKey(str, (String) null);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean setObjectForKey(@NonNull String str, Object obj) {
        return setObjectForKey(str, (String) null, obj);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean setStreamForKey(@NonNull String str, @NonNull InputStream inputStream) {
        return setStreamForKey(str, (String) null, inputStream);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void containObjectForKey(@NonNull String str, final IAVFSCache.OnObjectContainedCallback onObjectContainedCallback) {
        containObjectForKey(str, (String) null, new IAVFSCache.OnObjectContainedCallback2() { // from class: com.taobao.alivfssdk.cache.AVFSBaseCache.1
            @Override // com.taobao.alivfssdk.cache.IAVFSCache.OnObjectContainedCallback2
            public void onObjectContainedCallback(@NonNull String str2, String str3, boolean z12) {
                onObjectContainedCallback.onObjectContainedCallback(str2, z12);
            }
        });
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void inputStreamForKey(@NonNull String str, final IAVFSCache.OnStreamGetCallback onStreamGetCallback) {
        inputStreamForKey(str, null, new IAVFSCache.OnStreamGetCallback2() { // from class: com.taobao.alivfssdk.cache.AVFSBaseCache.11
            @Override // com.taobao.alivfssdk.cache.IAVFSCache.OnStreamGetCallback2
            public void onStreamGetCallback(@NonNull String str2, String str3, InputStream inputStream) {
                onStreamGetCallback.onStreamGetCallback(str2, inputStream);
            }
        });
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    @Nullable
    public <T> T objectForKey(@NonNull String str, Class<T> cls) {
        return (T) objectForKey(str, (String) null, cls);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void removeObjectForKey(@NonNull String str, final IAVFSCache.OnObjectRemoveCallback onObjectRemoveCallback) {
        removeObjectForKey(str, (String) null, new IAVFSCache.OnObjectRemoveCallback2() { // from class: com.taobao.alivfssdk.cache.AVFSBaseCache.8
            @Override // com.taobao.alivfssdk.cache.IAVFSCache.OnObjectRemoveCallback2
            public void onObjectRemoveCallback(@NonNull String str2, String str3, boolean z12) {
                onObjectRemoveCallback.onObjectRemoveCallback(str2, z12);
            }
        });
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean setObjectForKey(@NonNull String str, String str2, Object obj) {
        return setObjectForKey(str, (String) null, obj, 0);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean setStreamForKey(@NonNull String str, String str2, @NonNull InputStream inputStream) {
        return setStreamForKey(str, str2, inputStream, 0);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void containObjectForKey(@NonNull final String str, final String str2, final IAVFSCache.OnObjectContainedCallback2 onObjectContainedCallback2) {
        AsyncTask.execute(new Runnable() { // from class: com.taobao.alivfssdk.cache.AVFSBaseCache.2
            @Override // java.lang.Runnable
            public void run() {
                IAVFSCache.OnObjectContainedCallback2 onObjectContainedCallback3 = onObjectContainedCallback2;
                String str3 = str;
                String str4 = str2;
                onObjectContainedCallback3.onObjectContainedCallback(str3, str4, AVFSBaseCache.this.containObjectForKey(str3, str4));
            }
        });
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void inputStreamForKey(@NonNull final String str, final String str2, final IAVFSCache.OnStreamGetCallback2 onStreamGetCallback2) {
        AsyncTask.execute(new Runnable() { // from class: com.taobao.alivfssdk.cache.AVFSBaseCache.12
            @Override // java.lang.Runnable
            public void run() {
                IAVFSCache.OnStreamGetCallback2 onStreamGetCallback3 = onStreamGetCallback2;
                String str3 = str;
                String str4 = str2;
                onStreamGetCallback3.onStreamGetCallback(str3, str4, AVFSBaseCache.this.inputStreamForKey(str3, str4));
            }
        });
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public <T> void objectForKey(@NonNull String str, Class<T> cls, final IAVFSCache.OnObjectGetCallback<T> onObjectGetCallback) {
        objectForKey(str, (String) null, cls, new IAVFSCache.OnObjectGetCallback2<T>() { // from class: com.taobao.alivfssdk.cache.AVFSBaseCache.3
            @Override // com.taobao.alivfssdk.cache.IAVFSCache.OnObjectGetCallback2
            public void onObjectGetCallback(@NonNull String str2, String str3, Object obj) {
                onObjectGetCallback.onObjectGetCallback(str2, obj);
            }
        });
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void removeObjectForKey(@NonNull final String str, final String str2, final IAVFSCache.OnObjectRemoveCallback2 onObjectRemoveCallback2) {
        AsyncTask.execute(new Runnable() { // from class: com.taobao.alivfssdk.cache.AVFSBaseCache.9
            @Override // java.lang.Runnable
            public void run() {
                IAVFSCache.OnObjectRemoveCallback2 onObjectRemoveCallback3 = onObjectRemoveCallback2;
                String str3 = str;
                String str4 = str2;
                onObjectRemoveCallback3.onObjectRemoveCallback(str3, str4, AVFSBaseCache.this.removeObjectForKey(str3, str4));
            }
        });
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean setObjectForKey(@NonNull String str, Object obj, int i12) {
        return setObjectForKey(str, (String) null, obj, i12);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public boolean setStreamForKey(@NonNull String str, @NonNull InputStream inputStream, int i12) {
        return setStreamForKey(str, (String) null, inputStream, i12);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public <T> void objectForKey(@NonNull final String str, final String str2, final Class<T> cls, final IAVFSCache.OnObjectGetCallback2<T> onObjectGetCallback2) {
        AsyncTask.execute(new Runnable() { // from class: com.taobao.alivfssdk.cache.AVFSBaseCache.4
            @Override // java.lang.Runnable
            public void run() {
                IAVFSCache.OnObjectGetCallback2 onObjectGetCallback3 = onObjectGetCallback2;
                String str3 = str;
                String str4 = str2;
                onObjectGetCallback3.onObjectGetCallback(str3, str4, AVFSBaseCache.this.objectForKey(str3, str4, cls));
            }
        });
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void setObjectForKey(@NonNull String str, Object obj, IAVFSCache.OnObjectSetCallback onObjectSetCallback) {
        setObjectForKey(str, obj, 0, onObjectSetCallback);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void setStreamForKey(@NonNull String str, @NonNull InputStream inputStream, IAVFSCache.OnStreamSetCallback onStreamSetCallback) {
        setStreamForKey(str, inputStream, 0, onStreamSetCallback);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void setObjectForKey(@NonNull final String str, final String str2, final Object obj, final IAVFSCache.OnObjectSetCallback2 onObjectSetCallback2) {
        AsyncTask.execute(new Runnable() { // from class: com.taobao.alivfssdk.cache.AVFSBaseCache.5
            @Override // java.lang.Runnable
            public void run() {
                IAVFSCache.OnObjectSetCallback2 onObjectSetCallback3 = onObjectSetCallback2;
                String str3 = str;
                String str4 = str2;
                onObjectSetCallback3.onObjectSetCallback(str3, str4, AVFSBaseCache.this.setObjectForKey(str3, str4, obj));
            }
        });
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void setStreamForKey(@NonNull String str, String str2, @NonNull InputStream inputStream, IAVFSCache.OnStreamSetCallback2 onStreamSetCallback2) {
        setStreamForKey(str, str2, inputStream, 0, onStreamSetCallback2);
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void setObjectForKey(@NonNull String str, Object obj, int i12, final IAVFSCache.OnObjectSetCallback onObjectSetCallback) {
        setObjectForKey(str, (String) null, obj, new IAVFSCache.OnObjectSetCallback2() { // from class: com.taobao.alivfssdk.cache.AVFSBaseCache.6
            @Override // com.taobao.alivfssdk.cache.IAVFSCache.OnObjectSetCallback2
            public void onObjectSetCallback(@NonNull String str2, String str3, boolean z12) {
                onObjectSetCallback.onObjectSetCallback(str2, z12);
            }
        });
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void setStreamForKey(@NonNull String str, @NonNull InputStream inputStream, int i12, final IAVFSCache.OnStreamSetCallback onStreamSetCallback) {
        setStreamForKey(str, (String) null, inputStream, new IAVFSCache.OnStreamSetCallback2() { // from class: com.taobao.alivfssdk.cache.AVFSBaseCache.13
            @Override // com.taobao.alivfssdk.cache.IAVFSCache.OnStreamSetCallback2
            public void onStreamSetCallback(@NonNull String str2, String str3, boolean z12) {
                onStreamSetCallback.onStreamSetCallback(str2, z12);
            }
        });
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void setObjectForKey(@NonNull final String str, final String str2, final Object obj, final int i12, final IAVFSCache.OnObjectSetCallback2 onObjectSetCallback2) {
        AsyncTask.execute(new Runnable() { // from class: com.taobao.alivfssdk.cache.AVFSBaseCache.7
            @Override // java.lang.Runnable
            public void run() {
                IAVFSCache.OnObjectSetCallback2 onObjectSetCallback3 = onObjectSetCallback2;
                String str3 = str;
                String str4 = str2;
                onObjectSetCallback3.onObjectSetCallback(str3, str4, AVFSBaseCache.this.setObjectForKey(str3, str4, obj, i12));
            }
        });
    }

    @Override // com.taobao.alivfssdk.cache.IAVFSCache
    public void setStreamForKey(@NonNull final String str, final String str2, @NonNull final InputStream inputStream, int i12, final IAVFSCache.OnStreamSetCallback2 onStreamSetCallback2) {
        AsyncTask.execute(new Runnable() { // from class: com.taobao.alivfssdk.cache.AVFSBaseCache.14
            @Override // java.lang.Runnable
            public void run() {
                IAVFSCache.OnStreamSetCallback2 onStreamSetCallback3 = onStreamSetCallback2;
                String str3 = str;
                String str4 = str2;
                onStreamSetCallback3.onStreamSetCallback(str3, str4, AVFSBaseCache.this.setStreamForKey(str3, str4, inputStream, 0));
            }
        });
    }
}
