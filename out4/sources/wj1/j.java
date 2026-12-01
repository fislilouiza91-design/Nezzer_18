package wj1;

import com.taobao.accs.data.Message;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements l {
    public final /* synthetic */ HashSet a;
    public final /* synthetic */ r b;
    public final /* synthetic */ ZipFile c;

    public j(HashSet hashSet, r rVar, ZipFile zipFile) {
        this.a = hashSet;
        this.b = rVar;
        this.c = zipFile;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // wj1.l
    public final void a(m mVar, File file, boolean z) throws IOException {
        this.a.add(file);
        if (z) {
            return;
        }
        r rVar = this.b;
        rVar.b();
        rVar.a().getAbsolutePath();
        ZipEntry zipEntry = mVar.b;
        zipEntry.getName();
        file.getAbsolutePath();
        byte[] bArr = new byte[Message.FLAG_ERR];
        if (file.exists()) {
            file.delete();
        }
        InputStream inputStream = this.c.getInputStream(zipEntry);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                file.setWritable(false, true);
                file.setWritable(false, false);
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i <= 0) {
                        fileOutputStream.close();
                        inputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th) {
                            com.ugc.aaf.base.util.j.o(th, th);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    com.ugc.aaf.base.util.j.o(th2, th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            if (inputStream != null) {
                inputStream.close();
            }
            throw th4;
        }
    }
}
