package com.taobao.process.interaction.ipc.uniform;

import com.taobao.process.interaction.utils.log.PLogger;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ObjSerializUtil {
    private static final String TAG = "UniformIpcUtils";

    public static final Serializable deserializ(byte[] bArr) throws IOException, ClassNotFoundException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
        try {
            Serializable serializable = (Serializable) objectInputStream.readObject();
            try {
                return serializable;
            } catch (Exception e12) {
                return serializable;
            }
        } finally {
            try {
                byteArrayInputStream.close();
                objectInputStream.close();
            } catch (Exception e13) {
                PLogger.w("UniformIpcUtils", "ObjSerializUtil deserializ exception: " + e13.toString());
            }
        }
    }

    public static final byte[] serializ(Serializable serializable) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        try {
            objectOutputStream.writeObject(serializable);
            objectOutputStream.flush();
            byteArrayOutputStream.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                return byteArray;
            } catch (Exception e12) {
                return byteArray;
            }
        } finally {
            try {
                byteArrayOutputStream.close();
                objectOutputStream.close();
            } catch (Exception e13) {
                PLogger.w("UniformIpcUtils", "ObjSerializUtil serializ exception: " + e13.toString());
            }
        }
    }

    public static final Serializable deserializ(byte[] bArr, ClassLoader classLoader) throws IOException, ClassNotFoundException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        CustomCLObjectInputStream customCLObjectInputStream = new CustomCLObjectInputStream(byteArrayInputStream, classLoader);
        try {
            Serializable serializable = (Serializable) customCLObjectInputStream.readObject();
            try {
                return serializable;
            } catch (Exception e12) {
                return serializable;
            }
        } finally {
            try {
                byteArrayInputStream.close();
                customCLObjectInputStream.close();
            } catch (Exception e13) {
                PLogger.w("UniformIpcUtils", "ObjSerializUtil deserializ2 exception: " + e13.toString());
            }
        }
    }
}
