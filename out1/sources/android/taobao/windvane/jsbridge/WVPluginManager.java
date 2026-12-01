package android.taobao.windvane.jsbridge;

import android.content.Context;
import android.taobao.windvane.extra.uc.v;
import android.taobao.windvane.webview.WVWebView;
import android.taobao.windvane.webview.h;
import android.text.TextUtils;
import c1.n;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import q0.e;
import q0.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVPluginManager {
    public static final String KEY_METHOD = "method";
    public static final String KEY_NAME = "name";
    private static final String SEPARATOR = "::";
    private static final String TAG = "WVPluginManager";
    private static volatile WVPluginManager instance;
    public String DYNAMIC_PREFIX = "WVDynamic";
    private static final Map<String, WVApiPlugin> objPlugins = new ConcurrentHashMap();
    private static final Map<String, WVPluginInfo> plugins = new ConcurrentHashMap();
    private static final Map<h, Map<String, WVPluginInfo>> localPlugins = new ConcurrentHashMap();
    private static final Map<String, String> aliasPlugins = new ConcurrentHashMap();
    private static IJsBridgeService jsBridgeService = null;

    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x0083 A[Catch: Exception -> 0x0088, TryCatch #0 {Exception -> 0x0088, blocks: (B:37:0x007d, B:39:0x0083, B:44:0x0090, B:46:0x0098, B:48:0x00a4, B:50:0x00ac, B:52:0x00b0, B:54:0x00b6, B:42:0x008a), top: B:64:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:42:0x008a A[Catch: Exception -> 0x0088, TryCatch #0 {Exception -> 0x0088, blocks: (B:37:0x007d, B:39:0x0083, B:44:0x0090, B:46:0x0098, B:48:0x00a4, B:50:0x00ac, B:52:0x00b0, B:54:0x00b6, B:42:0x008a), top: B:64:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a4 A[Catch: Exception -> 0x0088, TryCatch #0 {Exception -> 0x0088, blocks: (B:37:0x007d, B:39:0x0083, B:44:0x0090, B:46:0x0098, B:48:0x00a4, B:50:0x00ac, B:52:0x00b0, B:54:0x00b6, B:42:0x008a), top: B:64:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac A[Catch: Exception -> 0x0088, TryCatch #0 {Exception -> 0x0088, blocks: (B:37:0x007d, B:39:0x0083, B:44:0x0090, B:46:0x0098, B:48:0x00a4, B:50:0x00ac, B:52:0x00b0, B:54:0x00b6, B:42:0x008a), top: B:64:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b0 A[Catch: Exception -> 0x0088, TryCatch #0 {Exception -> 0x0088, blocks: (B:37:0x007d, B:39:0x0083, B:44:0x0090, B:46:0x0098, B:48:0x00a4, B:50:0x00ac, B:52:0x00b0, B:54:0x00b6, B:42:0x008a), top: B:64:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b6 A[Catch: Exception -> 0x0088, TRY_LEAVE, TryCatch #0 {Exception -> 0x0088, blocks: (B:37:0x007d, B:39:0x0083, B:44:0x0090, B:46:0x0098, B:48:0x00a4, B:50:0x00ac, B:52:0x00b0, B:54:0x00b6, B:42:0x008a), top: B:64:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d0  */
    public static WVApiPlugin createPlugin(String str, Context context, h hVar) {
        WVPluginInfo wVPluginInfo;
        Class<? extends WVApiPlugin> bridgeClass;
        ClassLoader classLoader;
        Class<?> clsLoadClass;
        WVApiPlugin wVApiPlugin;
        Map<String, WVPluginInfo> concurrentHashMap = new ConcurrentHashMap<>();
        if (hVar != null) {
            concurrentHashMap = localPlugins.get(hVar);
        }
        Map<String, WVApiPlugin> map = objPlugins;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            IJsBridgeService iJsBridgeService = jsBridgeService;
            if (iJsBridgeService != null && (bridgeClass = iJsBridgeService.getBridgeClass(str)) != null) {
                registerPlugin(str, bridgeClass, true);
                wVPluginInfo = plugins.get(str);
                if (wVPluginInfo != null && wVPluginInfo.getClassName() != null) {
                    wVPluginInfo.getClassName();
                }
                return null;
            }
            wVPluginInfo = null;
        } else {
            wVPluginInfo = concurrentHashMap.get(str);
            if (wVPluginInfo == null) {
                n.f();
            } else {
                n.f();
            }
        }
        if (wVPluginInfo != null) {
            String className = wVPluginInfo.getClassName();
            if (TextUtils.isEmpty(className)) {
                wVPluginInfo = plugins.get(str);
                if (wVPluginInfo == null && wVPluginInfo.getClassName() != null) {
                    className = wVPluginInfo.getClassName();
                    try {
                        classLoader = wVPluginInfo.getClassLoader();
                        if (classLoader == null) {
                            clsLoadClass = Class.forName(className);
                        } else {
                            clsLoadClass = classLoader.loadClass(className);
                        }
                        if (clsLoadClass != null && WVApiPlugin.class.isAssignableFrom(clsLoadClass)) {
                            wVApiPlugin = (WVApiPlugin) clsLoadClass.newInstance();
                            if (wVPluginInfo.paramObj != null) {
                                wVApiPlugin.initialize(context, hVar, wVPluginInfo.paramObj, str);
                                return wVApiPlugin;
                            }
                            if (hVar instanceof WVWebView) {
                                wVApiPlugin.initialize(context, (WVWebView) hVar, null, str);
                                return wVApiPlugin;
                            }
                            wVApiPlugin.initialize(context, hVar, null, str);
                            return wVApiPlugin;
                        }
                    } catch (Exception e10) {
                        e10.getMessage();
                        n.g();
                    }
                    if (n.e()) {
                        n.h();
                    }
                } else if (n.e()) {
                    n.h();
                }
            } else {
                classLoader = wVPluginInfo.getClassLoader();
                if (classLoader == null) {
                    clsLoadClass = Class.forName(className);
                } else {
                    clsLoadClass = classLoader.loadClass(className);
                }
                if (clsLoadClass != null) {
                    wVApiPlugin = (WVApiPlugin) clsLoadClass.newInstance();
                    if (wVPluginInfo.paramObj != null) {
                        wVApiPlugin.initialize(context, hVar, wVPluginInfo.paramObj, str);
                        return wVApiPlugin;
                    }
                    if (hVar instanceof WVWebView) {
                        wVApiPlugin.initialize(context, (WVWebView) hVar, null, str);
                        return wVApiPlugin;
                    }
                    wVApiPlugin.initialize(context, hVar, null, str);
                    return wVApiPlugin;
                }
                if (n.e()) {
                    n.h();
                }
            }
        } else {
            wVPluginInfo = plugins.get(str);
            if (wVPluginInfo == null) {
            }
            if (n.e()) {
                n.h();
            }
        }
        return null;
    }

    public static WVPluginManager getInstance() {
        if (instance == null) {
            synchronized (WVPluginManager.class) {
                try {
                    if (instance == null) {
                        instance = new WVPluginManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    public static Map<String, String> getOriginalPlugin(String str, String str2) {
        int iIndexOf;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            n.h();
            return null;
        }
        String str3 = aliasPlugins.get(str + SEPARATOR + str2);
        if (TextUtils.isEmpty(str3) || (iIndexOf = str3.indexOf(SEPARATOR)) <= 0) {
            return null;
        }
        return c.a(KEY_NAME, str3.substring(0, iIndexOf), KEY_METHOD, str3.substring(iIndexOf + 2));
    }

    public static WVPluginInfo getPluginInfo(String str) {
        Map<String, WVPluginInfo> map = plugins;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public static void registerAlias(String str, String str2, String str3, String str4) {
        if (!plugins.containsKey(str3) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            n.h();
            return;
        }
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            return;
        }
        aliasPlugins.put(com.aliexpress.framework.base.a.a(str, SEPARATOR, str2), str3 + SEPARATOR + str4);
    }

    public static void registerLocalPlugin(h hVar, String str, Class<? extends WVApiPlugin> cls) {
        if (hVar == null) {
            registerPlugin(str, cls);
            return;
        }
        Map<h, Map<String, WVPluginInfo>> map = localPlugins;
        Map<String, WVPluginInfo> concurrentHashMap = map.get(hVar);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            map.put(hVar, concurrentHashMap);
        }
        registerPlugin(str, cls, true, concurrentHashMap);
        cls.getSimpleName();
        n.f();
    }

    public static void registerPlugin(String str, Class<? extends WVApiPlugin> cls) {
        registerPlugin(str, cls, true);
    }

    public static void registerPluginwithParam(String str, Class<? extends WVApiPlugin> cls, Object... objArr) {
        if (TextUtils.isEmpty(str) || cls == null) {
            return;
        }
        WVPluginInfo wVPluginInfo = new WVPluginInfo(cls.getName(), cls.getClassLoader());
        if (objArr != null) {
            wVPluginInfo.setParamObj(objArr);
        }
        plugins.put(str, wVPluginInfo);
        if (o.getJsBridgeMonitor() != null) {
            e jsBridgeMonitor = o.getJsBridgeMonitor();
            StringBuilder sbB = v.b(str, SEPARATOR);
            sbB.append(cls.getName());
            jsBridgeMonitor.onJsBridgeReturn("HY_REGISTERPLUGIN", CodeInputView.EMPTY_TEXT, "HY_REGISTERPLUGIN", sbB.toString(), CodeInputView.EMPTY_TEXT);
        }
    }

    public static void registerWVJsBridgeService(IJsBridgeService iJsBridgeService) {
        jsBridgeService = iJsBridgeService;
    }

    public static void unregisterAlias(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            n.h();
            return;
        }
        aliasPlugins.remove(str + SEPARATOR + str2);
    }

    public static void unregisterLocalPlugins(h hVar) {
        Map<h, Map<String, WVPluginInfo>> map = localPlugins;
        if (map.get(hVar) == null) {
            return;
        }
        map.remove(hVar);
    }

    public static void unregisterPlugin(String str) {
        Map<String, WVPluginInfo> map = plugins;
        if (map.containsKey(str)) {
            map.remove(str);
            return;
        }
        Map<String, WVApiPlugin> map2 = objPlugins;
        if (map2.containsKey(str)) {
            map2.remove(str);
        }
    }

    public static class WVPluginInfo {
        private ClassLoader classLoader;
        private String className;
        private Object paramObj;

        public WVPluginInfo(String str) {
            this.className = str;
        }

        public ClassLoader getClassLoader() {
            return this.classLoader;
        }

        public String getClassName() {
            return this.className;
        }

        public Object getParamObj() {
            return this.paramObj;
        }

        public void setClassLoader(ClassLoader classLoader) {
            this.classLoader = classLoader;
        }

        public void setClassName(String str) {
            this.className = str;
        }

        public void setParamObj(Object obj) {
            this.paramObj = obj;
        }

        public WVPluginInfo(String str, ClassLoader classLoader) {
            this.className = str;
            this.classLoader = classLoader;
        }
    }

    public static String getPluginInfo() {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, WVPluginInfo> entry : plugins.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append("-");
            sb2.append(entry.getValue().className);
            sb2.append(",");
        }
        return sb2.toString();
    }

    private static void registerPlugin(String str, Class<? extends WVApiPlugin> cls, boolean z10, Map<String, WVPluginInfo> map) {
        if (TextUtils.isEmpty(str) || cls == null) {
            return;
        }
        map.put(str, new WVPluginInfo(cls.getName(), z10 ? cls.getClassLoader() : null));
        if (o.getJsBridgeMonitor() != null) {
            e jsBridgeMonitor = o.getJsBridgeMonitor();
            StringBuilder sbB = v.b(str, SEPARATOR);
            sbB.append(cls.getName());
            jsBridgeMonitor.onJsBridgeReturn("HY_REGISTERPLUGIN", TAG, "HY_REGISTERPLUGIN", sbB.toString(), CodeInputView.EMPTY_TEXT);
        }
    }

    public static void registerPlugin(String str, Class<? extends WVApiPlugin> cls, boolean z10) {
        registerPlugin(str, cls, z10, plugins);
    }

    @Deprecated
    public static void registerPlugin(String str, String str2) {
        registerPlugin(str, str2, (ClassLoader) null);
    }

    public static void registerPlugin(String str, Object obj) {
        try {
            if (obj instanceof WVApiPlugin) {
                objPlugins.put(str, (WVApiPlugin) obj);
            }
        } catch (Throwable th2) {
            if (n.e()) {
                th2.getMessage();
                n.g();
            }
        }
    }

    @Deprecated
    public static void registerPlugin(String str, String str2, ClassLoader classLoader) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        plugins.put(str, new WVPluginInfo(str2, classLoader));
        if (o.getJsBridgeMonitor() != null) {
            o.getJsBridgeMonitor().onJsBridgeReturn("HY_REGISTERPLUGIN", CodeInputView.EMPTY_TEXT, "HY_REGISTERPLUGIN", com.aliexpress.framework.base.a.a(str, SEPARATOR, str2), CodeInputView.EMPTY_TEXT);
        }
    }

    public static void registerPlugin(String str, String str2, ClassLoader classLoader, Object... objArr) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        WVPluginInfo wVPluginInfo = new WVPluginInfo(str2, classLoader);
        wVPluginInfo.setParamObj(objArr);
        plugins.put(str, wVPluginInfo);
        if (o.getJsBridgeMonitor() != null) {
            o.getJsBridgeMonitor().onJsBridgeReturn("HY_REGISTERPLUGIN", CodeInputView.EMPTY_TEXT, "HY_REGISTERPLUGIN", com.aliexpress.framework.base.a.a(str, SEPARATOR, str2), CodeInputView.EMPTY_TEXT);
        }
    }
}
