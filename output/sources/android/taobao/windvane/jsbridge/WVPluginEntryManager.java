package android.taobao.windvane.jsbridge;

import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.taobao.windvane.webview.h;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVPluginEntryManager {
    private Map<String, Object> entryMap = new HashMap();
    private ReentrantReadWriteLock lock = new ReentrantReadWriteLock(true);
    private Context mContext;
    private h mWebView;

    public WVPluginEntryManager(Context context, h hVar) {
        this.mContext = null;
        this.mWebView = null;
        this.mContext = context;
        this.mWebView = hVar;
    }

    public void addEntry(String str, Object obj) {
        this.lock.writeLock().lock();
        try {
            this.entryMap.put(str, obj);
        } finally {
            this.lock.writeLock().unlock();
        }
    }

    public Object getEntry(String str) {
        Context baseContext = this.mContext;
        if (baseContext == null) {
            baseContext = null;
        } else if (baseContext instanceof MutableContextWrapper) {
            baseContext = ((MutableContextWrapper) baseContext).getBaseContext();
        }
        if (baseContext == null) {
            return "null";
        }
        this.lock.readLock().lock();
        try {
            Object obj = this.entryMap.get(str);
            this.lock.readLock().unlock();
            if (obj != null) {
                return obj;
            }
            this.lock.writeLock().lock();
            try {
                if (this.entryMap.get(str) == null) {
                    WVApiPlugin wVApiPluginCreatePlugin = WVPluginManager.createPlugin(str, baseContext, this.mWebView);
                    if (wVApiPluginCreatePlugin != null) {
                        this.entryMap.put(str, wVApiPluginCreatePlugin);
                        obj = wVApiPluginCreatePlugin;
                    }
                } else {
                    obj = this.entryMap.get(str);
                }
                return obj;
            } finally {
                this.lock.writeLock().unlock();
            }
        } catch (Throwable th2) {
            this.lock.readLock().unlock();
            throw th2;
        }
    }

    public void onActivityResult(int i12, int i13, Intent intent) {
        this.lock.readLock().lock();
        try {
            for (Object obj : this.entryMap.values()) {
                if (obj instanceof WVApiPlugin) {
                    ((WVApiPlugin) obj).onActivityResult(i12, i13, intent);
                }
            }
            this.lock.readLock().unlock();
        } catch (Throwable th2) {
            this.lock.readLock().unlock();
            throw th2;
        }
    }

    public void onDestroy() {
        this.lock.readLock().lock();
        try {
            for (Object obj : this.entryMap.values()) {
                if (obj instanceof WVApiPlugin) {
                    ((WVApiPlugin) obj).onDestroy();
                }
            }
            this.lock.readLock().unlock();
            this.lock.writeLock().lock();
            try {
                this.entryMap.clear();
                this.mContext = null;
            } finally {
                this.lock.writeLock().unlock();
            }
        } catch (Throwable th2) {
            this.lock.readLock().unlock();
            throw th2;
        }
    }

    public void onPause() {
        this.lock.readLock().lock();
        try {
            for (Object obj : this.entryMap.values()) {
                if (obj instanceof WVApiPlugin) {
                    ((WVApiPlugin) obj).onPause();
                }
            }
            this.lock.readLock().unlock();
        } catch (Throwable th2) {
            this.lock.readLock().unlock();
            throw th2;
        }
    }

    public void onResume() {
        this.lock.readLock().lock();
        try {
            for (Object obj : this.entryMap.values()) {
                if (obj instanceof WVApiPlugin) {
                    ((WVApiPlugin) obj).onResume();
                }
            }
            this.lock.readLock().unlock();
        } catch (Throwable th2) {
            this.lock.readLock().unlock();
            throw th2;
        }
    }

    public void onScrollChanged(int i12, int i13, int i14, int i15) {
        this.lock.readLock().lock();
        try {
            for (Object obj : this.entryMap.values()) {
                if (obj instanceof WVApiPlugin) {
                    ((WVApiPlugin) obj).onScrollChanged(i12, i13, i14, i15);
                }
            }
            this.lock.readLock().unlock();
        } catch (Throwable th2) {
            this.lock.readLock().unlock();
            throw th2;
        }
    }
}
