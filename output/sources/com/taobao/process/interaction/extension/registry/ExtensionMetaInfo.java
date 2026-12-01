package com.taobao.process.interaction.extension.registry;

import aa0.z0;
import android.text.TextUtils;
import com.taobao.process.interaction.utils.bytedata.ByteOrderDataUtil;
import com.taobao.process.interaction.utils.log.PLogger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExtensionMetaInfo extends SerialConfigBase {
    private static final byte EXTENSION_VERSION = 11;
    private static final String TAG = "ExtensionMetaInfo";
    public String bundleName;
    public String extensionClass;
    public List<String> filter;
    public String filterStrs;
    public boolean isLazy;

    public ExtensionMetaInfo(String str, String str2, List<String> list) {
        this(str, str2, list, true);
    }

    private List<String> filterStrToList(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strReplace = str.replace(" ", "");
        if (TextUtils.isEmpty(strReplace)) {
            return null;
        }
        PLogger.d(TAG, "add event configs " + strReplace);
        return Arrays.asList(strReplace.split("\\|"));
    }

    public String toString() {
        return z0.b(new StringBuilder("ExtensionMetaInfo{extensionClass="), this.extensionClass, '}');
    }

    public ExtensionMetaInfo(String str, String str2, List<String> list, boolean z12) {
        super(EXTENSION_VERSION);
        this.bundleName = str;
        this.extensionClass = str2;
        this.isLazy = z12;
        this.filter = list;
    }

    @Override // com.taobao.process.interaction.extension.registry.SerialConfigBase
    public ExtensionMetaInfo deserialize(BufferedInputStream bufferedInputStream) throws IOException {
        this.mFormatVersion = ByteOrderDataUtil.readByte(bufferedInputStream);
        this.bundleName = ByteOrderDataUtil.readString(bufferedInputStream);
        this.filterStrs = ByteOrderDataUtil.readString(bufferedInputStream);
        this.extensionClass = ByteOrderDataUtil.readString(bufferedInputStream);
        this.isLazy = ByteOrderDataUtil.readBoolean(bufferedInputStream);
        this.filter = filterStrToList(this.filterStrs);
        return this;
    }

    @Override // com.taobao.process.interaction.extension.registry.SerialConfigBase
    public ExtensionMetaInfo serialize(BufferedOutputStream bufferedOutputStream) throws IOException {
        ByteOrderDataUtil.writeByte(bufferedOutputStream, this.mFormatVersion);
        ByteOrderDataUtil.writeString(bufferedOutputStream, this.bundleName);
        ByteOrderDataUtil.writeString(bufferedOutputStream, this.filterStrs);
        ByteOrderDataUtil.writeString(bufferedOutputStream, this.extensionClass);
        ByteOrderDataUtil.writeBoolean(bufferedOutputStream, this.isLazy);
        return this;
    }

    public ExtensionMetaInfo(String str, String str2, String str3, boolean z12) {
        super(EXTENSION_VERSION);
        this.bundleName = str;
        this.extensionClass = str2;
        this.isLazy = z12;
        this.filterStrs = str3;
        this.filter = filterStrToList(str3);
    }
}
