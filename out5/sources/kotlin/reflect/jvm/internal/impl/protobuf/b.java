package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b<MessageType extends m> implements o<MessageType> {
    static {
        int i = e.b;
    }

    public static void b(m mVar) throws InvalidProtocolBufferException {
        if (mVar == null || mVar.isInitialized()) {
        } else {
            throw (mVar instanceof a ? ((a) mVar).newUninitializedMessageException() : new UninitializedMessageException(mVar)).asInvalidProtocolBufferException().setUnfinishedMessage(mVar);
        }
    }

    public final m c(InputStream inputStream, e eVar) throws InvalidProtocolBufferException {
        MessageType messagetype;
        try {
            int i = inputStream.read();
            if (i == -1) {
                messagetype = null;
            } else {
                if ((i & 128) != 0) {
                    i &= 127;
                    int i2 = 7;
                    while (true) {
                        if (i2 < 32) {
                            int i3 = inputStream.read();
                            if (i3 == -1) {
                                throw InvalidProtocolBufferException.truncatedMessage();
                            }
                            i |= (i3 & 127) << i2;
                            if ((i3 & 128) == 0) {
                                break;
                            }
                            i2 += 7;
                        } else {
                            while (true) {
                                if (i2 >= 64) {
                                    throw InvalidProtocolBufferException.malformedVarint();
                                }
                                int i4 = inputStream.read();
                                if (i4 == -1) {
                                    throw InvalidProtocolBufferException.truncatedMessage();
                                }
                                if ((i4 & 128) == 0) {
                                    break;
                                }
                                i2 += 7;
                            }
                        }
                    }
                }
                d dVar = new d(new a.AbstractC0101a.C0102a(inputStream, i));
                MessageType messagetypeA = a(dVar, eVar);
                try {
                    dVar.a(0);
                    messagetype = messagetypeA;
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(messagetypeA);
                }
            }
            b(messagetype);
            return messagetype;
        } catch (IOException e2) {
            throw new InvalidProtocolBufferException(e2.getMessage());
        }
    }
}
