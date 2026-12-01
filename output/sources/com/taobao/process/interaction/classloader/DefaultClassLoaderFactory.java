package com.taobao.process.interaction.classloader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultClassLoaderFactory implements RVClassLoaderFactory {
    @Override // com.taobao.process.interaction.classloader.RVClassLoaderFactory
    public ClassLoader getClassLoader(String str) {
        return DefaultClassLoaderFactory.class.getClassLoader();
    }
}
