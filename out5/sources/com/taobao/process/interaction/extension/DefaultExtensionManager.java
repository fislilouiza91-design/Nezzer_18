package com.taobao.process.interaction.extension;

import com.taobao.process.interaction.api.RemoteControlManagement;
import com.taobao.process.interaction.api.RemoteController;
import com.taobao.process.interaction.extension.registry.ExtensionRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultExtensionManager implements ExtensionManager {
    private static final String TAG = "ExtensionManager";
    List<Extension> mExtensionDynamicList;
    private ExtensionRegistry mExtensionRegistry;
    private RemoteController mRemoteController;
    private final Map<String, Extension> mSingletonExtensionMap = new HashMap();
    private final Map<Class<? extends Extension>, List<Extension>> mNodeExtensionDynamicMap = new HashMap();

    public DefaultExtensionManager(RemoteController remoteController, ExtensionRegistry extensionRegistry) {
        this.mRemoteController = remoteController;
        remoteController.bindExtensionManager(this);
        this.mExtensionRegistry = extensionRegistry;
    }

    private static Extension createExtensionInstance(Class<? extends Extension> cls) throws IllegalAccessException, InstantiationException {
        cls.getName();
        return cls.newInstance();
    }

    private synchronized List<? extends Extension> findExtensions(Class<? extends Extension> cls) {
        List<Class<? extends Extension>> listFindExtensions = this.mExtensionRegistry.findExtensions(cls.getName());
        if (listFindExtensions == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Iterator<Class<? extends Extension>> it = listFindExtensions.iterator();
        while (it.hasNext()) {
            Extension extension = getExtension(this.mSingletonExtensionMap, it.next());
            if (extension != null) {
                linkedList.add(extension);
            }
        }
        return linkedList;
    }

    private List<Extension> getDynamicExtensionByPoint(Class<? extends Extension> cls) {
        ArrayList arrayList = new ArrayList();
        List<Extension> list = this.mNodeExtensionDynamicMap.get(cls);
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    private static Extension getExtension(Map<String, Extension> map, Class<? extends Extension> cls) {
        if (map == null || cls == null) {
            return null;
        }
        Extension extensionCreateExtensionInstance = map.get(cls.getName());
        if (extensionCreateExtensionInstance == null) {
            try {
                extensionCreateExtensionInstance = createExtensionInstance(cls);
                map.put(cls.getName(), extensionCreateExtensionInstance);
                return extensionCreateExtensionInstance;
            } catch (Throwable unused) {
                cls.toString();
            }
        }
        return extensionCreateExtensionInstance;
    }

    @Override // com.taobao.process.interaction.extension.ExtensionManager
    public Extension getExtensionByName(String str) {
        ExtensionRegistry extensionRegistry = this.mExtensionRegistry;
        if (extensionRegistry == null) {
            throw new RuntimeException("ExtensionRegistry not setup");
        }
        try {
            return getExtension(this.mSingletonExtensionMap, extensionRegistry.getExtensionClass(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.taobao.process.interaction.extension.ExtensionManager
    public List<Extension> getExtensionByPoint(Class<? extends Extension> cls) {
        if (this.mExtensionRegistry == null) {
            throw new RuntimeException("ExtensionRegistry not setup");
        }
        cls.getName();
        ArrayList arrayList = new ArrayList();
        List<? extends Extension> listFindExtensions = findExtensions(cls);
        if (listFindExtensions != null) {
            arrayList.addAll(listFindExtensions);
        }
        List<Extension> dynamicExtensionByPoint = getDynamicExtensionByPoint(cls);
        if (dynamicExtensionByPoint != null) {
            arrayList.addAll(dynamicExtensionByPoint);
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        cls.toString();
        return null;
    }

    @Override // com.taobao.process.interaction.extension.ExtensionManager
    public ExtensionRegistry getExtensionRegistry() {
        return this.mExtensionRegistry;
    }

    @Override // com.taobao.process.interaction.extension.ExtensionManager
    public RemoteController getRemoteController() {
        return this.mRemoteController;
    }

    @Override // com.taobao.process.interaction.extension.ExtensionManager
    public void registerExtensionByPoint(Class<? extends Extension> cls, Extension extension) {
        if (this.mExtensionDynamicList == null) {
            this.mExtensionDynamicList = new CopyOnWriteArrayList();
        }
        this.mExtensionDynamicList.add(extension);
    }

    @Override // com.taobao.process.interaction.extension.ExtensionManager
    public void setRemoteControlManagement(RemoteControlManagement remoteControlManagement) {
        RemoteController remoteController = this.mRemoteController;
        if (remoteController != null) {
            remoteController.setRemoteControlManagement(remoteControlManagement);
        }
    }
}
