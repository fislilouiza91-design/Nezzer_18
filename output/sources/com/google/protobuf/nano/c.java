package com.google.protobuf.nano;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class c {
    protected volatile int cachedSize = -1;

    public static final <T extends c> T mergeFrom(T t7, byte[] bArr, int i12, int i13) throws InvalidProtocolBufferNanoException {
        try {
            a aVar = new a(bArr, i12, i13);
            t7.mergeFrom(aVar);
            if (aVar.f46617f == 0) {
                return t7;
            }
            throw InvalidProtocolBufferNanoException.invalidEndTag();
        } catch (InvalidProtocolBufferNanoException e12) {
            throw e12;
        } catch (IOException unused) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    public static final boolean messageNanoEquals(c cVar, c cVar2) {
        int serializedSize;
        if (cVar == cVar2) {
            return true;
        }
        if (cVar == null || cVar2 == null || cVar.getClass() != cVar2.getClass() || cVar2.getSerializedSize() != (serializedSize = cVar.getSerializedSize())) {
            return false;
        }
        byte[] bArr = new byte[serializedSize];
        byte[] bArr2 = new byte[serializedSize];
        toByteArray(cVar, bArr, 0, serializedSize);
        toByteArray(cVar2, bArr2, 0, serializedSize);
        return Arrays.equals(bArr, bArr2);
    }

    public static final void toByteArray(c cVar, byte[] bArr, int i12, int i13) {
        try {
            CodedOutputByteBufferNano codedOutputByteBufferNano = new CodedOutputByteBufferNano(bArr, i12, i13);
            cVar.writeTo(codedOutputByteBufferNano);
            if (codedOutputByteBufferNano.f46611a.remaining() == 0) {
            } else {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
        } catch (IOException e12) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e12);
        }
    }

    public int computeSerializedSize() {
        return 0;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getSerializedSize() {
        int iComputeSerializedSize = computeSerializedSize();
        this.cachedSize = iComputeSerializedSize;
        return iComputeSerializedSize;
    }

    public abstract c mergeFrom(a aVar) throws IOException;

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            d.b(null, this, new StringBuffer(), stringBuffer);
            return stringBuffer.toString();
        } catch (IllegalAccessException e12) {
            return "Error printing proto: " + e12.getMessage();
        } catch (InvocationTargetException e13) {
            return "Error printing proto: " + e13.getMessage();
        }
    }

    public void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public c m148clone() throws CloneNotSupportedException {
        return (c) super.clone();
    }

    public static final byte[] toByteArray(c cVar) {
        int serializedSize = cVar.getSerializedSize();
        byte[] bArr = new byte[serializedSize];
        toByteArray(cVar, bArr, 0, serializedSize);
        return bArr;
    }

    public static final <T extends c> T mergeFrom(T t7, byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (T) mergeFrom(t7, bArr, 0, bArr.length);
    }
}
