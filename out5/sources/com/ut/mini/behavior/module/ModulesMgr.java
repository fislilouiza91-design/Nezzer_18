package com.ut.mini.behavior.module;

import androidx.appcompat.widget.k;
import com.alibaba.fastjson.JSON;
import com.ut.mini.behavior.expression.ExpressionEvaluator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ph.e;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ModulesMgr {
    private static final String TAG = "ModulesMgr";
    public static final String UT_TAG = "ut_tag";
    private final Object Lock_Object;
    private ModulesConfig mModulesConfig;

    public static class SingletonHolder {
        private static ModulesMgr instance = new ModulesMgr();

        private SingletonHolder() {
        }
    }

    public static ModulesMgr getInstance() {
        return SingletonHolder.instance;
    }

    public void init(String str) {
        if (m.e(str)) {
            this.mModulesConfig = null;
            return;
        }
        try {
            this.mModulesConfig = (ModulesConfig) JSON.parseObject(str, ModulesConfig.class);
        } catch (Exception e) {
            e.h(TAG, e, new Object[0]);
        }
    }

    public Map<String, String> makeTag(Map<String, String> map) {
        synchronized (this.Lock_Object) {
            try {
                ModulesConfig modulesConfig = this.mModulesConfig;
                if (modulesConfig == null) {
                    return null;
                }
                List<Module> list = modulesConfig.moduleList;
                if (list != null) {
                    ArrayList arrayList = null;
                    for (Module module : list) {
                        if (ExpressionEvaluator.getInstance().evaluateData(module.data, map)) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(module.name);
                        }
                    }
                    if (arrayList != null) {
                        String jSONString = "";
                        try {
                            jSONString = JSON.toJSONString(arrayList);
                        } catch (Exception unused) {
                        }
                        if (!jSONString.isEmpty()) {
                            return k.b(UT_TAG, jSONString);
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private ModulesMgr() {
        this.Lock_Object = new Object();
    }

    public void init(ModulesConfig modulesConfig) {
        synchronized (this.Lock_Object) {
            this.mModulesConfig = modulesConfig;
        }
    }
}
