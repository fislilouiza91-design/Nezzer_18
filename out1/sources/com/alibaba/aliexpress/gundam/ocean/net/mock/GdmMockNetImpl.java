package com.alibaba.aliexpress.gundam.ocean.net.mock;

import android.os.Environment;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import oc.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GdmMockNetImpl implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // oc.b
    public final boolean a(GdmOceanNetScene gdmOceanNetScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1040288973")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1040288973", new Object[]{this, gdmOceanNetScene})).booleanValue();
        }
        return false;
    }

    @Override // oc.b
    public final Object b(GdmOceanNetScene gdmOceanNetScene) throws GdmBaseException {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-72712294")) {
            return iSurgeon.surgeon$dispatch("-72712294", new Object[]{this, gdmOceanNetScene});
        }
        try {
            File file = new File(Environment.getExternalStorageDirectory() + "/" + ("mock/" + gdmOceanNetScene.getClass().getSimpleName() + ".json"));
            FileInputStream fileInputStream = file.exists() ? new FileInputStream(file) : null;
            if (fileInputStream != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-774941248")) {
                    string = (String) iSurgeon2.surgeon$dispatch("-774941248", new Object[]{fileInputStream});
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    for (int i10 = fileInputStream.read(); i10 != -1; i10 = fileInputStream.read()) {
                        byteArrayOutputStream.write(i10);
                    }
                    string = byteArrayOutputStream.toString();
                }
                fileInputStream.close();
            } else {
                string = null;
            }
            if (string != null && string.length() > 0) {
                return gdmOceanNetScene.parseResponse(string);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return null;
    }
}
