package nf1;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.s;
import com.taobao.accs.data.Message;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements ef1.g<InputStream, c> {
    public final ArrayList a;
    public final a b;
    public final com.bumptech.glide.load.engine.bitmap_recycle.b c;

    public j(ArrayList arrayList, a aVar, com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.a = arrayList;
        this.b = aVar;
        this.c = bVar;
    }

    @Override // ef1.g
    public final boolean a(@NonNull InputStream inputStream, @NonNull ef1.f fVar) throws IOException {
        return !((Boolean) fVar.b(i.b)).booleanValue() && com.bumptech.glide.load.a.b(this.a, inputStream, this.c) == ImageHeaderParser.ImageType.GIF;
    }

    @Override // ef1.g
    public final s<c> b(@NonNull InputStream inputStream, int i, int i2, @NonNull ef1.f fVar) throws IOException {
        byte[] byteArray;
        InputStream inputStream2 = inputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Message.FLAG_REQ_BIT1);
        try {
            byte[] bArr = new byte[Message.FLAG_REQ_BIT1];
            while (true) {
                int i3 = inputStream2.read(bArr);
                if (i3 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i3);
            }
            byteArrayOutputStream.flush();
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            byteArray = null;
        }
        if (byteArray == null) {
            return null;
        }
        return this.b.b(ByteBuffer.wrap(byteArray), i, i2, fVar);
    }
}
