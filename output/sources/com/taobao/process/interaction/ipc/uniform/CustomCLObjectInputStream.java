package com.taobao.process.interaction.ipc.uniform;

import com.taobao.process.interaction.utils.log.PLogger;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CustomCLObjectInputStream extends ObjectInputStream {
    private ClassLoader classLoader;

    public CustomCLObjectInputStream() throws IOException {
    }

    @Override // java.io.ObjectInputStream
    public Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws IOException, ClassNotFoundException {
        try {
            return super.resolveClass(objectStreamClass);
        } catch (Exception e12) {
            PLogger.e("MyObjectInputStream", "", e12);
            return Class.forName(objectStreamClass.getName(), true, this.classLoader);
        }
    }

    public CustomCLObjectInputStream(InputStream inputStream, ClassLoader classLoader) throws IOException {
        super(inputStream);
        this.classLoader = classLoader;
    }
}
