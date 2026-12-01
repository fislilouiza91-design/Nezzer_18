package pl1;

import android.content.Intent;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c0 implements Callable<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f65796a;

    public c0(Intent intent) {
        this.f65796a = intent;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    public final b call() throws Exception {
        byte[] byteArrayExtra;
        String string;
        String strOptString;
        Intent intent = this.f65796a;
        try {
            intent.getLongExtra("msg_id", 0L);
        } catch (Exception unused) {
            l.b("parserMsgId");
        }
        try {
            byteArrayExtra = intent.getByteArrayExtra("msg_content");
        } catch (Exception unused2) {
            l.b("parseMsgContent");
            byteArrayExtra = null;
        }
        if (byteArrayExtra == null || byteArrayExtra.length == 0) {
            string = null;
        } else {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayExtra);
            InflaterInputStream inflaterInputStream = new InflaterInputStream(byteArrayInputStream, new Inflater());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    byte[] bArr = new byte[256];
                    while (true) {
                        int i12 = inflaterInputStream.read(bArr);
                        if (i12 <= 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i12);
                        j.g(byteArrayInputStream);
                        j.g(inflaterInputStream);
                        j.g(byteArrayOutputStream);
                        throw th;
                    }
                    string = byteArrayOutputStream.toString("UTF-8");
                    j.g(byteArrayInputStream);
                    j.g(inflaterInputStream);
                    j.g(byteArrayOutputStream);
                } catch (IOException unused3) {
                    l.b("unZipString");
                    j.g(byteArrayInputStream);
                    j.g(inflaterInputStream);
                    j.g(byteArrayOutputStream);
                    string = null;
                    if (string != null) {
                        return null;
                    }
                    strOptString = new JSONObject(string).optString("data");
                    if (!TextUtils.isEmpty(strOptString)) {
                        return null;
                    }
                    b bVar = new b();
                    bVar.f65792a = strOptString;
                    return bVar;
                }
            } catch (Throwable th2) {
                j.g(byteArrayInputStream);
                j.g(inflaterInputStream);
                j.g(byteArrayOutputStream);
                throw th2;
            }
        }
        if (string != null) {
            return null;
        }
        strOptString = new JSONObject(string).optString("data");
        if (!TextUtils.isEmpty(strOptString)) {
            return null;
        }
        b bVar2 = new b();
        bVar2.f65792a = strOptString;
        return bVar2;
    }
}
