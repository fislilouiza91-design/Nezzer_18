package com.braintreepayments.api;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements g1 {
    public static String b(InputStream inputStream, boolean z12) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (z12) {
            try {
                inputStream = new GZIPInputStream(inputStream);
            } finally {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
        }
        byte[] bArr = new byte[1024];
        while (true) {
            int i12 = inputStream.read(bArr);
            if (i12 == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i12);
        }
        return new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
    }

    @Override // com.braintreepayments.api.g1
    public final String a(int i12, HttpURLConnection httpURLConnection) throws Exception {
        String strB;
        boolean zEquals = "gzip".equals(httpURLConnection.getContentEncoding());
        if (i12 != 429) {
            switch (i12) {
                case 200:
                case 201:
                case 202:
                    strB = b(httpURLConnection.getInputStream(), zEquals);
                    break;
                default:
                    strB = b(httpURLConnection.getErrorStream(), zEquals);
                    break;
            }
        } else {
            strB = null;
        }
        if (i12 != 400) {
            if (i12 == 401) {
                throw new AuthenticationException(strB);
            }
            if (i12 == 403) {
                throw new AuthorizationException(strB);
            }
            if (i12 != 422) {
                if (i12 == 426) {
                    throw new UpgradeRequiredException(strB);
                }
                if (i12 == 429) {
                    throw new RateLimitException("You are being rate-limited. Please try again in a few minutes.");
                }
                if (i12 == 500) {
                    throw new ServerException(strB);
                }
                if (i12 == 503) {
                    throw new ServiceUnavailableException(strB);
                }
                switch (i12) {
                    case 200:
                    case 201:
                    case 202:
                        return strB;
                    default:
                        throw new UnexpectedException(strB);
                }
            }
        }
        throw new UnprocessableEntityException(strB);
    }
}
