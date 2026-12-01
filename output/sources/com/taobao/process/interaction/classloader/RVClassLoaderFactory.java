package com.taobao.process.interaction.classloader;

import com.taobao.process.interaction.annotation.DefaultImpl;
import com.taobao.process.interaction.common.Proxiable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@DefaultImpl("com.taobao.process.interaction.classloader.DefaultClassLoaderFactory")
public interface RVClassLoaderFactory extends Proxiable {
    ClassLoader getClassLoader(String str);
}
