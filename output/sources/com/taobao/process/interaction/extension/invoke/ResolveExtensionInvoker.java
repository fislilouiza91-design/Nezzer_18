package com.taobao.process.interaction.extension.invoke;

import com.taobao.process.interaction.extension.Extension;
import com.taobao.process.interaction.extension.resolver.ResultResolver;
import com.taobao.process.interaction.utils.ReflectUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ResolveExtensionInvoker extends ExtensionInvoker {
    private static final String TAG = ":ExtensionInvoker:Resolve";
    private ResultResolver mResultResolver;

    public ResolveExtensionInvoker(ResultResolver resultResolver, ExtensionInvoker extensionInvoker) {
        super(extensionInvoker);
        this.mResultResolver = resultResolver;
    }

    @Override // com.taobao.process.interaction.extension.invoke.ExtensionInvoker
    public ExtensionInvoker.InvokeResult onInvoke(Object obj, Method method, Object[] objArr) {
        Extension next;
        if (!hasNext()) {
            return ExtensionInvoker.InvokeResult.decide(ReflectUtils.getDefaultValue(method.getReturnType()));
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Extension> it = this.targetExtensions.iterator();
        Object obj2 = null;
        Object defaultValue = null;
        while (it.hasNext()) {
            next = it.next();
            try {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(next);
                ExtensionInvoker extensionInvoker = this.nextInvoker;
                extensionInvoker.targetExtensions = arrayList2;
                defaultValue = extensionInvoker.invoke(obj, method, objArr);
                arrayList.add(defaultValue);
            } catch (Throwable th2) {
                obj2 = th2;
            }
        }
        next = null;
        ResultResolver resultResolver = this.mResultResolver;
        if (resultResolver != null) {
            defaultValue = resultResolver.resolve(arrayList);
        }
        if (obj2 != null) {
            obj2.toString();
            Objects.toString(next);
            defaultValue = ReflectUtils.getDefaultValue(method.getReturnType());
        }
        return ExtensionInvoker.InvokeResult.decide(defaultValue);
    }
}
