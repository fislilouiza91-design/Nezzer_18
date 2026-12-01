package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.taobao.accs.connection.ConnectionServiceManager;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n implements com.google.zxing.j {
    public final i a = new i();

    @Override // com.google.zxing.j
    public final hl1.b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (barcodeFormat != BarcodeFormat.UPC_A) {
            throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(String.valueOf(barcodeFormat)));
        }
        return this.a.a(ConnectionServiceManager.TYPE_NONE.concat(String.valueOf(str)), BarcodeFormat.EAN_13, 200, 200, map);
    }
}
