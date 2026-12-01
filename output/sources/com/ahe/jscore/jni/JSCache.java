package com.ahe.jscore.jni;

import android.text.TextUtils;
import androidx.fragment.app.h0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class JSCache {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static JSCache instance;
    private final Map<String, JSClass> classRegistry = h0.a();

    private JSCache() {
    }

    public static JSCache getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1941896740")) {
            return (JSCache) iSurgeon.surgeon$dispatch("-1941896740", new Object[0]);
        }
        JSCache jSCache = instance;
        if (jSCache != null) {
            return jSCache;
        }
        JSCache jSCache2 = new JSCache();
        instance = jSCache2;
        return jSCache2;
    }

    @NotNull
    public JSClass fetchJSClass(@NotNull Class<?> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-798775117")) {
            return (JSClass) iSurgeon.surgeon$dispatch("-798775117", new Object[]{this, cls});
        }
        String simpleName = cls.getSimpleName();
        JSClass jSClass = getJSClass(simpleName);
        if (jSClass != null) {
            return jSClass;
        }
        JSClass jSClass2 = new JSClass(cls);
        this.classRegistry.put(simpleName, jSClass2);
        return jSClass2;
    }

    @Nullable
    public JSClass getJSClass(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1340624102")) {
            return (JSClass) iSurgeon.surgeon$dispatch("-1340624102", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.classRegistry.get(str);
    }
}
