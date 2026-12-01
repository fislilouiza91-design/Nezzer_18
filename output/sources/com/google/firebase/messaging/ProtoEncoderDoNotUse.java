package com.google.firebase.messaging;

import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Encodable
public abstract class ProtoEncoderDoNotUse {
    private static final com.google.firebase.encoders.proto.f ENCODER;

    static {
        com.google.firebase.encoders.proto.f.a aVar = new com.google.firebase.encoders.proto.f.a();
        AutoProtoEncoderDoNotUseEncoder.CONFIG.configure(aVar);
        ENCODER = new com.google.firebase.encoders.proto.f(new HashMap(aVar.f46479a), new HashMap(aVar.f46480b), aVar.f46481c);
    }

    private ProtoEncoderDoNotUse() {
    }

    public static byte[] encode(Object obj) {
        com.google.firebase.encoders.proto.f fVar = ENCODER;
        fVar.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            fVar.a(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public abstract MessagingClientEventExtension getMessagingClientEventExtension();

    public static void encode(Object obj, OutputStream outputStream) throws IOException {
        ENCODER.a(obj, outputStream);
    }
}
