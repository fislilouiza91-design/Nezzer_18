package com.alibaba.global.payment.ui.widgets;

import com.aliexpress.sky.user.ui.fragments.cpf.SkyCpfVerifyFragment;
import com.facebook.appevents.ml.ModelManager;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class j implements d61.f.a, com.facebook.appevents.internal.i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f12356a;

    public void a(File file) {
        HashMap map;
        int i10;
        HashMap map2;
        tg1.b bVar;
        HashMap map3;
        int i11 = 1;
        ArrayList<ModelManager.a> arrayList = (ArrayList) this.f12356a;
        kotlin.jvm.internal.i.f(file, "file");
        HashMap map4 = tg1.b.m;
        tg1.f fVar = tg1.f.a;
        int i12 = 0;
        if (dh1.a.b(tg1.f.class)) {
            map = null;
            break;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            int iAvailable = fileInputStream.available();
            DataInputStream dataInputStream = new DataInputStream(fileInputStream);
            byte[] bArr = new byte[iAvailable];
            dataInputStream.readFully(bArr);
            dataInputStream.close();
            if (iAvailable >= 4) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, 4);
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                int i13 = byteBufferWrap.getInt();
                int i14 = i13 + 4;
                if (iAvailable >= i14) {
                    JSONObject jSONObject = new JSONObject(new String(bArr, 4, i13, kotlin.text.d.b));
                    JSONArray jSONArrayNames = jSONObject.names();
                    int length = jSONArrayNames.length();
                    String[] strArr = new String[length];
                    int i15 = length - 1;
                    if (i15 >= 0) {
                        int i16 = 0;
                        while (true) {
                            int i17 = i16 + 1;
                            strArr[i16] = jSONArrayNames.getString(i16);
                            if (i17 > i15) {
                                break;
                            } else {
                                i16 = i17;
                            }
                        }
                    }
                    if (length > 1) {
                        Arrays.sort(strArr);
                    }
                    map = new HashMap();
                    int i18 = 0;
                    while (i18 < length) {
                        String str = strArr[i18];
                        i18 += i11;
                        if (str != null) {
                            JSONArray jSONArray = jSONObject.getJSONArray(str);
                            int length2 = jSONArray.length();
                            int[] iArr = new int[length2];
                            int i19 = length2 - 1;
                            if (i19 >= 0) {
                                int i20 = 1;
                                while (true) {
                                    int i21 = i12 + 1;
                                    int i22 = jSONArray.getInt(i12);
                                    iArr[i12] = i22;
                                    i20 *= i22;
                                    if (i21 > i19) {
                                        break;
                                    } else {
                                        i12 = i21;
                                    }
                                }
                                i10 = i20;
                            } else {
                                i10 = 1;
                            }
                            int i23 = i10 * 4;
                            int i24 = i14 + i23;
                            if (i24 <= iAvailable) {
                                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr, i14, i23);
                                byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                                tg1.a aVar = new tg1.a(iArr);
                                byteBufferWrap2.asFloatBuffer().get(aVar.c, 0, i10);
                                map.put(str, aVar);
                                i14 = i24;
                                i11 = 1;
                                i12 = 0;
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            dh1.a.a(tg1.f.class, th2);
        }
        map = null;
        break;
        if (map == null) {
            map2 = null;
            break;
        }
        map2 = new HashMap();
        if (dh1.a.b(tg1.b.class)) {
            map3 = null;
        } else {
            try {
                map3 = tg1.b.m;
            } catch (Throwable th3) {
                dh1.a.a(tg1.b.class, th3);
                map3 = null;
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            if (map3.containsKey(entry.getKey()) && (str2 = (String) map3.get(entry.getKey())) == null) {
                map2 = null;
                break;
            }
            map2.put(str2, entry.getValue());
        }
        if (map2 == null) {
            bVar = null;
        } else {
            try {
                bVar = new tg1.b(map2);
            } catch (Exception unused2) {
                bVar = null;
            }
        }
        if (bVar != null) {
            for (ModelManager.a aVar2 : arrayList) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(aVar2.a);
                sb2.append('_');
                String strC = com.alibaba.fastjson.serializer.b.c(aVar2.d, "_rule", sb2);
                tg1.d dVar = new tg1.d(aVar2, bVar);
                File file2 = new File(tg1.f.a(), strC);
                String str3 = aVar2.c;
                if (str3 == null || file2.exists()) {
                    dVar.a(file2);
                } else {
                    new com.facebook.appevents.internal.i(str3, file2, dVar).execute(new String[0]);
                }
            }
        }
    }

    public Object run(d61.f.b bVar) {
        return SkyCpfVerifyFragment.W2((SkyCpfVerifyFragment) this.f12356a, (d61.f.e) bVar);
    }
}
