package com.uc.webview.export.extension;

import android.webkit.ValueCallback;
import com.uc.webview.base.IExtender;
import com.uc.webview.base.Log;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.base.annotations.Reflection;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public abstract class JSInterface implements IExtender {
    private AtomicBoolean mInited = new AtomicBoolean(false);
    private Object mJSInterfaceImpl;
    private JSRoute mLastJSRoute;
    private Object mLastJSRouteImpl;

    @Api
    public class JSRoute implements IExtender {
        private Object mJSRouteImpl;

        public JSRoute(Object obj) {
            this.mJSRouteImpl = obj;
        }

        public IRouteID getID() {
            try {
                Object objInvoke = Sdk2CoreHost.impl().invoke(1, new Object[]{this.mJSRouteImpl});
                if (objInvoke instanceof IRouteID) {
                    return (IRouteID) objInvoke;
                }
                return null;
            } catch (Exception e) {
                Log.e("JSInterface", "getJSRouteId", e);
                return null;
            }
        }

        @Override // com.uc.webview.base.IExtender
        public Object invoke(int i, Object[] objArr) {
            return null;
        }

        public void send(Object[] objArr, ValueCallback<Boolean> valueCallback) {
            try {
                Sdk2CoreHost.impl().sendMessageToJS(this.mJSRouteImpl, objArr, valueCallback);
            } catch (Exception e) {
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(Boolean.FALSE);
                }
                Log.e("JSInterface", "send", e);
            }
        }
    }

    @Api
    public class SharedMemoryHandle implements IExtender {
        private Object mSharedMemoryHandleImpl;

        public SharedMemoryHandle(Object obj) {
            this.mSharedMemoryHandleImpl = obj;
        }

        public Object getImpl() {
            return this.mSharedMemoryHandleImpl;
        }

        @Override // com.uc.webview.base.IExtender
        public Object invoke(int i, Object[] objArr) {
            return null;
        }

        public void release() {
            if (this.mSharedMemoryHandleImpl == null) {
                Log.e("JSInterface", "release, mSharedMemoryHandleImpl is null");
                return;
            }
            try {
                Sdk2CoreHost.impl().invoke(3825394, new Object[]{this.mSharedMemoryHandleImpl});
                this.mSharedMemoryHandleImpl = null;
            } catch (Exception e) {
                Log.e("JSInterface", "release", e);
            }
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public SharedMemoryHandle m38clone() {
            if (this.mSharedMemoryHandleImpl == null) {
                Log.e("JSInterface", "clone, mSharedMemoryHandleImpl is null");
                return null;
            }
            try {
                Object objInvoke = Sdk2CoreHost.impl().invoke(4210457, new Object[]{this.mSharedMemoryHandleImpl});
                if (objInvoke != null) {
                    return JSInterface.this.new SharedMemoryHandle(objInvoke);
                }
                Log.e("JSInterface", "clone, returned impl is null");
                return null;
            } catch (Exception e) {
                Log.e("JSInterface", "clone", e);
                return null;
            }
        }
    }

    @Api
    public static boolean enableMultiRenderJsRoute() {
        try {
            Object objInvoke = Sdk2CoreHost.impl().invoke(7, new Object[0]);
            if (objInvoke != null) {
                return ((Boolean) objInvoke).booleanValue();
            }
        } catch (Exception e) {
            Log.e("JSInterface", "enableMultiRenderJsRoute", e);
        }
        return false;
    }

    private void ensureInit() {
        if (this.mInited.get()) {
            return;
        }
        synchronized (this) {
            if (!this.mInited.get()) {
                try {
                    this.mJSInterfaceImpl = Sdk2CoreHost.impl().createJSInterface(this);
                } catch (Exception e) {
                    Log.e("JSInterface", "JSInterface", e);
                }
                this.mInited.set(true);
            }
        }
    }

    @Reflection
    public Object getImpl() {
        ensureInit();
        return this.mJSInterfaceImpl;
    }

    public JSRoute getJSRoute() {
        try {
            Object jSRoute = Sdk2CoreHost.impl().getJSRoute(getImpl());
            if (jSRoute != this.mLastJSRouteImpl) {
                this.mLastJSRouteImpl = jSRoute;
                this.mLastJSRoute = new JSRoute(jSRoute);
            }
            return this.mLastJSRoute;
        } catch (IllegalStateException e) {
            throw new RuntimeException(e);
        } catch (Exception e2) {
            Log.e("JSInterface", "getJSRoute", e2);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    public SharedMemoryHandle getSharedMemoryHandle(long j) {
        Object objInvoke;
        try {
            try {
                try {
                    objInvoke = Sdk2CoreHost.impl().invoke(71817756, new Object[]{Long.valueOf(j), getImpl()});
                    if (objInvoke == null) {
                        return null;
                    }
                    try {
                        return new SharedMemoryHandle(objInvoke);
                    } catch (Exception e) {
                        e = e;
                        Log.e("JSInterface", "getSharedMemoryHandle", e);
                        if (objInvoke != null) {
                            Sdk2CoreHost.impl().invoke(3825394, new Object[]{objInvoke});
                        }
                        return null;
                    }
                } catch (Exception e2) {
                    e = e2;
                    objInvoke = null;
                    Log.e("JSInterface", "getSharedMemoryHandle", e);
                    if (objInvoke != null) {
                        Sdk2CoreHost.impl().invoke(3825394, new Object[]{objInvoke});
                    }
                    return null;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (IllegalStateException e4) {
            throw new RuntimeException(e4);
        }
    }

    public String getUrl() {
        try {
            return Sdk2CoreHost.impl().getUrlFromJSInterface(getImpl());
        } catch (IllegalStateException e) {
            throw new RuntimeException(e);
        } catch (Exception e2) {
            Log.e("JSInterface", "getUrl", e2);
            return null;
        }
    }

    @Override // com.uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }
}
