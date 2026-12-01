package com.taobao.process.interaction.extension.registry;

import com.taobao.process.interaction.extension.Extension;
import com.taobao.process.interaction.utils.ClassLoaderUtils;
import com.taobao.process.interaction.utils.log.PLogger;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultExtensionRegistry implements ExtensionRegistry {
    private static final String TAG = "DefaultExtensionRegistry";
    private final Set<Class<? extends Extension>> mExtensionClassRegisteredSet = new HashSet();
    private final Map<String, List<ExtensionMetaInfo>> mPointToMetaInfoMap = new HashMap();
    private final Map<String, List<Class<? extends Extension>>> mPointToExtensionClazzMap = new HashMap();
    private final List<ExtensionMetaInfo> mExtensionMetaInfoList = new LinkedList();

    /* JADX WARN: Multi-variable type inference failed */
    private List<Class<? extends Extension>> collectExtensionPoint(Class<? extends Extension> cls, List<Class<? extends Extension>> list) {
        List<Class<? extends Extension>> linkedList = list;
        if (list == null) {
            linkedList = new LinkedList();
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            if (Extension.class.isAssignableFrom(cls2)) {
                linkedList.add(cls2);
            }
        }
        return Extension.class.isAssignableFrom(cls.getSuperclass()) ? collectExtensionPoint(cls.getSuperclass(), linkedList) : linkedList;
    }

    @Override // com.taobao.process.interaction.extension.registry.ExtensionRegistry
    public List<Class<? extends Extension>> findExtensions(String str) {
        List<ExtensionMetaInfo> list = this.mPointToMetaInfoMap.get(str);
        if (list != null) {
            for (ExtensionMetaInfo extensionMetaInfo : list) {
                Class<? extends Extension> clsLoadClass = ClassLoaderUtils.loadClass(extensionMetaInfo.bundleName, extensionMetaInfo.extensionClass);
                if (clsLoadClass == null) {
                    return null;
                }
                synchronized (this.mExtensionClassRegisteredSet) {
                    try {
                        if (!this.mExtensionClassRegisteredSet.contains(clsLoadClass)) {
                            register(clsLoadClass);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.mPointToMetaInfoMap.remove(str);
        }
        return this.mPointToExtensionClazzMap.get(str);
    }

    @Override // com.taobao.process.interaction.extension.registry.ExtensionRegistry
    public Class<? extends Extension> getExtensionClass(String str) {
        for (Class<? extends Extension> cls : this.mExtensionClassRegisteredSet) {
            if (cls.getName().equals(str)) {
                return cls;
            }
        }
        for (ExtensionMetaInfo extensionMetaInfo : this.mExtensionMetaInfoList) {
            if (str.equals(extensionMetaInfo.extensionClass)) {
                return ClassLoaderUtils.loadClass(extensionMetaInfo.bundleName, extensionMetaInfo.extensionClass);
            }
        }
        return null;
    }

    @Override // com.taobao.process.interaction.extension.registry.ExtensionRegistry
    public synchronized void register(Class<? extends Extension> cls) {
        if (!Extension.class.isAssignableFrom(cls)) {
            PLogger.e(TAG, "Class " + cls + " is not valid extension");
            return;
        }
        synchronized (this.mExtensionClassRegisteredSet) {
            if (this.mExtensionClassRegisteredSet.contains(cls)) {
                PLogger.e(TAG, "Extension " + cls + " is already registered");
                return;
            }
            this.mExtensionClassRegisteredSet.add(cls);
            for (Class<? extends Extension> cls2 : collectExtensionPoint(cls, null)) {
                List<Class<? extends Extension>> linkedList = this.mPointToExtensionClazzMap.get(cls2.getName());
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                }
                linkedList.add(cls);
                this.mPointToExtensionClazzMap.put(cls2.getName(), linkedList);
            }
        }
    }

    @Override // com.taobao.process.interaction.extension.registry.ExtensionRegistry
    public synchronized void register(ExtensionMetaInfo extensionMetaInfo) {
        try {
            PLogger.d(TAG, "register meta: " + extensionMetaInfo.extensionClass);
            if (!extensionMetaInfo.isLazy) {
                ClassLoaderUtils.loadClass(extensionMetaInfo.bundleName, extensionMetaInfo.extensionClass);
            }
            List<String> list = extensionMetaInfo.filter;
            if (list != null && list.size() > 0) {
                for (String str : extensionMetaInfo.filter) {
                    List<ExtensionMetaInfo> linkedList = this.mPointToMetaInfoMap.get(str);
                    if (linkedList == null) {
                        linkedList = new LinkedList<>();
                    }
                    linkedList.add(extensionMetaInfo);
                    this.mPointToMetaInfoMap.put(str, linkedList);
                }
            }
            this.mExtensionMetaInfoList.add(extensionMetaInfo);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
