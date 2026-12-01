package zi;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    /* JADX WARN: Code duplicated, block: B:100:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x00fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0098 A[PHI: r0 r14
      0x0098: PHI (r0v6 android.graphics.Bitmap) = 
      (r0v0 android.graphics.Bitmap)
      (r0v9 android.graphics.Bitmap)
      (r0v9 android.graphics.Bitmap)
      (r0v9 android.graphics.Bitmap)
     binds: [B:79:0x00e1, B:37:0x008e, B:41:0x0095, B:38:0x0090] A[DONT_GENERATE, DONT_INLINE]
      0x0098: PHI (r14v9 java.net.HttpURLConnection) = 
      (r14v8 java.net.HttpURLConnection)
      (r14v11 java.net.HttpURLConnection)
      (r14v11 java.net.HttpURLConnection)
      (r14v11 java.net.HttpURLConnection)
     binds: [B:79:0x00e1, B:37:0x008e, B:41:0x0095, B:38:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:98:0x0105  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.ByteArrayOutputStream] */
    public static Bitmap a(String str) throws Throwable {
        InputStream inputStream;
        ?? r6;
        ?? r10;
        Throwable th2;
        HttpURLConnection httpURLConnection;
        InputStream inputStream2;
        ?? byteArrayOutputStream;
        ?? bufferedInputStream;
        Object obj;
        Object obj2;
        ?? r11;
        int i10;
        Bitmap bitmapDecodeByteArray = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setReadTimeout(20000);
                httpURLConnection.setConnectTimeout(20000);
                httpURLConnection.setDoInput(true);
                httpURLConnection.connect();
                inputStream = httpURLConnection.getInputStream();
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    bufferedInputStream = new BufferedInputStream(inputStream);
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i11 = bufferedInputStream.read(bArr, 0, 1024);
                                    if (i11 <= 0) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i11);
                                }
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                int length = byteArray.length;
                                BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
                                int i12 = options.outHeight;
                                int i13 = options.outWidth;
                                if (i12 > 360 || i13 > 720) {
                                    int i14 = i12 / 2;
                                    int i15 = i13 / 2;
                                    i10 = 1;
                                    while (i14 / i10 > 360 && i15 / i10 > 720) {
                                        i10 *= 2;
                                    }
                                } else {
                                    i10 = 1;
                                }
                                options.inSampleSize = i10;
                                options.inPreferredConfig = Bitmap.Config.RGB_565;
                                options.inPurgeable = true;
                                options.inInputShareable = true;
                                options.inJustDecodeBounds = false;
                                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e10) {
                                    e10.printStackTrace();
                                }
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException e12) {
                                        e12.printStackTrace();
                                    }
                                }
                            } catch (Exception e13) {
                                e = e13;
                                bufferedInputStream = bufferedInputStream;
                                byteArrayOutputStream = byteArrayOutputStream;
                                e.printStackTrace();
                                if (bufferedInputStream != 0) {
                                    try {
                                        bufferedInputStream.close();
                                    } catch (IOException e14) {
                                        e14.printStackTrace();
                                    }
                                }
                                if (byteArrayOutputStream != 0) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (IOException e15) {
                                        e15.printStackTrace();
                                    }
                                }
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException e16) {
                                        e16.printStackTrace();
                                    }
                                }
                                if (httpURLConnection != null) {
                                }
                                return bitmapDecodeByteArray;
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            r6 = bufferedInputStream;
                            r10 = byteArrayOutputStream;
                            if (r6 != 0) {
                                try {
                                    r6.close();
                                } catch (IOException e17) {
                                    e17.printStackTrace();
                                }
                            }
                            if (r10 != 0) {
                                try {
                                    r10.close();
                                } catch (IOException e18) {
                                    e18.printStackTrace();
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e19) {
                                    e19.printStackTrace();
                                }
                            }
                            if (httpURLConnection == null) {
                                throw th2;
                            }
                            httpURLConnection.disconnect();
                            throw th2;
                        }
                    } catch (Exception e20) {
                        e = e20;
                        byteArrayOutputStream = 0;
                        bufferedInputStream = bufferedInputStream;
                    } catch (Throwable th4) {
                        th = th4;
                        obj2 = null;
                        r11 = bufferedInputStream;
                        th2 = th;
                        r6 = r11;
                        r10 = obj2;
                        if (r6 != 0) {
                            r6.close();
                        }
                        if (r10 != 0) {
                            r10.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpURLConnection == null) {
                            throw th2;
                        }
                        httpURLConnection.disconnect();
                        throw th2;
                    }
                } catch (Exception e21) {
                    e = e21;
                    inputStream2 = null;
                    byteArrayOutputStream = inputStream2;
                    bufferedInputStream = inputStream2;
                    e.printStackTrace();
                    if (bufferedInputStream != 0) {
                        bufferedInputStream.close();
                    }
                    if (byteArrayOutputStream != 0) {
                        byteArrayOutputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return bitmapDecodeByteArray;
                } catch (Throwable th5) {
                    th = th5;
                    obj = null;
                    obj2 = obj;
                    r11 = obj;
                    th2 = th;
                    r6 = r11;
                    r10 = obj2;
                    if (r6 != 0) {
                        r6.close();
                    }
                    if (r10 != 0) {
                        r10.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (httpURLConnection == null) {
                        throw th2;
                    }
                    httpURLConnection.disconnect();
                    throw th2;
                }
            } catch (Exception e22) {
                e = e22;
                inputStream = null;
                inputStream2 = inputStream;
                byteArrayOutputStream = inputStream2;
                bufferedInputStream = inputStream2;
                e.printStackTrace();
                if (bufferedInputStream != 0) {
                    bufferedInputStream.close();
                }
                if (byteArrayOutputStream != 0) {
                    byteArrayOutputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return bitmapDecodeByteArray;
            } catch (Throwable th6) {
                th = th6;
                inputStream = null;
                obj = null;
            }
        } catch (Exception e23) {
            e = e23;
            httpURLConnection = null;
            inputStream = null;
        } catch (Throwable th7) {
            inputStream = null;
            r6 = 0;
            r10 = 0;
            th2 = th7;
            httpURLConnection = null;
        }
        httpURLConnection.disconnect();
        return bitmapDecodeByteArray;
    }
}
