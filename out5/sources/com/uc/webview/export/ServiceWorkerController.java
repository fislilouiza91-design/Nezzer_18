package com.uc.webview.export;

import com.uc.webview.base.annotations.Api;
import com.uc.webview.internal.h;
import com.uc.webview.internal.interfaces.IServiceWorkerController;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class ServiceWorkerController {
    private static HashMap<Integer, ServiceWorkerController> sInstances;
    private IServiceWorkerController mServiceWorkerController;

    private ServiceWorkerController(IServiceWorkerController iServiceWorkerController) {
        this.mServiceWorkerController = iServiceWorkerController;
    }

    public static ServiceWorkerController getInstance(WebView webView) {
        return getInstance(webView.getCurrentViewCoreType());
    }

    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("doesn't implement Cloneable");
    }

    public ServiceWorkerWebSettings getServiceWorkerWebSettings() {
        return this.mServiceWorkerController.getServiceWorkerWebSettings();
    }

    public void setServiceWorkerClient(ServiceWorkerClient serviceWorkerClient) {
        this.mServiceWorkerController.setServiceWorkerClient(serviceWorkerClient);
    }

    public static ServiceWorkerController getInstance() {
        h.a();
        return getInstance(h.b.get());
    }

    private static synchronized ServiceWorkerController getInstance(int i) throws RuntimeException {
        ServiceWorkerController serviceWorkerController;
        try {
            if (sInstances == null) {
                sInstances = new HashMap<>();
            }
            serviceWorkerController = sInstances.get(Integer.valueOf(i));
            if (serviceWorkerController == null) {
                serviceWorkerController = new ServiceWorkerController(com.uc.webview.internal.c.a(i) ? null : com.uc.webview.internal.c.a().getServiceWorkerController());
                sInstances.put(Integer.valueOf(i), serviceWorkerController);
            }
        } catch (Throwable th) {
            throw th;
        }
        return serviceWorkerController;
    }
}
